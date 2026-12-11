package bot;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;

public class LogicaBot {

    // Cliente para consultar y registrar información en el servicio principal.
    private final ClienteApi api = new ClienteApi();

    private Long selectedAuthorId;
    private boolean waitingForAuthor;
    private boolean waitingForTitle;
    private String selectedTitle;
    private String selectedSection;
    private boolean waitingForSection;
    private Integer selectedYearPublication;
    private boolean waitingForYear;
    private boolean waitingForAuthorName;
    private boolean waitingForAuthorNationality;
    private String selectedAuthorName;

    public String responder(String mensaje) {

        if (mensaje.startsWith("/")) {
            limpiarRegistro();
        }

        if (mensaje.equals("/books")) {
            return listarLibros();
        }

        if (mensaje.equals("/authors")) {
            return listarAutores();
        }

        if (mensaje.startsWith("/book")) {
            String[] partes = mensaje.trim().split("\\s+");

            if (partes.length != 2) {
                return "Uso correcto: /book <id>";
            }

            try {
                long id = Long.parseLong(partes[1]);

                if (id <= 0) {
                    return "El ID debe ser un número positivo.";
                }

                return buscarLibro(id);

            } catch (NumberFormatException e) {
                return "El ID debe ser un número válido.";
            }
        }

        if (mensaje.startsWith("/authorbooks")) {
            String[] partes = mensaje.trim().split("\\s+");

            if (partes.length != 2) {
                return "Uso correcto: /authorbooks <id>";
            }

            try {
                long id = Long.parseLong(partes[1]);

                if (id <= 0) {
                    return "El ID debe ser un número positivo.";
                }

                return listarLibrosAutor(id);

            } catch (NumberFormatException ex) {
                return "El ID debe ser un número válido.";
            }
        }

        if (mensaje.equals("/registerbook")) {
            waitingForAuthor = true;

            return "📝 REGISTRO DE LIBRO\n\n"
                    + "Selecciona el autor escribiendo su ID:\n\n"
                    + listarAutores();
        }

        if (mensaje.equals("/registerauthor")) {
            waitingForAuthorName = true;

            return "✍️ REGISTRO DE AUTOR\n\n"
                    + "Escribe el nombre del autor.";
        }

        if (waitingForAuthorName) {
            return recibirNombreAutor(mensaje);
        }

        if (waitingForAuthorNationality) {
            return recibirNacionalidadAutor(mensaje);
        }

        if (waitingForAuthor) {
            return seleccionarAutor(mensaje);
        }

        if (waitingForTitle) {
            return recibirTitulo(mensaje);
        }

        if (waitingForSection) {
            return recibirSeccion(mensaje);
        }

        if (waitingForYear) {
            return recibirAnio(mensaje);
        }

        return "Comandos disponibles:\n"
                + "/books - Listar libros\n"
                + "/book <id> - Buscar un libro\n"
                + "/authors - Listar autores\n"
                + "/authorbooks <id> - Consultar libros de un autor\n"
                + "/registerbook - Registrar un libro\n"
                + "/registerauthor - Registrar un autor";
    }

    private String listarLibros() {

        try {
            String json = api.get("/books");

            if (json == null) {
                return "No se encontraron libros.";
            }

            JSONArray libros = new JSONArray(json);

            if (libros.isEmpty()) {
                return "Actualmente no hay libros registrados.";
            }

            StringBuilder respuesta = new StringBuilder();
            respuesta.append("📚 LIBROS\n\n");

            for (int i = 0; i < libros.length(); i++) {

                JSONObject libro = libros.getJSONObject(i);

                respuesta.append("📖 ")
                        .append(libro.optString("title"))
                        .append("\n");

                respuesta.append("Sección: ")
                        .append(libro.optString("section"))
                        .append("\n");

                respuesta.append("Autor: ")
                        .append(libro.optString("nameAuthor"))
                        .append("\n");

                respuesta.append("Año: ")
                        .append(libro.optInt("yearPublication"))
                        .append("\n");

                if (!libro.isNull("finePerDay")) {
                    respuesta.append("Multa diaria: $")
                            .append(libro.optInt("finePerDay"))
                            .append("\n");
                } else {
                    respuesta.append("Multa diaria: No disponible\n");
                }

                respuesta.append("\n");
            }

            return respuesta.toString();

        } catch (IOException e) {
            return "No se pudo consultar la biblioteca. Intenta más tarde.";

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "La consulta fue interrumpida. Intenta nuevamente.";
        }

    }

