package okhttp3.internal.p529d;

import java.net.Proxy;
import okhttp3.C19971ab;
import okhttp3.C20156v;

/* renamed from: okhttp3.internal.d.i */
/* loaded from: classes.dex */
public final class C20052i {
    private C20052i() {
    }

    /* renamed from: a */
    public static String m8204a(C19971ab abVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(abVar.m8569b());
        sb.append(' ');
        if (m8202b(abVar, type)) {
            sb.append(abVar.m8572a());
        } else {
            sb.append(m8203a(abVar.m8572a()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    /* renamed from: b */
    private static boolean m8202b(C19971ab abVar, Proxy.Type type) {
        return !abVar.m8562h() && type == Proxy.Type.HTTP;
    }

    /* renamed from: a */
    public static String m8203a(C20156v vVar) {
        String l = vVar.m7689l();
        String o = vVar.m7686o();
        if (o == null) {
            return l;
        }
        return l + '?' + o;
    }
}
