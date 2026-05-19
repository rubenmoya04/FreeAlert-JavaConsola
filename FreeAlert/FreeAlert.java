import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class FreeAlert {

    private static final String API_URL = "https://www.gamerpower.com/api/giveaways";
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        cabecera();
        System.out.println("⌛ Conectando con la API de GamerPower...");

        JSONArray juegos;
        try {
            juegos = pedirJSON(API_URL);
        } catch (IOException | InterruptedException e) {
            System.out.println("❌ No se pudo conectar con la API. Revisa tu conexión.");
            return;
        } catch (RuntimeException e) {
            System.out.println("❌ La API devolvió una respuesta inesperada: " + e.getMessage());
            return;
        }

        System.out.println("✅ Cargados " + juegos.length() + " juegos gratuitos.\n");

        boolean salir = false;
        while (!salir) {
            menuPrincipal();
            switch (leerOpcion()) {
                case 1 -> mostrarTodos(juegos);
                case 2 -> buscarPorNombre(juegos);
                case 3 -> filtrarPorPlataforma(juegos);
                case 4 -> filtrarPorTipo(juegos);
                case 5 -> verDetalle(juegos);
                case 6 -> topMasValiosos(juegos);
                case 0 -> salir = true;
                default -> System.out.println("⚠️  Opción no válida, inténtalo otra vez.\n");
            }
        }
        System.out.println("\n👋 ¡Hasta la próxima, gamer!");
    }

    public static JSONArray pedirJSON(String url) throws IOException, InterruptedException {
        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest peticion = HttpRequest.newBuilder().uri(URI.create(url)).build();
        HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
        return new JSONArray(respuesta.body());
    }

    public static void mostrarTodos(JSONArray juegos) {
        cabeceraSeccion("TODOS LOS JUEGOS DISPONIBLES");
        for (int i = 0; i < juegos.length(); i++) {
            imprimirLinea(i + 1, juegos.getJSONObject(i));
        }
        System.out.println("\nTotal: " + juegos.length() + " juegos.");
        pausa();
    }

    public static void buscarPorNombre(JSONArray juegos) {
        cabeceraSeccion("BUSCAR POR NOMBRE");
        System.out.print("👉 Escribe lo que quieras buscar (vacío para volver): ");
        String texto = sc.nextLine().trim().toLowerCase();
        if (texto.isEmpty()) return;

        int cont = 0;
        for (int i = 0; i < juegos.length(); i++) {
            JSONObject j = juegos.getJSONObject(i);
            if (j.getString("title").toLowerCase().contains(texto)) {
                imprimirLinea(++cont, j);
            }
        }
        if (cont == 0) {
            System.out.println("Ningún juego coincide con \"" + texto + "\".");
        } else {
            System.out.println("\nTotal: " + cont + " coincidencias.");
        }
        pausa();
    }

    public static void filtrarPorPlataforma(JSONArray juegos) {
        cabeceraSeccion("FILTRAR POR PLATAFORMA");
        System.out.println(" 1. PC");
        System.out.println(" 2. PlayStation");
        System.out.println(" 3. Xbox");
        System.out.println(" 4. Android");
        System.out.println(" 5. Nintendo Switch");
        System.out.println(" 0. Volver");
        System.out.print("👉 Plataforma: ");

        String plat = switch (leerOpcion()) {
            case 1 -> "pc";
            case 2 -> "playstation";
            case 3 -> "xbox";
            case 4 -> "android";
            case 5 -> "switch";
            default -> null;
        };
        if (plat == null) return;

        int cont = 0;
        for (int i = 0; i < juegos.length(); i++) {
            JSONObject j = juegos.getJSONObject(i);
            if (j.getString("platforms").toLowerCase().contains(plat)) {
                imprimirLinea(++cont, j);
            }
        }
        if (cont == 0) {
            System.out.println("Ningún juego encontrado para esa plataforma.");
        } else {
            System.out.println("\nTotal: " + cont + " juegos en " + plat.toUpperCase());
        }
        pausa();
    }

    public static void filtrarPorTipo(JSONArray juegos) {
        cabeceraSeccion("FILTRAR POR TIPO");
        System.out.println(" 1. Juego completo (Game)");
        System.out.println(" 2. Items / DLC (Loot)");
        System.out.println(" 3. Beta");
        System.out.println(" 0. Volver");
        System.out.print("👉 Tipo: ");

        String tipo = switch (leerOpcion()) {
            case 1 -> "Game";
            case 2 -> "Loot";
            case 3 -> "Beta";
            default -> null;
        };
        if (tipo == null) return;

        int cont = 0;
        for (int i = 0; i < juegos.length(); i++) {
            JSONObject j = juegos.getJSONObject(i);
            if (j.optString("type").equalsIgnoreCase(tipo)) {
                imprimirLinea(++cont, j);
            }
        }
        if (cont == 0) {
            System.out.println("No hay giveaways de tipo " + tipo + " ahora mismo.");
        } else {
            System.out.println("\nTotal: " + cont + " resultados.");
        }
        pausa();
    }

    public static void verDetalle(JSONArray juegos) {
        cabeceraSeccion("DETALLES DE UN JUEGO");
        System.out.print("👉 Número del juego (1-" + juegos.length() + "), 0 para volver: ");
        int idx = leerOpcion();
        if (idx == 0) return;
        if (idx < 1 || idx > juegos.length()) {
            System.out.println("Número fuera de rango.");
            pausa();
            return;
        }
        JSONObject j = juegos.getJSONObject(idx - 1);
        System.out.println();
        System.out.println("══════════════════════════════════════════════");
        System.out.println(" 🎮 " + j.getString("title"));
        System.out.println("══════════════════════════════════════════════");
        System.out.println(" 💰 Valor          : " + j.optString("worth", "Gratis"));
        System.out.println(" 🖥️  Plataformas    : " + j.optString("platforms"));
        System.out.println(" 📦 Tipo           : " + j.optString("type"));
        System.out.println(" ⏰ Termina        : " + j.optString("end_date", "Sin fecha límite"));
        System.out.println(" 👥 Reclamado por  : " + j.optInt("users", 0) + " usuarios");
        System.out.println();
        System.out.println(" 📝 Descripción:");
        System.out.println("    " + j.optString("description"));
        System.out.println();
        System.out.println(" 🔗 Enlace: " + j.optString("open_giveaway_url"));
        pausa();
    }

    public static void topMasValiosos(JSONArray juegos) {
        cabeceraSeccion("TOP 5 GIVEAWAYS MÁS VALIOSOS");
        List<JSONObject> lista = new ArrayList<>();
        for (int i = 0; i < juegos.length(); i++) {
            lista.add(juegos.getJSONObject(i));
        }
        lista.sort(Comparator.comparingDouble(FreeAlert::valorEnDolares).reversed());

        int n = Math.min(5, lista.size());
        for (int i = 0; i < n; i++) {
            imprimirLinea(i + 1, lista.get(i));
        }
        pausa();
    }

    public static double valorEnDolares(JSONObject j) {
        String worth = j.optString("worth", "N/A").trim();
        if (worth.equals("N/A") || worth.isEmpty()) return 0;
        try {
            return Double.parseDouble(worth.replace("$", "").trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static int leerOpcion() {
        try {
            int v = sc.nextInt();
            sc.nextLine();
            return v;
        } catch (InputMismatchException e) {
            sc.nextLine();
            return -1;
        }
    }

    public static void pausa() {
        System.out.print("\nPulsa ENTER para volver al menú...");
        sc.nextLine();
    }

    public static void cabecera() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║         💲🎮   FreeAlert   🎮💲              ║");
        System.out.println("║      Tu radar de juegos gratis 24/7          ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    public static void cabeceraSeccion(String titulo) {
        System.out.println();
        System.out.println("──────────────────────────────────────────────");
        System.out.println(" " + titulo);
        System.out.println("──────────────────────────────────────────────");
    }

    public static void menuPrincipal() {
        System.out.println();
        System.out.println("📋 Menú principal");
        System.out.println(" 1. Ver todos los juegos gratuitos");
        System.out.println(" 2. Buscar por nombre");
        System.out.println(" 3. Filtrar por plataforma");
        System.out.println(" 4. Filtrar por tipo");
        System.out.println(" 5. Ver detalles de un juego");
        System.out.println(" 6. Top 5 más valiosos");
        System.out.println(" 0. Salir");
        System.out.print("👉 Tu elección: ");
    }

    public static void imprimirLinea(int idx, JSONObject j) {
        String titulo = j.getString("title");
        if (titulo.length() > 45) titulo = titulo.substring(0, 42) + "...";
        String valor = j.optString("worth", "Gratis");
        String plataformas = j.optString("platforms");
        if (plataformas.length() > 25) plataformas = plataformas.substring(0, 22) + "...";
        System.out.printf(" %3d. %-45s │ %-10s │ %s%n", idx, titulo, valor, plataformas);
    }
}
