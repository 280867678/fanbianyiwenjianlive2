package com.bumptech.glide.load.p275o;

import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.p297l.AbstractC3950c;
import com.bumptech.glide.p296t.p297l.C3941a;
import p006b.p028g.p037k.AbstractC1060e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.u */
/* loaded from: classes.dex */
public final class C3638u<Z> implements AbstractC3640v<Z>, C3941a.AbstractC3947f {

    /* renamed from: a */
    private static final AbstractC1060e<C3638u<?>> f14375a = C3941a.m17467d(20, new C3639a());

    /* renamed from: b */
    private final AbstractC3950c f14376b = AbstractC3950c.m17482a();

    /* renamed from: c */
    private AbstractC3640v<Z> f14377c;

    /* renamed from: d */
    private boolean f14378d;

    /* renamed from: e */
    private boolean f14379e;

    /* renamed from: com.bumptech.glide.load.o.u$a */
    /* loaded from: classes.dex */
    class C3639a implements C3941a.AbstractC3945d<C3638u<?>> {
        C3639a() {
        }

        @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3945d
        /* renamed from: a */
        public C3638u<?> create() {
            return new C3638u<>();
        }
    }

    C3638u() {
    }

    /* renamed from: a */
    private void m16402a(AbstractC3640v<Z> abstractC3640v) {
        this.f14379e = false;
        this.f14378d = true;
        this.f14377c = abstractC3640v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static <Z> C3638u<Z> m16403d(AbstractC3640v<Z> abstractC3640v) {
        C3638u<Z> c3638u = (C3638u) C3938j.m17439d(f14375a.mo5915b());
        c3638u.m16402a(abstractC3640v);
        return c3638u;
    }

    /* renamed from: e */
    private void m16404e() {
        this.f14377c = null;
        f14375a.mo5914a(this);
    }

    @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3947f
    /* renamed from: b */
    public AbstractC3950c mo13105b() {
        return this.f14376b;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: c */
    public Class<Z> mo6930c() {
        return this.f14377c.mo6930c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public synchronized void mo13247f() {
        this.f14376b.mo13746c();
        if (!this.f14378d) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f14378d = false;
        if (this.f14379e) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public Z get() {
        return this.f14377c.get();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public int getSize() {
        return this.f14377c.getSize();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public synchronized void recycle() {
        this.f14376b.mo13746c();
        this.f14379e = true;
        if (!this.f14378d) {
            this.f14377c.recycle();
            m16404e();
        }
    }
}
