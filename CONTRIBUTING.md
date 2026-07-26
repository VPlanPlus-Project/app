# Contributing to VPlanPlus

VPlanPlus besteht aus mehreren Komponenten. Die App ist **Source-Available** und kann unter den Bedingungen der jeweiligen Lizenz bearbeitet werden. Das **vpp.ID-Backend-System** ist hingegen Closed Source und nimmt keine externen Beiträge entgegen.

## Wie darf ich den Code verwenden?

Die genauen Bedingungen findest du in der [Lizenz des Repositories](https://github.com/VPlanPlus-Project/app/blob/main/LICENSE).

## Was kann ich beitragen?

Wenn du einen Fehler beheben oder eine neue Funktion entwickeln möchtest, ist das grundsätzlich möglich.

Der Owner des Projekts, [Julius Babies](https://github.com/Julius-Babies/), ist inzwischen nicht mehr an der Schule und kann daher nicht mehr so aktiv an der App arbeiten wie früher. Deshalb freuen wir uns über Beiträge von Menschen, die VPlanPlus weiterentwickeln möchten.

Dabei ist es egal, ob du bereits viel Erfahrung mit Kotlin und Kotlin Multiplatform hast oder gerade erst in ein größeres Projekt einsteigst. Wir helfen dir gerne dabei, dich im Projekt zurechtzufinden.

## Wie kann ich beitragen?

### 1. Erstelle zuerst ein Issue

Bevor du direkt mit der Umsetzung beginnst, erstelle bitte zunächst ein [Issue im Hauptrepository der App](https://github.com/VPlanPlus-Project/app).

Dafür gibt es aktuell keine strengen Guidelines. Wir bevorzugen allerdings die **englische Sprache** für die Kommunikation sowie für Issue-Titel und Issue-Beschreibungen. Bei Pull Requests und im Code ist Englisch verpflichtend.

Dein Issue sollte grundsätzlich zwei Dinge enthalten:

* eine kurze Beschreibung des Problems oder der Motivation – also zum Beispiel, warum das Thema relevant ist oder welche Vorgeschichte es gibt
* eine Beschreibung der Anforderungen bzw. des gewünschten Ergebnisses

Ein Maintainer wird sich das Issue zeitnah anschauen und gegebenenfalls Rückfragen stellen oder technische Details ergänzen. Diese Details stimmen wir gemeinsam mit dir ab.

Sobald wir einen gemeinsamen Plan haben, kannst du dich gerne an die Umsetzung machen. Wir unterstützen dich dabei auch bei der Einrichtung des Projekts und bei Fragen zur Codebasis.

### 2. Setze die Änderung um

Nachdem wir uns auf einen Plan geeinigt haben, kannst du die Änderung in deinem Fork umsetzen.

Du musst dabei nicht alles bereits perfekt kennen. Gerade bei einem größeren Projekt kann es eine Weile dauern, bis man sich einen Überblick über die Struktur verschafft hat. Nutze gerne ein AI-Tool wie [Claude Code](https://www.anthropic.com/claude-code), [Codex](https://openai.com/codex/) oder ein anderes Tool deiner Wahl, um dir beim Verständnis des Projekts zu helfen.

#### AI-Nutzung

Wir haben grundsätzlich nichts gegen die Nutzung von KI bei VPlanPlus. Im Gegenteil: Wir glauben, dass Tools wie Claude Code, Codex und ähnliche Werkzeuge die Einstiegshürde in ein komplexes Projekt deutlich senken können.

Was wir allerdings nicht möchten, sind Pull Requests mit 1.000+ Zeilen Diff, die vollständig von einer KI generiert wurden und die niemand wirklich nachvollziehen kann.

Nutze KI gerne als Werkzeug. Verstehe aber bitte den Code, den du einreichst, und sei bereit, ihn im Review zu erklären und anzupassen. Wenn uns etwas am Code nicht gefällt, sprechen wir das ganz normal im Review-Prozess an.

## Wie läuft der Beitrag technisch ab?

### Repository forken

Lege zunächst auf [GitHub](https://github.com/) einen Fork des [VPlanPlus-Repositories](https://github.com/VPlanPlus-Project/app) an. Dort hast du deine eigene Arbeitskopie, in der du Änderungen ausprobieren kannst.

Lege anschließend einen Branch an, dessen Name mit der Issue-Nummer beginnt.

Für Issue `#503` mit dem Titel „Bump dependencies“ wäre zum Beispiel Folgendes passend:

```text
503-bump-dependencies
```

### Projekt einrichten

Nachdem du das Repository geklont hast, benötigst du aktuell eine `google-services.json`.

Die Datei ist notwendig, weil VPlanPlus verschiedene Firebase-Dienste, unter anderem für Push-Benachrichtigungen, verwendet.

Dafür musst du dir leider ein eigenes [Google-Firebase-Konto](https://firebase.google.com/) anlegen und eine Android-App mit der Package-ID

```text
plus.vplan.app
```

erstellen.

Anschließend kannst du die `google-services.json` herunterladen und hier im Projekt ablegen:

```text
androidApp/src/google-services.json
```

Falls du dabei nicht weiterkommst, helfen dir die [Firebase-Dokumentation](https://firebase.google.com/docs) oder ein LLM deiner Wahl weiter.

### Coden

Jetzt kannst du mit der Umsetzung beginnen.

Wenn du dir zunächst einen Überblick über die Projektstruktur verschaffen möchtest, kannst du gerne ein AI-Tool verwenden. Auch wir nutzen solche Tools regelmäßig, um sich in größeren Codebasen schneller zurechtzufinden.

Falls du Fragen zur Architektur, zu einzelnen Komponenten oder zur Umsetzung hast, kannst du dich jederzeit im Issue melden.

### Pull Request erstellen

Wenn dein Code fertig ist, kannst du in deinem Fork einen Pull Request in das [VPlanPlus-Repository](https://github.com/VPlanPlus-Project/app) erstellen.

Verlinke dabei bitte das zugehörige Issue. Anschließend beginnen wir zeitnah mit dem Review.

## Wie laufen Code Reviews und Releases ab?

Sobald du einen Pull Request erstellt hast, schauen wir uns deinen Code zunächst in einem ersten Review an.

Dabei achten wir unter anderem auf:

* die grundlegende Struktur der Änderung
* mögliche Architektur- oder Designprobleme
* die Einhaltung der Standards und Konventionen des Projekts
* mögliche Fehler oder unerwartete Seiteneffekte

Falls beim ersten Pull Request noch nicht alles perfekt zu unseren Konventionen passt, ist das überhaupt kein Problem. Unsere Standards sind selbst noch nicht überall vollständig dokumentiert. Wir erklären dir im Review, was wir ändern würden, und arbeiten uns gemeinsam zu einer guten Lösung vor.

Sobald der Code und die grundlegende Funktionsweise bestätigt sind, beginnt der Release-Prozess.

### 1. Interner Test

Deine Änderung wird zunächst in die nächste interne und geschlossene Testversion aufgenommen.

Dort versuchen wir, Crashes und schwerwiegende Fehler zu finden. Die Version wird anschließend einige Tage im Schulbetrieb getestet.

### 2. Offener Test

Wenn dabei keine größeren Probleme auftreten, wird die Änderung in den offenen Test übernommen.

An diesem Test kann grundsätzlich jeder interessierte Schüler über den [Google Play Store](https://play.google.com/store/apps/details?id=plus.vplan.app) teilnehmen.

Sollten während des Tests Probleme auftreten, müssen diese zunächst behoben werden. Anschließend beginnt der Release-Prozess erneut.

### 3. Produktionsversion

Wenn auch im offenen Test keine relevanten Probleme mehr auftreten, wird dein Pull Request in die nächste Produktionsversion aufgenommen.

Damit ist deine Änderung live und du hast offiziell an VPlanPlus mitgewirkt.

## Wie nutzen wir Issues und Pull Requests?

Issues enthalten hauptsächlich den **Plan und die Diskussion rund um das eigentliche Thema**.

Dort besprechen wir zum Beispiel:

* das Problem und die Motivation dahinter
* Anforderungen
* mögliche technische Ansätze
* die geplante Architektur

Pull Requests enthalten dagegen hauptsächlich die **Diskussion über die konkrete Implementierung**.

Wenn beim Testen ein Problem mit deinem Code auftritt, kommentieren wir das direkt am entsprechenden Code im Pull Request und vermerken das Problem gegebenenfalls zusätzlich im Issue.

Das Issue wird außerdem in unser [GitHub-Projekt](https://github.com/orgs/VPlanPlus-Project/projects/7) eingebunden, über das wir den Status der Aufgabe verfolgen. Darum musst du dich normalerweise nicht kümmern.

## Noch etwas unklar?

Kein Problem.

Wenn du Fragen hast, kannst du dich einfach im entsprechenden Issue melden oder [Julius Babies auf GitHub](https://github.com/Julius-Babies/) kontaktieren.

Wir helfen dir gerne dabei, dich im Projekt zurechtzufinden und deinen ersten Beitrag zu VPlanPlus umzusetzen.
