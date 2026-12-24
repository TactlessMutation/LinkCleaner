package com.linkcleaner;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class LinkCleaner
{
    public static String youtube(String original)
    {
        String cleaned = "";
        
        // Check if the URL starts with either "youtube.com" or "www.youtube.com"
        if(original.startsWith("https://youtube.com") || original.startsWith("https://www.youtube.com"))
        {
            // Find the position of '?' which separates the base URL and the query parameters
            int j = original.indexOf("?");
            
            // If '?' exists, get the base URL before it, otherwise return the full URL
            if (j != -1) {
                cleaned = original.substring(0, j);
            } else {
                cleaned = original; // No query parameter, return the full URL
            }
        }
        else
        {
            return "Invalid YouTube URL";
        }
        
        return cleaned;
    }

    
    public static String reddit(String original)
    {
        String cleaned = "";
        String extendedUrl = "";
        
        // Check if the URL starts with either of the two valid Reddit URL prefixes
        if(original.startsWith("https://reddit.com") || original.startsWith("https://www.reddit.com"))
        {
            HttpClient client = HttpClient.newBuilder()
                    .followRedirects(HttpClient.Redirect.ALWAYS)
                    .connectTimeout(Duration.ofSeconds(10))
                    .build();
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(original))
                    .build();
            try
            {
                HttpResponse<Void> response = client.send(request, HttpResponse.BodyHandlers.discarding());
                System.out.println(response.uri());
                extendedUrl = response.uri().toString();
                System.out.println("After redirect: " + extendedUrl);
            }
            catch(Exception e)
            {
                System.out.println(e);
                return "Error Resolving URL";
            }
            
            
            int j = extendedUrl.indexOf("?");
            
            
            if (j != -1) {
                cleaned = extendedUrl.substring(0, j);
            } else {
                cleaned = extendedUrl;
            }
        }
        else
        {
            return "Invalid Reddit URL";
        }
        return cleaned;    
    }

}