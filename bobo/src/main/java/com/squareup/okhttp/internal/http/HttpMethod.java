package com.squareup.okhttp.internal.http;

import com.liulishuo.okdownload.core.Util;
import com.microsoft.appcenter.http.DefaultHttpClient;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public final class HttpMethod {
    public static final Set<String> METHODS = new LinkedHashSet(Arrays.asList("OPTIONS", DefaultHttpClient.METHOD_GET, Util.METHOD_HEAD, DefaultHttpClient.METHOD_POST, "PUT", "DELETE", "TRACE", "PATCH"));

    public static boolean invalidatesCache(String str) {
        return str.equals(DefaultHttpClient.METHOD_POST) || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE");
    }

    public static boolean hasRequestBody(String str) {
        return str.equals(DefaultHttpClient.METHOD_POST) || str.equals("PUT") || str.equals("PATCH") || str.equals("DELETE");
    }

    private HttpMethod() {
    }
}
