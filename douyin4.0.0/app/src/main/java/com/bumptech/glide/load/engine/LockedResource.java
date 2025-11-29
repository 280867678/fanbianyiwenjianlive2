package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.p032h.C0534h;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.p157a.FactoryPools;
import com.bumptech.glide.util.p157a.StateVerifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.engine.t */
/* loaded from: classes.dex */
public final class LockedResource<Z> implements Resource<Z>, FactoryPools.AbstractC2272c {

    /* renamed from: a */
    private static final C0534h.AbstractC0535a<LockedResource<?>> f13785a = FactoryPools.m27373b(20, new FactoryPools.AbstractC2270a<LockedResource<?>>() { // from class: com.bumptech.glide.load.engine.t.1
        /* renamed from: a */
        public LockedResource<?> mo27370b() {
            return new LockedResource<>();
        }
    });

    /* renamed from: b */
    private final StateVerifier f13786b = StateVerifier.m27359a();

    /* renamed from: c */
    private Resource<Z> f13787c;

    /* renamed from: d */
    private boolean f13788d;

    /* renamed from: e */
    private boolean f13789e;

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public static <Z> LockedResource<Z> m27944a(Resource<Z> uVar) {
        LockedResource<Z> tVar = (LockedResource) C2280k.m27322a(f13785a.mo27369a());
        tVar.m27942b(uVar);
        return tVar;
    }

    LockedResource() {
    }

    /* renamed from: b */
    private void m27942b(Resource<Z> uVar) {
        this.f13789e = false;
        this.f13788d = true;
        this.f13787c = uVar;
    }

    /* renamed from: b */
    private void m27943b() {
        this.f13787c = null;
        f13785a.mo27368a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m27945a() {
        this.f13786b.mo27357b();
        if (this.f13788d) {
            this.f13788d = false;
            if (this.f13789e) {
                mo27699f();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<Z> mo27701c() {
        return this.f13787c.mo27701c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: d */
    public Z mo27750d() {
        return this.f13787c.mo27750d();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo27700e() {
        return this.f13787c.mo27700e();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public synchronized void mo27699f() {
        this.f13786b.mo27357b();
        this.f13789e = true;
        if (!this.f13788d) {
            this.f13787c.mo27699f();
            m27943b();
        }
    }

    @Override // com.bumptech.glide.util.p157a.FactoryPools.AbstractC2272c
    @NonNull
    /* renamed from: d_ */
    public StateVerifier mo27367d_() {
        return this.f13786b;
    }
}
