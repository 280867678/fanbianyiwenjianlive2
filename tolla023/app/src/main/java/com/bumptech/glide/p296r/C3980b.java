package com.bumptech.glide.p296r;

import com.bumptech.glide.p296r.AbstractC3982d;

/* renamed from: com.bumptech.glide.r.b */
/* loaded from: classes.dex */
public final class C3980b implements AbstractC3982d, AbstractC3981c {

    /* renamed from: a */
    private final Object f15047a;

    /* renamed from: b */
    private final AbstractC3982d f15048b;

    /* renamed from: c */
    private volatile AbstractC3981c f15049c;

    /* renamed from: d */
    private volatile AbstractC3981c f15050d;

    /* renamed from: e */
    private AbstractC3982d.EnumC3983a f15051e;

    /* renamed from: f */
    private AbstractC3982d.EnumC3983a f15052f;

    public C3980b(Object obj, AbstractC3982d abstractC3982d) {
        AbstractC3982d.EnumC3983a enumC3983a = AbstractC3982d.EnumC3983a.CLEARED;
        this.f15051e = enumC3983a;
        this.f15052f = enumC3983a;
        this.f15047a = obj;
        this.f15048b = abstractC3982d;
    }

    /* renamed from: k */
    private boolean m14001k(AbstractC3981c abstractC3981c) {
        return abstractC3981c.equals(this.f15049c) || (this.f15051e == AbstractC3982d.EnumC3983a.FAILED && abstractC3981c.equals(this.f15050d));
    }

    /* renamed from: l */
    private boolean m14000l() {
        AbstractC3982d abstractC3982d = this.f15048b;
        return abstractC3982d == null || abstractC3982d.mo13960j(this);
    }

    /* renamed from: m */
    private boolean m13999m() {
        AbstractC3982d abstractC3982d = this.f15048b;
        return abstractC3982d == null || abstractC3982d.mo13965e(this);
    }

    /* renamed from: n */
    private boolean m13998n() {
        AbstractC3982d abstractC3982d = this.f15048b;
        return abstractC3982d == null || abstractC3982d.mo13963g(this);
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: a */
    public void mo13969a(AbstractC3981c abstractC3981c) {
        synchronized (this.f15047a) {
            if (abstractC3981c.equals(this.f15050d)) {
                this.f15052f = AbstractC3982d.EnumC3983a.FAILED;
                AbstractC3982d abstractC3982d = this.f15048b;
                if (abstractC3982d != null) {
                    abstractC3982d.mo13969a(this);
                }
                return;
            }
            this.f15051e = AbstractC3982d.EnumC3983a.FAILED;
            AbstractC3982d.EnumC3983a enumC3983a = this.f15052f;
            AbstractC3982d.EnumC3983a enumC3983a2 = AbstractC3982d.EnumC3983a.RUNNING;
            if (enumC3983a != enumC3983a2) {
                this.f15052f = enumC3983a2;
                this.f15050d.mo13962h();
            }
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d, com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: b */
    public boolean mo13968b() {
        boolean z;
        synchronized (this.f15047a) {
            if (!this.f15049c.mo13968b() && !this.f15050d.mo13968b()) {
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
        synchronized (this.f15047a) {
            AbstractC3982d abstractC3982d = this.f15048b;
            mo13967c = abstractC3982d != null ? abstractC3982d.mo13967c() : this;
        }
        return mo13967c;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public void clear() {
        synchronized (this.f15047a) {
            AbstractC3982d.EnumC3983a enumC3983a = AbstractC3982d.EnumC3983a.CLEARED;
            this.f15051e = enumC3983a;
            this.f15049c.clear();
            if (this.f15052f != enumC3983a) {
                this.f15052f = enumC3983a;
                this.f15050d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: d */
    public boolean mo13966d(AbstractC3981c abstractC3981c) {
        if (abstractC3981c instanceof C3980b) {
            C3980b c3980b = (C3980b) abstractC3981c;
            return this.f15049c.mo13966d(c3980b.f15049c) && this.f15050d.mo13966d(c3980b.f15050d);
        }
        return false;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: e */
    public boolean mo13965e(AbstractC3981c abstractC3981c) {
        boolean z;
        synchronized (this.f15047a) {
            z = m13999m() && m14001k(abstractC3981c);
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: f */
    public boolean mo13964f() {
        boolean z;
        synchronized (this.f15047a) {
            AbstractC3982d.EnumC3983a enumC3983a = this.f15051e;
            AbstractC3982d.EnumC3983a enumC3983a2 = AbstractC3982d.EnumC3983a.CLEARED;
            z = enumC3983a == enumC3983a2 && this.f15052f == enumC3983a2;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: g */
    public boolean mo13963g(AbstractC3981c abstractC3981c) {
        boolean z;
        synchronized (this.f15047a) {
            z = m13998n() && m14001k(abstractC3981c);
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: h */
    public void mo13962h() {
        synchronized (this.f15047a) {
            AbstractC3982d.EnumC3983a enumC3983a = this.f15051e;
            AbstractC3982d.EnumC3983a enumC3983a2 = AbstractC3982d.EnumC3983a.RUNNING;
            if (enumC3983a != enumC3983a2) {
                this.f15051e = enumC3983a2;
                this.f15049c.mo13962h();
            }
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: i */
    public void mo13961i(AbstractC3981c abstractC3981c) {
        synchronized (this.f15047a) {
            if (abstractC3981c.equals(this.f15049c)) {
                this.f15051e = AbstractC3982d.EnumC3983a.SUCCESS;
            } else if (abstractC3981c.equals(this.f15050d)) {
                this.f15052f = AbstractC3982d.EnumC3983a.SUCCESS;
            }
            AbstractC3982d abstractC3982d = this.f15048b;
            if (abstractC3982d != null) {
                abstractC3982d.mo13961i(this);
            }
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public boolean isComplete() {
        boolean z;
        synchronized (this.f15047a) {
            AbstractC3982d.EnumC3983a enumC3983a = this.f15051e;
            AbstractC3982d.EnumC3983a enumC3983a2 = AbstractC3982d.EnumC3983a.SUCCESS;
            if (enumC3983a != enumC3983a2 && this.f15052f != enumC3983a2) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f15047a) {
            AbstractC3982d.EnumC3983a enumC3983a = this.f15051e;
            AbstractC3982d.EnumC3983a enumC3983a2 = AbstractC3982d.EnumC3983a.RUNNING;
            if (enumC3983a != enumC3983a2 && this.f15052f != enumC3983a2) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3982d
    /* renamed from: j */
    public boolean mo13960j(AbstractC3981c abstractC3981c) {
        boolean z;
        synchronized (this.f15047a) {
            z = m14000l() && m14001k(abstractC3981c);
        }
        return z;
    }

    /* renamed from: o */
    public void m13997o(AbstractC3981c abstractC3981c, AbstractC3981c abstractC3981c2) {
        this.f15049c = abstractC3981c;
        this.f15050d = abstractC3981c2;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public void pause() {
        synchronized (this.f15047a) {
            AbstractC3982d.EnumC3983a enumC3983a = this.f15051e;
            AbstractC3982d.EnumC3983a enumC3983a2 = AbstractC3982d.EnumC3983a.RUNNING;
            if (enumC3983a == enumC3983a2) {
                this.f15051e = AbstractC3982d.EnumC3983a.PAUSED;
                this.f15049c.pause();
            }
            if (this.f15052f == enumC3983a2) {
                this.f15052f = AbstractC3982d.EnumC3983a.PAUSED;
                this.f15050d.pause();
            }
        }
    }
}
