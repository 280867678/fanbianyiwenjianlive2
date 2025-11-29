package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzdz<T> extends zzdx<T> {

    /* renamed from: a */
    public final T f20415a;

    public zzdz(T t) {
        this.f20415a = t;
    }

    @Override // com.google.android.gms.internal.measurement.zzdx
    /* renamed from: b */
    public final boolean mo23886b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzdx
    /* renamed from: c */
    public final T mo23885c() {
        return this.f20415a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzdz) {
            return this.f20415a.equals(((zzdz) obj).f20415a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20415a.hashCode() + 1502476572;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f20415a);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
        sb.append("Optional.of(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
