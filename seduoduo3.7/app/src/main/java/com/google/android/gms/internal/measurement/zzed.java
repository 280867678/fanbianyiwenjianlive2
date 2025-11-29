package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzed<T> implements zzeb<T>, Serializable {

    /* renamed from: a */
    public final zzeb<T> f20419a;

    /* renamed from: b */
    public volatile transient boolean f20420b;

    /* renamed from: c */
    public transient T f20421c;

    public zzed(zzeb<T> zzebVar) {
        zzdw.m23895a(zzebVar);
        this.f20419a = zzebVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzeb
    /* renamed from: b */
    public final T mo22870b() {
        if (!this.f20420b) {
            synchronized (this) {
                if (!this.f20420b) {
                    T b = this.f20419a.mo22870b();
                    this.f20421c = b;
                    this.f20420b = true;
                    return b;
                }
            }
        }
        return this.f20421c;
    }

    public final String toString() {
        Object obj;
        if (this.f20420b) {
            String valueOf = String.valueOf(this.f20421c);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
            sb.append("<supplier that returned ");
            sb.append(valueOf);
            sb.append(">");
            obj = sb.toString();
        } else {
            obj = this.f20419a;
        }
        String valueOf2 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(valueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
