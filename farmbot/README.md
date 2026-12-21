# FarmBot — Fabric dla Minecraft 1.21.4

Projekt zawiera kod moda i konfigurację Gradle dla Fabric 1.21.4.

## Budowanie pliku JAR
Wymagania: JDK 21 oraz internet przy pierwszym budowaniu.

W katalogu projektu uruchom:
- Windows: `gradle build`
- Linux/macOS: `gradle build`

Gotowy plik powinien pojawić się w `build/libs/farmbot-1.0.0.jar`.
Skopiuj go do `.minecraft/mods` razem z Fabric API dla Minecraft 1.21.4.

## Komendy
- `/set 1`, `/set 2`, `/set 3`, `/set 4` — zaznacz narożniki pola (minimum dwa).
- `/farmbot chest` — patrząc na skrzynkę lub beczkę, ustaw miejsce odkładania.
- `/farmbot start`, `/farmbot stop`, `/farmbot status`.

Uwaga: projekt wymaga kompilacji i testów w grze. Ustawienie wersji w metadanych nie gwarantuje pełnej zgodności kodu z API 1.21.4.


## GitHub Actions
Wgraj zawartość tego folderu do głównego katalogu repozytorium GitHub (tak, aby `.github/workflows/build.yml` było w katalogu głównym).
Po wypchnięciu zmian na `main` GitHub Actions uruchomi kompilację. Możesz też uruchomić ją ręcznie w zakładce Actions przez `Build Fabric mod` → `Run workflow`.
Po zakończeniu otwórz wykonane zadanie i pobierz artefakt `farmbot-fabric-1.21.4`.
