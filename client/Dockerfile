FROM nginx:alpine

# Quitar la pagina por defecto de nginx
RUN rm -rf /usr/share/nginx/html/*

# Copiar el frontend
COPY index.html app.js styles.css /usr/share/nginx/html/

EXPOSE 80
