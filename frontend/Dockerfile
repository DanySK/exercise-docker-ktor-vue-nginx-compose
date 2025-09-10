FROM node:20-alpine
WORKDIR /app
COPY package.json vite.config.js index.html ./
RUN npm install
COPY src ./src
# Gli artefatti di build saranno copiati nel volume /dist dal comando definito in compose
