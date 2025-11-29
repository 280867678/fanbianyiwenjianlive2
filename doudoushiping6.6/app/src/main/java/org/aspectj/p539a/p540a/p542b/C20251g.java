package org.aspectj.p539a.p540a.p542b;

import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20342k;
import org.aspectj.lang.reflect.AbstractC20355x;
import org.aspectj.lang.reflect.C20335d;

/* renamed from: org.aspectj.a.a.b.g */
/* loaded from: classes.dex */
public class C20251g implements AbstractC20342k {

    /* renamed from: a */
    private AbstractC20334c<?> f62531a;

    /* renamed from: b */
    private AbstractC20355x f62532b;

    /* renamed from: c */
    private AbstractC20334c<?> f62533c;

    /* renamed from: d */
    private String f62534d;

    public C20251g(AbstractC20334c<?> cVar, String str, String str2) {
        this.f62531a = cVar;
        this.f62532b = new C20259n(str);
        try {
            this.f62533c = C20335d.m6950a(Class.forName(str2, false, cVar.mo6974e().getClassLoader()));
        } catch (ClassNotFoundException unused) {
            this.f62534d = str2;
        }
    }

    @Override // org.aspectj.lang.reflect.AbstractC20342k
    /* renamed from: a */
    public AbstractC20334c mo6932a() {
        return this.f62531a;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20342k
    /* renamed from: b */
    public AbstractC20334c mo6931b() throws ClassNotFoundException {
        String str = this.f62534d;
        if (str == null) {
            return this.f62533c;
        }
        throw new ClassNotFoundException(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20342k
    /* renamed from: c */
    public AbstractC20355x mo6930c() {
        return this.f62532b;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("declare soft : ");
        String str = this.f62534d;
        if (str != null) {
            stringBuffer.append(this.f62533c.mo6995a());
        } else {
            stringBuffer.append(str);
        }
        stringBuffer.append(" : ");
        stringBuffer.append(mo6930c().mo6900a());
        return stringBuffer.toString();
    }
}
