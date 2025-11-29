package org.dom4j.p556io;

import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20429j;
import org.dom4j.AbstractC20439k;

/* renamed from: org.dom4j.io.j */
/* loaded from: classes.dex */
class C20409j implements AbstractC20439k {

    /* renamed from: a */
    protected AbstractC20395i[] f62866a;

    /* renamed from: b */
    protected int f62867b;

    /* renamed from: c */
    private C20403e f62868c;

    public C20409j() {
        this(50);
    }

    public C20409j(int i) {
        this.f62867b = -1;
        this.f62868c = null;
        this.f62866a = new AbstractC20395i[i];
    }

    /* renamed from: a */
    public void m6440a(C20403e eVar) {
        this.f62868c = eVar;
    }

    /* renamed from: d */
    public C20403e m6436d() {
        return this.f62868c;
    }

    /* renamed from: e */
    public void m6435e() {
        this.f62867b = -1;
    }

    /* renamed from: f */
    public AbstractC20395i m6434f() {
        int i = this.f62867b;
        if (i < 0) {
            return null;
        }
        return this.f62866a[i];
    }

    /* renamed from: g */
    public AbstractC20395i mo6375g() {
        int i = this.f62867b;
        if (i < 0) {
            return null;
        }
        AbstractC20395i[] iVarArr = this.f62866a;
        this.f62867b = i - 1;
        return iVarArr[i];
    }

    /* renamed from: a */
    public void m6441a(AbstractC20395i iVar) {
        int length = this.f62866a.length;
        int i = this.f62867b + 1;
        this.f62867b = i;
        if (i >= length) {
            m6439b(length * 2);
        }
        this.f62866a[this.f62867b] = iVar;
    }

    /* renamed from: b */
    protected void m6439b(int i) {
        AbstractC20395i[] iVarArr = this.f62866a;
        this.f62866a = new AbstractC20395i[i];
        System.arraycopy(iVarArr, 0, this.f62866a, 0, iVarArr.length);
    }

    @Override // org.dom4j.AbstractC20439k
    /* renamed from: a */
    public int mo6160a() {
        return this.f62867b + 1;
    }

    @Override // org.dom4j.AbstractC20439k
    /* renamed from: a */
    public AbstractC20395i mo6159a(int i) {
        try {
            return this.f62866a[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return null;
        }
    }

    @Override // org.dom4j.AbstractC20439k
    /* renamed from: b */
    public String mo6156b() {
        if (this.f62868c == null) {
            m6440a(new C20403e());
        }
        return this.f62868c.m6448c();
    }

    @Override // org.dom4j.AbstractC20439k
    /* renamed from: c */
    public AbstractC20395i mo6155c() {
        return m6434f();
    }

    @Override // org.dom4j.AbstractC20439k
    /* renamed from: a */
    public void mo6157a(String str, AbstractC20429j jVar) {
        this.f62868c.m6452a(m6437c(str), jVar);
    }

    @Override // org.dom4j.AbstractC20439k
    /* renamed from: a */
    public void mo6158a(String str) {
        this.f62868c.m6453a(m6437c(str));
    }

    /* renamed from: b */
    public boolean m6438b(String str) {
        return this.f62868c.m6449b(str);
    }

    /* renamed from: c */
    private String m6437c(String str) {
        if (this.f62868c == null) {
            m6440a(new C20403e());
        }
        if (str.startsWith("/")) {
            return str;
        }
        if (mo6156b().equals("/")) {
            return mo6156b() + str;
        }
        return mo6156b() + "/" + str;
    }
}
