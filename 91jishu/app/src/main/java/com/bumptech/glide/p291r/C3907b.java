package com.bumptech.glide.p291r;

import com.bumptech.glide.p291r.AbstractC3909d;

/* renamed from: com.bumptech.glide.r.b */
/* loaded from: classes.dex */
public final class C3907b implements AbstractC3909d, AbstractC3908c {

    /* renamed from: a */
    private final Object f14874a;

    /* renamed from: b */
    private final AbstractC3909d f14875b;

    /* renamed from: c */
    private volatile AbstractC3908c f14876c;

    /* renamed from: d */
    private volatile AbstractC3908c f14877d;

    /* renamed from: e */
    private AbstractC3909d.EnumC3910a f14878e;

    /* renamed from: f */
    private AbstractC3909d.EnumC3910a f14879f;

    public C3907b(Object obj, AbstractC3909d abstractC3909d) {
        AbstractC3909d.EnumC3910a enumC3910a = AbstractC3909d.EnumC3910a.CLEARED;
        this.f14878e = enumC3910a;
        this.f14879f = enumC3910a;
        this.f14874a = obj;
        this.f14875b = abstractC3909d;
    }

    /* renamed from: k */
    private boolean m13090k(AbstractC3908c abstractC3908c) {
        return abstractC3908c.equals(this.f14876c) || (this.f14878e == AbstractC3909d.EnumC3910a.FAILED && abstractC3908c.equals(this.f14877d));
    }

    /* renamed from: l */
    private boolean m13089l() {
        AbstractC3909d abstractC3909d = this.f14875b;
        return abstractC3909d == null || abstractC3909d.mo13049j(this);
    }

    /* renamed from: m */
    private boolean m13088m() {
        AbstractC3909d abstractC3909d = this.f14875b;
        return abstractC3909d == null || abstractC3909d.mo13054e(this);
    }

    /* renamed from: n */
    private boolean m13087n() {
        AbstractC3909d abstractC3909d = this.f14875b;
        return abstractC3909d == null || abstractC3909d.mo13052g(this);
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: a */
    public void mo13058a(AbstractC3908c abstractC3908c) {
        synchronized (this.f14874a) {
            if (abstractC3908c.equals(this.f14877d)) {
                this.f14879f = AbstractC3909d.EnumC3910a.FAILED;
                AbstractC3909d abstractC3909d = this.f14875b;
                if (abstractC3909d != null) {
                    abstractC3909d.mo13058a(this);
                }
                return;
            }
            this.f14878e = AbstractC3909d.EnumC3910a.FAILED;
            AbstractC3909d.EnumC3910a enumC3910a = this.f14879f;
            AbstractC3909d.EnumC3910a enumC3910a2 = AbstractC3909d.EnumC3910a.RUNNING;
            if (enumC3910a != enumC3910a2) {
                this.f14879f = enumC3910a2;
                this.f14877d.mo13051h();
            }
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d, com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: b */
    public boolean mo13057b() {
        boolean z;
        synchronized (this.f14874a) {
            if (!this.f14876c.mo13057b() && !this.f14877d.mo13057b()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: c */
    public AbstractC3909d mo13056c() {
        AbstractC3909d mo13056c;
        synchronized (this.f14874a) {
            AbstractC3909d abstractC3909d = this.f14875b;
            mo13056c = abstractC3909d != null ? abstractC3909d.mo13056c() : this;
        }
        return mo13056c;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public void clear() {
        synchronized (this.f14874a) {
            AbstractC3909d.EnumC3910a enumC3910a = AbstractC3909d.EnumC3910a.CLEARED;
            this.f14878e = enumC3910a;
            this.f14876c.clear();
            if (this.f14879f != enumC3910a) {
                this.f14879f = enumC3910a;
                this.f14877d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: d */
    public boolean mo13055d(AbstractC3908c abstractC3908c) {
        if (abstractC3908c instanceof C3907b) {
            C3907b c3907b = (C3907b) abstractC3908c;
            return this.f14876c.mo13055d(c3907b.f14876c) && this.f14877d.mo13055d(c3907b.f14877d);
        }
        return false;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: e */
    public boolean mo13054e(AbstractC3908c abstractC3908c) {
        boolean z;
        synchronized (this.f14874a) {
            z = m13088m() && m13090k(abstractC3908c);
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: f */
    public boolean mo13053f() {
        boolean z;
        synchronized (this.f14874a) {
            AbstractC3909d.EnumC3910a enumC3910a = this.f14878e;
            AbstractC3909d.EnumC3910a enumC3910a2 = AbstractC3909d.EnumC3910a.CLEARED;
            z = enumC3910a == enumC3910a2 && this.f14879f == enumC3910a2;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: g */
    public boolean mo13052g(AbstractC3908c abstractC3908c) {
        boolean z;
        synchronized (this.f14874a) {
            z = m13087n() && m13090k(abstractC3908c);
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: h */
    public void mo13051h() {
        synchronized (this.f14874a) {
            AbstractC3909d.EnumC3910a enumC3910a = this.f14878e;
            AbstractC3909d.EnumC3910a enumC3910a2 = AbstractC3909d.EnumC3910a.RUNNING;
            if (enumC3910a != enumC3910a2) {
                this.f14878e = enumC3910a2;
                this.f14876c.mo13051h();
            }
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: i */
    public void mo13050i(AbstractC3908c abstractC3908c) {
        synchronized (this.f14874a) {
            if (abstractC3908c.equals(this.f14876c)) {
                this.f14878e = AbstractC3909d.EnumC3910a.SUCCESS;
            } else if (abstractC3908c.equals(this.f14877d)) {
                this.f14879f = AbstractC3909d.EnumC3910a.SUCCESS;
            }
            AbstractC3909d abstractC3909d = this.f14875b;
            if (abstractC3909d != null) {
                abstractC3909d.mo13050i(this);
            }
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public boolean isComplete() {
        boolean z;
        synchronized (this.f14874a) {
            AbstractC3909d.EnumC3910a enumC3910a = this.f14878e;
            AbstractC3909d.EnumC3910a enumC3910a2 = AbstractC3909d.EnumC3910a.SUCCESS;
            if (enumC3910a != enumC3910a2 && this.f14879f != enumC3910a2) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f14874a) {
            AbstractC3909d.EnumC3910a enumC3910a = this.f14878e;
            AbstractC3909d.EnumC3910a enumC3910a2 = AbstractC3909d.EnumC3910a.RUNNING;
            if (enumC3910a != enumC3910a2 && this.f14879f != enumC3910a2) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: j */
    public boolean mo13049j(AbstractC3908c abstractC3908c) {
        boolean z;
        synchronized (this.f14874a) {
            z = m13089l() && m13090k(abstractC3908c);
        }
        return z;
    }

    /* renamed from: o */
    public void m13086o(AbstractC3908c abstractC3908c, AbstractC3908c abstractC3908c2) {
        this.f14876c = abstractC3908c;
        this.f14877d = abstractC3908c2;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public void pause() {
        synchronized (this.f14874a) {
            AbstractC3909d.EnumC3910a enumC3910a = this.f14878e;
            AbstractC3909d.EnumC3910a enumC3910a2 = AbstractC3909d.EnumC3910a.RUNNING;
            if (enumC3910a == enumC3910a2) {
                this.f14878e = AbstractC3909d.EnumC3910a.PAUSED;
                this.f14876c.pause();
            }
            if (this.f14879f == enumC3910a2) {
                this.f14879f = AbstractC3909d.EnumC3910a.PAUSED;
                this.f14877d.pause();
            }
        }
    }
}
