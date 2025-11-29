package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cc */
/* loaded from: classes.dex */
final class C3130cc<T> implements AbstractC3126bz<T>, Serializable {

    /* renamed from: a */
    private volatile transient boolean f20020a;
    @NullableDecl

    /* renamed from: b */
    private transient T f20021b;
    private final AbstractC3126bz<T> zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3130cc(AbstractC3126bz<T> bzVar) {
        this.zza = (AbstractC3126bz) C3125by.m18127a(bzVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3126bz
    /* renamed from: a */
    public final T mo17313a() {
        if (!this.f20020a) {
            synchronized (this) {
                if (!this.f20020a) {
                    T a = this.zza.mo17313a();
                    this.f20021b = a;
                    this.f20020a = true;
                    return a;
                }
            }
        }
        return this.f20021b;
    }

    public final String toString() {
        Object obj;
        if (this.f20020a) {
            String valueOf = String.valueOf(this.f20021b);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
            sb.append("<supplier that returned ");
            sb.append(valueOf);
            sb.append(">");
            obj = sb.toString();
        } else {
            obj = this.zza;
        }
        String valueOf2 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(valueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
