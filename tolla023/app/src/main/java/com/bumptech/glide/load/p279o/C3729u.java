package com.bumptech.glide.load.p279o;

import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.p301l.AbstractC4041c;
import com.bumptech.glide.p300t.p301l.C4032a;
import p006b.p028g.p037k.AbstractC1086e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.u */
/* loaded from: classes.dex */
public final class C3729u<Z> implements AbstractC3731v<Z>, C4032a.AbstractC4038f {

    /* renamed from: a */
    private static final AbstractC1086e<C3729u<?>> f14554a = C4032a.m13844d(20, new C3730a());

    /* renamed from: b */
    private final AbstractC4041c f14555b = AbstractC4041c.m13831a();

    /* renamed from: c */
    private AbstractC3731v<Z> f14556c;

    /* renamed from: d */
    private boolean f14557d;

    /* renamed from: e */
    private boolean f14558e;

    /* renamed from: com.bumptech.glide.load.o.u$a */
    /* loaded from: classes.dex */
    class C3730a implements C4032a.AbstractC4036d<C3729u<?>> {
        C3730a() {
        }

        @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4036d
        /* renamed from: a */
        public C3729u<?> create() {
            return new C3729u<>();
        }
    }

    C3729u() {
    }

    /* renamed from: a */
    private void m14571a(AbstractC3731v<Z> abstractC3731v) {
        this.f14558e = false;
        this.f14557d = true;
        this.f14556c = abstractC3731v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static <Z> C3729u<Z> m14570d(AbstractC3731v<Z> abstractC3731v) {
        C3729u<Z> c3729u = (C3729u) C4029j.m13872d(f14554a.mo13838b());
        c3729u.m14571a(abstractC3731v);
        return c3729u;
    }

    /* renamed from: e */
    private void m14569e() {
        this.f14556c = null;
        f14554a.mo13839a(this);
    }

    @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4038f
    /* renamed from: b */
    public AbstractC4041c mo13837b() {
        return this.f14555b;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: c */
    public Class<Z> mo14280c() {
        return this.f14556c.mo14280c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public synchronized void m14568f() {
        this.f14555b.mo13829c();
        if (!this.f14557d) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f14557d = false;
        if (this.f14558e) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public Z get() {
        return this.f14556c.get();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public int getSize() {
        return this.f14556c.getSize();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public synchronized void recycle() {
        this.f14555b.mo13829c();
        this.f14558e = true;
        if (!this.f14557d) {
            this.f14556c.recycle();
            m14569e();
        }
    }
}
