package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.File;

/* loaded from: classes6.dex */
public final class zzfnw {
    @VisibleForTesting
    public final File zza;
    public final File zzb;
    public final SharedPreferences zzc;
    public final int zzd;

    public zzfnw(@NonNull Context context, int i) {
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        zzfnx.zza(dir, false);
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache", 0);
        zzfnx.zza(dir2, true);
        this.zza = dir2;
        this.zzd = i;
    }

    @VisibleForTesting
    public static String zza(@NonNull zzaoi zzaoiVar) {
        return Hex.bytesToStringLowercase(zzaoiVar.zzao().zzE());
    }

    private final File zze() {
        File file = new File(this.zzb, Integer.toString(this.zzd - 1));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zzf() {
        int i = this.zzd;
        StringBuilder sb = new StringBuilder(17);
        sb.append("FBAMTD");
        sb.append(i - 1);
        return sb.toString();
    }

    private final String zzg() {
        int i = this.zzd;
        StringBuilder sb = new StringBuilder(17);
        sb.append("LATMTD");
        sb.append(i - 1);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzb(@androidx.annotation.NonNull com.google.android.gms.internal.ads.zzaof r8, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzfoc r9) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfnw.zzb(com.google.android.gms.internal.ads.zzaof, com.google.android.gms.internal.ads.zzfoc):boolean");
    }

    @VisibleForTesting
    public final zzaoi zzc(int i) {
        String string = i == 1 ? this.zzc.getString(zzg(), null) : this.zzc.getString(zzf(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            zzaoi zzh = zzaoi.zzh(zzgjf.zzv(Hex.stringToBytes(string)));
            String zzk = zzh.zzk();
            File zzb = zzfnx.zzb(zzk, "pcam.jar", zze());
            if (!zzb.exists()) {
                zzb = zzfnx.zzb(zzk, "pcam", zze());
            }
            File zzb2 = zzfnx.zzb(zzk, "pcbc", zze());
            if (zzb.exists()) {
                if (zzb2.exists()) {
                    return zzh;
                }
            }
        } catch (zzgkx unused) {
        }
        return null;
    }

    public final zzfnv zzd(int i) {
        zzaoi zzc = zzc(1);
        if (zzc == null) {
            return null;
        }
        String zzk = zzc.zzk();
        File zzb = zzfnx.zzb(zzk, "pcam.jar", zze());
        if (!zzb.exists()) {
            zzb = zzfnx.zzb(zzk, "pcam", zze());
        }
        return new zzfnv(zzc, zzb, zzfnx.zzb(zzk, "pcbc", zze()), zzfnx.zzb(zzk, "pcopt", zze()));
    }
}
