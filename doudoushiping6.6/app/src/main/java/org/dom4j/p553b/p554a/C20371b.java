package org.dom4j.p553b.p554a;

import org.dom4j.AbstractC20441m;
import org.dom4j.p553b.AbstractC20374d;

/* renamed from: org.dom4j.b.a.b */
/* loaded from: classes.dex */
public class C20371b implements AbstractC20374d {

    /* renamed from: e */
    public static final C20371b f62702e = new C20371b(2);

    /* renamed from: f */
    public static final C20371b f62703f = new C20371b(8);

    /* renamed from: g */
    public static final C20371b f62704g = new C20371b(9);

    /* renamed from: h */
    public static final C20371b f62705h = new C20371b(1);

    /* renamed from: i */
    public static final C20371b f62706i = new C20371b(7);

    /* renamed from: j */
    public static final C20371b f62707j = new C20371b(3);

    /* renamed from: k */
    private short f62708k;

    @Override // org.dom4j.p553b.AbstractC20374d
    /* renamed from: a */
    public double mo6010a() {
        return 0.5d;
    }

    @Override // org.dom4j.p553b.AbstractC20374d
    /* renamed from: b */
    public AbstractC20374d[] mo6007b() {
        return null;
    }

    @Override // org.dom4j.p553b.AbstractC20374d
    /* renamed from: d */
    public String mo6005d() {
        return null;
    }

    public C20371b(short s) {
        this.f62708k = s;
    }

    @Override // org.dom4j.p553b.AbstractC20374d, org.dom4j.AbstractC20442n
    public boolean matches(AbstractC20441m mVar) {
        return mVar.getNodeType() == this.f62708k;
    }

    @Override // org.dom4j.p553b.AbstractC20374d
    /* renamed from: c */
    public short mo6006c() {
        return this.f62708k;
    }
}
