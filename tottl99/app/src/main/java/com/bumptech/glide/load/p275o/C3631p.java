package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.p296t.C3938j;

/* renamed from: com.bumptech.glide.load.o.p */
/* loaded from: classes.dex */
public class C3631p<Z> implements AbstractC3640v<Z> {

    /* renamed from: a */
    private final boolean f14353a;

    /* renamed from: b */
    private final boolean f14354b;

    /* renamed from: c */
    private final AbstractC3640v<Z> f14355c;

    /* renamed from: d */
    private final AbstractC3632a f14356d;

    /* renamed from: e */
    private final AbstractC3519g f14357e;

    /* renamed from: f */
    private int f14358f;

    /* renamed from: g */
    private boolean f14359g;

    /* renamed from: com.bumptech.glide.load.o.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC3632a {
        /* renamed from: d */
        void mo13187d(AbstractC3519g abstractC3519g, C3631p<?> c3631p);
    }

    public C3631p(AbstractC3640v<Z> abstractC3640v, boolean z, boolean z2, AbstractC3519g abstractC3519g, AbstractC3632a abstractC3632a) {
        this.f14355c = (AbstractC3640v) C3938j.m17439d(abstractC3640v);
        this.f14353a = z;
        this.f14354b = z2;
        this.f14357e = abstractC3519g;
        this.f14356d = (AbstractC3632a) C3938j.m17439d(abstractC3632a);
    }

    /* renamed from: a */
    public synchronized void mo13223a() {
        if (this.f14359g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f14358f++;
    }

    /* renamed from: b */
    public AbstractC3640v<Z> mo13224b() {
        return this.f14355c;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: c */
    public Class<Z> mo6930c() {
        return this.f14355c.mo6930c();
    }

    /* renamed from: d */
    public boolean mo13225d() {
        return this.f14353a;
    }

    /* renamed from: e */
    public void mo13226e() {
        boolean z;
        synchronized (this) {
            int i = this.f14358f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f14358f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f14356d.mo13187d(this.f14357e, this);
        }
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public Z get() {
        return this.f14355c.get();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public int getSize() {
        return this.f14355c.getSize();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public synchronized void recycle() {
        if (this.f14358f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f14359g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f14359g = true;
        if (this.f14354b) {
            this.f14355c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f14353a + ", listener=" + this.f14356d + ", key=" + this.f14357e + ", acquired=" + this.f14358f + ", isRecycled=" + this.f14359g + ", resource=" + this.f14355c + '}';
    }
}
