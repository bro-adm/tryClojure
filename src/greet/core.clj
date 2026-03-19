(ns greet.core
  (:require [sci.core :as sci]
            ;; Verified as present in your gitlibs find command
            [sci.configs.clojure.datafy :as sci-datafy]
            [clojure.java.io :as io])
  (:gen-class))

(defn -main [& args]
  (let [config-file (io/file "init.clj")]
    (if (.exists config-file)
      (let [;; 1. Initialize the context with your datafy namespaces
            ctx (sci/init {:namespaces sci-datafy/namespaces})
            
            ;; 2. Manually bind the standard streams into SCI's clojure.core
            _ (sci/alter-var-root (sci/resolve ctx 'clojure.core/*out*) (fn [_] *out*))
            _ (sci/alter-var-root (sci/resolve ctx 'clojure.core/*err*) (fn [_] *err*))
            _ (sci/alter-var-root (sci/resolve ctx 'clojure.core/*in*)  (fn [_] *in*))]
        
        (println "Loading custom logic from init.clj...")
        (try
          ;; 3. Evaluate the script
          (sci/eval-string+ ctx (slurp config-file))
          (catch Exception e
            (println "Error in init.clj:" (.getMessage e)))))
      (println "No init.clj found."))
    (println "Success! Native Clojure with SCI is alive.")))
