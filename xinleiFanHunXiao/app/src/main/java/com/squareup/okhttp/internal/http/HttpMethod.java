package com.squareup.okhttp.internal.http;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import org.eclipse.jetty.http.HttpMethods;

/* loaded from: classes12.dex */
public final class HttpMethod {
    public static final Set<String> METHODS = new LinkedHashSet(Arrays.asList(HttpMethods.OPTIONS, HttpMethods.GET, "HEAD", HttpMethods.POST, HttpMethods.PUT, HttpMethods.DELETE, HttpMethods.TRACE, "PATCH"));

    public static boolean invalidatesCache(String str) {
        return str.equals(HttpMethods.POST) || str.equals("PATCH") || str.equals(HttpMethods.PUT) || str.equals(HttpMethods.DELETE);
    }

    public static boolean hasRequestBody(String str) {
        return str.equals(HttpMethods.POST) || str.equals(HttpMethods.PUT) || str.equals("PATCH") || str.equals(HttpMethods.DELETE);
    }

    private HttpMethod() {
    }
}
