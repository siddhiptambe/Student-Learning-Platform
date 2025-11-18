import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Content 
{
    public static String getFormattedContent(String url) 
    {
        try 
        {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();

            HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());

            String html = response.body();

            html = html.replaceAll("(?s)<script.*?>.*?</script>", "");
            html = html.replaceAll("(?s)<style.*?>.*?</style>", "");

            int start = html.indexOf("article");
            if (start != -1) 
            {
                html = html.substring(start);
            }


            html = html.replaceAll("(?i)<h1[^>]*>(.*?)</h1>", "\n\n=== $1 ===\n\n");
            html = html.replaceAll("(?i)<h2[^>]*>(.*?)</h2>", "\n\n-- $1 --\n\n");
            html = html.replaceAll("(?i)<h3[^>]*>(.*?)</h3>", "\n\n• $1 •\n");

            html = html.replaceAll("(?i)<strong>(.*?)</strong>", " *$1* ");
            html = html.replaceAll("(?i)<b>(.*?)</b>", " *$1* ");

            html = html.replaceAll("(?i)<p[^>]*>", "\n");
            html = html.replaceAll("(?i)</p>", "\n");

            String text = html.replaceAll("<[^>]*>", "");

            text = text.replaceAll("\\n{3,}", "\n\n").trim();

            return text;
        } 
        catch (Exception e) 
        {
            return "Error fetching content: " + e.getMessage();
        }
    }
}
