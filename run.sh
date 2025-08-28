#!/bin/bash

# compilar    
javac --module-path lib --add-modules javafx.controls -d out src/$1.java

# executar
java --module-path lib --add-modules javafx.controls -cp out $1
