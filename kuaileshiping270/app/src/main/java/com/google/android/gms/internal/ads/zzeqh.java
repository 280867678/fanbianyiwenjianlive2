package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;

/* loaded from: classes6.dex */
public final class zzeqh implements zzevn<zzeqi> {
    public final zzevn<zzevs> zza;
    public final zzfef zzb;
    public final Context zzc;
    public final zzcik zzd;

    public zzeqh(zzerw<zzevs> zzerwVar, zzfef zzfefVar, Context context, zzcik zzcikVar) {
        this.zza = zzerwVar;
        this.zzb = zzfefVar;
        this.zzc = context;
        this.zzd = zzcikVar;
    }

    public final /* synthetic */ zzeqi zza(zzevs zzevsVar) {
        boolean z;
        String str;
        int i;
        int i2;
        float f;
        String str2;
        int i3;
        DisplayMetrics displayMetrics;
        zzbfi zzbfiVar = this.zzb.zze;
        zzbfi[] zzbfiVarArr = zzbfiVar.zzg;
        if (zzbfiVarArr != null) {
            str = null;
            boolean z2 = false;
            boolean z3 = false;
            z = false;
            for (zzbfi zzbfiVar2 : zzbfiVarArr) {
                boolean z4 = zzbfiVar2.zzi;
                if (!z4 && !z2) {
                    str = zzbfiVar2.zza;
                    z2 = true;
                }
                if (z4) {
                    if (!z3) {
                        z3 = true;
                        z = true;
                    } else {
                        z3 = true;
                    }
                }
                if (z2 && z3) {
                    break;
                }
            }
        } else {
            str = zzbfiVar.zza;
            z = zzbfiVar.zzi;
        }
        Resources resources = this.zzc.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            str2 = null;
            f = 0.0f;
            i2 = 0;
            i = 0;
        } else {
            float f2 = displayMetrics.density;
            int i4 = displayMetrics.widthPixels;
            int i5 = displayMetrics.heightPixels;
            str2 = this.zzd.zzh().zzl();
            i = i5;
            i2 = i4;
            f = f2;
        }
        StringBuilder sb = new StringBuilder();
        zzbfi[] zzbfiVarArr2 = zzbfiVar.zzg;
        if (zzbfiVarArr2 != null) {
            boolean z5 = false;
            for (zzbfi zzbfiVar3 : zzbfiVarArr2) {
                if (zzbfiVar3.zzi) {
                    z5 = true;
                } else {
                    if (sb.length() != 0) {
                        sb.append("|");
                    }
                    int i6 = zzbfiVar3.zze;
                    if (i6 == -1) {
                        i6 = f != 0.0f ? (int) (zzbfiVar3.zzf / f) : -1;
                    }
                    sb.append(i6);
                    sb.append("x");
                    int i7 = zzbfiVar3.zzb;
                    if (i7 == -2) {
                        i7 = f != 0.0f ? (int) (zzbfiVar3.zzc / f) : -2;
                    }
                    sb.append(i7);
                }
            }
            if (z5) {
                if (sb.length() != 0) {
                    i3 = 0;
                    sb.insert(0, "|");
                } else {
                    i3 = 0;
                }
                sb.insert(i3, "320x50");
            }
        }
        return new zzeqi(zzbfiVar, str, z, sb.toString(), f, i2, i, str2, this.zzb.zzp);
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzeqi> zzb() {
        return zzfwq.zzm(this.zza.zzb(), new zzfpv() { // from class: com.google.android.gms.internal.ads.zzeqg
            @Override // com.google.android.gms.internal.ads.zzfpv
            public final Object apply(Object obj) {
                return zzeqh.this.zza((zzevs) obj);
            }
        }, zzcjm.zzf);
    }
}
