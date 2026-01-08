@echo off
javac -d bin -sourcepath src src/biblio/iu/Gestionnaire.java
if %errorlevel% equ 0 (
    echo Compilation réussie.
    java -cp bin biblio.iu.Gestionnaire
) else (
    echo Erreur de compilation.
)