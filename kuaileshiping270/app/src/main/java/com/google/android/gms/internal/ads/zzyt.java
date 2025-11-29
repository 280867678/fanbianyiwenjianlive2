package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzyt implements zzws {
    public final long zzb;
    public final zzws zzc;

    public zzyt(long j, zzws zzwsVar) {
        this.zzb = j;
        this.zzc = zzwsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzws
    public final void zzB() {
        this.zzc.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzws
    public final void zzL(zzxp zzxpVar) {
        this.zzc.zzL(new zzys(this, zzxpVar));
    }

    @Override // com.google.android.gms.internal.ads.zzws
    public final zzxt zzv(int i, int i2) {
        return this.zzc.zzv(i, i2);
    }
}
