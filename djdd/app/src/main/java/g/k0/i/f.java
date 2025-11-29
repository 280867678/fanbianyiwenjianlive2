package g.k0.i;

import f.d.h.a;

/* compiled from: HttpMethod.java */
/* loaded from: classes.dex */
public final class f {
    private f() {
    }

    public static boolean a(String str) {
        return str.equals(a.b.POST) || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    public static boolean b(String str) {
        return !str.equals("GET") && !str.equals("HEAD");
    }

    public static boolean c(String str) {
        return !str.equals("PROPFIND");
    }

    public static boolean d(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean e(String str) {
        return str.equals(a.b.POST) || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }
}
