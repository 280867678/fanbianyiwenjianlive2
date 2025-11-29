package org.aspectj.p543b.p546b;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import org.aspectj.lang.reflect.AbstractC20344m;

/* renamed from: org.aspectj.b.b.g */
/* loaded from: classes.dex */
class C20291g extends AbstractC20287c implements AbstractC20344m {

    /* renamed from: a */
    private Constructor f62605a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20291g(int i, Class cls) {
        super(i, Modifier.isStatic(i) ? "<clinit>" : "<init>", cls, AbstractC20298l.f62621m, AbstractC20298l.f62620l, AbstractC20298l.f62621m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20291g(String str) {
        super(str);
    }

    @Override // org.aspectj.p543b.p546b.AbstractC20298l, org.aspectj.lang.AbstractC20328e
    /* renamed from: c */
    public String mo7034c() {
        return Modifier.isStatic(mo7033d()) ? "<clinit>" : "<init>";
    }

    @Override // org.aspectj.p543b.p546b.AbstractC20298l
    /* renamed from: a */
    protected String mo7114a(C20302n nVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(nVar.m7123a(mo7033d()));
        stringBuffer.append(nVar.m7121a(mo7032e(), mo7031f()));
        stringBuffer.append(".");
        stringBuffer.append(mo7034c());
        return stringBuffer.toString();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20344m
    /* renamed from: g */
    public Constructor mo6927g() {
        if (this.f62605a == null) {
            try {
                this.f62605a = mo7032e().getDeclaredConstructor(mo6947i());
            } catch (Exception unused) {
            }
        }
        return this.f62605a;
    }
}
