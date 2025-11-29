package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.Sonic;

/* loaded from: classes6.dex */
public final class zzfqk extends zzfqn {
    public final /* synthetic */ zzfql zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfqk(zzfql zzfqlVar, zzfqp zzfqpVar, CharSequence charSequence) {
        super(zzfqpVar, charSequence);
        this.zza = zzfqlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfqn
    public final int zzc(int i) {
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzfqn
    public final int zzd(int i) {
        int i2 = i + Sonic.AMDF_FREQUENCY;
        if (i2 < ((zzfqn) this).zzb.length()) {
            return i2;
        }
        return -1;
    }
}
