# Java alkalmazások gyakorlat beadandó terv (Spring Boot)

## Közös szabályok
- Repo: git@github.com:MiknaUr/JAVA-LA-BEADANDO.git (SSH), nyilvános
- Mindenki saját, azonosítható git névvel és email címmel commitol, commit signing nem szükséges
- Személyenként legalább 5 commit, minden feladat külön
- A temp mappa soha nem kerül fel (!)
- Java 25, Spring Boot, Maven, Thymeleaf (kötelező JDK 25)
- Az alkalmazás a http://rivendell.nje.hu:9443/d1f6ol/ címen fut, d1f6ol.war néven, Dev1 Linux fiókjában
- Az application.properties a szerver adatbázis adataival (d1f6ol) felkerül a GitHubra, a Linux útmutató szerint
- Helyi futtatás XAMPP MySQL adatbázissal, ugyanazzal az adatbázisnévvel, felhasználóval és jelszóval, mint a szerveren
- Az OFFLINE Spring Boot csomag (temp) csak akkor kell, ha a Maven nem tudja letölteni a függőségeket
- Dev1 a master branchen dolgozik, Dev2 saját branchen, ami a terv szerint lesz majd mergelve
- Közös fájlokat (pom.xml, application.properties, WebSecurityConfig.java, layout, menü) csak Dev1 módosít, Dev2 saját controller, entitás és repository osztályokban dolgozik, a conflictok elkerülése érdekében

## Előkészítés (Dev1, master branch)
- Választott adatbázis: A Nemzet Színésze (szinesz, elismeres, kapott), az oldal témája ehhez igazodik
- Mindkét fejlesztő létrehozza a helyi d1f6ol adatbázist és felhasználót a XAMPP MySQL-ben
- Commit 1: terv.md, .gitignore (temp, target, .idea), a 08-09 Spring Boot Security Autentikáció megoldás bemásolása a Megoldasok mappából
- Commit 2: application.properties a d1f6ol adatbázissal (${MYSQL_HOST:localhost}), WAR csomagolás a Linux útmutató szerint (packaging war, spring-boot-starter-tomcat provided, ServletInitializer)
- Commit 3: WebSecurityConfig a menüpontok útvonalaival (/, /adatbazis, /kapcsolat, /diagram, /rest és /api/** nyilvános, /uzenetek bejelentkezve, /crud/** admin), CSRF kivétel az /api/** útvonalakra, átirányítások context path függetlenül
- Commit 4: Ingyenes reszponzív téma, közös Thymeleaf layout, menü váz minden menüponttal és szerepkör szerinti láthatósággal, lábléc a készítők nevével és Neptun kódjával, a Főoldal képeinek feltöltése, nyilvános elérés a téma fájljaihoz (/assets/**, /images/**) és a hibaoldalhoz (/error)
- Dev2 felvétele közreműködőnek (Settings, Collaborators)
- Dev2 klónozza a repót és létrehozza a dev2 branchet a master branchből

## Dev1 fele (master branch)
- Commit 5: Bejelentkezés és regisztráció oldalak magyarítása és témához igazítása, admin felhasználó létrehozása (role: ADMIN)
- Commit 6: Kapcsolat menü, űrlap, Message entitás és repository, mentés adatbázisba
- Commit 7: Szerver oldali validáció a kapcsolat űrlaphoz (minta: 06 Spring Űrlapok), hibaüzenetek visszaírása
- Commit 8: Üzenetek menü táblázattal, fordított időrend, küldési idő kiírása, csak bejelentkezett felhasználónak

## Dev2 fele (dev2 branch)
- Minden útvonal a WebSecurityConfig útvonalaihoz igazodik, saját controllerekkel, entitásokkal, repositorykkal és nézetekkel
- Commit 1: A szinesz, elismeres és kapott tábla SQL fájlban (adatbazis.sql) a temp mappa szöveges fájljaiból, importálás a helyi adatbázisba
- Commit 2: JPA entitások és Repository interfészek a 3 táblához (minta: 11 3 táblás feladat)
- Commit 3: Főoldal látványos bemutató tartalommal, a static/images mappa képeivel és az internetről gyűjtött szövegekkel
- Commit 4: Adatbázis menü, adatok megjelenítése mind a 3 táblából
- Commit 5: Diagram menü Chart.js használatával, adatok az adatbázisból
- Commit 6: CRUD menü egy táblához, listázás és létrehozás (minta: 07 CRUD alkalmazás)
- Commit 7: CRUD szerkesztés és törlés, csak adminnak
- Commit 8: RESTful API egy táblához az /api útvonalon (GET, POST, PUT, DELETE, minta: 10 RESTful)
- Commit 9: REST menü az API végpontjainak bemutatásával

## Pr
- Dev2 pull requestet nyit a dev2 branchből a masterbe
- Dev1 átnézi, feloldja az ütközéseket, majd mergeli
- A dev2 branch megmarad a merge után

## Utómunka
- Dev1: adatbazis.sql importálása a szerver d1f6ol adatbázisába HeidiSQL-lel SSH tunnelen át, admin felhasználó létrehozása
- Dev1: WAR készítése (clean, majd mvn package -DskipTests), átnevezés d1f6ol.war névre
- Dev1: Feltöltés WinSCP-vel az /opt/tomcat/webapps mappába, ellenőrzés a Tomcat manager listában
- Dev2: Tesztelés a http://rivendell.nje.hu:9443/d1f6ol/ címen minden szerepkörrel
- Dev2: REST API tesztelése cURL-lel és Postmannel, képernyőképek mindkettőről
- Mindketten: Hibajavítások külön commitokban, utána új WAR feltöltése
- Hiba esetén a Tomcat log az /opt/tomcat/logs mappában (catalina.DÁTUM.log, catalina.out)

## Dokumentáció TODO
- Legalább 10 oldal képernyőképekkel
- Választott téma neve és forrása
- Minden pont megvalósításának leírása, ki melyik részt készítette
- Weboldal URL, GitHub URL
- FTP (Linux), adatbázis és admin belépési adatok
- Képernyőképek a REST API cURL és Postman tesztjeiről
- Fájlnév: Név-NeptunKód.pdf, mindkét fejlesztő külön beadja Teamsen
