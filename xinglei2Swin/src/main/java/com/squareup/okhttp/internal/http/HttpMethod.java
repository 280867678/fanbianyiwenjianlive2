package com.squareup.okhttp.internal.http;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import org.eclipse.jetty.http.HttpMethods;

public final class HttpMethod {
    public static final Set<String> METHODS = new LinkedHashSet(Arrays.asList(new String[]{HttpMethods.OPTIONS, HttpMethods.GET, "HEAD", HttpMethods.POST, HttpMethods.PUT, HttpMethods.DELETE, HttpMethods.TRACE, "PATCH"}));

    public static boolean invalidatesCache(String str) {
        if (!(str.equals(HttpMethods.POST) || str.equals("PATCH") || str.equals(HttpMethods.PUT))) {
            if (str.equals(HttpMethods.DELETE) == null) {
                return null;
            }
        }
        return true;
    }

    public static boolean hasRequestBody(String str) {
        if (!(str.equals(HttpMethods.POST) || str.equals(HttpMethods.PUT) || str.equals("PATCH"))) {
            if (str.equals(HttpMethods.DELETE) == null) {
                return null;
            }
        }
        return true;
    }

    private HttpMethod() {
    }
}
