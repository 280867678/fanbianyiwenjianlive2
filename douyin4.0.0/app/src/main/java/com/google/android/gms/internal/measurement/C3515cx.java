package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cx */
/* loaded from: classes.dex */
public final class C3515cx extends AbstractC3517cz {

    /* renamed from: a */
    private int f22071a = 0;

    /* renamed from: b */
    private final int f22072b;

    /* renamed from: c */
    private final /* synthetic */ zzdu f22073c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3515cx(zzdu zzduVar) {
        this.f22073c = zzduVar;
        this.f22072b = this.f22073c.zza();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22071a < this.f22072b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3523de
    /* renamed from: a */
    public final byte mo20676a() {
        int i = this.f22071a;
        if (i < this.f22072b) {
            this.f22071a = i + 1;
            return this.f22073c.mo19284a(i);
        }
        throw new NoSuchElementException();
    }
}
