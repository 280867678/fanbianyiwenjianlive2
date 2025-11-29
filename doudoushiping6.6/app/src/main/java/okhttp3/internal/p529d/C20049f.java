package okhttp3.internal.p529d;

import com.android.volley.toolbox.C3132g;
import org.eclipse.jetty.http.C20553l;

/* renamed from: okhttp3.internal.d.f */
/* loaded from: classes3.dex */
public final class C20049f {
    /* renamed from: a */
    public static boolean m8213a(String str) {
        return str.equals("POST") || str.equals(C3132g.C3133a.f9394a) || str.equals("PUT") || str.equals("DELETE") || str.equals(C20553l.f63647i);
    }

    /* renamed from: b */
    public static boolean m8212b(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals(C3132g.C3133a.f9394a) || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    /* renamed from: c */
    public static boolean m8211c(String str) {
        return !str.equals("GET") && !str.equals("HEAD");
    }

    /* renamed from: d */
    public static boolean m8210d(String str) {
        return str.equals("PROPFIND");
    }

    /* renamed from: e */
    public static boolean m8209e(String str) {
        return !str.equals("PROPFIND");
    }

    private C20049f() {
    }
}
