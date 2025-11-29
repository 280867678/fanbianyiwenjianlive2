package okhttp3.internal.http;

import java.net.Proxy;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* loaded from: classes3.dex */
public final class RequestLine {
    /* renamed from: a */
    public static String m2854a(Request request, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(request.m3158e());
        sb.append(' ');
        if (m2853b(request, type)) {
            sb.append(request.m3156g());
        } else {
            sb.append(m2855a(request.m3156g()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    /* renamed from: b */
    public static boolean m2853b(Request request, Proxy.Type type) {
        return !request.m3159d() && type == Proxy.Type.HTTP;
    }

    /* renamed from: a */
    public static String m2855a(HttpUrl httpUrl) {
        String c = httpUrl.m3272c();
        String e = httpUrl.m3268e();
        if (e == null) {
            return c;
        }
        return c + '?' + e;
    }
}
