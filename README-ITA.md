# Esercizio: Ktor + Vue + Nginx con Docker Compose

## Obiettivi
1. Deploy stack completo: backend Ktor, frontend Vue, reverse proxy Nginx.
2. Rete dedicata, volumi, configurazioni.
3. Healthcheck e log con `docker compose logs`.

## Traccia

1. Crea un Dockerfile per il backend, sapendo che il task `shadowJar` genera un file Jar autocontenuto
    1. Utilizza le build multi-stage per costruire un'immagine ottimizzata
    2. Esistono immagini con Gradle preinstallato che possono essere utilizzate (oppure, è lecito usare il Gradle wrapper)
2. Creare un file `.dockerignore` ([documentazione](https://docs.docker.com/build/concepts/context/#dockerignore-files))
che eviti che file non necessari generati dalla build siano inclusi nell'immagine
3. Costruire l'immagine del backend con `docker build`
4. Crea un Dockerfile per il frontend, che prepara il frontend usando `npm install` (gli artefatti finiranno in `dist/`)
5. Crea un docker-compose nella root del repository, con rete dedicata
6. Aggiungi un servizio per il backend
    1. Usa l'immagine creata precedentemente
    2. Mappa la porta 8080
    3. Aggiungi un healthcheck che verifichi che l'endpoint `/health` risponda con 200
        - Suggerimento: `curl -fsS http://localhost:8080/health || exit 1`
7. Aggiungi un servizio per il frontend
    1. Usa l'immagine creata precedentemente
    2. Crea un volume `frontend_dist` che contenga la cartella `dist/` generata dalla build
8. Aggiungi un servizio per Nginx
    1. Usa l'immagine ufficiale `nginx` basata su Alpine
    2. Mappa la porta 8080 sulla porta 80 del container
    3. Monta il volume `frontend_dist` in `/usr/share/nginx/html`, in modalità read-only
    4. Monta con un bind mount il file di configurazione di Nginx fornito in /etc/nginx/conf.d/default.conf, in modalità read-only
    5. Assicurati (con `depends-on`) che Nginx parta solo quando il backend è in stato `healthy` e il frontend è avviato (`started`)
    6. Aggiungi un healthcheck che verifichi che il proxy risponda
        - Suggerimento: `wget -qO- http://localhost/ >/dev/null 2>&1 || exit 1`

## Avvio rapido
```bash
docker compose up -d --build
curl http://localhost:8080/api/hello
# Apri http://localhost:8080
```

## Comandi utili
```bash
docker compose ps
docker compose logs -f backend
docker compose logs -f nginx
curl -f http://localhost:8080/ || echo "nginx non OK"
curl -f http://localhost:8080/health || echo "proxy health non OK"
curl -f http://localhost:8080/api/hello || echo "backend non OK"
```

## Cosa consegnare
- Repo con `docker-compose.yml`, sorgenti, Dockerfile, config Nginx.
- Evidenza dei log e degli healthcheck funzionanti.
