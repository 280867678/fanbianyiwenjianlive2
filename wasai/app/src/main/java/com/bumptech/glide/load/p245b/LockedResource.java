package com.bumptech.glide.load.p245b;

import android.support.p025v4.p033f.C0357k;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.p242a.FactoryPools;
import com.bumptech.glide.p241g.p242a.StateVerifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.u */
/* loaded from: classes.dex */
public final class LockedResource<Z> implements FactoryPools.AbstractC2718c, Resource<Z> {

    /* renamed from: a */
    private static final C0357k.AbstractC0358a<LockedResource<?>> f14052a = FactoryPools.m11253a(20, new FactoryPools.AbstractC2716a<LockedResource<?>>() { // from class: com.bumptech.glide.load.b.u.1
        /* renamed from: a */
        public LockedResource<?> mo10805b() {
            return new LockedResource<>();
        }
    });

    /* renamed from: b */
    private final StateVerifier f14053b = StateVerifier.m11240a();

    /* renamed from: c */
    private Resource<Z> f14054c;

    /* renamed from: d */
    private boolean f14055d;

    /* renamed from: e */
    private boolean f14056e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <Z> LockedResource<Z> m10810a(Resource<Z> vVar) {
        LockedResource<Z> uVar = (LockedResource) C2725j.m11214a(f14052a.mo11247a());
        uVar.m10808b(vVar);
        return uVar;
    }

    LockedResource() {
    }

    /* renamed from: b */
    private void m10808b(Resource<Z> vVar) {
        this.f14056e = false;
        this.f14055d = true;
        this.f14054c = vVar;
    }

    /* renamed from: b */
    private void m10809b() {
        this.f14054c = null;
        f14052a.mo11246a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m10811a() {
        this.f14053b.mo11238b();
        if (this.f14055d) {
            this.f14055d = false;
            if (this.f14056e) {
                mo10527f();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: c */
    public Class<Z> mo10529c() {
        return this.f14054c.mo10529c();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: d */
    public Z mo10575d() {
        return this.f14054c.mo10575d();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: e */
    public int mo10528e() {
        return this.f14054c.mo10528e();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: f */
    public synchronized void mo10527f() {
        this.f14053b.mo11238b();
        this.f14056e = true;
        if (!this.f14055d) {
            this.f14054c.mo10527f();
            m10809b();
        }
    }

    @Override // com.bumptech.glide.p241g.p242a.FactoryPools.AbstractC2718c
    /* renamed from: e_ */
    public StateVerifier mo10807e_() {
        return this.f14053b;
    }
}
