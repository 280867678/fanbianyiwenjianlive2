package com.google.android.gms.internal.measurement;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cf */
/* loaded from: classes.dex */
final class C3496cf<T> implements AbstractC3489bz<T> {

    /* renamed from: a */
    private volatile AbstractC3489bz<T> f22048a;

    /* renamed from: b */
    private volatile boolean f22049b;
    @NullableDecl

    /* renamed from: c */
    private T f22050c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3496cf(AbstractC3489bz<T> bzVar) {
        this.f22048a = (AbstractC3489bz) C3488by.m20712a(bzVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3489bz
    /* renamed from: a */
    public final T mo19898a() {
        if (!this.f22049b) {
            synchronized (this) {
                if (!this.f22049b) {
                    T a = this.f22048a.mo19898a();
                    this.f22050c = a;
                    this.f22049b = true;
                    this.f22048a = null;
                    return a;
                }
            }
        }
        return this.f22050c;
    }

    public final String toString() {
        Object obj = this.f22048a;
        if (obj == null) {
            String valueOf = String.valueOf(this.f22050c);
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
