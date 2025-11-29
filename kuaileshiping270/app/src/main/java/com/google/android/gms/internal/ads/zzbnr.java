package com.google.android.gms.internal.ads;

import android.graphics.Color;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzbnr extends zzbnz {
    public static final int zza;
    public static final int zzd;
    public final String zze;
    public final List<zzbnu> zzf = new ArrayList();
    public final List<zzboi> zzg = new ArrayList();
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final int zzk;
    public final int zzl;
    public static final int zzc = Color.rgb(12, 174, (int) TbsListener.ErrorCode.UNZIP_IO_ERROR);
    public static final int zzb = zzc;

    static {
        int rgb = Color.rgb((int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID);
        zzd = rgb;
        zza = rgb;
    }

    public zzbnr(String str, List<zzbnu> list, Integer num, Integer num2, Integer num3, int i, int i2, boolean z) {
        int i3;
        int i4;
        this.zze = str;
        for (int i5 = 0; i5 < list.size(); i5++) {
            zzbnu zzbnuVar = list.get(i5);
            this.zzf.add(zzbnuVar);
            this.zzg.add(zzbnuVar);
        }
        if (num != null) {
            i3 = num.intValue();
        } else {
            i3 = zza;
        }
        this.zzh = i3;
        if (num2 != null) {
            i4 = num2.intValue();
        } else {
            i4 = zzb;
        }
        this.zzi = i4;
        this.zzj = num3 != null ? num3.intValue() : 12;
        this.zzk = i;
        this.zzl = i2;
    }

    public final int zzb() {
        return this.zzk;
    }

    public final int zzc() {
        return this.zzl;
    }

    public final int zzd() {
        return this.zzh;
    }

    public final int zze() {
        return this.zzi;
    }

    public final int zzf() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzboa
    public final String zzg() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzboa
    public final List<zzboi> zzh() {
        return this.zzg;
    }

    public final List<zzbnu> zzi() {
        return this.zzf;
    }
}
