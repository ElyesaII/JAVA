@echo off
javac -d bin -sourcepath src src/biblio/model/*.java src/biblio/service/*.java src/biblio/ui/*.java src/biblio/util/*.java src/biblio/exception/*.java
if %errorlevel% equ 0 (
    echo Compilation réussie.
    java -cp bin biblio.ui.Gestionnaire
) else (
    echo Erreur de compilation.
    pause
)