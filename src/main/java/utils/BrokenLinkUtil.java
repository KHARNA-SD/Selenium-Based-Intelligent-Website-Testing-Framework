package utils;

import java.net.HttpURLConnection;
import java.net.URL;

public class BrokenLinkUtil {

    public static int getResponseCode(
            String linkUrl) {

        int responseCode = 0;

        try {

            URL url = new URL(linkUrl);

            HttpURLConnection connection =
                    (HttpURLConnection)
                            url.openConnection();

            connection.setRequestMethod("HEAD");

            connection.connect();

            responseCode =
                    connection.getResponseCode();

        } catch (Exception e) {

            System.out.println(
                    "Error checking link: "
                            + linkUrl
            );
        }

        return responseCode;
    }
}