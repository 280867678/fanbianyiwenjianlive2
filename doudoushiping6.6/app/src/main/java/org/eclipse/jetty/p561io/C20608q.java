package org.eclipse.jetty.p561io;

/* renamed from: org.eclipse.jetty.io.q */
/* loaded from: classes.dex */
public class C20608q implements Buffers {

    /* renamed from: a */
    final AbstractC20592e f64003a;

    /* renamed from: b */
    final AbstractC20592e f64004b;

    /* renamed from: c */
    boolean f64005c;

    /* renamed from: d */
    boolean f64006d;

    public C20608q(AbstractC20592e eVar, AbstractC20592e eVar2) {
        this.f64003a = eVar;
        this.f64004b = eVar2;
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: f */
    public AbstractC20592e mo5370f() {
        synchronized (this) {
            if (this.f64004b != null && !this.f64006d) {
                this.f64006d = true;
                return this.f64004b;
            } else if (this.f64004b != null && this.f64003a != null && this.f64003a.mo5364B() == this.f64004b.mo5364B() && !this.f64005c) {
                this.f64005c = true;
                return this.f64003a;
            } else if (this.f64004b != null) {
                return new C20599j(this.f64004b.mo5364B());
            } else {
                return new C20599j(4096);
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: e */
    public AbstractC20592e mo5371e() {
        synchronized (this) {
            if (this.f64003a != null && !this.f64005c) {
                this.f64005c = true;
                return this.f64003a;
            } else if (this.f64004b != null && this.f64003a != null && this.f64003a.mo5364B() == this.f64004b.mo5364B() && !this.f64006d) {
                this.f64006d = true;
                return this.f64004b;
            } else if (this.f64003a != null) {
                return new C20599j(this.f64003a.mo5364B());
            } else {
                return new C20599j(4096);
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: b */
    public AbstractC20592e mo5373b(int i) {
        synchronized (this) {
            if (this.f64003a != null && this.f64003a.mo5364B() == i) {
                return mo5371e();
            } else if (this.f64004b == null || this.f64004b.mo5364B() != i) {
                return null;
            } else {
                return mo5370f();
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: c */
    public void mo5372c(AbstractC20592e eVar) {
        synchronized (this) {
            eVar.mo5355g();
            if (eVar == this.f64003a) {
                this.f64005c = false;
            }
            if (eVar == this.f64004b) {
                this.f64006d = false;
            }
        }
    }
}
