# MiniMuhely API es frontend

A projekt a MiniMuhely workshop oldal frontendjet es Spring Boot REST API backendjet tartalmazza.

## Technologia

- Java 17
- Spring Boot 3.5.14
- Spring Web, Spring Data JPA, Validation
- MySQL (MAMP)
- HTML, CSS, JavaScript frontend

## Inditas

1. Inditsd el a MAMP MySQL szervert. Az alapertelmezett projektbeallitas a `8889` porttal szamol.
2. Masold le a `minimuhely-backend/src/main/resources/application.properties.example` fajlt
   `application.properties` neven ugyanabba a mappaba.
3. Az `application.properties` fajlban add meg a sajat MAMP MySQL jelszavadat.
4. Apache NetBeansben nyisd meg a `minimuhely-backend` Maven projektet.
5. Futtasd a `MinimuhelyBackendApplication.java` fajlt.

A backend alapertelmezett cime:

```text
http://localhost:8080
```

A frontendhez nyiss terminált a repository gyökérmappájában, és indíts egy egyszerű helyi szervert, például:

```powershell
python -m http.server 5500
```

Ezután nyisd meg:

```text
http://127.0.0.1:5500/minimuhely.html
```

## API vegpontok

| Metodus | Utvonal | Feladat |
| --- | --- | --- |
| GET | `/api/workshops` | Osszes workshop listazasa |
| GET | `/api/workshops/{id}` | Egy workshop lekerese |
| GET | `/api/workshops?category=Business` | Kategoria szerinti szures |
| GET | `/api/workshops?search=javascript` | Kereses nevben vagy leirasban |
| GET | `/api/categories` | Kategoriak listazasa |
| POST | `/api/applications` | Jelentkezes rogzitese |
| GET | `/api/applications` | Jelentkezesek listazasa |

## Pelda jelentkezes

```http
POST http://localhost:8080/api/applications
Content-Type: application/json
```

```json
{
  "name": "Kiss Anna",
  "email": "anna@example.com",
  "workshopId": 2,
  "message": "A szombati idopont erdekelne."
}
```

Sikeres mentesnel az API `201 Created` statuszt es JSON visszaigazolast ad.

## Validacio

- A nev kotelezo es legalabb 2 karakter.
- Az email kotelezo es email formatumu.
- A `workshopId` kotelezo es letezo workshopra kell mutasson.
- Az uzenet opcionalis, maximum 500 karakter.
- Hibas JSON vagy hibas `Content-Type` eseten az API JSON hibat ad vissza.

## Megjegyzes

Az `application.properties` fajl nincs Gitbe feltoltve, mert helyi adatbazis-jelszot tartalmazhat.
Az `application.properties.example` biztonsagos minta az elso beallitashoz.
