(ns aoclj-2026.day02
  (:require
   [clojure.string :as str]
   [clojure.java.io :refer [resource]]))

(def ^:private waypoints "roygbv")

(defn- distance
  [current-waypoint instruction]
  (let [waypoints-duplicated (str/join "" (repeat 2 waypoints))
        pos-in-waypoints (str/index-of waypoints-duplicated current-waypoint)]
    (- (str/index-of waypoints-duplicated instruction (inc pos-in-waypoints)) pos-in-waypoints)))

(defn- puzzle
  []
  (str/split (slurp (resource "day02.txt")) #""))

(defn part1
  []
  (loop [remainder (puzzle)
         total-distance 0
         current-waypoint "r"]
    (if (empty? remainder)
      total-distance
      (recur (next remainder)
             (+ total-distance (distance current-waypoint (first remainder)))
             (first remainder)))))

(defn part2
  []
  (loop [remainder (puzzle)
         total-distance 0
         current-waypoint "r"]
    (if (empty? remainder)
      total-distance
      (let [sorted-moves (sort-by last > (map (fn [x] [x (distance current-waypoint x)]) remainder))
            best-move (first sorted-moves)
            best-move-instruction (first best-move)
            best-move-distance (last best-move)
            new-remainder (map first (next sorted-moves))]
        (recur new-remainder
               (+ total-distance best-move-distance)
               best-move-instruction)))))
