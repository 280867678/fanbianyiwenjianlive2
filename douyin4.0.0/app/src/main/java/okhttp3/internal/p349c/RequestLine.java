package okhttp3.internal.p349c;

import java.net.Proxy;
import okhttp3.C7478ab;
import okhttp3.HttpUrl;

/* renamed from: okhttp3.internal.c.i */
/* loaded from: classes2.dex */
public final class RequestLine {
    private RequestLine() {
    }

    /* renamed from: a */
    public static String m1568a(C7478ab abVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(abVar.m1889b());
        sb.append(' ');
        if (m1566b(abVar, type)) {
            sb.append(abVar.m1892a());
        } else {
            sb.append(m1567a(abVar.m1892a()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    /* renamed from: b */
    private static boolean m1566b(C7478ab abVar, Proxy.Type type) {
        return !abVar.m1882h() && type == Proxy.Type.HTTP;
    }

    /* renamed from: a */
    public static String m1567a(HttpUrl vVar) {
        String l = vVar.m1004l();
        String o = vVar.m1001o();
        if (o == null) {
            return l;
        }
        return l + '?' + o;
    }
}
