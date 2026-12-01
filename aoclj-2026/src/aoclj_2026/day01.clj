(ns aoclj-2026.day01
  (:require [clojure.java.io :refer [resource]]
            [clojure.string :as str]))

(defn- puzzle
  []
  (map Integer/parseInt (str/split (slurp (resource "day01.txt")) #"\n")))

(defn part1
  []
  (->> (puzzle)
       frequencies
       (sort-by last >)
       (take 3)
       (map first)
       (apply *)))


(defn part2
  []
  (->> (puzzle)
       frequencies
       (sort-by last <)
       (take 3)
       (map first)
       (apply *)))