package org.aspectj.p543b.p546b;

import org.aspectj.lang.AbstractC20324c;
import org.aspectj.lang.reflect.AbstractC20332ac;

/* renamed from: org.aspectj.b.b.o */
/* loaded from: classes.dex */
class C20303o extends AbstractC20298l implements AbstractC20332ac {

    /* renamed from: a */
    private Class f62646a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20303o(Class cls) {
        super(8, AbstractC20324c.f62674l, cls);
        this.f62646a = cls;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20303o(String str) {
        super(str);
    }

    @Override // org.aspectj.p543b.p546b.AbstractC20298l
    /* renamed from: a */
    protected String mo7114a(C20302n nVar) {
        if (this.f62646a == null) {
            this.f62646a = m7133c(3);
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("unlock(");
        stringBuffer.append(nVar.m7122a(this.f62646a));
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    /* renamed from: g */
    public Class m7113g() {
        if (this.f62646a == null) {
            this.f62646a = m7133c(3);
        }
        return this.f62646a;
    }
}
