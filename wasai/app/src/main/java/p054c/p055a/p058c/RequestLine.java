package p054c.p055a.p058c;

import java.net.Proxy;
import p054c.HttpUrl;
import p054c.Request;

/* renamed from: c.a.c.i */
/* loaded from: classes.dex */
public final class RequestLine {
    /* renamed from: a */
    public static String m21436a(Request aaVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(aaVar.m21194b());
        sb.append(' ');
        if (m21434b(aaVar, type)) {
            sb.append(aaVar.m21196a());
        } else {
            sb.append(m21435a(aaVar.m21196a()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    /* renamed from: b */
    private static boolean m21434b(Request aaVar, Proxy.Type type) {
        return !aaVar.m21188h() && type == Proxy.Type.HTTP;
    }

    /* renamed from: a */
    public static String m21435a(HttpUrl tVar) {
        String i = tVar.m21007i();
        String k = tVar.m21005k();
        if (k == null) {
            return i;
        }
        return i + '?' + k;
    }
}
