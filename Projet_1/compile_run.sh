#!/bin/bash
javac -d bin -sourcepath src src/biblio/iu/Gestionnaire.java
if [ $? -eq 0 ]; then
    echo "Compilation réussie."
    java -cp bin biblio.iu.Gestionnaire
else
    echo "Erreur de compilation."
fi