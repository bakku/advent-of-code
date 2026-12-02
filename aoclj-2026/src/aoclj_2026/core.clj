(ns aoclj-2026.core
  (:require [aoclj-2026.day01 :as day01]
            [aoclj-2026.day02 :as day02]))

(defn -main
  [& args]
  (println "DAY 01")
  (println "-------------")
  (println (day01/part1))
  (println (day01/part2))
  (println "-------------")
  (println "DAY 02")
  (println "-------------")
  (println (day02/part1))
  (println (day02/part2)))
