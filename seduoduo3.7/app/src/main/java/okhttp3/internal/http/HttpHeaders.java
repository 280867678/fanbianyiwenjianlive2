package okhttp3.internal.http;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okio.ByteString;

/* loaded from: classes3.dex */
public final class HttpHeaders {

    /* renamed from: a */
    public static final ByteString f41865a = ByteString.m2521d("\"\\");

    /* renamed from: b */
    public static final ByteString f41866b = ByteString.m2521d("\t ,=");

    /* renamed from: a */
    public static long m2878a(Response response) {
        return m2880a(response.m3128e());
    }

    /* renamed from: b */
    public static boolean m2875b(Headers headers) {
        return m2873c(headers).contains("*");
    }

    /* renamed from: c */
    public static boolean m2872c(Response response) {
        return m2875b(response.m3128e());
    }

    /* renamed from: d */
    public static Set<String> m2871d(Response response) {
        return m2873c(response.m3128e());
    }

    /* renamed from: e */
    public static Headers m2870e(Response response) {
        return m2879a(response.m3125h().m3136U().m3160c(), response.m3128e());
    }

    /* renamed from: a */
    public static long m2880a(Headers headers) {
        return m2884a(headers.m3298b("Content-Length"));
    }

    /* renamed from: b */
    public static boolean m2874b(Response response) {
        if (response.m3136U().m3158e().equals("HEAD")) {
            return false;
        }
        int c = response.m3130c();
        return (((c >= 100 && c < 200) || c == 204 || c == 304) && m2878a(response) == -1 && !"chunked".equalsIgnoreCase(response.m3133a("Transfer-Encoding"))) ? false : true;
    }

    /* renamed from: c */
    public static Set<String> m2873c(Headers headers) {
        Set<String> emptySet = Collections.emptySet();
        int b = headers.m3300b();
        Set<String> set = emptySet;
        for (int i = 0; i < b; i++) {
            if ("Vary".equalsIgnoreCase(headers.m3305a(i))) {
                String b2 = headers.m3299b(i);
                if (set.isEmpty()) {
                    set = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : b2.split(",")) {
                    set.add(str.trim());
                }
            }
        }
        return set;
    }

    /* renamed from: a */
    public static long m2884a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* renamed from: a */
    public static boolean m2877a(Response response, Headers headers, Request request) {
        for (String str : m2871d(response)) {
            if (!Objects.equals(headers.m3297c(str), request.m3161b(str))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static Headers m2879a(Headers headers, Headers headers2) {
        Set<String> c = m2873c(headers2);
        if (c.isEmpty()) {
            return Util.f41694c;
        }
        Headers.Builder builder = new Headers.Builder();
        int b = headers.m3300b();
        for (int i = 0; i < b; i++) {
            String a = headers.m3305a(i);
            if (c.contains(a)) {
                builder.m3294a(a, headers.m3299b(i));
            }
        }
        return builder.m3296a();
    }

    /* renamed from: b */
    public static int m2876b(String str, int i) {
        char charAt;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\t')) {
            i++;
        }
        return i;
    }

    /* renamed from: a */
    public static void m2881a(CookieJar cookieJar, HttpUrl httpUrl, Headers headers) {
        if (cookieJar != CookieJar.f41489a) {
            List<Cookie> a = Cookie.m3360a(httpUrl, headers);
            if (!a.isEmpty()) {
                cookieJar.mo3355a(httpUrl, a);
            }
        }
    }

    /* renamed from: a */
    public static int m2882a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    /* renamed from: a */
    public static int m2883a(String str, int i) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
