package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public abstract class zzfqn extends zzfpm<String> {
    public final CharSequence zzb;
    public final zzfps zzc;
    public int zzd = 0;
    public int zze = Integer.MAX_VALUE;

    public zzfqn(zzfqp zzfqpVar, CharSequence charSequence) {
        zzfps zzfpsVar;
        zzfpsVar = zzfqpVar.zza;
        this.zzc = zzfpsVar;
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.ads.zzfpm
    @CheckForNull
    public final /* bridge */ /* synthetic */ String zza() {
        int i;
        int i2 = this.zzd;
        while (true) {
            int i3 = this.zzd;
            if (i3 != -1) {
                int zzd = zzd(i3);
                if (zzd == -1) {
                    zzd = this.zzb.length();
                    this.zzd = -1;
                    i = -1;
                } else {
                    i = zzc(zzd);
                    this.zzd = i;
                }
                if (i == i2) {
                    int i4 = i + 1;
                    this.zzd = i4;
                    if (i4 > this.zzb.length()) {
                        this.zzd = -1;
                    }
                } else {
                    if (i2 < zzd) {
                        this.zzb.charAt(i2);
                    }
                    if (i2 < zzd) {
                        this.zzb.charAt(zzd - 1);
                    }
                    int i5 = this.zze;
                    if (i5 == 1) {
                        zzd = this.zzb.length();
                        this.zzd = -1;
                        if (zzd > i2) {
                            this.zzb.charAt(zzd - 1);
                        }
                    } else {
                        this.zze = i5 - 1;
                    }
                    return this.zzb.subSequence(i2, zzd).toString();
                }
            } else {
                zzb();
                return null;
            }
        }
    }

    public abstract int zzc(int i);

    public abstract int zzd(int i);
}
