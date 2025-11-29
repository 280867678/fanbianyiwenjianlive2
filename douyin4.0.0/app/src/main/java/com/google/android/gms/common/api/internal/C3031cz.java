package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.C2917a.AbstractC2921d;
import com.google.android.gms.common.internal.C3262y;

/* renamed from: com.google.android.gms.common.api.internal.cz */
/* loaded from: classes.dex */
public final class C3031cz<O extends C2917a.AbstractC2921d> {

    /* renamed from: a */
    private final boolean f21122a;

    /* renamed from: b */
    private final int f21123b;

    /* renamed from: c */
    private final C2917a<O> f21124c;

    /* renamed from: d */
    private final O f21125d;

    private C3031cz(C2917a<O> aVar, O o) {
        this.f21122a = false;
        this.f21124c = aVar;
        this.f21125d = o;
        this.f21123b = C3262y.m21260a(this.f21124c, this.f21125d);
    }

    private C3031cz(C2917a<O> aVar) {
        this.f21122a = true;
        this.f21124c = aVar;
        this.f21125d = null;
        this.f21123b = System.identityHashCode(this);
    }

    /* renamed from: a */
    public static <O extends C2917a.AbstractC2921d> C3031cz<O> m22183a(C2917a<O> aVar, O o) {
        return new C3031cz<>(aVar, o);
    }

    /* renamed from: a */
    public static <O extends C2917a.AbstractC2921d> C3031cz<O> m22184a(C2917a<O> aVar) {
        return new C3031cz<>(aVar);
    }

    /* renamed from: a */
    public final String m22185a() {
        return this.f21124c.m22441d();
    }

    public final int hashCode() {
        return this.f21123b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3031cz)) {
            return false;
        }
        C3031cz czVar = (C3031cz) obj;
        return !this.f21122a && !czVar.f21122a && C3262y.m21261a(this.f21124c, czVar.f21124c) && C3262y.m21261a(this.f21125d, czVar.f21125d);
    }
}
