package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzec<T> implements zzeb<T> {

    /* renamed from: a */
    public volatile zzeb<T> f20416a;

    /* renamed from: b */
    public volatile boolean f20417b;

    /* renamed from: c */
    public T f20418c;

    public zzec(zzeb<T> zzebVar) {
        zzdw.m23895a(zzebVar);
        this.f20416a = zzebVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzeb
    /* renamed from: b */
    public final T mo22870b() {
        if (!this.f20417b) {
            synchronized (this) {
                if (!this.f20417b) {
                    T b = this.f20416a.mo22870b();
                    this.f20418c = b;
                    this.f20417b = true;
                    this.f20416a = null;
                    return b;
                }
            }
        }
        return this.f20418c;
    }

    public final String toString() {
        Object obj = this.f20416a;
        if (obj == null) {
            String valueOf = String.valueOf(this.f20418c);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
            sb.append("<supplier that returned ");
            sb.append(valueOf);
            sb.append(">");
            obj = sb.toString();
        }
        String valueOf2 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(valueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
