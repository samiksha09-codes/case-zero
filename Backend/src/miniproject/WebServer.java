package miniproject;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;

public class WebServer {

    public static void start() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // --- SUSPECTS endpoint ---
        server.createContext("/api/suspects", exchange -> {
            String json = "[" +
                "{\"name\":\"Riya Sharma\",\"role\":\"Business Partner\",\"motive\":\"Financial Dispute\"," +
                "\"dialogue\":\"Arjun and I built this empire together from nothing. Yes, we disagreed about the merger — he wanted to sell to a rival firm which would have erased everything we worked for. I confronted him at the party, loudly, and I'm not proud of that. But I left at exactly 10:30 PM. The valet has my ticket, the timestamp is right there. I had a conference call with London at 11 PM — my entire team can confirm I was on that call. I had every reason to want Arjun alive. Dead, he's just a problem I can't negotiate with.\"}," +

                "{\"name\":\"Karan Verma\",\"role\":\"Close Friend\",\"motive\":\"Hidden Rivalry\"," +
                "\"dialogue\":\"People always assume the best friend did it in these stories, don't they? Look, Arjun and I had a complicated friendship. He was always the one in the spotlight — the awards, the magazine covers, the connections. I was always just Arjun's friend Karan. That night I just wanted one real conversation with him, friend to friend. We had a couple of drinks, and honestly the whiskey hit me like a truck. I barely remember walking to the balcony. The next thing I know there are sirens everywhere. I didn't do anything. I couldn't have — I could barely stand.\"}," +

                "{\"name\":\"Neha Kapoor\",\"role\":\"Personal Assistant\",\"motive\":\"Competition / Fame\"," +
                "\"dialogue\":\"I have been working on a book — a tell-all about the corporate world, based on everything I witnessed working for Arjun. It was going to make my career. Arjun somehow found out two days ago and threatened to sue me for breach of confidentiality if I published a single word. Everything I had worked toward for three years would have been destroyed by him. But I did not kill him. I finished the quarterly reports in the study, he dismissed me at 11:45 PM, and I left through the service elevator. I want a lawyer before I say anything else.\"}" +
            "]";
            sendResponse(exchange, json);
        });

        // --- EVIDENCE endpoint ---
        server.createContext("/api/evidence", exchange -> {
            String json = "[" +
                "{\"item\":\"Threatening Emails\",\"relevance\":\"High\"," +
                "\"description\":\"A chain of heated emails between Riya and Arjun from the past two weeks. Riya openly wrote — I will not let you hand our company to those people. Over my dead body. Investigators flagged the phrase immediately.\"," +
                "\"suspect\":\"Riya\"}," +

                "{\"item\":\"Valet Timestamp Record\",\"relevance\":\"High\"," +
                "\"description\":\"The valet log confirms Riya collected her car at 10:32 PM. However, the penthouse has two entry points — the valet exit does not rule out a return through the service entrance, which has a separate access code.\"," +
                "\"suspect\":\"Riya\"}," +

                "{\"item\":\"Whiskey Glass — Balcony\",\"relevance\":\"High\"," +
                "\"description\":\"A glass recovered from the balcony lounger where Karan claims he passed out. The drink contains a mild sedative — but forensics note the dose was not strong enough to cause full unconsciousness. Karan may have been more aware than he admits.\"," +
                "\"suspect\":\"Karan\"}," +

                "{\"item\":\"Phone Records\",\"relevance\":\"High\"," +
                "\"description\":\"Karan made four unanswered calls to Arjun between 9 PM and 10:45 PM. The final call lasted 3 minutes. Karan did not mention this call in his initial statement to police.\"," +
                "\"suspect\":\"Karan\"}," +

                "{\"item\":\"Unpublished Manuscript\",\"relevance\":\"High\"," +
                "\"description\":\"A nearly complete book manuscript found on Neha's personal laptop, titled The Man Behind The Glass. It contains detailed insider accounts of Arjun's business dealings. Arjun had filed a legal notice against Neha just 48 hours before his death.\"," +
                "\"suspect\":\"Neha\"}," +

                "{\"item\":\"Service Exit CCTV\",\"relevance\":\"Critical\"," +
                "\"description\":\"Footage from the 52nd floor service corridor shows Neha leaving at 11:47 PM — but then re-entering the penthouse at 11:55 PM, eight minutes after she claims she had already left the building entirely.\"," +
                "\"suspect\":\"Neha\"}," +

                "{\"item\":\"The Wine Glass\",\"relevance\":\"Critical\"," +
                "\"description\":\"Lab results confirm fast-acting poison in the Bordeaux on Arjun's desk. The glass has two sets of partial prints — Arjun's and one unidentified set on the base, consistent with someone placing the glass rather than drinking from it.\"," +
                "\"suspect\":\"Neha\"}" +
            "]";
            sendResponse(exchange, json);
        });

        // --- CASE BRIEFING endpoint ---
        server.createContext("/api/briefing", exchange -> {
            String json = "{\"title\":\"CASE ZERO: THE PENTHOUSE TRAGEDY\"," +
                "\"date\":\"04/09/2026\"," +
                "\"story\":\"The victim, Mr. Arjun Mehta, was found lifeless in his high-security penthouse apartment just after midnight. The evening began as a small, private celebration among his closest circle. The biometric locks show no signs of tampering — meaning the threat came from within. Mehta was found slumped over his desk with a half-finished glass of wine. Three people were present that night. Each had a reason. Only one is guilty.\"}";
            sendResponse(exchange, json);
        });

        server.start();
        System.out.println("Web server started! Open your HTML file in the browser.");
        System.out.println("API running at: http://localhost:8080");
    }

    private static void sendResponse(HttpExchange exchange, String json) throws IOException {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        byte[] bytes = json.getBytes("UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
}