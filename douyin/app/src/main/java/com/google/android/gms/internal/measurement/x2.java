package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class x2 extends z2 {
    private int o0 = 0;
    private final int p0;
    private final /* synthetic */ zzdu q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x2(zzdu zzduVar) {
        this.q0 = zzduVar;
        this.p0 = this.q0.zza();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.o0 < this.p0;
    }

    @Override // com.google.android.gms.internal.measurement.e3
    public final byte zza() {
        int i = this.o0;
        if (i < this.p0) {
            this.o0 = i + 1;
            return this.q0.h(i);
        }
        throw new NoSuchElementException();
    }
}
