package com.bumptech.glide.load.p245b;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.p241g.C2725j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.p */
/* loaded from: classes.dex */
public class EngineResource<Z> implements Resource<Z> {

    /* renamed from: a */
    private final boolean f14030a;

    /* renamed from: b */
    private final boolean f14031b;

    /* renamed from: c */
    private final Resource<Z> f14032c;

    /* renamed from: d */
    private AbstractC2806a f14033d;

    /* renamed from: e */
    private Key f14034e;

    /* renamed from: f */
    private int f14035f;

    /* renamed from: g */
    private boolean f14036g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineResource.java */
    /* renamed from: com.bumptech.glide.load.b.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC2806a {
        /* renamed from: a */
        void mo10830a(Key gVar, EngineResource<?> pVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineResource(Resource<Z> vVar, boolean z, boolean z2) {
        this.f14032c = (Resource) C2725j.m11214a(vVar);
        this.f14030a = z;
        this.f14031b = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m10834a(Key gVar, AbstractC2806a aVar) {
        this.f14034e = gVar;
        this.f14033d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Resource<Z> m10835a() {
        return this.f14032c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m10833b() {
        return this.f14030a;
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: c */
    public Class<Z> mo10529c() {
        return this.f14032c.mo10529c();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: d */
    public Z mo10575d() {
        return this.f14032c.mo10575d();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: e */
    public int mo10528e() {
        return this.f14032c.mo10528e();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: f */
    public synchronized void mo10527f() {
        if (this.f14035f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f14036g) {
            this.f14036g = true;
            if (this.f14031b) {
                this.f14032c.mo10527f();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public synchronized void m10832g() {
        if (!this.f14036g) {
            this.f14035f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m10831h() {
        synchronized (this.f14033d) {
            synchronized (this) {
                if (this.f14035f > 0) {
                    int i = this.f14035f - 1;
                    this.f14035f = i;
                    if (i == 0) {
                        this.f14033d.mo10830a(this.f14034e, this);
                    }
                } else {
                    throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
                }
            }
        }
    }

    public synchronized String toString() {
        return "EngineResource{isCacheable=" + this.f14030a + ", listener=" + this.f14033d + ", key=" + this.f14034e + ", acquired=" + this.f14035f + ", isRecycled=" + this.f14036g + ", resource=" + this.f14032c + '}';
    }
}
