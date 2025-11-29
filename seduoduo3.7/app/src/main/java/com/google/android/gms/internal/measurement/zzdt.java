package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzdt<T> extends zzdx<T> {

    /* renamed from: a */
    public static final zzdt<Object> f20414a = new zzdt<>();

    @Override // com.google.android.gms.internal.measurement.zzdx
    /* renamed from: b */
    public final boolean mo23886b() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzdx
    /* renamed from: c */
    public final T mo23885c() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
