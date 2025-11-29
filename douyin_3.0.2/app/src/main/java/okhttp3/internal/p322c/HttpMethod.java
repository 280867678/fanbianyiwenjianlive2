package okhttp3.internal.p322c;

/* renamed from: okhttp3.internal.c.f */
/* loaded from: classes2.dex */
public final class HttpMethod {
    /* renamed from: a */
    public static boolean m1580a(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    /* renamed from: b */
    public static boolean m1579b(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    /* renamed from: c */
    public static boolean m1578c(String str) {
        return !str.equals("GET") && !str.equals("HEAD");
    }

    /* renamed from: d */
    public static boolean m1577d(String str) {
        return str.equals("PROPFIND");
    }

    /* renamed from: e */
    public static boolean m1576e(String str) {
        return !str.equals("PROPFIND");
    }

    private HttpMethod() {
    }
}
