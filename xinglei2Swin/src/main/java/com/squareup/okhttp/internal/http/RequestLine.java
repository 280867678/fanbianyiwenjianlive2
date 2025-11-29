package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import java.net.Proxy.Type;
import java.net.URL;
import org.eclipse.jetty.http.HttpVersions;

public final class RequestLine {
    private RequestLine() {
    }

    static String get(Request request, Type type, Protocol protocol) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(request.method());
        stringBuilder.append(' ');
        if (includeAuthorityInRequestLine(request, type) != null) {
            stringBuilder.append(request.url());
        } else {
            stringBuilder.append(requestPath(request.url()));
        }
        stringBuilder.append(' ');
        stringBuilder.append(version(protocol));
        return stringBuilder.toString();
    }

    private static boolean includeAuthorityInRequestLine(Request request, Type type) {
        return (request.isHttps() == null && type == Type.HTTP) ? true : null;
    }

    public static String requestPath(URL url) {
        url = url.getFile();
        String str = "/";
        if (url == null) {
            return str;
        }
        if (!url.startsWith(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(url);
            url = stringBuilder.toString();
        }
        return url;
    }

    public static String version(Protocol protocol) {
        return protocol == Protocol.HTTP_1_0 ? HttpVersions.HTTP_1_0 : HttpVersions.HTTP_1_1;
    }
}
