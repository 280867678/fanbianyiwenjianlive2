package org.aspectj.p539a.p540a.p542b;

import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20339h;
import org.aspectj.lang.reflect.AbstractC20355x;

/* renamed from: org.aspectj.a.a.b.d */
/* loaded from: classes.dex */
public class C20248d implements AbstractC20339h {

    /* renamed from: a */
    private AbstractC20355x f62517a;

    /* renamed from: b */
    private String f62518b;

    /* renamed from: c */
    private boolean f62519c;

    /* renamed from: d */
    private AbstractC20334c f62520d;

    public C20248d(String str, String str2, boolean z, AbstractC20334c cVar) {
        this.f62517a = new C20259n(str);
        this.f62518b = str2;
        this.f62519c = z;
        this.f62520d = cVar;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20339h
    /* renamed from: a */
    public AbstractC20334c mo6943a() {
        return this.f62520d;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20339h
    /* renamed from: b */
    public AbstractC20355x mo6942b() {
        return this.f62517a;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20339h
    /* renamed from: c */
    public String mo6941c() {
        return this.f62518b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20339h
    /* renamed from: d */
    public boolean mo6940d() {
        return this.f62519c;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("declare ");
        stringBuffer.append(mo6940d() ? "error : " : "warning : ");
        stringBuffer.append(mo6942b().mo6900a());
        stringBuffer.append(" : ");
        stringBuffer.append("\"");
        stringBuffer.append(mo6941c());
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }
}
