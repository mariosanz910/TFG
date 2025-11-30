function enviarNombre() {
    const nombre = document.getElementById("nombreusuario").value;

    // Envía el nombre al servidor Java local
    fetch("http://localhost:8080/api/nombreusuario", { // /nombreusuario apunta a la variable nombreusuario que tenga ese id en el HTML
        method: "POST",
        headers: { "Content-Type": "text/plain" },
        body: nombre
    })
        .then(response => response.text())
        .then(data => console.log("Respuesta del servidor:", data))
        .catch(error => console.error("Error:", error));
}
