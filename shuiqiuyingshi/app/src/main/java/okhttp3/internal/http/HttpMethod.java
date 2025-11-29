package okhttp3.internal.http;

import com.android.volley.toolbox.HttpClientStack;
import org.eclipse.jetty.http.HttpMethods;

/* loaded from: classes5.dex */
public final class HttpMethod {
    public static boolean invalidatesCache(String str) {
        return str.equals(HttpMethods.POST) || str.equals(HttpClientStack.HttpPatch.METHOD_NAME) || str.equals(HttpMethods.PUT) || str.equals(HttpMethods.DELETE) || str.equals(HttpMethods.MOVE);
    }

    public static boolean requiresRequestBody(String str) {
        return str.equals(HttpMethods.POST) || str.equals(HttpMethods.PUT) || str.equals(HttpClientStack.HttpPatch.METHOD_NAME) || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    public static boolean permitsRequestBody(String str) {
        return !str.equals(HttpMethods.GET) && !str.equals(HttpMethods.HEAD);
    }

    public static boolean redirectsWithBody(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean redirectsToGet(String str) {
        return !str.equals("PROPFIND");
    }

    private HttpMethod() {
    }
}
