package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.internal.y;

/* loaded from: classes.dex */
public final class z2<O extends a.d> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f5916a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5917b;

    /* renamed from: c  reason: collision with root package name */
    private final a<O> f5918c;

    /* renamed from: d  reason: collision with root package name */
    private final O f5919d;

    private z2(a<O> aVar, O o) {
        this.f5916a = false;
        this.f5918c = aVar;
        this.f5919d = o;
        this.f5917b = y.a(this.f5918c, this.f5919d);
    }

    public static <O extends a.d> z2<O> a(a<O> aVar, O o) {
        return new z2<>(aVar, o);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) obj;
        return !this.f5916a && !z2Var.f5916a && y.a(this.f5918c, z2Var.f5918c) && y.a(this.f5919d, z2Var.f5919d);
    }

    public final int hashCode() {
        return this.f5917b;
    }

    public static <O extends a.d> z2<O> a(a<O> aVar) {
        return new z2<>(aVar);
    }

    public final String a() {
        return this.f5918c.b();
    }

    private z2(a<O> aVar) {
        this.f5916a = true;
        this.f5918c = aVar;
        this.f5919d = null;
        this.f5917b = System.identityHashCode(this);
    }
}
