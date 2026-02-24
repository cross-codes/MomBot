package org.github.evermore;

import io.github.cdimascio.dotenv.Dotenv;
import org.openqa.selenium.edge.EdgeOptions;

public class Main {
    static void main() throws InterruptedException {
        Dotenv dotenv = Dotenv.configure().load();
        dotenv.entries().forEach(e -> System.setProperty(e.getKey(), e.getValue()));

        EdgeOptions options = new EdgeOptions();
        options.addArguments("user-data-dir=/Users/cross/Library/Application\\Support/Microsoft\\Edge/", "profile-directory=Default");
        Orchestrator bot = new Orchestrator(options);

        Agent agent = new Agent();
        bot.replyLatestAndExit(agent, "**wtf");
    }
}
