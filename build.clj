(ns build
  (:require [clojure.tools.build.api :as b]))

(def class-dir "target/classes")

;; Update this line to ensure it pulls in all :deps from deps.edn
(def basis (b/create-basis {:project "deps.edn"
                           :aliases []})) 

(defn compile-java [_]
  (b/delete {:path "target"})
  (b/copy-dir {:src-dirs ["src"] :target-dir class-dir})
  (b/compile-clj {:basis     basis
                  :src-dirs  ["src"]
                  :class-dir class-dir
                  :aot       '[greet.core]}))
