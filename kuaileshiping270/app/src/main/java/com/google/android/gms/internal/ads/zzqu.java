package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzqu implements zztz, zzpp {
    public final /* synthetic */ zzqz zza;
    public final Uri zzc;
    public final zzul zzd;
    public final zzqq zze;
    public final zzws zzf;
    public final zzeb zzg;
    public volatile boolean zzi;
    public long zzk;
    @Nullable
    public zzxt zzn;
    public boolean zzo;
    public final zzxm zzh = new zzxm();
    public boolean zzj = true;
    public long zzm = -1;
    public final long zzb = zzpr.zza();
    public zzdm zzl = zzj(0);

    public zzqu(zzqz zzqzVar, Uri uri, zzdi zzdiVar, zzqq zzqqVar, zzws zzwsVar, zzeb zzebVar) {
        this.zza = zzqzVar;
        this.zzc = uri;
        this.zzd = new zzul(zzdiVar);
        this.zze = zzqqVar;
        this.zzf = zzwsVar;
        this.zzg = zzebVar;
    }

    public static /* bridge */ /* synthetic */ long zzb(zzqu zzquVar) {
        return zzquVar.zzm;
    }

    public static /* bridge */ /* synthetic */ long zzc(zzqu zzquVar) {
        return zzquVar.zzb;
    }

    public static /* bridge */ /* synthetic */ long zzd(zzqu zzquVar) {
        return zzquVar.zzk;
    }

    public static /* bridge */ /* synthetic */ zzdm zze(zzqu zzquVar) {
        return zzquVar.zzl;
    }

    public static /* bridge */ /* synthetic */ zzul zzf(zzqu zzquVar) {
        return zzquVar.zzd;
    }

    public static /* bridge */ /* synthetic */ void zzg(zzqu zzquVar, long j, long j2) {
        zzquVar.zzh.zza = j;
        zzquVar.zzk = j2;
        zzquVar.zzj = true;
        zzquVar.zzo = false;
    }

    private final zzdm zzj(long j) {
        Map<String, String> map;
        zzdk zzdkVar = new zzdk();
        zzdkVar.zzd(this.zzc);
        zzdkVar.zzc(j);
        zzdkVar.zza(6);
        map = zzqz.zzb;
        zzdkVar.zzb(map);
        return zzdkVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzpp
    public final void zza(zzfd zzfdVar) {
        long j;
        long zzO;
        if (!this.zzo) {
            j = this.zzk;
        } else {
            zzO = this.zza.zzO();
            j = Math.max(zzO, this.zzk);
        }
        long j2 = j;
        int zza = zzfdVar.zza();
        zzxt zzxtVar = this.zzn;
        if (zzxtVar != null) {
            zzxr.zzb(zzxtVar, zzfdVar, zza);
            zzxtVar.zzs(j2, 1, zza, 0, null);
            this.zzo = true;
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zztz
    public final void zzh() {
        this.zzi = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0197 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x021b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01da A[EDGE_INSN: B:122:0x01da->B:89:0x01da ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a A[Catch: all -> 0x01fc, TryCatch #6 {all -> 0x01fc, blocks: (B:6:0x000c, B:8:0x0022, B:9:0x0025, B:11:0x0038, B:12:0x003e, B:16:0x0048, B:18:0x0054, B:19:0x0058, B:23:0x0063, B:25:0x006f, B:26:0x0073, B:29:0x007f, B:31:0x008a, B:33:0x0096, B:35:0x00a0, B:37:0x00ac, B:39:0x00b6, B:41:0x00c2, B:43:0x00cc, B:45:0x00de, B:47:0x00e8, B:48:0x00ee, B:51:0x00f6, B:53:0x0100, B:54:0x0104, B:58:0x010e, B:60:0x0118, B:61:0x011c, B:64:0x0126, B:65:0x012c, B:67:0x0139, B:69:0x0143, B:70:0x0161, B:72:0x0181, B:73:0x0186, B:75:0x018a), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0 A[Catch: all -> 0x01fc, TryCatch #6 {all -> 0x01fc, blocks: (B:6:0x000c, B:8:0x0022, B:9:0x0025, B:11:0x0038, B:12:0x003e, B:16:0x0048, B:18:0x0054, B:19:0x0058, B:23:0x0063, B:25:0x006f, B:26:0x0073, B:29:0x007f, B:31:0x008a, B:33:0x0096, B:35:0x00a0, B:37:0x00ac, B:39:0x00b6, B:41:0x00c2, B:43:0x00cc, B:45:0x00de, B:47:0x00e8, B:48:0x00ee, B:51:0x00f6, B:53:0x0100, B:54:0x0104, B:58:0x010e, B:60:0x0118, B:61:0x011c, B:64:0x0126, B:65:0x012c, B:67:0x0139, B:69:0x0143, B:70:0x0161, B:72:0x0181, B:73:0x0186, B:75:0x018a), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6 A[Catch: all -> 0x01fc, TryCatch #6 {all -> 0x01fc, blocks: (B:6:0x000c, B:8:0x0022, B:9:0x0025, B:11:0x0038, B:12:0x003e, B:16:0x0048, B:18:0x0054, B:19:0x0058, B:23:0x0063, B:25:0x006f, B:26:0x0073, B:29:0x007f, B:31:0x008a, B:33:0x0096, B:35:0x00a0, B:37:0x00ac, B:39:0x00b6, B:41:0x00c2, B:43:0x00cc, B:45:0x00de, B:47:0x00e8, B:48:0x00ee, B:51:0x00f6, B:53:0x0100, B:54:0x0104, B:58:0x010e, B:60:0x0118, B:61:0x011c, B:64:0x0126, B:65:0x012c, B:67:0x0139, B:69:0x0143, B:70:0x0161, B:72:0x0181, B:73:0x0186, B:75:0x018a), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc A[Catch: all -> 0x01fc, TryCatch #6 {all -> 0x01fc, blocks: (B:6:0x000c, B:8:0x0022, B:9:0x0025, B:11:0x0038, B:12:0x003e, B:16:0x0048, B:18:0x0054, B:19:0x0058, B:23:0x0063, B:25:0x006f, B:26:0x0073, B:29:0x007f, B:31:0x008a, B:33:0x0096, B:35:0x00a0, B:37:0x00ac, B:39:0x00b6, B:41:0x00c2, B:43:0x00cc, B:45:0x00de, B:47:0x00e8, B:48:0x00ee, B:51:0x00f6, B:53:0x0100, B:54:0x0104, B:58:0x010e, B:60:0x0118, B:61:0x011c, B:64:0x0126, B:65:0x012c, B:67:0x0139, B:69:0x0143, B:70:0x0161, B:72:0x0181, B:73:0x0186, B:75:0x018a), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8 A[Catch: all -> 0x01fc, TRY_LEAVE, TryCatch #6 {all -> 0x01fc, blocks: (B:6:0x000c, B:8:0x0022, B:9:0x0025, B:11:0x0038, B:12:0x003e, B:16:0x0048, B:18:0x0054, B:19:0x0058, B:23:0x0063, B:25:0x006f, B:26:0x0073, B:29:0x007f, B:31:0x008a, B:33:0x0096, B:35:0x00a0, B:37:0x00ac, B:39:0x00b6, B:41:0x00c2, B:43:0x00cc, B:45:0x00de, B:47:0x00e8, B:48:0x00ee, B:51:0x00f6, B:53:0x0100, B:54:0x0104, B:58:0x010e, B:60:0x0118, B:61:0x011c, B:64:0x0126, B:65:0x012c, B:67:0x0139, B:69:0x0143, B:70:0x0161, B:72:0x0181, B:73:0x0186, B:75:0x018a), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0126 A[Catch: all -> 0x01fc, TryCatch #6 {all -> 0x01fc, blocks: (B:6:0x000c, B:8:0x0022, B:9:0x0025, B:11:0x0038, B:12:0x003e, B:16:0x0048, B:18:0x0054, B:19:0x0058, B:23:0x0063, B:25:0x006f, B:26:0x0073, B:29:0x007f, B:31:0x008a, B:33:0x0096, B:35:0x00a0, B:37:0x00ac, B:39:0x00b6, B:41:0x00c2, B:43:0x00cc, B:45:0x00de, B:47:0x00e8, B:48:0x00ee, B:51:0x00f6, B:53:0x0100, B:54:0x0104, B:58:0x010e, B:60:0x0118, B:61:0x011c, B:64:0x0126, B:65:0x012c, B:67:0x0139, B:69:0x0143, B:70:0x0161, B:72:0x0181, B:73:0x0186, B:75:0x018a), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0139 A[Catch: all -> 0x01fc, TryCatch #6 {all -> 0x01fc, blocks: (B:6:0x000c, B:8:0x0022, B:9:0x0025, B:11:0x0038, B:12:0x003e, B:16:0x0048, B:18:0x0054, B:19:0x0058, B:23:0x0063, B:25:0x006f, B:26:0x0073, B:29:0x007f, B:31:0x008a, B:33:0x0096, B:35:0x00a0, B:37:0x00ac, B:39:0x00b6, B:41:0x00c2, B:43:0x00cc, B:45:0x00de, B:47:0x00e8, B:48:0x00ee, B:51:0x00f6, B:53:0x0100, B:54:0x0104, B:58:0x010e, B:60:0x0118, B:61:0x011c, B:64:0x0126, B:65:0x012c, B:67:0x0139, B:69:0x0143, B:70:0x0161, B:72:0x0181, B:73:0x0186, B:75:0x018a), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0181 A[Catch: all -> 0x01fc, TryCatch #6 {all -> 0x01fc, blocks: (B:6:0x000c, B:8:0x0022, B:9:0x0025, B:11:0x0038, B:12:0x003e, B:16:0x0048, B:18:0x0054, B:19:0x0058, B:23:0x0063, B:25:0x006f, B:26:0x0073, B:29:0x007f, B:31:0x008a, B:33:0x0096, B:35:0x00a0, B:37:0x00ac, B:39:0x00b6, B:41:0x00c2, B:43:0x00cc, B:45:0x00de, B:47:0x00e8, B:48:0x00ee, B:51:0x00f6, B:53:0x0100, B:54:0x0104, B:58:0x010e, B:60:0x0118, B:61:0x011c, B:64:0x0126, B:65:0x012c, B:67:0x0139, B:69:0x0143, B:70:0x0161, B:72:0x0181, B:73:0x0186, B:75:0x018a), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018a A[Catch: all -> 0x01fc, TRY_LEAVE, TryCatch #6 {all -> 0x01fc, blocks: (B:6:0x000c, B:8:0x0022, B:9:0x0025, B:11:0x0038, B:12:0x003e, B:16:0x0048, B:18:0x0054, B:19:0x0058, B:23:0x0063, B:25:0x006f, B:26:0x0073, B:29:0x007f, B:31:0x008a, B:33:0x0096, B:35:0x00a0, B:37:0x00ac, B:39:0x00b6, B:41:0x00c2, B:43:0x00cc, B:45:0x00de, B:47:0x00e8, B:48:0x00ee, B:51:0x00f6, B:53:0x0100, B:54:0x0104, B:58:0x010e, B:60:0x0118, B:61:0x011c, B:64:0x0126, B:65:0x012c, B:67:0x0139, B:69:0x0143, B:70:0x0161, B:72:0x0181, B:73:0x0186, B:75:0x018a), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01dd  */
    @Override // com.google.android.gms.internal.ads.zztz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzi() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzqu.zzi():void");
    }
}
