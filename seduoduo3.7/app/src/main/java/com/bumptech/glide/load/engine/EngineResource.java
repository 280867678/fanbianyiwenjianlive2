package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
public class EngineResource<Z> implements Resource<Z> {

    /* renamed from: a */
    public final boolean f11627a;

    /* renamed from: b */
    public final boolean f11628b;

    /* renamed from: c */
    public final Resource<Z> f11629c;

    /* renamed from: d */
    public final ResourceListener f11630d;

    /* renamed from: e */
    public final Key f11631e;

    /* renamed from: f */
    public int f11632f;

    /* renamed from: g */
    public boolean f11633g;

    /* loaded from: classes.dex */
    interface ResourceListener {
        /* renamed from: a */
        void mo32853a(Key key, EngineResource<?> engineResource);
    }

    public EngineResource(Resource<Z> resource, boolean z, boolean z2, Key key, ResourceListener resourceListener) {
        Preconditions.m32081a(resource);
        this.f11629c = resource;
        this.f11627a = z;
        this.f11628b = z2;
        this.f11631e = key;
        Preconditions.m32081a(resourceListener);
        this.f11630d = resourceListener;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: a */
    public synchronized void mo32404a() {
        if (this.f11632f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f11633g) {
            this.f11633g = true;
            if (this.f11628b) {
                this.f11629c.mo32404a();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: b */
    public Class<Z> mo32403b() {
        return this.f11629c.mo32403b();
    }

    /* renamed from: c */
    public synchronized void m32857c() {
        if (!this.f11633g) {
            this.f11632f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    /* renamed from: d */
    public Resource<Z> m32856d() {
        return this.f11629c;
    }

    /* renamed from: e */
    public boolean m32855e() {
        return this.f11627a;
    }

    /* renamed from: f */
    public void m32854f() {
        boolean z;
        synchronized (this) {
            if (this.f11632f > 0) {
                z = true;
                int i = this.f11632f - 1;
                this.f11632f = i;
                if (i != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.f11630d.mo32853a(this.f11631e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    public Z get() {
        return this.f11629c.get();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return this.f11629c.getSize();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f11627a + ", listener=" + this.f11630d + ", key=" + this.f11631e + ", acquired=" + this.f11632f + ", isRecycled=" + this.f11633g + ", resource=" + this.f11629c + '}';
    }
}
