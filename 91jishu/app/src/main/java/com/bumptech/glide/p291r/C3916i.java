package com.bumptech.glide.p291r;

import com.bumptech.glide.p291r.AbstractC3909d;

/* renamed from: com.bumptech.glide.r.i */
/* loaded from: classes.dex */
public class C3916i implements AbstractC3909d, AbstractC3908c {

    /* renamed from: a */
    private final AbstractC3909d f14910a;

    /* renamed from: b */
    private final Object f14911b;

    /* renamed from: c */
    private volatile AbstractC3908c f14912c;

    /* renamed from: d */
    private volatile AbstractC3908c f14913d;

    /* renamed from: e */
    private AbstractC3909d.EnumC3910a f14914e;

    /* renamed from: f */
    private AbstractC3909d.EnumC3910a f14915f;

    /* renamed from: g */
    private boolean f14916g;

    public C3916i(Object obj, AbstractC3909d abstractC3909d) {
        AbstractC3909d.EnumC3910a enumC3910a = AbstractC3909d.EnumC3910a.CLEARED;
        this.f14914e = enumC3910a;
        this.f14915f = enumC3910a;
        this.f14911b = obj;
        this.f14910a = abstractC3909d;
    }

    /* renamed from: k */
    private boolean m13048k() {
        AbstractC3909d abstractC3909d = this.f14910a;
        return abstractC3909d == null || abstractC3909d.mo13049j(this);
    }

    /* renamed from: l */
    private boolean m13047l() {
        AbstractC3909d abstractC3909d = this.f14910a;
        return abstractC3909d == null || abstractC3909d.mo13054e(this);
    }

    /* renamed from: m */
    private boolean m13046m() {
        AbstractC3909d abstractC3909d = this.f14910a;
        return abstractC3909d == null || abstractC3909d.mo13052g(this);
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: a */
    public void mo13058a(AbstractC3908c abstractC3908c) {
        synchronized (this.f14911b) {
            if (!abstractC3908c.equals(this.f14912c)) {
                this.f14915f = AbstractC3909d.EnumC3910a.FAILED;
                return;
            }
            this.f14914e = AbstractC3909d.EnumC3910a.FAILED;
            AbstractC3909d abstractC3909d = this.f14910a;
            if (abstractC3909d != null) {
                abstractC3909d.mo13058a(this);
            }
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d, com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: b */
    public boolean mo13057b() {
        boolean z;
        synchronized (this.f14911b) {
            if (!this.f14913d.mo13057b() && !this.f14912c.mo13057b()) {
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
        synchronized (this.f14911b) {
            AbstractC3909d abstractC3909d = this.f14910a;
            mo13056c = abstractC3909d != null ? abstractC3909d.mo13056c() : this;
        }
        return mo13056c;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public void clear() {
        synchronized (this.f14911b) {
            this.f14916g = false;
            AbstractC3909d.EnumC3910a enumC3910a = AbstractC3909d.EnumC3910a.CLEARED;
            this.f14914e = enumC3910a;
            this.f14915f = enumC3910a;
            this.f14913d.clear();
            this.f14912c.clear();
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: d */
    public boolean mo13055d(AbstractC3908c abstractC3908c) {
        if (abstractC3908c instanceof C3916i) {
            C3916i c3916i = (C3916i) abstractC3908c;
            if (this.f14912c == null) {
                if (c3916i.f14912c != null) {
                    return false;
                }
            } else if (!this.f14912c.mo13055d(c3916i.f14912c)) {
                return false;
            }
            if (this.f14913d == null) {
                if (c3916i.f14913d != null) {
                    return false;
                }
            } else if (!this.f14913d.mo13055d(c3916i.f14913d)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: e */
    public boolean mo13054e(AbstractC3908c abstractC3908c) {
        boolean z;
        synchronized (this.f14911b) {
            z = m13047l() && abstractC3908c.equals(this.f14912c) && !mo13057b();
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: f */
    public boolean mo13053f() {
        boolean z;
        synchronized (this.f14911b) {
            z = this.f14914e == AbstractC3909d.EnumC3910a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: g */
    public boolean mo13052g(AbstractC3908c abstractC3908c) {
        boolean z;
        synchronized (this.f14911b) {
            z = m13046m() && (abstractC3908c.equals(this.f14912c) || this.f14914e != AbstractC3909d.EnumC3910a.SUCCESS);
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: h */
    public void mo13051h() {
        synchronized (this.f14911b) {
            this.f14916g = true;
            if (this.f14914e != AbstractC3909d.EnumC3910a.SUCCESS) {
                AbstractC3909d.EnumC3910a enumC3910a = this.f14915f;
                AbstractC3909d.EnumC3910a enumC3910a2 = AbstractC3909d.EnumC3910a.RUNNING;
                if (enumC3910a != enumC3910a2) {
                    this.f14915f = enumC3910a2;
                    this.f14913d.mo13051h();
                }
            }
            if (this.f14916g) {
                AbstractC3909d.EnumC3910a enumC3910a3 = this.f14914e;
                AbstractC3909d.EnumC3910a enumC3910a4 = AbstractC3909d.EnumC3910a.RUNNING;
                if (enumC3910a3 != enumC3910a4) {
                    this.f14914e = enumC3910a4;
                    this.f14912c.mo13051h();
                }
            }
            this.f14916g = false;
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: i */
    public void mo13050i(AbstractC3908c abstractC3908c) {
        synchronized (this.f14911b) {
            if (abstractC3908c.equals(this.f14913d)) {
                this.f14915f = AbstractC3909d.EnumC3910a.SUCCESS;
                return;
            }
            this.f14914e = AbstractC3909d.EnumC3910a.SUCCESS;
            AbstractC3909d abstractC3909d = this.f14910a;
            if (abstractC3909d != null) {
                abstractC3909d.mo13050i(this);
            }
            if (!this.f14915f.isComplete()) {
                this.f14913d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public boolean isComplete() {
        boolean z;
        synchronized (this.f14911b) {
            z = this.f14914e == AbstractC3909d.EnumC3910a.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f14911b) {
            z = this.f14914e == AbstractC3909d.EnumC3910a.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3909d
    /* renamed from: j */
    public boolean mo13049j(AbstractC3908c abstractC3908c) {
        boolean z;
        synchronized (this.f14911b) {
            z = m13048k() && abstractC3908c.equals(this.f14912c) && this.f14914e != AbstractC3909d.EnumC3910a.PAUSED;
        }
        return z;
    }

    /* renamed from: n */
    public void m13045n(AbstractC3908c abstractC3908c, AbstractC3908c abstractC3908c2) {
        this.f14912c = abstractC3908c;
        this.f14913d = abstractC3908c2;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public void pause() {
        synchronized (this.f14911b) {
            if (!this.f14915f.isComplete()) {
                this.f14915f = AbstractC3909d.EnumC3910a.PAUSED;
                this.f14913d.pause();
            }
            if (!this.f14914e.isComplete()) {
                this.f14914e = AbstractC3909d.EnumC3910a.PAUSED;
                this.f14912c.pause();
            }
        }
    }
}
