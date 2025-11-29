package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class zzsp extends zzst {
    public static final /* synthetic */ int zza = 0;
    public static final zzfuf<Integer> zzb = zzfuf.zzb(zzsc.zza);
    public static final zzfuf<Integer> zzc = zzfuf.zzb(zzsd.zza);
    public final AtomicReference<zzsi> zzd;
    public final zzry zze;

    @Deprecated
    public zzsp() {
        zzsi zzsiVar = zzsi.zzB;
        throw null;
    }

    public static int zza(zzab zzabVar, @Nullable String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(zzabVar.zzd)) {
            return 4;
        }
        String zzf = zzf(str);
        String zzf2 = zzf(zzabVar.zzd);
        if (zzf2 == null || zzf == null) {
            return (!z || zzf2 != null) ? 0 : 1;
        }
        if (zzf2.startsWith(zzf) || zzf.startsWith(zzf2)) {
            return 3;
        }
        return zzfn.zzad(zzf2, "-")[0].equals(zzfn.zzad(zzf, "-")[0]) ? 2 : 0;
    }

    @Nullable
    public static String zzf(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean zzh(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d3  */
    @Override // com.google.android.gms.internal.ads.zzst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair<com.google.android.gms.internal.ads.zzin[], com.google.android.gms.internal.ads.zzsb[]> zzb(com.google.android.gms.internal.ads.zzss r29, int[][][] r30, int[] r31, com.google.android.gms.internal.ads.zzpz r32, com.google.android.gms.internal.ads.zzcd r33) throws com.google.android.gms.internal.ads.zzgg {
        /*
            Method dump skipped, instructions count: 1320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsp.zzb(com.google.android.gms.internal.ads.zzss, int[][][], int[], com.google.android.gms.internal.ads.zzpz, com.google.android.gms.internal.ads.zzcd):android.util.Pair");
    }

    public final zzsi zzc() {
        return this.zzd.get();
    }

    public final void zzg(zzsk zzskVar) {
        zzsi zzsiVar = new zzsi(zzskVar);
        if (!this.zzd.getAndSet(zzsiVar).equals(zzsiVar)) {
            zzm();
        }
    }

    public zzsp(Context context) {
        zzry zzryVar = new zzry();
        zzsi zzc2 = zzsi.zzc(context);
        this.zze = zzryVar;
        this.zzd = new AtomicReference<>(zzc2);
    }
}
