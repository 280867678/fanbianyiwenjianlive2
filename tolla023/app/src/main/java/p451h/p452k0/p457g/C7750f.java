package p451h.p452k0.p457g;

import p426f.p440x.p442c.C7603l;

/* renamed from: h.k0.g.f */
/* loaded from: classes2.dex */
public final class C7750f {

    /* renamed from: a */
    public static final C7750f f30548a = new C7750f();

    private C7750f() {
    }

    /* renamed from: b */
    public static final boolean m1334b(String str) {
        C7603l.m1980e(str, "method");
        return !C7603l.m1984a(str, "GET") && !C7603l.m1984a(str, "HEAD");
    }

    /* renamed from: e */
    public static final boolean m1331e(String str) {
        C7603l.m1980e(str, "method");
        return C7603l.m1984a(str, "POST") || C7603l.m1984a(str, "PUT") || C7603l.m1984a(str, "PATCH") || C7603l.m1984a(str, "PROPPATCH") || C7603l.m1984a(str, "REPORT");
    }

    /* renamed from: a */
    public final boolean m1335a(String str) {
        C7603l.m1980e(str, "method");
        return C7603l.m1984a(str, "POST") || C7603l.m1984a(str, "PATCH") || C7603l.m1984a(str, "PUT") || C7603l.m1984a(str, "DELETE") || C7603l.m1984a(str, "MOVE");
    }

    /* renamed from: c */
    public final boolean m1333c(String str) {
        C7603l.m1980e(str, "method");
        return !C7603l.m1984a(str, "PROPFIND");
    }

    /* renamed from: d */
    public final boolean m1332d(String str) {
        C7603l.m1980e(str, "method");
        return C7603l.m1984a(str, "PROPFIND");
    }
}
