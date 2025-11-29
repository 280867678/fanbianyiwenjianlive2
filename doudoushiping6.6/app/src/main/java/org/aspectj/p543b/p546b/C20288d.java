package org.aspectj.p543b.p546b;

import java.lang.reflect.Constructor;
import org.aspectj.lang.reflect.AbstractC20338g;

/* renamed from: org.aspectj.b.b.d */
/* loaded from: classes.dex */
class C20288d extends AbstractC20287c implements AbstractC20338g {

    /* renamed from: a */
    private Constructor f62595a;

    @Override // org.aspectj.p543b.p546b.AbstractC20298l, org.aspectj.lang.AbstractC20328e
    /* renamed from: c */
    public String mo7034c() {
        return "<init>";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20288d(int i, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2) {
        super(i, "<init>", cls, clsArr, strArr, clsArr2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20288d(String str) {
        super(str);
    }

    @Override // org.aspectj.p543b.p546b.AbstractC20298l
    /* renamed from: a */
    protected String mo7114a(C20302n nVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(nVar.m7123a(mo7033d()));
        stringBuffer.append(nVar.m7121a(mo7032e(), mo7031f()));
        nVar.m7116b(stringBuffer, mo6947i());
        nVar.m7115c(stringBuffer, mo6945k());
        return stringBuffer.toString();
    }

    @Override // org.aspectj.lang.reflect.AbstractC20338g
    /* renamed from: g */
    public Constructor mo6944g() {
        if (this.f62595a == null) {
            try {
                this.f62595a = mo7032e().getDeclaredConstructor(mo6947i());
            } catch (Exception unused) {
            }
        }
        return this.f62595a;
    }
}
