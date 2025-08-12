package com.moneyprintingsystem;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SimpleWebServer {
    
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // Homepage handler
        server.createContext("/", new HomepageHandler());
        
        // Game handlers
        server.createContext("/tetris", new GameHandler("tetris.html"));
        server.createContext("/flappybirds", new GameHandler("flappybirds.html"));
        server.createContext("/spaceinvaders", new GameHandler("spaceinvaders.html"));
        server.createContext("/asteroids", new GameHandler("asteroids.html"));
        server.createContext("/robottrees", new GameHandler("robottrees.html"));
        server.createContext("/simcity", new GameHandler("simcity.html"));
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("Game Server started!");
        System.out.println("Visit http://localhost:8080 to play games!");
        System.out.println("Press Ctrl+C to stop the server.");
    }
    
    static class HomepageHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateHomepage();
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
        
        private String generateHomepage() {
            return """
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Game Portal</title>
    <style>
        body {
            font-family: 'Arial', sans-serif;
            margin: 0;
            padding: 0;
            background: linear-gradient(135deg, #87CEEB 0%, #4682B4 100%);
            min-height: 100vh;
            color: white;
        }
        
        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }
        
        .header {
            text-align: center;
            margin-bottom: 50px;
        }
        
        .header h1 {
            font-size: 3em;
            margin-bottom: 10px;
            text-shadow: 2px 2px 4px rgba(0,0,0,0.3);
        }
        
        .header p {
            font-size: 1.2em;
            opacity: 0.9;
        }
        
        .games-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 30px;
            margin-top: 40px;
        }
        
        .game-card {
            background: rgba(255, 255, 255, 0.1);
            border-radius: 15px;
            padding: 30px;
            text-align: center;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255, 255, 255, 0.2);
        }
        
        .game-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 40px rgba(0,0,0,0.2);
        }
        
        .game-card h3 {
            font-size: 2em;
            margin-bottom: 15px;
            color: #fff;
        }
        
        .game-card p {
            font-size: 1.1em;
            margin-bottom: 25px;
            opacity: 0.9;
            line-height: 1.6;
        }
        
        .play-button {
            display: inline-block;
            padding: 12px 30px;
            background: linear-gradient(45deg, #ff6b6b, #ee5a24);
            color: white;
            text-decoration: none;
            border-radius: 25px;
            font-weight: bold;
            font-size: 1.1em;
            transition: all 0.3s ease;
            box-shadow: 0 4px 15px rgba(0,0,0,0.2);
        }
        
        .play-button:hover {
            background: linear-gradient(45deg, #ee5a24, #ff6b6b);
            transform: translateY(-2px);
            box-shadow: 0 6px 20px rgba(0,0,0,0.3);
        }
        
        .footer {
            text-align: center;
            margin-top: 60px;
            padding: 20px;
            opacity: 0.7;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🎮 Game Portal</h1>
            <p>Choose your adventure and start playing!</p>
        </div>
        
        <div class="games-grid">
            <div class="game-card">
                <h3>🧩 Tetris</h3>
                <p>Master the ultimate puzzle challenge! Stack falling blocks strategically to clear lines and achieve the highest score. Test your spatial skills and quick thinking in this timeless classic that never gets old!</p>
                <a href="/tetris" class="play-button">Play Now</a>
            </div>
            <div class="game-card">
                <h3>🐦 Flappy Birds</h3>
                <p>Take flight in this addictive arcade adventure! Guide your feathered friend through treacherous pipes with precise timing. Simple controls, endless fun - how far can you soar?</p>
                <a href="/flappybirds" class="play-button">Play Now</a>
            </div>
            <div class="game-card">
                <h3>👾 Space Invaders</h3>
                <p>Earth's last hope is in your hands! Command your spaceship against waves of alien invaders in this legendary retro shooter. Fast reflexes and strategic movement are key to saving humanity!</p>
                <a href="/spaceinvaders" class="play-button">Play Now</a>
            </div>
            <div class="game-card">
                <h3>🚀 Asteroids 3D</h3>
                <p>Navigate the cosmos in this stunning 3D remake of the classic arcade game! Pilot your ship through asteroid fields, blast space rocks into fragments, and survive increasingly challenging waves. Experience the timeless gameplay with modern three.js graphics!</p>
                <a href="/asteroids" class="play-button">Play Now</a>
            </div>
            <div class="game-card">
                <h3>🤖 Robot Trees</h3>
                <p>Control a friendly robot gardener in this relaxing isometric adventure! Plant three different types of trees - Oak, Pine, and Cherry - across a beautiful grid-based world. Manage your energy, create stunning forests, and unlock achievements as you transform the landscape into a green paradise!</p>
                <a href="/robottrees" class="play-button">Play Now</a>
            </div>
            <div class="game-card">
                <h3>🏙️ SimCity Builder</h3>
                <p>Build and manage your dream city in this classic city-building simulation! Place residential, commercial, and industrial buildings, manage power and water infrastructure, and keep your citizens happy. Create roads, parks, and lakes while balancing your budget to grow a thriving metropolis!</p>
                <a href="/simcity" class="play-button">Play Now</a>
            </div>
        </div>
        
        <div class="footer">
            <p>© 2025 Game Portal - Have fun playing!</p>
        </div>
    </div>
</body>
</html>
            """;
        }
    }
    
    static class GameHandler implements HttpHandler {
        private final String templateName;
        
        public GameHandler(String templateName) {
            this.templateName = templateName;
        }
        
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response;
            String templatePath = "";
            try {
                templatePath = "/templates/" + templateName;
                InputStream inputStream = getClass().getResourceAsStream(templatePath);
                if (inputStream == null) {
                    throw new IOException("Template not found: " + templatePath);
                }
                response = new String(inputStream.readAllBytes());
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
                response = "<html><body><h1>Game not found: "+templatePath + " " + e.getMessage() +"</h1><a href='/'>Back to home</a></body></html>";
            }
            
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}
