@echo off
chcp 1251 >nul
title Moonward — Onetap 1.21.4

:menu
cls
echo =======================================
echo   Moonward — Onetap 1.21.4
echo =======================================
echo.
echo  1. Собрать мод (build)
echo  2. Запустить клиент (runClient)
echo  3. Выйти
echo.
set /p choice="Выбери: "

if "%choice%"=="1" goto build
if "%choice%"=="2" goto run
if "%choice%"=="3" exit /b
goto menu

:build
cls
echo [*] Сборка мода...
call gradlew build
echo.
echo [*] Готово! Мод в build/libs/
pause
goto menu

:run
cls
echo [*] Запуск клиента...
call gradlew runClient
pause
goto menu
