; (println "Hello from the dynamic init.clj script!")

(let [data [1 2 3 4 5]
      result (->> data
                  (map #(* % 10))
                  (filter #(> % 25)))]
  (println "The result of my complex Clojure logic is:" result))
