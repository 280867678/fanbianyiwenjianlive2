package com.google.android.gms.internal.measurement;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class f2<T> implements z1<T> {
    private volatile z1<T> o0;
    private volatile boolean p0;
    @NullableDecl
    private T q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f2(z1<T> z1Var) {
        this.o0 = (z1) y1.a(z1Var);
    }

    public final String toString() {
        Object obj = this.o0;
        if (obj == null) {
            String valueOf = String.valueOf(this.q0);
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

    @Override // com.google.android.gms.internal.measurement.z1
    public final T zza() {
        if (!this.p0) {
            synchronized (this) {
                if (!this.p0) {
                    T zza = this.o0.zza();
                    this.q0 = zza;
                    this.p0 = true;
                    this.o0 = null;
                    return zza;
                }
            }
        }
        return this.q0;
    }
}
