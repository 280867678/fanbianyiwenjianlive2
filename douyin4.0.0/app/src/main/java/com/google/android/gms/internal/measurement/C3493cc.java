package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cc */
/* loaded from: classes.dex */
final class C3493cc<T> implements AbstractC3489bz<T>, Serializable {

    /* renamed from: a */
    private volatile transient boolean f22046a;
    @NullableDecl

    /* renamed from: b */
    private transient T f22047b;
    private final AbstractC3489bz<T> zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3493cc(AbstractC3489bz<T> bzVar) {
        this.zza = (AbstractC3489bz) C3488by.m20712a(bzVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3489bz
    /* renamed from: a */
    public final T mo19898a() {
        if (!this.f22046a) {
            synchronized (this) {
                if (!this.f22046a) {
                    T a = this.zza.mo19898a();
                    this.f22047b = a;
                    this.f22046a = true;
                    return a;
                }
            }
        }
        return this.f22047b;
    }

    public final String toString() {
        Object obj;
        if (this.f22046a) {
            String valueOf = String.valueOf(this.f22047b);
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
