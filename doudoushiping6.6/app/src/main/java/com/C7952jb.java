package com;

import java.io.Closeable;

/* compiled from: ۖۢۢۢۖۢۖۖۢۢۖۢۖۢۖۢۖۢۖۖۢۖۢۖۢۖۖۖۢۢ */
/* renamed from: com.jb */
/* loaded from: classes6.dex */
public final class C7952jb implements Closeable {

    /* renamed from: a */
    public final C5177gH f25983a;

    /* renamed from: b */
    public final EnumC5155fm f25984b;

    /* renamed from: c */
    public final int f25985c;

    /* renamed from: d */
    public final String f25986d;

    /* renamed from: e */
    public final C3487bb f25987e;

    /* renamed from: f */
    public final C3966cg f25988f;

    /* renamed from: g */
    public final AbstractC7953jc f25989g;

    /* renamed from: h */
    public final C7952jb f25990h;

    /* renamed from: i */
    public final C7952jb f25991i;

    /* renamed from: j */
    public final C7952jb f25992j;

    /* renamed from: k */
    public final long f25993k;

    /* renamed from: l */
    public final long f25994l;

    /* renamed from: m */
    public volatile C8061le f25995m;

    public C7952jb(C7734ja jaVar) {
        this.f25983a = jaVar.f25672a;
        this.f25984b = jaVar.f25673b;
        this.f25985c = jaVar.f25674c;
        this.f25986d = jaVar.f25675d;
        this.f25987e = jaVar.f25676e;
        C3965cf cfVar = jaVar.f25677f;
        if (cfVar != null) {
            this.f25988f = new C3966cg(cfVar);
            this.f25989g = jaVar.f25678g;
            this.f25990h = jaVar.f25679h;
            this.f25991i = jaVar.f25680i;
            this.f25992j = jaVar.f25681j;
            this.f25993k = jaVar.f25682k;
            this.f25994l = jaVar.f25683l;
            return;
        }
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f25989g.close();
    }

    /* renamed from: j */
    public C8061le m43714j() {
        C8061le leVar = this.f25995m;
        if (leVar != null) {
            return leVar;
        }
        C8061le a = C8061le.m43519a(this.f25988f);
        this.f25995m = a;
        return a;
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Response{protocol=");
        a.append(this.f25984b);
        a.append(", code=");
        a.append(this.f25985c);
        a.append(", message=");
        a.append(this.f25986d);
        a.append(", url=");
        a.append(this.f25983a.f15409a);
        a.append('}');
        return a.toString();
    }
}
