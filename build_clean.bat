@echo off
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.13.9-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%
echo JAVA_HOME=%JAVA_HOME%
cd /d "C:\Android studio projects\SmartShoppingList"
call "C:\Users\AAK\gradle-tmp86\gradle-8.6\bin\gradle.bat" assembleDebug --console=plain
