package p007b.p012b.p013a.p016c.p019c;

import java.util.HashMap;
import p007b.p012b.p013a.AbstractC0705l;
import p007b.p012b.p013a.C0716u;
import p007b.p012b.p013a.C0718w;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p014a.AbstractC0606c;
import p007b.p012b.p013a.p016c.C0642b;
import p007b.p012b.p013a.p016c.p017a.AbstractC0627a;

/* renamed from: b.b.a.c.c.m */
public abstract class AbstractC0666m extends C0716u implements AbstractC0663j, AbstractC0603a {

    /* renamed from: h */
    public String f256h;

    /* renamed from: i */
    public C0642b f257i = new C0642b();

    /* renamed from: j */
    public AbstractC0705l f258j;

    /* renamed from: l */
    public AbstractC0603a f259l;

    /* renamed from: m */
    public C0718w.AbstractC0719a f260m;

    /* renamed from: n */
    public String f261n;

    /* renamed from: o */
    public AbstractC0627a f262o;

    public AbstractC0666m() {
        new HashMap();
        this.f259l = new C0664k(this);
        this.f260m = new C0665l(this);
    }

    /* renamed from: a */
    public abstract AbstractC0627a mo11355a(C0642b bVar);

    @Override // p007b.p012b.p013a.AbstractC0711q, p007b.p012b.p013a.AbstractC0710p
    /* renamed from: a */
    public void mo11373a(AbstractC0606c cVar) {
        this.f258j.mo11373a(cVar);
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0603a
    /* renamed from: a */
    public void mo11271a(Exception exc) {
        mo11341b(exc);
    }

    /* renamed from: b */
    public abstract AbstractC0627a mo11356b(C0642b bVar);

    /* renamed from: b */
    public void mo11374b(AbstractC0705l lVar) {
        this.f258j = lVar;
        C0718w wVar = new C0718w();
        this.f258j.mo11373a(wVar);
        wVar.mo11475a(this.f260m);
        this.f258j.mo11408a(new AbstractC0603a.C0604a());
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: d */
    public void mo11375d() {
        this.f258j.mo11375d();
    }

    @Override // p007b.p012b.p013a.AbstractC0710p, p007b.p012b.p013a.C0716u
    /* renamed from: f */
    public boolean mo11376f() {
        return this.f258j.mo11376f();
    }

    @Override // p007b.p012b.p013a.AbstractC0711q, p007b.p012b.p013a.AbstractC0710p
    /* renamed from: g */
    public AbstractC0606c mo11377g() {
        return this.f258j.mo11377g();
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0663j
    public String getMethod() {
        return this.f261n;
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0663j
    /* renamed from: i */
    public C0642b mo11372i() {
        return this.f257i;
    }

    /* renamed from: k */
    public AbstractC0627a mo11378k() {
        return this.f262o;
    }

    /* renamed from: l */
    public String mo11379l() {
        return this.f256h;
    }

    /* renamed from: m */
    public abstract void mo11358m();

    /* renamed from: n */
    public void mo11380n() {
        System.out.println("not http!");
    }

    @Override // p007b.p012b.p013a.AbstractC0710p, p007b.p012b.p013a.C0716u
    public void pause() {
        this.f258j.pause();
    }

    public String toString() {
        C0642b bVar = this.f257i;
        return bVar == null ? super.toString() : bVar.mo11337e(this.f256h);
    }
}
