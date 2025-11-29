package p054c.p055a.p058c;

/* renamed from: c.a.c.f */
/* loaded from: classes.dex */
public final class HttpMethod {
    /* renamed from: a */
    public static boolean m21444a(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    /* renamed from: b */
    public static boolean m21443b(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    /* renamed from: c */
    public static boolean m21442c(String str) {
        return m21443b(str) || str.equals("OPTIONS") || str.equals("DELETE") || str.equals("PROPFIND") || str.equals("MKCOL") || str.equals("LOCK");
    }

    /* renamed from: d */
    public static boolean m21441d(String str) {
        return str.equals("PROPFIND");
    }

    /* renamed from: e */
    public static boolean m21440e(String str) {
        return !str.equals("PROPFIND");
    }
}
