@echo off
setlocal
set "MAVEN_VERSION=3.9.9"
set "MAVEN_HOME=%~dp0.tools\apache-maven-%MAVEN_VERSION%"
if not exist "%MAVEN_HOME%\bin\mvn.cmd" set "MAVEN_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-%MAVEN_VERSION%"
if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
  echo Downloading Apache Maven %MAVEN_VERSION% for this project...
  powershell.exe -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; $version='%MAVEN_VERSION%'; $destination=Join-Path $env:USERPROFILE '.m2\wrapper\dists'; New-Item -ItemType Directory -Path $destination -Force | Out-Null; $archive=Join-Path $env:TEMP ('apache-maven-'+$version+'-bin.zip'); $uri='https://archive.apache.org/dist/maven/maven-3/'+$version+'/binaries/apache-maven-'+$version+'-bin.zip'; Invoke-WebRequest -Uri $uri -OutFile $archive; Expand-Archive -LiteralPath $archive -DestinationPath $destination -Force; Remove-Item -LiteralPath $archive -Force"
  if errorlevel 1 exit /b 1
  set "MAVEN_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-%MAVEN_VERSION%"
)
call "%MAVEN_HOME%\bin\mvn.cmd" %*
exit /b %ERRORLEVEL%
