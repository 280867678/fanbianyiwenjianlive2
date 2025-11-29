package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* loaded from: classes6.dex */
public final class zzjz implements Iterator<String> {
    public final Iterator<String> zza;
    public final /* synthetic */ zzka zzb;

    public zzjz(zzka zzkaVar) {
        zzig zzigVar;
        this.zzb = zzkaVar;
        zzigVar = this.zzb.zza;
        this.zza = zzigVar.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ String next() {
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
