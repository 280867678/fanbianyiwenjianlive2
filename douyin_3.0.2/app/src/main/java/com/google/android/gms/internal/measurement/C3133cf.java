package com.google.android.gms.internal.measurement;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cf */
/* loaded from: classes.dex */
final class C3133cf<T> implements AbstractC3126bz<T> {

    /* renamed from: a */
    private volatile AbstractC3126bz<T> f20022a;

    /* renamed from: b */
    private volatile boolean f20023b;
    @NullableDecl

    /* renamed from: c */
    private T f20024c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3133cf(AbstractC3126bz<T> bzVar) {
        this.f20022a = (AbstractC3126bz) C3125by.m18127a(bzVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3126bz
    /* renamed from: a */
    public final T mo17313a() {
        if (!this.f20023b) {
            synchronized (this) {
                if (!this.f20023b) {
                    T a = this.f20022a.mo17313a();
                    this.f20024c = a;
                    this.f20023b = true;
                    this.f20022a = null;
                    return a;
                }
            }
        }
        return this.f20024c;
    }

    public final String toString() {
        Object obj = this.f20022a;
        if (obj == null) {
            String valueOf = String.valueOf(this.f20024c);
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
