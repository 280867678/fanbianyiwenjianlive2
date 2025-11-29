package com.bumptech.glide.p296r;

import com.bumptech.glide.p296r.AbstractC3982d;

/* renamed from: com.bumptech.glide.r.i */
/* loaded from: classes.dex */
public class C3989i implements AbstractC3982d, AbstractC3981c {

    /* renamed from: a */
    private final AbstractC3982d f15083a;

    /* renamed from: b */
    private final Object f15084b;

    /* renamed from: c */
    private volatile AbstractC3981c f15085c;

    /* renamed from: d */
    private volatile AbstractC3981c f15086d;

    /* renamed from: e */
    private AbstractC3982d.EnumC3983a f15087e;

    /* renamed from: f */
    private AbstractC3982d.EnumC3983a f15088f;

    /* renamed from: g */
    private boolean f15089g;

    public C3989i(Object obj, AbstractC3982d abstractC3982d) {
        AbstractC3982d.EnumC3983a enumC3983a = AbstractC3982d.EnumC3983a.CLEARED;
        this.f15087e = enumC3983a;
        this.f15088f = enumC3983a;
        this.f15084b = obj;
        this.f15083a = abstractC3982d;
    }

    /* renamed from: k */
    private boolean m13959k() {
        AbstractC3982d abstractC3982d = this.f15083a;
        return abstractC3982d == null || abstractC3982d.mo13960j(this);
    }

    /* renamed from: l */
    private boolean m13958l() {
        AbstractC3982d abstractC3982d = this.f15083a;
        return abstractC3982d == null || abstractC3982d.mo13965e(this);
    }

    /* renamed from: m */
    private boolean m13957m() {
        AbstractC3982d abstractC3982d = this.f15083a;
        return abstractC3982d == null || abstractC3982d.mo13963g(this);
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: a */
    public void mo13969a(AbstractC3981c abstractC3981c) {
        synchronized (this.f15084b) {
            if (!abstractC3981c.equals(this.f15085c)) {
                this.f15088f = AbstractC3982d.EnumC3983a.FAILED;
                return;
            }
            this.f15087e = AbstractC3982d.EnumC3983a.FAILED;
            AbstractC3982d abstractC3982d = this.f15083a;
            if (abstractC3982d != null) {
                abstractC3982d.mo13969a(this);
            }
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d, com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: b */
    public boolean mo13968b() {
        boolean z;
        synchronized (this.f15084b) {
            if (!this.f15086d.mo13968b() && !this.f15085c.mo13968b()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: c */
    public AbstractC3982d mo13967c() {
        AbstractC3982d mo13967c;
        synchronized (this.f15084b) {
            AbstractC3982d abstractC3982d = this.f15083a;
            mo13967c = abstractC3982d != null ? abstractC3982d.mo13967c() : this;
        }
        return mo13967c;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public void clear() {
        synchronized (this.f15084b) {
            this.f15089g = false;
            AbstractC3982d.EnumC3983a enumC3983a = AbstractC3982d.EnumC3983a.CLEARED;
            this.f15087e = enumC3983a;
            this.f15088f = enumC3983a;
            this.f15086d.clear();
            this.f15085c.clear();
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: d */
    public boolean mo13966d(AbstractC3981c abstractC3981c) {
        if (abstractC3981c instanceof C3989i) {
            C3989i c3989i = (C3989i) abstractC3981c;
            if (this.f15085c == null) {
                if (c3989i.f15085c != null) {
                    return false;
                }
            } else if (!this.f15085c.mo13966d(c3989i.f15085c)) {
                return false;
            }
            if (this.f15086d == null) {
                if (c3989i.f15086d != null) {
                    return false;
                }
            } else if (!this.f15086d.mo13966d(c3989i.f15086d)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: e */
    public boolean mo13965e(AbstractC3981c abstractC3981c) {
        boolean z;
        synchronized (this.f15084b) {
            z = m13958l() && abstractC3981c.equals(this.f15085c) && !mo13968b();
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: f */
    public boolean mo13964f() {
        boolean z;
        synchronized (this.f15084b) {
            z = this.f15087e == AbstractC3982d.EnumC3983a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: g */
    public boolean mo13963g(AbstractC3981c abstractC3981c) {
        boolean z;
        synchronized (this.f15084b) {
            z = m13957m() && (abstractC3981c.equals(this.f15085c) || this.f15087e != AbstractC3982d.EnumC3983a.SUCCESS);
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: h */
    public void mo13962h() {
        synchronized (this.f15084b) {
            this.f15089g = true;
            if (this.f15087e != AbstractC3982d.EnumC3983a.SUCCESS) {
                AbstractC3982d.EnumC3983a enumC3983a = this.f15088f;
                AbstractC3982d.EnumC3983a enumC3983a2 = AbstractC3982d.EnumC3983a.RUNNING;
                if (enumC3983a != enumC3983a2) {
                    this.f15088f = enumC3983a2;
                    this.f15086d.mo13962h();
                }
            }
            if (this.f15089g) {
                AbstractC3982d.EnumC3983a enumC3983a3 = this.f15087e;
                AbstractC3982d.EnumC3983a enumC3983a4 = AbstractC3982d.EnumC3983a.RUNNING;
                if (enumC3983a3 != enumC3983a4) {
                    this.f15087e = enumC3983a4;
                    this.f15085c.mo13962h();
                }
            }
            this.f15089g = false;
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: i */
    public void mo13961i(AbstractC3981c abstractC3981c) {
        synchronized (this.f15084b) {
            if (abstractC3981c.equals(this.f15086d)) {
                this.f15088f = AbstractC3982d.EnumC3983a.SUCCESS;
                return;
            }
            this.f15087e = AbstractC3982d.EnumC3983a.SUCCESS;
            AbstractC3982d abstractC3982d = this.f15083a;
            if (abstractC3982d != null) {
                abstractC3982d.mo13961i(this);
            }
            if (!this.f15088f.isComplete()) {
                this.f15086d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public boolean isComplete() {
        boolean z;
        synchronized (this.f15084b) {
            z = this.f15087e == AbstractC3982d.EnumC3983a.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f15084b) {
            z = this.f15087e == AbstractC3982d.EnumC3983a.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: j */
    public boolean mo13960j(AbstractC3981c abstractC3981c) {
        boolean z;
        synchronized (this.f15084b) {
            z = m13959k() && abstractC3981c.equals(this.f15085c) && this.f15087e != AbstractC3982d.EnumC3983a.PAUSED;
        }
        return z;
    }

    /* renamed from: n */
    public void m13956n(AbstractC3981c abstractC3981c, AbstractC3981c abstractC3981c2) {
        this.f15085c = abstractC3981c;
        this.f15086d = abstractC3981c2;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public void pause() {
        synchronized (this.f15084b) {
            if (!this.f15088f.isComplete()) {
                this.f15088f = AbstractC3982d.EnumC3983a.PAUSED;
                this.f15086d.pause();
            }
            if (!this.f15087e.isComplete()) {
                this.f15087e = AbstractC3982d.EnumC3983a.PAUSED;
                this.f15085c.pause();
            }
        }
    }
}
