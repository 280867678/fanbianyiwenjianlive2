package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class c2<T> implements z1<T>, Serializable {
    private volatile transient boolean o0;
    @NullableDecl
    private transient T p0;
    private final z1<T> zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c2(z1<T> z1Var) {
        this.zza = (z1) y1.a(z1Var);
    }

    public final String toString() {
        Object obj;
        if (this.o0) {
            String valueOf = String.valueOf(this.p0);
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

    @Override // com.google.android.gms.internal.measurement.z1
    public final T zza() {
        if (!this.o0) {
            synchronized (this) {
                if (!this.o0) {
                    T zza = this.zza.zza();
                    this.p0 = zza;
                    this.o0 = true;
                    return zza;
                }
            }
        }
        return this.p0;
    }
}
