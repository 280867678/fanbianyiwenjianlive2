package com;

/* compiled from: ۖۖۢۖۖۖۖۖۢۖۖۖۖۢۖۢۢۢۖۖۖۢۖۢۢۖۢۖۖۖ */
/* renamed from: com.ja */
/* loaded from: classes6.dex */
public class C7734ja {

    /* renamed from: a */
    public C5177gH f25672a;

    /* renamed from: b */
    public EnumC5155fm f25673b;

    /* renamed from: c */
    public int f25674c;

    /* renamed from: d */
    public String f25675d;

    /* renamed from: e */
    public C3487bb f25676e;

    /* renamed from: f */
    public C3965cf f25677f;

    /* renamed from: g */
    public AbstractC7953jc f25678g;

    /* renamed from: h */
    public C7952jb f25679h;

    /* renamed from: i */
    public C7952jb f25680i;

    /* renamed from: j */
    public C7952jb f25681j;

    /* renamed from: k */
    public long f25682k;

    /* renamed from: l */
    public long f25683l;

    public C7734ja() {
        this.f25674c = -1;
        this.f25677f = new C3965cf();
    }

    public C7734ja(C7952jb jbVar) {
        this.f25674c = -1;
        this.f25672a = jbVar.f25983a;
        this.f25673b = jbVar.f25984b;
        this.f25674c = jbVar.f25985c;
        this.f25675d = jbVar.f25986d;
        this.f25676e = jbVar.f25987e;
        this.f25677f = jbVar.f25988f.m57190a();
        this.f25678g = jbVar.f25989g;
        this.f25679h = jbVar.f25990h;
        this.f25680i = jbVar.f25991i;
        this.f25681j = jbVar.f25992j;
        this.f25682k = jbVar.f25993k;
        this.f25683l = jbVar.f25994l;
    }

    /* renamed from: a */
    public C7734ja m44006a(C3966cg cgVar) {
        this.f25677f = cgVar.m57190a();
        return this;
    }

    /* renamed from: a */
    public C7734ja m44005a(C7952jb jbVar) {
        if (jbVar != null) {
            m44004a("cacheResponse", jbVar);
        }
        this.f25680i = jbVar;
        return this;
    }

    /* renamed from: a */
    public C7952jb m44007a() {
        if (this.f25672a == null) {
            throw new IllegalStateException("request == null");
        } else if (this.f25673b == null) {
            throw new IllegalStateException("protocol == null");
        } else if (this.f25674c >= 0) {
            return new C7952jb(this);
        } else {
            StringBuilder a = C7565hQ.m44562a("code < 0: ");
            a.append(this.f25674c);
            throw new IllegalStateException(a.toString());
        }
    }

    /* renamed from: a */
    public final void m44004a(String str, C7952jb jbVar) {
        if (jbVar.f25989g != null) {
            throw new IllegalArgumentException(C7565hQ.m44560a(str, ".body != null"));
        } else if (jbVar.f25990h != null) {
            throw new IllegalArgumentException(C7565hQ.m44560a(str, ".networkResponse != null"));
        } else if (jbVar.f25991i != null) {
            throw new IllegalArgumentException(C7565hQ.m44560a(str, ".cacheResponse != null"));
        } else if (jbVar.f25992j != null) {
            throw new IllegalArgumentException(C7565hQ.m44560a(str, ".priorResponse != null"));
        }
    }
}
