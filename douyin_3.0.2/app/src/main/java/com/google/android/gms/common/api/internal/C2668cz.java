package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.C2554a.AbstractC2558d;
import com.google.android.gms.common.internal.C2899y;

/* renamed from: com.google.android.gms.common.api.internal.cz */
/* loaded from: classes.dex */
public final class C2668cz<O extends C2554a.AbstractC2558d> {

    /* renamed from: a */
    private final boolean f19096a;

    /* renamed from: b */
    private final int f19097b;

    /* renamed from: c */
    private final C2554a<O> f19098c;

    /* renamed from: d */
    private final O f19099d;

    private C2668cz(C2554a<O> aVar, O o) {
        this.f19096a = false;
        this.f19098c = aVar;
        this.f19099d = o;
        this.f19097b = C2899y.m18675a(this.f19098c, this.f19099d);
    }

    private C2668cz(C2554a<O> aVar) {
        this.f19096a = true;
        this.f19098c = aVar;
        this.f19099d = null;
        this.f19097b = System.identityHashCode(this);
    }

    /* renamed from: a */
    public static <O extends C2554a.AbstractC2558d> C2668cz<O> m19598a(C2554a<O> aVar, O o) {
        return new C2668cz<>(aVar, o);
    }

    /* renamed from: a */
    public static <O extends C2554a.AbstractC2558d> C2668cz<O> m19599a(C2554a<O> aVar) {
        return new C2668cz<>(aVar);
    }

    /* renamed from: a */
    public final String m19600a() {
        return this.f19098c.m19856d();
    }

    public final int hashCode() {
        return this.f19097b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2668cz)) {
            return false;
        }
        C2668cz czVar = (C2668cz) obj;
        return !this.f19096a && !czVar.f19096a && C2899y.m18676a(this.f19098c, czVar.f19098c) && C2899y.m18676a(this.f19099d, czVar.f19099d);
    }
}
