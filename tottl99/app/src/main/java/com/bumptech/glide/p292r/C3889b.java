package com.bumptech.glide.p292r;

import com.bumptech.glide.p292r.AbstractC3891d;

/* renamed from: com.bumptech.glide.r.b */
/* loaded from: classes.dex */
public final class C3889b implements AbstractC3891d, AbstractC3890c {

    /* renamed from: a */
    private final Object f14868a;

    /* renamed from: b */
    private final AbstractC3891d f14869b;

    /* renamed from: c */
    private volatile AbstractC3890c f14870c;

    /* renamed from: d */
    private volatile AbstractC3890c f14871d;

    /* renamed from: e */
    private AbstractC3891d.EnumC3892a f14872e;

    /* renamed from: f */
    private AbstractC3891d.EnumC3892a f14873f;

    public C3889b(Object obj, AbstractC3891d abstractC3891d) {
        AbstractC3891d.EnumC3892a enumC3892a = AbstractC3891d.EnumC3892a.CLEARED;
        this.f14872e = enumC3892a;
        this.f14873f = enumC3892a;
        this.f14868a = obj;
        this.f14869b = abstractC3891d;
    }

    /* renamed from: k */
    private boolean m17248k(AbstractC3890c abstractC3890c) {
        return abstractC3890c.equals(this.f14870c) || (this.f14872e == AbstractC3891d.EnumC3892a.FAILED && abstractC3890c.equals(this.f14871d));
    }

    /* renamed from: l */
    private boolean m17249l() {
        AbstractC3891d abstractC3891d = this.f14869b;
        return abstractC3891d == null || abstractC3891d.mo13666j(this);
    }

    /* renamed from: m */
    private boolean m17250m() {
        AbstractC3891d abstractC3891d = this.f14869b;
        return abstractC3891d == null || abstractC3891d.mo13659e(this);
    }

    /* renamed from: n */
    private boolean m17251n() {
        AbstractC3891d abstractC3891d = this.f14869b;
        return abstractC3891d == null || abstractC3891d.mo13661g(this);
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: a */
    public void mo13654a(AbstractC3890c abstractC3890c) {
        synchronized (this.f14868a) {
            if (abstractC3890c.equals(this.f14871d)) {
                this.f14873f = AbstractC3891d.EnumC3892a.FAILED;
                AbstractC3891d abstractC3891d = this.f14869b;
                if (abstractC3891d != null) {
                    abstractC3891d.mo13654a(this);
                }
                return;
            }
            this.f14872e = AbstractC3891d.EnumC3892a.FAILED;
            AbstractC3891d.EnumC3892a enumC3892a = this.f14873f;
            AbstractC3891d.EnumC3892a enumC3892a2 = AbstractC3891d.EnumC3892a.RUNNING;
            if (enumC3892a != enumC3892a2) {
                this.f14873f = enumC3892a2;
                this.f14871d.mo13662h();
            }
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d, com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: b */
    public boolean mo13655b() {
        boolean z;
        synchronized (this.f14868a) {
            if (!this.f14870c.mo13655b() && !this.f14871d.mo13655b()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: c */
    public AbstractC3891d mo13656c() {
        AbstractC3891d mo13656c;
        synchronized (this.f14868a) {
            AbstractC3891d abstractC3891d = this.f14869b;
            mo13656c = abstractC3891d != null ? abstractC3891d.mo13656c() : this;
        }
        return mo13656c;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public void clear() {
        synchronized (this.f14868a) {
            AbstractC3891d.EnumC3892a enumC3892a = AbstractC3891d.EnumC3892a.CLEARED;
            this.f14872e = enumC3892a;
            this.f14870c.clear();
            if (this.f14873f != enumC3892a) {
                this.f14873f = enumC3892a;
                this.f14871d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: d */
    public boolean mo13658d(AbstractC3890c abstractC3890c) {
        if (abstractC3890c instanceof C3889b) {
            C3889b c3889b = (C3889b) abstractC3890c;
            return this.f14870c.mo13658d(c3889b.f14870c) && this.f14871d.mo13658d(c3889b.f14871d);
        }
        return false;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: e */
    public boolean mo13659e(AbstractC3890c abstractC3890c) {
        boolean z;
        synchronized (this.f14868a) {
            z = m17250m() && m17248k(abstractC3890c);
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: f */
    public boolean mo13660f() {
        boolean z;
        synchronized (this.f14868a) {
            AbstractC3891d.EnumC3892a enumC3892a = this.f14872e;
            AbstractC3891d.EnumC3892a enumC3892a2 = AbstractC3891d.EnumC3892a.CLEARED;
            z = enumC3892a == enumC3892a2 && this.f14873f == enumC3892a2;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: g */
    public boolean mo13661g(AbstractC3890c abstractC3890c) {
        boolean z;
        synchronized (this.f14868a) {
            z = m17251n() && m17248k(abstractC3890c);
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: h */
    public void mo13662h() {
        synchronized (this.f14868a) {
            AbstractC3891d.EnumC3892a enumC3892a = this.f14872e;
            AbstractC3891d.EnumC3892a enumC3892a2 = AbstractC3891d.EnumC3892a.RUNNING;
            if (enumC3892a != enumC3892a2) {
                this.f14872e = enumC3892a2;
                this.f14870c.mo13662h();
            }
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: i */
    public void mo13663i(AbstractC3890c abstractC3890c) {
        synchronized (this.f14868a) {
            if (abstractC3890c.equals(this.f14870c)) {
                this.f14872e = AbstractC3891d.EnumC3892a.SUCCESS;
            } else if (abstractC3890c.equals(this.f14871d)) {
                this.f14873f = AbstractC3891d.EnumC3892a.SUCCESS;
            }
            AbstractC3891d abstractC3891d = this.f14869b;
            if (abstractC3891d != null) {
                abstractC3891d.mo13663i(this);
            }
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public boolean isComplete() {
        boolean z;
        synchronized (this.f14868a) {
            AbstractC3891d.EnumC3892a enumC3892a = this.f14872e;
            AbstractC3891d.EnumC3892a enumC3892a2 = AbstractC3891d.EnumC3892a.SUCCESS;
            if (enumC3892a != enumC3892a2 && this.f14873f != enumC3892a2) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f14868a) {
            AbstractC3891d.EnumC3892a enumC3892a = this.f14872e;
            AbstractC3891d.EnumC3892a enumC3892a2 = AbstractC3891d.EnumC3892a.RUNNING;
            if (enumC3892a != enumC3892a2 && this.f14873f != enumC3892a2) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: j */
    public boolean mo13666j(AbstractC3890c abstractC3890c) {
        boolean z;
        synchronized (this.f14868a) {
            z = m17249l() && m17248k(abstractC3890c);
        }
        return z;
    }

    /* renamed from: o */
    public void mo13667o(AbstractC3890c abstractC3890c, AbstractC3890c abstractC3890c2) {
        this.f14870c = abstractC3890c;
        this.f14871d = abstractC3890c2;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public void pause() {
        synchronized (this.f14868a) {
            AbstractC3891d.EnumC3892a enumC3892a = this.f14872e;
            AbstractC3891d.EnumC3892a enumC3892a2 = AbstractC3891d.EnumC3892a.RUNNING;
            if (enumC3892a == enumC3892a2) {
                this.f14872e = AbstractC3891d.EnumC3892a.PAUSED;
                this.f14870c.pause();
            }
            if (this.f14873f == enumC3892a2) {
                this.f14873f = AbstractC3891d.EnumC3892a.PAUSED;
                this.f14871d.pause();
            }
        }
    }
}
