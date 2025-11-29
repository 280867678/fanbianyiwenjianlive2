package p448h.p449i0.p454g;

import p423f.p437x.p439c.C7234l;

/* renamed from: h.i0.g.f */
/* loaded from: classes2.dex */
public final class C7375f {

    /* renamed from: a */
    public static final C7375f f26936a = new C7375f();

    private C7375f() {
    }

    /* renamed from: b */
    public static final boolean m31306b(String str) {
        C7234l.m30617e(str, "method");
        return !C7234l.m30613a(str, "GET") && !C7234l.m30613a(str, "HEAD");
    }

    /* renamed from: e */
    public static final boolean m31307e(String str) {
        C7234l.m30617e(str, "method");
        return C7234l.m30613a(str, "POST") || C7234l.m30613a(str, "PUT") || C7234l.m30613a(str, "PATCH") || C7234l.m30613a(str, "PROPPATCH") || C7234l.m30613a(str, "REPORT");
    }

    /* renamed from: a */
    public final boolean mo25525a(String str) {
        C7234l.m30617e(str, "method");
        return C7234l.m30613a(str, "POST") || C7234l.m30613a(str, "PATCH") || C7234l.m30613a(str, "PUT") || C7234l.m30613a(str, "DELETE") || C7234l.m30613a(str, "MOVE");
    }

    /* renamed from: c */
    public final boolean mo25526c(String str) {
        C7234l.m30617e(str, "method");
        return !C7234l.m30613a(str, "PROPFIND");
    }

    /* renamed from: d */
    public final boolean mo25527d(String str) {
        C7234l.m30617e(str, "method");
        return C7234l.m30613a(str, "PROPFIND");
    }
}
