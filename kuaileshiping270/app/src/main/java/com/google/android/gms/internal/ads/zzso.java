package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzso implements Comparable<zzso> {
    public final boolean zza;
    public final zzsi zzb;
    public final boolean zzc;
    public final boolean zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
        if (r4 <= 2.14748365E9f) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
        if (r10 >= 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0041, code lost:
        if (r10 >= 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004e, code lost:
        if (r10 >= 0.0f) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0056, code lost:
        if (r10 >= 0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzso(com.google.android.gms.internal.ads.zzab r7, com.google.android.gms.internal.ads.zzsi r8, int r9, boolean r10) {
        /*
            r6 = this;
            r6.<init>()
            r6.zzb = r8
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = 1
            r2 = -1
            r3 = 0
            if (r10 == 0) goto L2e
            int r4 = r7.zzr
            if (r4 == r2) goto L12
            int r4 = r8.zzd
        L12:
            int r4 = r7.zzs
            if (r4 == r2) goto L18
            int r4 = r8.zze
        L18:
            float r4 = r7.zzt
            int r5 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r5 == 0) goto L26
            int r5 = r8.zzf
            r5 = 1325400064(0x4f000000, float:2.14748365E9)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L2e
        L26:
            int r4 = r7.zzi
            if (r4 == r2) goto L2c
            int r4 = r8.zzg
        L2c:
            r4 = 1
            goto L2f
        L2e:
            r4 = 0
        L2f:
            r6.zza = r4
            if (r10 == 0) goto L59
            int r10 = r7.zzr
            if (r10 == r2) goto L3b
            int r4 = r8.zzh
            if (r10 < 0) goto L59
        L3b:
            int r10 = r7.zzs
            if (r10 == r2) goto L43
            int r4 = r8.zzi
            if (r10 < 0) goto L59
        L43:
            float r10 = r7.zzt
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 == 0) goto L50
            int r0 = r8.zzj
            r0 = 0
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 < 0) goto L59
        L50:
            int r10 = r7.zzi
            if (r10 == r2) goto L5a
            int r0 = r8.zzk
            if (r10 < 0) goto L59
            goto L5a
        L59:
            r1 = 0
        L5a:
            r6.zzc = r1
            boolean r9 = com.google.android.gms.internal.ads.zzsp.zzh(r9, r3)
            r6.zzd = r9
            int r9 = r7.zzi
            r6.zze = r9
            int r9 = r7.zza()
            r6.zzf = r9
        L6c:
            com.google.android.gms.internal.ads.zzfss<java.lang.String> r9 = r8.zzo
            int r9 = r9.size()
            if (r3 >= r9) goto L88
            java.lang.String r9 = r7.zzm
            if (r9 == 0) goto L85
            com.google.android.gms.internal.ads.zzfss<java.lang.String> r10 = r8.zzo
            java.lang.Object r10 = r10.get(r3)
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L85
            goto L8b
        L85:
            int r3 = r3 + 1
            goto L6c
        L88:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L8b:
            r6.zzg = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzso.<init>(com.google.android.gms.internal.ads.zzab, com.google.android.gms.internal.ads.zzsi, int, boolean):void");
    }

    /* renamed from: zza */
    public final int compareTo(zzso zzsoVar) {
        zzfuf zzfufVar;
        zzfuf zzfufVar2;
        zzfuf zzfufVar3;
        if (!this.zza || !this.zzd) {
            zzfufVar3 = zzsp.zzb;
            zzfufVar = zzfufVar3.zza();
        } else {
            zzfufVar = zzsp.zzb;
        }
        zzfsh zzc = zzfsh.zzj().zzd(this.zzd, zzsoVar.zzd).zzd(this.zza, zzsoVar.zza).zzd(this.zzc, zzsoVar.zzc).zzc(Integer.valueOf(this.zzg), Integer.valueOf(zzsoVar.zzg), zzfuf.zzc().zza());
        Integer valueOf = Integer.valueOf(this.zze);
        Integer valueOf2 = Integer.valueOf(zzsoVar.zze);
        boolean z = this.zzb.zzx;
        zzfufVar2 = zzsp.zzc;
        return zzc.zzc(valueOf, valueOf2, zzfufVar2).zzc(Integer.valueOf(this.zzf), Integer.valueOf(zzsoVar.zzf), zzfufVar).zzc(Integer.valueOf(this.zze), Integer.valueOf(zzsoVar.zze), zzfufVar).zza();
    }
}
