package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzfqi extends zzfqn {
    public final /* synthetic */ zzfqj zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfqi(zzfqj zzfqjVar, zzfqp zzfqpVar, CharSequence charSequence) {
        super(zzfqpVar, charSequence);
        this.zza = zzfqjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfqn
    public final int zzc(int i) {
        return i + 1;
    }

    @Override // com.google.android.gms.internal.ads.zzfqn
    public final int zzd(int i) {
        zzfps zzfpsVar = this.zza.zza;
        CharSequence charSequence = ((zzfqn) this).zzb;
        int length = charSequence.length();
        zzfqg.zzb(i, length, "index");
        while (i < length) {
            if (zzfpsVar.zza(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
