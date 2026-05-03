@echo off
chcp 65001 > nul
title Pokemon Battle Game
cd /d "%~dp0"
java -cp out com.pokemon.Main
pause
