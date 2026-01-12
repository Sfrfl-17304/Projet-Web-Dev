# Script de lancement de l'application Academic Management System
# Configure automatiquement l'environnement Java et Maven

$projectDir = $PSScriptRoot
$javaHome = Join-Path $projectDir ".tools\jdk-17"
$mavenHome = Join-Path $projectDir ".tools\maven"

# Configuration des variables d'environnement
$env:JAVA_HOME = $javaHome
$env:PATH = "$javaHome\bin;$mavenHome\bin;$env:PATH"

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Academic Management System - Launcher" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Configuration:" -ForegroundColor Yellow
Write-Host "  JAVA_HOME: $env:JAVA_HOME" -ForegroundColor Gray
Write-Host "  MAVEN_HOME: $mavenHome" -ForegroundColor Gray
Write-Host ""

# Vérification Java
Write-Host "Verification de Java..." -ForegroundColor Yellow
& "$javaHome\bin\java.exe" -version
if ($LASTEXITCODE -ne 0) {
    Write-Host "Erreur: Java introuvable!" -ForegroundColor Red
    exit 1
}
Write-Host ""

# Lancement de l'application
Write-Host "Lancement de l'application Spring Boot..." -ForegroundColor Green
Write-Host "L'application sera accessible sur: http://localhost:8080" -ForegroundColor Cyan
Write-Host ""
Write-Host "Comptes de test:" -ForegroundColor Yellow
Write-Host "  Admin: admin@academiapp.com / admin123" -ForegroundColor Gray
Write-Host "  Enseignant: prof.dupont@academiapp.com / prof123" -ForegroundColor Gray
Write-Host "  Etudiant: ahmed.alami@student.academiapp.com / etud123" -ForegroundColor Gray
Write-Host ""
Write-Host "Appuyez sur Ctrl+C pour arreter l'application" -ForegroundColor Yellow
Write-Host ""

& "$mavenHome\bin\mvn.cmd" spring-boot:run
