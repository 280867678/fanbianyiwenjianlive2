package org.aspectj.p543b.p546b;

import org.aspectj.lang.AbstractC20324c;
import org.aspectj.lang.reflect.AbstractC20349r;

/* renamed from: org.aspectj.b.b.i */
/* loaded from: classes.dex */
class C20295i extends AbstractC20298l implements AbstractC20349r {

    /* renamed from: a */
    private Class f62615a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20295i(Class cls) {
        super(8, AbstractC20324c.f62673k, cls);
        this.f62615a = cls;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20295i(String str) {
        super(str);
    }

    @Override // org.aspectj.p543b.p546b.AbstractC20298l
    /* renamed from: a */
    protected String mo7114a(C20302n nVar) {
        if (this.f62615a == null) {
            this.f62615a = m7133c(3);
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("lock(");
        stringBuffer.append(nVar.m7122a(this.f62615a));
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    /* renamed from: g */
    public Class m7145g() {
        if (this.f62615a == null) {
            this.f62615a = m7133c(3);
        }
        return this.f62615a;
    }
}