    private String buscarLibro(long id) {

        try {
            String json = api.get("/books/" + id);

            if (json == null) {
                return "No se encontró ningún libro con el ID " + id + ".";
            }

            JSONObject libro = new JSONObject(json);

            StringBuilder respuesta = new StringBuilder();

            respuesta.append("📖 LIBRO ENCONTRADO\n\n");
            respuesta.append("Título: ")
                    .append(libro.optString("title"))
                    .append("\n");

            respuesta.append("Sección: ")
                    .append(libro.optString("section"))
                    .append("\n");

            respuesta.append("Autor: ")
                    .append(libro.optString("nameAuthor"))
                    .append("\n");

            respuesta.append("Año: ")
                    .append(libro.optInt("yearPublication"))
                    .append("\n");

            if (!libro.isNull("finePerDay")) {
                respuesta.append("Multa diaria: $")
                        .append(libro.optInt("finePerDay"));
            } else {
                respuesta.append("Multa diaria: No disponible");
            }

            return respuesta.toString();

        } catch (IOException e) {
            return "No se pudo consultar el libro. Intenta más tarde.";

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "La consulta fue interrumpida. Intenta nuevamente.";
        }
    }


    private String listarAutores() {

        try {
            String json = api.get("/authors");

            if (json == null) {
                return "No se encontraron autores.";
            }

            JSONArray autores = new JSONArray(json);

            if (autores.length() == 0) {
                return "Actualmente no hay autores registrados.";
            }

            StringBuilder respuesta = new StringBuilder();
            respuesta.append("️️✍️ AUTORES\n\n");

            for (int i = 0; i < autores.length(); i++) {

                JSONObject autor = autores.getJSONObject(i);

                respuesta.append("ID: ")
                        .append(autor.optLong("id"))
                        .append("\n");

                respuesta.append("Nombre: ")
                        .append(autor.optString("name"))
                        .append("\n");

                respuesta.append("Nacionalidad: ")
                        .append(autor.optString("nacionality"))
                        .append("\n\n");
            }

            return respuesta.toString();

        } catch (IOException e) {
            return "No se pudieron consultar los autores. Intenta más tarde.";

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "La consulta fue interrumpida. Intenta nuevamente.";
        }
    }


    private String seleccionarAutor(String mensaje) {

        try {
            long authorId = Long.parseLong(mensaje.trim());

            if (authorId <= 0) {
                return "El ID debe ser un número positivo.";
            }

            String json = api.get("/authors");
            if (json == null) {
                return "No se pudieron consultar los autores. Intenta más tarde.";
            }

            JSONArray autores = new JSONArray(json);
            boolean encontrado = false;
            String nombreAutor = "";

            for (int i = 0; i < autores.length(); i++) {
                JSONObject autor = autores.getJSONObject(i);

                if (autor.optLong("id") == authorId) {
                    encontrado = true;
                    nombreAutor = autor.optString("name");
                    break;
                }
            }

            if (!encontrado) {
                return "No existe un autor con ese ID. Intenta nuevamente.";
            }

            selectedAuthorId = authorId;
            waitingForAuthor = false;
            waitingForTitle = true;

            return "Autor seleccionado: " + nombreAutor
                    + "\n\nAhora escribe el título del libro.";

        } catch (NumberFormatException e) {
            return "Debes escribir un ID numérico válido.";

        } catch (IOException e) {
            return "No se pudieron consultar los autores. Intenta más tarde.";

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "La consulta fue interrumpida. Intenta nuevamente.";
        }
    }


    private String recibirTitulo(String mensaje) {

        String title = mensaje.trim();

        if (title.isEmpty()) {
            return "El título no puede estar vacío. Intenta nuevamente.";
        }

        if (title.length() > 150) {
            return "El título no puede superar los 150 caracteres.";
        }

        selectedTitle = title;
        waitingForTitle = false;
        waitingForSection = true;

        return "Título registrado: " + selectedTitle
                + "\n\nSelecciona la sección del libro:"
                + "\n1. Infantil"
                + "\n2. Literatura"
                + "\n3. Juvenil"
                + "\n4. Tecnología";
    }

    private String recibirSeccion(String mensaje) {
        int opcion;

        try {
            opcion = Integer.parseInt(mensaje.trim());
        } catch (NumberFormatException ex) {
            return "Escribe el número de una sección válida (1 al 4).";
        }

        switch (opcion) {
            case 1 -> selectedSection = "INFANTIL";
            case 2 -> selectedSection = "LITERATURA";
            case 3 -> selectedSection = "JUVENIL";
            case 4 -> selectedSection = "TECNOLOGIA";
            default -> {
                return "Opción inválida. Selecciona un número del 1 al 4.";
            }
        }

        waitingForSection = false;
        waitingForYear = true;

        return "Sección seleccionada: " + selectedSection
                + "\n\nAhora escribe el año de publicación del libro.";
    }

