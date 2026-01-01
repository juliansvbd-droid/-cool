@echo off
set DIR=%~dp0
set CLASSPATH=%DIR%\gradle\wrapper\gradle-wrapper.jar

IF NOT EXIST "%CLASSPATH%" (
  IF EXIST "%DIR%\curl.exe" (
    "%DIR%\curl.exe" -fsSL https://services.gradle.org/distributions/gradle-8.6-wrapper.jar -o "%CLASSPATH%"
  ) ELSE (
    powershell -Command "Invoke-WebRequest -Uri https://services.gradle.org/distributions/gradle-8.6-wrapper.jar -OutFile '%CLASSPATH%'" || (
      echo ERROR: Failed to download gradle wrapper jar
      exit /b 1
    )
  )
)

if defined JAVA_HOME (
    set JAVA_EXE=%JAVA_HOME%\bin\java.exe
) else (
    set JAVA_EXE=java
)

"%JAVA_EXE%" -Xmx64m -Xms64m -classpath "%CLASSPATH%" org.gradle.wrapper.GradleWrapperMain %*
