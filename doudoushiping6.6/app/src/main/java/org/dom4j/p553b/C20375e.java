package org.dom4j.p553b;

import org.dom4j.AbstractC20441m;

/* renamed from: org.dom4j.b.e */
/* loaded from: classes.dex */
public class C20375e implements Comparable<C20375e> {

    /* renamed from: a */
    private String f62717a;

    /* renamed from: b */
    private int f62718b;

    /* renamed from: c */
    private double f62719c;

    /* renamed from: d */
    private int f62720d;

    /* renamed from: e */
    private AbstractC20374d f62721e;

    /* renamed from: f */
    private AbstractC20369a f62722f;

    /* renamed from: a */
    private static int m6853a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public C20375e() {
        this.f62719c = 0.5d;
    }

    public C20375e(AbstractC20374d dVar) {
        this.f62721e = dVar;
        this.f62719c = dVar.mo6010a();
    }

    public C20375e(AbstractC20374d dVar, AbstractC20369a aVar) {
        this(dVar);
        this.f62722f = aVar;
    }

    public C20375e(C20375e eVar, AbstractC20374d dVar) {
        this.f62717a = eVar.f62717a;
        this.f62718b = eVar.f62718b;
        this.f62719c = eVar.f62719c;
        this.f62720d = eVar.f62720d;
        this.f62722f = eVar.f62722f;
        this.f62721e = dVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C20375e) && compareTo((C20375e) obj) == 0;
    }

    public int hashCode() {
        return this.f62718b + this.f62720d;
    }

    /* renamed from: a */
    public int compareTo(C20375e eVar) {
        int a = m6853a(this.f62718b, eVar.f62718b);
        if (a != 0) {
            return a;
        }
        int compare = Double.compare(this.f62719c, eVar.f62719c);
        return compare == 0 ? m6853a(this.f62720d, eVar.f62720d) : compare;
    }

    public String toString() {
        return super.toString() + "[ pattern: " + m6840h() + " action: " + m6839i() + " ]";
    }

    /* renamed from: a */
    public final boolean m6848a(AbstractC20441m mVar) {
        return this.f62721e.matches(mVar);
    }

    /* renamed from: a */
    public C20375e[] m6856a() {
        AbstractC20374d[] b = this.f62721e.mo6007b();
        if (b == null) {
            return null;
        }
        int length = b.length;
        C20375e[] eVarArr = new C20375e[length];
        for (int i = 0; i < length; i++) {
            eVarArr[i] = new C20375e(this, b[i]);
        }
        return eVarArr;
    }

    /* renamed from: b */
    public final short m6847b() {
        return this.f62721e.mo6006c();
    }

    /* renamed from: c */
    public final String m6845c() {
        return this.f62721e.mo6005d();
    }

    /* renamed from: d */
    public String m6844d() {
        return this.f62717a;
    }

    /* renamed from: a */
    public void m6852a(String str) {
        this.f62717a = str;
    }

    /* renamed from: e */
    public int m6843e() {
        return this.f62718b;
    }

    /* renamed from: a */
    public void m6854a(int i) {
        this.f62718b = i;
    }

    /* renamed from: f */
    public double m6842f() {
        return this.f62719c;
    }

    /* renamed from: a */
    public void m6855a(double d) {
        this.f62719c = d;
    }

    /* renamed from: g */
    public int m6841g() {
        return this.f62720d;
    }

    /* renamed from: b */
    public void m6846b(int i) {
        this.f62720d = i;
    }

    /* renamed from: h */
    public AbstractC20374d m6840h() {
        return this.f62721e;
    }

    /* renamed from: a */
    public void m6850a(AbstractC20374d dVar) {
        this.f62721e = dVar;
    }

    /* renamed from: i */
    public AbstractC20369a m6839i() {
        return this.f62722f;
    }

    /* renamed from: a */
    public void m6851a(AbstractC20369a aVar) {
        this.f62722f = aVar;
    }
}
