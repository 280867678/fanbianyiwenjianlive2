package org.aspectj.p539a.p540a.p542b;

import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20346o;

/* renamed from: org.aspectj.a.a.b.i */
/* loaded from: classes.dex */
public class C20253i implements AbstractC20346o {

    /* renamed from: a */
    protected String f62536a;

    /* renamed from: b */
    private AbstractC20334c<?> f62537b;

    /* renamed from: c */
    private AbstractC20334c<?> f62538c;

    /* renamed from: d */
    private int f62539d;

    public C20253i(AbstractC20334c<?> cVar, String str, int i) {
        this.f62537b = cVar;
        this.f62536a = str;
        this.f62539d = i;
        try {
            this.f62538c = (AbstractC20334c) C20262q.m7250b(str, cVar.mo6974e());
        } catch (ClassNotFoundException unused) {
        }
    }

    public C20253i(AbstractC20334c<?> cVar, AbstractC20334c<?> cVar2, int i) {
        this.f62537b = cVar;
        this.f62538c = cVar2;
        this.f62536a = cVar2.mo6995a();
        this.f62539d = i;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20346o
    /* renamed from: d */
    public AbstractC20334c<?> mo6923d() {
        return this.f62537b;
    }

    @Override // org.aspectj.lang.reflect.AbstractC20346o
    /* renamed from: e */
    public AbstractC20334c<?> mo6922e() throws ClassNotFoundException {
        AbstractC20334c<?> cVar = this.f62538c;
        if (cVar != null) {
            return cVar;
        }
        throw new ClassNotFoundException(this.f62536a);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20346o
    /* renamed from: f */
    public int mo6921f() {
        return this.f62539d;
    }
}
