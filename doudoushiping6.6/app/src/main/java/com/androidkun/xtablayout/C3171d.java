package com.androidkun.xtablayout;

import android.view.animation.Interpolator;

/* renamed from: com.androidkun.xtablayout.d */
/* loaded from: classes2.dex */
class C3171d {

    /* renamed from: a */
    private final AbstractC3178e f9555a;

    /* renamed from: com.androidkun.xtablayout.d$a */
    /* loaded from: classes2.dex */
    interface AbstractC3174a {
        /* renamed from: a */
        void mo61450a(C3171d dVar);

        /* renamed from: b */
        void mo61449b(C3171d dVar);

        /* renamed from: c */
        void mo61448c(C3171d dVar);
    }

    /* renamed from: com.androidkun.xtablayout.d$b */
    /* loaded from: classes2.dex */
    static class C3175b implements AbstractC3174a {
        @Override // com.androidkun.xtablayout.C3171d.AbstractC3174a
        /* renamed from: a */
        public void mo61450a(C3171d dVar) {
        }

        @Override // com.androidkun.xtablayout.C3171d.AbstractC3174a
        /* renamed from: b */
        public void mo61449b(C3171d dVar) {
        }

        @Override // com.androidkun.xtablayout.C3171d.AbstractC3174a
        /* renamed from: c */
        public void mo61448c(C3171d dVar) {
        }
    }

    /* renamed from: com.androidkun.xtablayout.d$c */
    /* loaded from: classes2.dex */
    interface AbstractC3176c {
        /* renamed from: a */
        void mo61447a(C3171d dVar);
    }

    /* renamed from: com.androidkun.xtablayout.d$d */
    /* loaded from: classes2.dex */
    interface AbstractC3177d {
        /* renamed from: a */
        C3171d mo61424a();
    }

    /* renamed from: com.androidkun.xtablayout.d$e */
    /* loaded from: classes2.dex */
    static abstract class AbstractC3178e {

        /* renamed from: com.androidkun.xtablayout.d$e$a */
        /* loaded from: classes2.dex */
        interface AbstractC3179a {
            /* renamed from: a */
            void mo61446a();

            /* renamed from: b */
            void mo61445b();

            /* renamed from: c */
            void mo61444c();
        }

        /* renamed from: com.androidkun.xtablayout.d$e$b */
        /* loaded from: classes2.dex */
        interface AbstractC3180b {
            /* renamed from: a */
            void mo61443a();
        }

        /* renamed from: a */
        abstract void mo61440a();

        /* renamed from: a */
        abstract void mo61439a(float f, float f2);

        /* renamed from: a */
        abstract void mo61438a(int i);

        /* renamed from: a */
        abstract void mo61437a(int i, int i2);

        /* renamed from: a */
        abstract void mo61436a(Interpolator interpolator);

        /* renamed from: a */
        abstract void mo61435a(AbstractC3179a aVar);

        /* renamed from: a */
        abstract void mo61434a(AbstractC3180b bVar);

        /* renamed from: b */
        abstract boolean mo61433b();

        /* renamed from: c */
        abstract int mo61432c();

        /* renamed from: d */
        abstract float mo61431d();

        /* renamed from: e */
        abstract void mo61430e();

        /* renamed from: f */
        abstract float mo61429f();

        /* renamed from: g */
        abstract void mo61428g();

        /* renamed from: h */
        abstract long mo61427h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3171d(AbstractC3178e eVar) {
        this.f9555a = eVar;
    }

    /* renamed from: a */
    public void m61464a() {
        this.f9555a.mo61440a();
    }

    /* renamed from: b */
    public boolean m61457b() {
        return this.f9555a.mo61433b();
    }

    /* renamed from: a */
    public void m61460a(Interpolator interpolator) {
        this.f9555a.mo61436a(interpolator);
    }

    /* renamed from: a */
    public void m61458a(final AbstractC3176c cVar) {
        if (cVar != null) {
            this.f9555a.mo61434a(new AbstractC3178e.AbstractC3180b() { // from class: com.androidkun.xtablayout.d.1
                @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e.AbstractC3180b
                /* renamed from: a */
                public void mo61443a() {
                    cVar.mo61447a(C3171d.this);
                }
            });
        } else {
            this.f9555a.mo61434a((AbstractC3178e.AbstractC3180b) null);
        }
    }

    /* renamed from: a */
    public void m61459a(final AbstractC3174a aVar) {
        if (aVar != null) {
            this.f9555a.mo61435a(new AbstractC3178e.AbstractC3179a() { // from class: com.androidkun.xtablayout.d.2
                @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e.AbstractC3179a
                /* renamed from: a */
                public void mo61446a() {
                    aVar.mo61450a(C3171d.this);
                }

                @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e.AbstractC3179a
                /* renamed from: b */
                public void mo61445b() {
                    aVar.mo61449b(C3171d.this);
                }

                @Override // com.androidkun.xtablayout.C3171d.AbstractC3178e.AbstractC3179a
                /* renamed from: c */
                public void mo61444c() {
                    aVar.mo61448c(C3171d.this);
                }
            });
        } else {
            this.f9555a.mo61435a((AbstractC3178e.AbstractC3179a) null);
        }
    }

    /* renamed from: a */
    public void m61461a(int i, int i2) {
        this.f9555a.mo61437a(i, i2);
    }

    /* renamed from: c */
    public int m61456c() {
        return this.f9555a.mo61432c();
    }

    /* renamed from: a */
    public void m61463a(float f, float f2) {
        this.f9555a.mo61439a(f, f2);
    }

    /* renamed from: d */
    public float m61455d() {
        return this.f9555a.mo61431d();
    }

    /* renamed from: a */
    public void m61462a(int i) {
        this.f9555a.mo61438a(i);
    }

    /* renamed from: e */
    public void m61454e() {
        this.f9555a.mo61430e();
    }

    /* renamed from: f */
    public float m61453f() {
        return this.f9555a.mo61429f();
    }

    /* renamed from: g */
    public void m61452g() {
        this.f9555a.mo61428g();
    }

    /* renamed from: h */
    public long m61451h() {
        return this.f9555a.mo61427h();
    }
}
