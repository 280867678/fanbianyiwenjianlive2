package org.aspectj.p539a.p540a.p542b;

import java.lang.reflect.Type;
import org.aspectj.lang.reflect.AbstractC20330aa;
import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20340i;

/* renamed from: org.aspectj.a.a.b.e */
/* loaded from: classes.dex */
public class C20249e implements AbstractC20340i {

    /* renamed from: a */
    private AbstractC20334c<?> f62521a;

    /* renamed from: b */
    private AbstractC20330aa f62522b;

    /* renamed from: c */
    private Type[] f62523c;

    /* renamed from: d */
    private String f62524d;

    /* renamed from: e */
    private String f62525e;

    /* renamed from: f */
    private boolean f62526f;

    /* renamed from: g */
    private boolean f62527g;

    public C20249e(String str, String str2, boolean z, AbstractC20334c<?> cVar) {
        this.f62527g = false;
        this.f62522b = new C20265s(str);
        this.f62526f = z;
        this.f62521a = cVar;
        this.f62524d = str2;
        try {
            this.f62523c = C20262q.m7251a(str2, cVar.mo6974e());
        } catch (ClassNotFoundException e) {
            this.f62527g = true;
            this.f62525e = e.getMessage();
        }
    }

    @Override // org.aspectj.lang.reflect.AbstractC20340i
    /* renamed from: a */
    public AbstractC20334c mo6939a() {
        return this.f62521a;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20340i
    /* renamed from: b */
    public AbstractC20330aa mo6938b() {
        return this.f62522b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20340i
    /* renamed from: c */
    public boolean mo6937c() {
        return this.f62526f;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20340i
    /* renamed from: d */
    public boolean mo6936d() {
        return !this.f62526f;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20340i
    /* renamed from: e */
    public Type[] mo6935e() throws ClassNotFoundException {
        if (!this.f62527g) {
            return this.f62523c;
        }
        throw new ClassNotFoundException(this.f62525e);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("declare parents : ");
        stringBuffer.append(mo6938b().mo7017a());
        stringBuffer.append(mo6937c() ? " extends " : " implements ");
        stringBuffer.append(this.f62524d);
        return stringBuffer.toString();
    }
}
