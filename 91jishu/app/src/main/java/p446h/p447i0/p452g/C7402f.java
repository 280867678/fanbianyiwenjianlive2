package p446h.p447i0.p452g;

import p421f.p435x.p437c.C7261l;

/* renamed from: h.i0.g.f */
/* loaded from: classes2.dex */
public final class C7402f {

    /* renamed from: a */
    public static final C7402f f29785a = new C7402f();

    private C7402f() {
    }

    /* renamed from: b */
    public static final boolean m1235b(String str) {
        C7261l.m1863e(str, "method");
        return !C7261l.m1867a(str, "GET") && !C7261l.m1867a(str, "HEAD");
    }

    /* renamed from: e */
    public static final boolean m1232e(String str) {
        C7261l.m1863e(str, "method");
        return C7261l.m1867a(str, "POST") || C7261l.m1867a(str, "PUT") || C7261l.m1867a(str, "PATCH") || C7261l.m1867a(str, "PROPPATCH") || C7261l.m1867a(str, "REPORT");
    }

    /* renamed from: a */
    public final boolean m1236a(String str) {
        C7261l.m1863e(str, "method");
        return C7261l.m1867a(str, "POST") || C7261l.m1867a(str, "PATCH") || C7261l.m1867a(str, "PUT") || C7261l.m1867a(str, "DELETE") || C7261l.m1867a(str, "MOVE");
    }

    /* renamed from: c */
    public final boolean m1234c(String str) {
        C7261l.m1863e(str, "method");
        return !C7261l.m1867a(str, "PROPFIND");
    }

    /* renamed from: d */
    public final boolean m1233d(String str) {
        C7261l.m1863e(str, "method");
        return C7261l.m1867a(str, "PROPFIND");
    }
}
