package okhttp3.i0.g;

import java.net.Proxy;
import okhttp3.b0;
import okhttp3.v;

/* compiled from: RequestLine.java */
/* loaded from: classes2.dex */
public final class i {
    private i() {
    }

    public static String a(b0 b0Var, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(b0Var.e());
        sb.append(' ');
        if (b(b0Var, type)) {
            sb.append(b0Var.h());
        } else {
            sb.append(a(b0Var.h()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    private static boolean b(b0 b0Var, Proxy.Type type) {
        return !b0Var.d() && type == Proxy.Type.HTTP;
    }

    public static String a(v vVar) {
        String c2 = vVar.c();
        String e = vVar.e();
        if (e == null) {
            return c2;
        }
        return c2 + '?' + e;
    }
}
