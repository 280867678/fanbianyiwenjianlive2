package org.aspectj.p543b.p546b;

import org.aspectj.lang.reflect.AbstractC20336e;

/* renamed from: org.aspectj.b.b.b */
/* loaded from: classes.dex */
class C20286b extends AbstractC20298l implements AbstractC20336e {

    /* renamed from: a */
    Class f62590a;

    /* renamed from: b */
    String f62591b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20286b(Class cls, Class cls2, String str) {
        super(0, "catch", cls);
        this.f62590a = cls2;
        this.f62591b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20286b(String str) {
        super(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20336e
    /* renamed from: g */
    public Class mo6949g() {
        if (this.f62590a == null) {
            this.f62590a = m7133c(3);
        }
        return this.f62590a;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20336e
    /* renamed from: h */
    public String mo6948h() {
        if (this.f62591b == null) {
            this.f62591b = m7143a(4);
        }
        return this.f62591b;
    }

    @Override // org.aspectj.p543b.p546b.AbstractC20298l
    /* renamed from: a */
    protected String mo7114a(C20302n nVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("catch(");
        stringBuffer.append(nVar.m7122a(mo6949g()));
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
