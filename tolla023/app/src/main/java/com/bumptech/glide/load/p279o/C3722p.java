package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.p300t.C4029j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.p */
/* loaded from: classes.dex */
public class C3722p<Z> implements AbstractC3731v<Z> {

    /* renamed from: a */
    private final boolean f14532a;

    /* renamed from: b */
    private final boolean f14533b;

    /* renamed from: c */
    private final AbstractC3731v<Z> f14534c;

    /* renamed from: d */
    private final AbstractC3723a f14535d;

    /* renamed from: e */
    private final AbstractC3610g f14536e;

    /* renamed from: f */
    private int f14537f;

    /* renamed from: g */
    private boolean f14538g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC3723a {
        /* renamed from: d */
        void mo14590d(AbstractC3610g abstractC3610g, C3722p<?> c3722p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3722p(AbstractC3731v<Z> abstractC3731v, boolean z, boolean z2, AbstractC3610g abstractC3610g, AbstractC3723a abstractC3723a) {
        this.f14534c = (AbstractC3731v) C4029j.m13872d(abstractC3731v);
        this.f14532a = z;
        this.f14533b = z2;
        this.f14536e = abstractC3610g;
        this.f14535d = (AbstractC3723a) C4029j.m13872d(abstractC3723a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m14594a() {
        if (this.f14538g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f14537f++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public AbstractC3731v<Z> m14593b() {
        return this.f14534c;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: c */
    public Class<Z> mo14280c() {
        return this.f14534c.mo14280c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m14592d() {
        return this.f14532a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m14591e() {
        boolean z;
        synchronized (this) {
            int i = this.f14537f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f14537f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f14535d.mo14590d(this.f14536e, this);
        }
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public Z get() {
        return this.f14534c.get();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public int getSize() {
        return this.f14534c.getSize();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public synchronized void recycle() {
        if (this.f14537f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f14538g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f14538g = true;
        if (this.f14533b) {
            this.f14534c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f14532a + ", listener=" + this.f14535d + ", key=" + this.f14536e + ", acquired=" + this.f14537f + ", isRecycled=" + this.f14538g + ", resource=" + this.f14534c + '}';
    }
}
