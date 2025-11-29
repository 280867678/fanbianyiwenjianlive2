package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public final class zzcnl extends zzcnf implements zzawl<zzavw> {
    public String zzd;
    public final zzclg zze;
    public boolean zzf;
    public ByteBuffer zzi;
    public boolean zzj;
    public final String zzl;
    public final int zzm;
    public boolean zzn;
    public final zzcnk zzg = new zzcnk();
    public final zzcmq zzh = new zzcmq();
    public final Object zzk = new Object();

    public zzcnl(zzclh zzclhVar, zzclg zzclgVar) {
        super(zzclhVar);
        this.zze = zzclgVar;
        this.zzl = zzclhVar != null ? zzclhVar.zzt() : "";
        this.zzm = zzclhVar != null ? zzclhVar.zzh() : 0;
    }

    public static final String zzt(String str) {
        String valueOf = String.valueOf(zzcis.zze(str));
        return valueOf.length() != 0 ? "cache:".concat(valueOf) : new String("cache:");
    }

    private final void zzu() {
        int zza = (int) this.zzg.zza();
        int zza2 = (int) this.zzh.zza(this.zzi);
        int position = this.zzi.position();
        int round = Math.round(zza2 * (position / zza));
        boolean z = round > 0;
        int zzq = zzcky.zzq();
        int zzs = zzcky.zzs();
        String str = this.zzd;
        zzf(str, zzt(str), position, zza, round, zza2, z, zzq, zzs);
    }

    @Override // com.google.android.gms.internal.ads.zzcnf
    public final void zzb() {
        this.zzf = true;
    }

    public final String zzi() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzawl
    public final /* bridge */ /* synthetic */ void zzj(zzavw zzavwVar, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzawl
    public final /* bridge */ /* synthetic */ void zzk(zzavw zzavwVar, zzavy zzavyVar) {
        this.zzg.zzb((zzawa) zzavwVar);
    }

    public final ByteBuffer zzl() {
        synchronized (this.zzk) {
            ByteBuffer byteBuffer = this.zzi;
            if (byteBuffer != null && !this.zzj) {
                byteBuffer.flip();
                this.zzj = true;
            }
            this.zzf = true;
        }
        return this.zzi;
    }

    public final boolean zzm() {
        return this.zzn;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00a6, code lost:
        r26.zzn = true;
        zze(r27, r11, (int) r26.zzh.zza(r26.zzi));
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
        return true;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:? -> B:43:0x0144). Please submit an issue!!! */
    @Override // com.google.android.gms.internal.ads.zzcnf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzq(java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcnl.zzq(java.lang.String):boolean");
    }
}
