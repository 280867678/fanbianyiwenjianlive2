package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.load.engine.p */
/* loaded from: classes.dex */
class EngineResource<Z> implements Resource<Z> {

    /* renamed from: a */
    private final boolean f13772a;

    /* renamed from: b */
    private final boolean f13773b;

    /* renamed from: c */
    private final Resource<Z> f13774c;

    /* renamed from: d */
    private final AbstractC2197a f13775d;

    /* renamed from: e */
    private final AbstractC2119c f13776e;

    /* renamed from: f */
    private int f13777f;

    /* renamed from: g */
    private boolean f13778g;

    /* compiled from: EngineResource.java */
    /* renamed from: com.bumptech.glide.load.engine.p$a */
    /* loaded from: classes.dex */
    interface AbstractC2197a {
        /* renamed from: a */
        void mo27954a(AbstractC2119c cVar, EngineResource<?> pVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineResource(Resource<Z> uVar, boolean z, boolean z2, AbstractC2119c cVar, AbstractC2197a aVar) {
        this.f13774c = (Resource) C2280k.m27322a(uVar);
        this.f13772a = z;
        this.f13773b = z2;
        this.f13776e = cVar;
        this.f13775d = (AbstractC2197a) C2280k.m27322a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Resource<Z> m27958a() {
        return this.f13774c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m27957b() {
        return this.f13772a;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<Z> mo27701c() {
        return this.f13774c.mo27701c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: d */
    public Z mo27750d() {
        return this.f13774c.mo27750d();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo27700e() {
        return this.f13774c.mo27700e();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public synchronized void mo27699f() {
        if (this.f13777f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f13778g) {
            this.f13778g = true;
            if (this.f13773b) {
                this.f13774c.mo27699f();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public synchronized void m27956g() {
        if (!this.f13778g) {
            this.f13777f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m27955h() {
        boolean z;
        synchronized (this) {
            if (this.f13777f > 0) {
                z = true;
                int i = this.f13777f - 1;
                this.f13777f = i;
                if (i != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.f13775d.mo27954a(this.f13776e, this);
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f13772a + ", listener=" + this.f13775d + ", key=" + this.f13776e + ", acquired=" + this.f13777f + ", isRecycled=" + this.f13778g + ", resource=" + this.f13774c + '}';
    }
}
