package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzef<T> implements zzeb<T>, Serializable {

    /* renamed from: a */
    public final T f20424a;

    public zzef(T t) {
        this.f20424a = t;
    }

    @Override // com.google.android.gms.internal.measurement.zzeb
    /* renamed from: b */
    public final T mo22870b() {
        return this.f20424a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzef) {
            return zzdu.m23899a(this.f20424a, ((zzef) obj).f20424a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20424a});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f20424a);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
        sb.append("Suppliers.ofInstance(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