    private String recibirAnio(String mensaje) {
        int year;

        try {
            year = Integer.parseInt(mensaje.trim());
        } catch (NumberFormatException ex) {
            return "El año debe ser un número válido. Intenta nuevamente.";
        }

        if (year <= 0) {
            return "El año debe ser mayor que cero.";
        }

        if (year > java.time.Year.now().getValue()) {
            return "El año no puede ser mayor al año actual.";
        }

        selectedYearPublication = year;
        waitingForYear = false;

        return registrarLibro();
    }

    private String registrarLibro() {
        try {
            JSONObject request = new JSONObject();

            request.put("title", selectedTitle);
            request.put("section", selectedSection);
            request.put("yearPublication", selectedYearPublication);
            request.put("authorId", selectedAuthorId);

            int status = api.post("/books", request.toString());

            if (status == 201) {
                String respuesta = "Libro registrado correctamente!"
                        + "\n\nTítulo: " + selectedTitle
                        + "\nSección: " + selectedSection
                        + "\nAño: " + selectedYearPublication
                        + "\nID del autor: " + selectedAuthorId;

                limpiarRegistro();

                return respuesta;
            }

            return "No se pudo registrar el libro. Código de respuesta: " + status;

        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return "El registro fue interrumpido. Intenta nuevamente.";

        } catch (IOException ex) {
            return "No se pudo conectar con el servicio principal. Intenta más tarde.";
        }
    }

    private String listarLibrosAutor(long authorId) {
        try {
            String json = api.get("/authors/" + authorId + "/books");

            if (json == null) {
                return "No se encontraron libros para este autor.";
            }

            JSONArray libros = new JSONArray(json);

            if (libros.isEmpty()) {
                return "Este autor todavía no tiene libros registrados.";
            }

            StringBuilder respuesta = new StringBuilder();
            respuesta.append("📚 LIBROS DEL AUTOR\n\n");

            for (int i = 0; i < libros.length(); i++) {
                JSONObject libro = libros.getJSONObject(i);

                respuesta.append("📖 ")
                        .append(libro.optString("title"))
                        .append("\n");

                respuesta.append("Sección: ")
                        .append(libro.optString("section"))
                        .append("\n");

                respuesta.append("Año: ")
                        .append(libro.optInt("yearPublication"))
                        .append("\n");

                if (!libro.isNull("finePerDay")) {
                    respuesta.append("Multa diaria: $")
                            .append(libro.optInt("finePerDay"))
                            .append("\n\n");
                } else {
                    respuesta.append("Multa diaria: No disponible\n\n");
                }
            }

            return respuesta.toString();

        } catch (IOException e) {
            return "No se pudieron consultar los libros del autor. Intenta más tarde.";
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "La consulta fue interrumpida. Intenta nuevamente.";
        }
    }

    private void limpiarRegistro() {
        // Registro de libros
        selectedAuthorId = null;
        selectedTitle = null;
        selectedSection = null;
        selectedYearPublication = null;

        waitingForAuthor = false;
        waitingForTitle = false;
        waitingForSection = false;
        waitingForYear = false;

        // Registro de autores
        selectedAuthorName = null;

        waitingForAuthorName = false;
        waitingForAuthorNationality = false;
    }

    private String recibirNombreAutor(String mensaje) {
        String name = mensaje.trim();

        if (name.isEmpty()) {
            return "El nombre del autor no puede estar vacío. Intenta nuevamente.";
        }

        selectedAuthorName = name;
        waitingForAuthorName = false;
        waitingForAuthorNationality = true;

        return "Nombre registrado: " + selectedAuthorName
                + "\n\nAhora escribe la nacionalidad del autor.";
    }

    private String recibirNacionalidadAutor(String mensaje) {
        String nationality = mensaje.trim();

        if (nationality.isEmpty()) {
            return "La nacionalidad no puede estar vacía. Intenta nuevamente.";
        }

        waitingForAuthorNationality = false;

        return registrarAutor(nationality);
    }

    private String registrarAutor(String nationality) {
        JSONObject request = new JSONObject();
        request.put("name", selectedAuthorName);
        request.put("nacionality", nationality);

        try {
            int status = api.post("/authors", request.toString());

            if (status == 201) {
                String name = selectedAuthorName;
                limpiarRegistro();

                return "¡AUTOR REGISTRADO!\n\n"
                        + "Nombre: " + name + "\n\nNacionalidad: " + nationality;
            }

            return "No se pudo registrar el autor. Código: " + status;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "La operación fue interrumpida. Intenta nuevamente.";
        } catch (IOException e) {
            return "No se pudo conectar con el servicio. Intenta más tarde.";
        }
    }

}
