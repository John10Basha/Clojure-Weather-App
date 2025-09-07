(ns weather
  (:require [clojure.string :as str]))

(declare main-menu handle-choice)

;; Parses one line of weather data into a map
(defn parse-line [line]
  (let [[date location temp condition] (str/split line #",")]
    {:date date
     :location location
     :temperature (Integer/parseInt temp)
     :unit :C
     :condition condition}))

;; Loads weather data from file
(defn load-reports [filename]
  (if (.exists (java.io.File. filename))
    (->> (slurp filename)
         str/split-lines
         (map parse-line)
         vec)
    []))

;; Optional: Save reports back to file
(defn save-reports [reports]
  (spit "weather_data.txt"
        (->> reports
             (map #(str (:date %) "," (:location %) "," (:temperature %) "," (:condition %)))
             (str/join "\n"))))

;; Format weather report line
(defn format-report [report]
  (format "%-12s %-15s %-10s %-10s"
          (:date report)
          (:location report)
          (str (:temperature report) (if (= (:unit report) :C) "C" "F"))
          (:condition report)))

;; View all weather reports
(defn view-weather-reports [reports]
  (println (str "\nTotal Reports: " (count reports)))
  (println (format "%-12s %-15s %-10s %-10s" "Date" "Location" "Temp" "Condition"))
  (println (apply str (repeat 50 "-")))
  (->> reports
       (sort-by :date)
       (map format-report)
       (run! println)))

;; Temperature conversion helper
(defn convert-temp [temp unit]
  (case unit
    :C (int (+ (* temp 9/5) 32))
    :F (int (* (- temp 32) 5/9))))

;; Transform temperature units
(defn transform-weather-reports [reports]
  (println "\n1. Celsius to Fahrenheit")
  (println "2. Fahrenheit to Celsius")
  (print "Choose transformation (1 or 2): ")
  (flush)
  (let [choice (read-line)]
    (case choice
      "1" (mapv #(assoc % :temperature (convert-temp (:temperature %) :C) :unit :F) reports)
      "2" (mapv #(assoc % :temperature (convert-temp (:temperature %) :F) :unit :C) reports)
      (do (println "Invalid choice.") reports))))

;; Filter weather reports
(defn filter-weather-reports [reports]
  (println "\n1. Filter by Condition")
  (println "2. Filter by Temperature Range")
  (print "Enter choice (1 or 2): ")
  (flush)
  (let [choice (read-line)]
    (case choice
      "1" (do
            (print "Enter condition (e.g., Rainy, Foggy, Stormy, Cloudy, Snowy, Sunny, or Windy): ")
            (flush)
            (let [cond-input (read-line)
                  filtered (filter #(= (:condition %) cond-input) reports)]
              (if (empty? filtered)
                (println "No reports found.")
                (run! println (map format-report filtered)))))
      "2" (do
            (print "Enter min temperature: ")
            (flush)
            (let [min-t (Integer/parseInt (read-line))]
              (print "Enter max temperature: ")
              (flush)
              (let [max-t (Integer/parseInt (read-line))
                    filtered (filter #(<= min-t (:temperature %) max-t) reports)]
                (if (empty? filtered)
                  (println "No reports found.")
                  (run! println (map format-report filtered)))))))
    nil))

;; Weather statistics WITHOUT temp range prompt
(defn weather-statistics [reports]
  (let [temps (map :temperature reports)
        avg (if (seq temps)
              (/ (float (reduce + temps)) (count temps))
              0)
        hottest (apply max-key :temperature reports)
        coldest (apply min-key :temperature reports)
        conditions (set (map :condition reports))]
    (println "\n=== Weather Statistics ===")
    (println (str "Average Temperature: " (format "%.2f" avg)))
    (println "\nHottest Day:")
    (println (format-report hottest))
    (println "\nColdest Day:")
    (println (format-report coldest))
    (println (str "\nUnique Weather Conditions (" (count conditions) "):"))
    (doseq [c conditions]
      (println "- " c))))

;; Exit the program
(defn exit-program []
  (println "\nThank you for using the Weather Report System. Goodbye!")
  (System/exit 0))

;; Menu system
(defn main-menu
  ([file]
   (main-menu file (load-reports file)))
  ([file reports]
   (println "\n=== Weather Report System ===")
   (println "1. View Weather Reports")
   (println "2. Transform Weather Report")
   (println "3. Filter Weather Reports")
   (println "4. Weather Statistics")
   (println "5. Save and Exit")
   (print "Enter your choice (1-5): ")
   (flush)
   (let [choice (read-line)]
     (handle-choice choice reports file))))

(defn handle-choice [choice reports file]
  (case choice
    "1" (do (view-weather-reports reports)
            (main-menu file reports))
    "2" (let [updated (transform-weather-reports reports)]
          (main-menu file updated))
    "3" (do (filter-weather-reports reports)
            (main-menu file reports))
    "4" (do (weather-statistics reports)
            (main-menu file reports))
    "5" (do (save-reports reports)
            (exit-program))
    (do (println "Invalid option. Try again.")
        (main-menu file reports))))

;; Entry point
(defn -main [& args]
  (let [file "weather_data.txt"]
    (main-menu file)))

(-main)
