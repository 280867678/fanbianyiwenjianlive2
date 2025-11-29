package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;

/* loaded from: classes.dex */
public final class LockedResource<Z> implements Resource<Z>, FactoryPools.Poolable {

    /* renamed from: a */
    public static final Pools.Pool<LockedResource<?>> f11649a = FactoryPools.m32045a(20, new FactoryPools.Factory<LockedResource<?>>() { // from class: com.bumptech.glide.load.engine.LockedResource.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        /* renamed from: a */
        public LockedResource<?> mo32040a() {
            return new LockedResource<>();
        }
    });

    /* renamed from: b */
    public final StateVerifier f11650b = StateVerifier.m32031a();

    /* renamed from: c */
    public Resource<Z> f11651c;

    /* renamed from: d */
    public boolean f11652d;

    /* renamed from: e */
    public boolean f11653e;

    @NonNull
    /* renamed from: b */
    public static <Z> LockedResource<Z> m32833b(Resource<Z> resource) {
        LockedResource<?> a = f11649a.mo32039a();
        Preconditions.m32081a(a);
        LockedResource<Z> lockedResource = (LockedResource<Z>) a;
        lockedResource.m32834a(resource);
        return lockedResource;
    }

    /* renamed from: a */
    public final void m32834a(Resource<Z> resource) {
        this.f11653e = false;
        this.f11652d = true;
        this.f11651c = resource;
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    @NonNull
    /* renamed from: c */
    public StateVerifier mo32037c() {
        return this.f11650b;
    }

    /* renamed from: d */
    public final void m32832d() {
        this.f11651c = null;
        f11649a.mo32038a(this);
    }

    /* renamed from: e */
    public synchronized void m32831e() {
        this.f11650b.mo32029b();
        if (this.f11652d) {
            this.f11652d = false;
            if (this.f11653e) {
                mo32404a();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    public Z get() {
        return this.f11651c.get();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return this.f11651c.getSize();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: b */
    public Class<Z> mo32403b() {
        return this.f11651c.mo32403b();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: a */
    public synchronized void mo32404a() {
        this.f11650b.mo32029b();
        this.f11653e = true;
        if (!this.f11652d) {
            this.f11651c.mo32404a();
            m32832d();
        }
    }
}
