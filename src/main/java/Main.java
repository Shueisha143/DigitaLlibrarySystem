import static spark.Spark.*;

public class Main {
    public static void main(String[] args) {

        port(8080);
        staticFiles.location("/public");

        get("/", (req, res) -> """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Digital Library System</title>
                <link rel="stylesheet" href="/style.css">
            </head>
            <body>

                <nav>
                    <div class="logo">Digital Library</div>
                    <button class="btn">Login</button>
                </nav>

                <section class="hero">
                    <h1>Learn Anytime, Anywhere</h1>
                    <p>Your complete study partner with quizzes, AI help, and review tools.</p>
                    <button class="primary-btn">Get Started</button>
                </section>

            </body>
            </html>
        """);
    }
}