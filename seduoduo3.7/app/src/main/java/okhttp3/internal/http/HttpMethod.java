package okhttp3.internal.http;

/* loaded from: classes3.dex */
public final class HttpMethod {
    /* renamed from: a */
    public static boolean m2869a(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    /* renamed from: b */
    public static boolean m2868b(String str) {
        return !str.equals("GET") && !str.equals("HEAD");
    }

    /* renamed from: c */
    public static boolean m2867c(String str) {
        return !str.equals("PROPFIND");
    }

    /* renamed from: d */
    public static boolean m2866d(String str) {
        return str.equals("PROPFIND");
    }

    /* renamed from: e */
    public static boolean m2865e(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }
}
