package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.load.engine.p */
/* loaded from: classes.dex */
class EngineResource<Z> implements Resource<Z> {

    /* renamed from: a */
    private final boolean f12028a;

    /* renamed from: b */
    private final boolean f12029b;

    /* renamed from: c */
    private final Resource<Z> f12030c;

    /* renamed from: d */
    private final AbstractC1912a f12031d;

    /* renamed from: e */
    private final Key f12032e;

    /* renamed from: f */
    private int f12033f;

    /* renamed from: g */
    private boolean f12034g;

    /* compiled from: EngineResource.java */
    /* renamed from: com.bumptech.glide.load.engine.p$a */
    /* loaded from: classes.dex */
    interface AbstractC1912a {
        /* renamed from: a */
        void mo24821a(Key cVar, EngineResource<?> pVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineResource(Resource<Z> uVar, boolean z, boolean z2, Key cVar, AbstractC1912a aVar) {
        this.f12030c = (Resource) C1995k.m24189a(uVar);
        this.f12028a = z;
        this.f12029b = z2;
        this.f12032e = cVar;
        this.f12031d = (AbstractC1912a) C1995k.m24189a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Resource<Z> m24825a() {
        return this.f12030c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m24824b() {
        return this.f12028a;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<Z> mo24568c() {
        return this.f12030c.mo24568c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: d */
    public Z mo24617d() {
        return this.f12030c.mo24617d();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo24567e() {
        return this.f12030c.mo24567e();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public synchronized void mo24566f() {
        if (this.f12033f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f12034g) {
            this.f12034g = true;
            if (this.f12029b) {
                this.f12030c.mo24566f();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public synchronized void m24823g() {
        if (!this.f12034g) {
            this.f12033f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m24822h() {
        boolean z;
        synchronized (this) {
            if (this.f12033f > 0) {
                z = true;
                int i = this.f12033f - 1;
                this.f12033f = i;
                if (i != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.f12031d.mo24821a(this.f12032e, this);
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f12028a + ", listener=" + this.f12031d + ", key=" + this.f12032e + ", acquired=" + this.f12033f + ", isRecycled=" + this.f12034g + ", resource=" + this.f12030c + '}';
    }
}
