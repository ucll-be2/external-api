# Gebruik van externe API met RestClient

Dit voorbeeld gebruikt een Spring RestClient om de
[OMDB API](https://www.omdbapi.com/)
te bevragen.

De applicatie zelf doet niets, maar in
de tests vind je integratietesten die
deze API gebruiken.

Je zal eerst een API key moeten opvragen
[via dit formulier](https://www.omdbapi.com/apikey.aspx). Dan kan je de `omdb.api-key`
property instellen, bijvoorbeeld via een
omgevingsvariabele:

`OMDB_API_KEY=...`

Pas dan zullen de tests werken.