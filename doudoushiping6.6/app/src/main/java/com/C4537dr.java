package com;

import arm.ag;
import arm.e9;
import arm.f9;
import arm.y;

/* compiled from: ۖۢۖۖۢۢۢۖۖۢۖۖۖۖۢۢۢۖۢۖۢۖۖۖۖۖۖۢۢۢ */
/* renamed from: com.dr */
/* loaded from: classes6.dex */
public final class C4537dr<Z> implements f9<Z>, ag.d {

    /* renamed from: e */
    public static final y<e9<?>> f13204e = C2038Z.m68432a(20, new C4536dq());

    /* renamed from: a */
    public final AbstractC3955cV f13205a = new C3956cW();

    /* renamed from: b */
    public f9<Z> f13206b;

    /* renamed from: c */
    public boolean f13207c;

    /* renamed from: d */
    public boolean f13208d;

    /* renamed from: a */
    public static <Z> e9<Z> m55455a(f9<Z> f9Var) {
        C4537dr drVar = (C4537dr) f13204e.m44028a();
        C11458rl.m33503a(drVar, "Argument must not be null");
        drVar.f13208d = false;
        drVar.f13207c = true;
        drVar.f13206b = f9Var;
        return drVar;
    }

    /* renamed from: a */
    public AbstractC3955cV m55456a() {
        return this.f13205a;
    }

    /* renamed from: b */
    public int m55454b() {
        return this.f13206b.mo67803b();
    }

    /* renamed from: c */
    public Class<Z> m55453c() {
        return this.f13206b.mo67802c();
    }

    /* renamed from: d */
    public Z m55452d() {
        return (Z) this.f13206b.mo67801d();
    }

    /* renamed from: e */
    public synchronized void m55451e() {
        this.f13205a.mo57204a();
        this.f13208d = true;
        if (!this.f13207c) {
            this.f13206b.mo67800e();
            this.f13206b = null;
            f13204e.m44027a(this);
        }
    }

    /* renamed from: f */
    public synchronized void m55450f() {
        this.f13205a.mo57204a();
        if (this.f13207c) {
            this.f13207c = false;
            if (this.f13208d) {
                m55451e();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }
}
