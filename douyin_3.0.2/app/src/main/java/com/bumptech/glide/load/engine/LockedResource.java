package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.p029h.C0414h;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.p150a.FactoryPools;
import com.bumptech.glide.util.p150a.StateVerifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.engine.t */
/* loaded from: classes.dex */
public final class LockedResource<Z> implements Resource<Z>, FactoryPools.AbstractC1987c {

    /* renamed from: a */
    private static final C0414h.AbstractC0415a<LockedResource<?>> f12041a = FactoryPools.m24240b(20, new FactoryPools.AbstractC1985a<LockedResource<?>>() { // from class: com.bumptech.glide.load.engine.t.1
        /* renamed from: a */
        public LockedResource<?> mo24237b() {
            return new LockedResource<>();
        }
    });

    /* renamed from: b */
    private final StateVerifier f12042b = StateVerifier.m24226a();

    /* renamed from: c */
    private Resource<Z> f12043c;

    /* renamed from: d */
    private boolean f12044d;

    /* renamed from: e */
    private boolean f12045e;

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public static <Z> LockedResource<Z> m24811a(Resource<Z> uVar) {
        LockedResource<Z> tVar = (LockedResource) C1995k.m24189a(f12041a.mo24236a());
        tVar.m24809b(uVar);
        return tVar;
    }

    LockedResource() {
    }

    /* renamed from: b */
    private void m24809b(Resource<Z> uVar) {
        this.f12045e = false;
        this.f12044d = true;
        this.f12043c = uVar;
    }

    /* renamed from: b */
    private void m24810b() {
        this.f12043c = null;
        f12041a.mo24235a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m24812a() {
        this.f12042b.mo24224b();
        if (this.f12044d) {
            this.f12044d = false;
            if (this.f12045e) {
                mo24566f();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<Z> mo24568c() {
        return this.f12043c.mo24568c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: d */
    public Z mo24617d() {
        return this.f12043c.mo24617d();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo24567e() {
        return this.f12043c.mo24567e();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public synchronized void mo24566f() {
        this.f12042b.mo24224b();
        this.f12045e = true;
        if (!this.f12044d) {
            this.f12043c.mo24566f();
            m24810b();
        }
    }

    @Override // com.bumptech.glide.util.p150a.FactoryPools.AbstractC1987c
    @NonNull
    /* renamed from: e_ */
    public StateVerifier mo24234e_() {
        return this.f12042b;
    }
}
