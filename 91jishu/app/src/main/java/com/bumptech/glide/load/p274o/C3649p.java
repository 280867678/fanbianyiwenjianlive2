package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.p295t.C3956j;

/* renamed from: com.bumptech.glide.load.o.p */
/* loaded from: classes.dex */
public class C3649p<Z> implements AbstractC3658v<Z> {

    /* renamed from: a */
    private final boolean f14359a;

    /* renamed from: b */
    private final boolean f14360b;

    /* renamed from: c */
    private final AbstractC3658v<Z> f14361c;

    /* renamed from: d */
    private final AbstractC3650a f14362d;

    /* renamed from: e */
    private final AbstractC3537g f14363e;

    /* renamed from: f */
    private int f14364f;

    /* renamed from: g */
    private boolean f14365g;

    /* renamed from: com.bumptech.glide.load.o.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC3650a {
        /* renamed from: d */
        void mo13679d(AbstractC3537g abstractC3537g, C3649p<?> c3649p);
    }

    public C3649p(AbstractC3658v<Z> abstractC3658v, boolean z, boolean z2, AbstractC3537g abstractC3537g, AbstractC3650a abstractC3650a) {
        this.f14361c = (AbstractC3658v) C3956j.m12961d(abstractC3658v);
        this.f14359a = z;
        this.f14360b = z2;
        this.f14363e = abstractC3537g;
        this.f14362d = (AbstractC3650a) C3956j.m12961d(abstractC3650a);
    }

    /* renamed from: a */
    public synchronized void m13683a() {
        if (this.f14365g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f14364f++;
    }

    /* renamed from: b */
    public AbstractC3658v<Z> m13682b() {
        return this.f14361c;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: c */
    public Class<Z> mo13369c() {
        return this.f14361c.mo13369c();
    }

    /* renamed from: d */
    public boolean m13681d() {
        return this.f14359a;
    }

    /* renamed from: e */
    public void m13680e() {
        boolean z;
        synchronized (this) {
            int i = this.f14364f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f14364f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f14362d.mo13679d(this.f14363e, this);
        }
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public Z get() {
        return this.f14361c.get();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public int getSize() {
        return this.f14361c.getSize();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public synchronized void recycle() {
        if (this.f14364f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f14365g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f14365g = true;
        if (this.f14360b) {
            this.f14361c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f14359a + ", listener=" + this.f14362d + ", key=" + this.f14363e + ", acquired=" + this.f14364f + ", isRecycled=" + this.f14365g + ", resource=" + this.f14361c + '}';
    }
}
