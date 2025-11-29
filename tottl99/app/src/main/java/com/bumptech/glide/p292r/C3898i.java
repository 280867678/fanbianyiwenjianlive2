package com.bumptech.glide.p292r;

import com.bumptech.glide.p292r.AbstractC3891d;

/* renamed from: com.bumptech.glide.r.i */
/* loaded from: classes.dex */
public class C3898i implements AbstractC3891d, AbstractC3890c {

    /* renamed from: a */
    private final AbstractC3891d f14904a;

    /* renamed from: b */
    private final Object f14905b;

    /* renamed from: c */
    private volatile AbstractC3890c f14906c;

    /* renamed from: d */
    private volatile AbstractC3890c f14907d;

    /* renamed from: e */
    private AbstractC3891d.EnumC3892a f14908e;

    /* renamed from: f */
    private AbstractC3891d.EnumC3892a f14909f;

    /* renamed from: g */
    private boolean f14910g;

    public C3898i(Object obj, AbstractC3891d abstractC3891d) {
        AbstractC3891d.EnumC3892a enumC3892a = AbstractC3891d.EnumC3892a.CLEARED;
        this.f14908e = enumC3892a;
        this.f14909f = enumC3892a;
        this.f14905b = obj;
        this.f14904a = abstractC3891d;
    }

    /* renamed from: k */
    private boolean m17309k() {
        AbstractC3891d abstractC3891d = this.f14904a;
        return abstractC3891d == null || abstractC3891d.mo13666j(this);
    }

    /* renamed from: l */
    private boolean m17310l() {
        AbstractC3891d abstractC3891d = this.f14904a;
        return abstractC3891d == null || abstractC3891d.mo13659e(this);
    }

    /* renamed from: m */
    private boolean m17311m() {
        AbstractC3891d abstractC3891d = this.f14904a;
        return abstractC3891d == null || abstractC3891d.mo13661g(this);
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: a */
    public void mo13654a(AbstractC3890c abstractC3890c) {
        synchronized (this.f14905b) {
            if (!abstractC3890c.equals(this.f14906c)) {
                this.f14909f = AbstractC3891d.EnumC3892a.FAILED;
                return;
            }
            this.f14908e = AbstractC3891d.EnumC3892a.FAILED;
            AbstractC3891d abstractC3891d = this.f14904a;
            if (abstractC3891d != null) {
                abstractC3891d.mo13654a(this);
            }
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d, com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: b */
    public boolean mo13655b() {
        boolean z;
        synchronized (this.f14905b) {
            if (!this.f14907d.mo13655b() && !this.f14906c.mo13655b()) {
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
        synchronized (this.f14905b) {
            AbstractC3891d abstractC3891d = this.f14904a;
            mo13656c = abstractC3891d != null ? abstractC3891d.mo13656c() : this;
        }
        return mo13656c;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public void clear() {
        synchronized (this.f14905b) {
            this.f14910g = false;
            AbstractC3891d.EnumC3892a enumC3892a = AbstractC3891d.EnumC3892a.CLEARED;
            this.f14908e = enumC3892a;
            this.f14909f = enumC3892a;
            this.f14907d.clear();
            this.f14906c.clear();
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: d */
    public boolean mo13658d(AbstractC3890c abstractC3890c) {
        if (abstractC3890c instanceof C3898i) {
            C3898i c3898i = (C3898i) abstractC3890c;
            if (this.f14906c == null) {
                if (c3898i.f14906c != null) {
                    return false;
                }
            } else if (!this.f14906c.mo13658d(c3898i.f14906c)) {
                return false;
            }
            if (this.f14907d == null) {
                if (c3898i.f14907d != null) {
                    return false;
                }
            } else if (!this.f14907d.mo13658d(c3898i.f14907d)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: e */
    public boolean mo13659e(AbstractC3890c abstractC3890c) {
        boolean z;
        synchronized (this.f14905b) {
            z = m17310l() && abstractC3890c.equals(this.f14906c) && !mo13655b();
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: f */
    public boolean mo13660f() {
        boolean z;
        synchronized (this.f14905b) {
            z = this.f14908e == AbstractC3891d.EnumC3892a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: g */
    public boolean mo13661g(AbstractC3890c abstractC3890c) {
        boolean z;
        synchronized (this.f14905b) {
            z = m17311m() && (abstractC3890c.equals(this.f14906c) || this.f14908e != AbstractC3891d.EnumC3892a.SUCCESS);
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: h */
    public void mo13662h() {
        synchronized (this.f14905b) {
            this.f14910g = true;
            if (this.f14908e != AbstractC3891d.EnumC3892a.SUCCESS) {
                AbstractC3891d.EnumC3892a enumC3892a = this.f14909f;
                AbstractC3891d.EnumC3892a enumC3892a2 = AbstractC3891d.EnumC3892a.RUNNING;
                if (enumC3892a != enumC3892a2) {
                    this.f14909f = enumC3892a2;
                    this.f14907d.mo13662h();
                }
            }
            if (this.f14910g) {
                AbstractC3891d.EnumC3892a enumC3892a3 = this.f14908e;
                AbstractC3891d.EnumC3892a enumC3892a4 = AbstractC3891d.EnumC3892a.RUNNING;
                if (enumC3892a3 != enumC3892a4) {
                    this.f14908e = enumC3892a4;
                    this.f14906c.mo13662h();
                }
            }
            this.f14910g = false;
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: i */
    public void mo13663i(AbstractC3890c abstractC3890c) {
        synchronized (this.f14905b) {
            if (abstractC3890c.equals(this.f14907d)) {
                this.f14909f = AbstractC3891d.EnumC3892a.SUCCESS;
                return;
            }
            this.f14908e = AbstractC3891d.EnumC3892a.SUCCESS;
            AbstractC3891d abstractC3891d = this.f14904a;
            if (abstractC3891d != null) {
                abstractC3891d.mo13663i(this);
            }
            if (!this.f14909f.isComplete()) {
                this.f14907d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public boolean isComplete() {
        boolean z;
        synchronized (this.f14905b) {
            z = this.f14908e == AbstractC3891d.EnumC3892a.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f14905b) {
            z = this.f14908e == AbstractC3891d.EnumC3892a.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3891d
    /* renamed from: j */
    public boolean mo13666j(AbstractC3890c abstractC3890c) {
        boolean z;
        synchronized (this.f14905b) {
            z = m17309k() && abstractC3890c.equals(this.f14906c) && this.f14908e != AbstractC3891d.EnumC3892a.PAUSED;
        }
        return z;
    }

    /* renamed from: n */
    public void mo13674n(AbstractC3890c abstractC3890c, AbstractC3890c abstractC3890c2) {
        this.f14906c = abstractC3890c;
        this.f14907d = abstractC3890c2;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public void pause() {
        synchronized (this.f14905b) {
            if (!this.f14909f.isComplete()) {
                this.f14909f = AbstractC3891d.EnumC3892a.PAUSED;
                this.f14907d.pause();
            }
            if (!this.f14908e.isComplete()) {
                this.f14908e = AbstractC3891d.EnumC3892a.PAUSED;
                this.f14906c.pause();
            }
        }
    }
}
