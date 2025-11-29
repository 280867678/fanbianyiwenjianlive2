package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import com.google.android.gms.ads.internal.util.zzt;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@TargetApi(16)
/* loaded from: classes6.dex */
public final class zzcno extends zzcnf implements zzckx {
    public static final /* synthetic */ int zzd = 0;
    public zzcky zze;
    public String zzf;
    public boolean zzg;
    public boolean zzh;
    public zzcmx zzi;
    public long zzj;
    public long zzk;

    public zzcno(zzclh zzclhVar, zzclg zzclgVar) {
        super(zzclhVar);
        zzcky zzckyVar;
        Context context = zzclhVar.getContext();
        if (zzclgVar.zzm) {
            zzckyVar = new zzcof(context, zzclgVar, this.zzc.get());
        } else {
            zzckyVar = new zzcmn(context, zzclgVar, this.zzc.get());
        }
        this.zze = zzckyVar;
        zzckyVar.zzG(this);
    }

    public static final String zzu(String str) {
        String valueOf = String.valueOf(zzcis.zze(str));
        return valueOf.length() != 0 ? "cache:".concat(valueOf) : new String("cache:");
    }

    public static String zzw(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb = new StringBuilder(str.length() + 2 + length + String.valueOf(message).length());
        sb.append(str);
        sb.append("/");
        sb.append(canonicalName);
        sb.append(":");
        sb.append(message);
        return sb.toString();
    }

    private final void zzx(long j) {
        zzt.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcnn
            @Override // java.lang.Runnable
            public final void run() {
                zzcno.this.zzt();
            }
        }, j);
    }

    @Override // com.google.android.gms.internal.ads.zzcnf, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzcky zzckyVar = this.zze;
        if (zzckyVar != null) {
            zzckyVar.zzG(null);
            this.zze.zzC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzckx
    public final void zzC(int i, int i2) {
    }

    @Override // com.google.android.gms.internal.ads.zzcnf
    public final void zzb() {
        synchronized (this) {
            this.zzg = true;
            notify();
            release();
        }
        String str = this.zzf;
        if (str != null) {
            zzc(this.zzf, zzu(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnf
    public final void zzh(int i) {
        this.zze.zzE(i);
    }

    @Override // com.google.android.gms.internal.ads.zzckx
    public final void zzi(final boolean z, final long j) {
        final zzclh zzclhVar = this.zzc.get();
        if (zzclhVar != null) {
            zzcjm.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcnm
                @Override // java.lang.Runnable
                public final void run() {
                    zzclh.this.zzx(z, j);
                }
            });
        }
    }

    public final zzcky zzj() {
        synchronized (this) {
            this.zzh = true;
            notify();
        }
        this.zze.zzG(null);
        zzcky zzckyVar = this.zze;
        this.zze = null;
        return zzckyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzckx
    public final void zzk(String str, Exception exc) {
        zzciz.zzk("Precache error", exc);
        com.google.android.gms.ads.internal.zzt.zzo().zzr(exc, "VideoStreamExoPlayerCache.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzckx
    public final void zzl(String str, Exception exc) {
        zzciz.zzk("Precache exception", exc);
        com.google.android.gms.ads.internal.zzt.zzo().zzr(exc, "VideoStreamExoPlayerCache.onException");
    }

    @Override // com.google.android.gms.internal.ads.zzckx
    public final void zzm(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcnf
    public final void zzn(int i) {
        this.zze.zzF(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcnf
    public final void zzo(int i) {
        this.zze.zzH(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcnf
    public final void zzp(int i) {
        this.zze.zzI(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcnf
    public final boolean zzq(String str) {
        return zzr(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.gms.internal.ads.zzcnf] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v19 */
    @Override // com.google.android.gms.internal.ads.zzcnf
    public final boolean zzr(String str, String[] strArr) {
        String str2;
        String str3;
        zzcno zzcnoVar;
        Exception e;
        Throwable th;
        long j;
        long j2;
        long j3;
        ?? r1;
        String str4;
        long j4;
        long j5;
        long j6;
        long j7;
        zzcno zzcnoVar2 = this;
        String str5 = str;
        zzcnoVar2.zzf = str5;
        String zzu = zzu(str);
        String str6 = IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR;
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            zzcnoVar2.zze.zzA(uriArr, zzcnoVar2.zzb);
            zzclh zzclhVar = zzcnoVar2.zzc.get();
            if (zzclhVar != null) {
                zzclhVar.zzv(zzu, zzcnoVar2);
            }
            Clock zzA = com.google.android.gms.ads.internal.zzt.zzA();
            long currentTimeMillis = zzA.currentTimeMillis();
            long longValue = ((Long) zzbgq.zzc().zzb(zzblj.zzt)).longValue();
            long longValue2 = ((Long) zzbgq.zzc().zzb(zzblj.zzs)).longValue() * 1000;
            long intValue = ((Integer) zzbgq.zzc().zzb(zzblj.zzr)).intValue();
            boolean booleanValue = ((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue();
            long j8 = -1;
            while (true) {
                synchronized (this) {
                    try {
                        if (zzA.currentTimeMillis() - currentTimeMillis > longValue2) {
                            long j9 = longValue2;
                            StringBuilder sb = new StringBuilder(47);
                            sb.append("Timeout reached. Limit: ");
                            sb.append(j9);
                            sb.append(" ms");
                            throw new IOException(sb.toString());
                        } else if (zzcnoVar2.zzg) {
                            throw new IOException("Abort requested before buffering finished. ");
                        } else if (zzcnoVar2.zzh) {
                            break;
                        } else if (zzcnoVar2.zze.zzP()) {
                            long zzx = zzcnoVar2.zze.zzx();
                            if (zzx > 0) {
                                long zzt = zzcnoVar2.zze.zzt();
                                if (zzt != j8) {
                                    try {
                                        j2 = intValue;
                                        j7 = zzx;
                                        j = longValue2;
                                        j4 = longValue;
                                        str4 = zzu;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        zzcnoVar = this;
                                        str3 = str;
                                        str2 = zzu;
                                    }
                                    try {
                                        zzg(str, zzu, zzt, j7, zzt > 0, booleanValue ? zzcnoVar2.zze.zzy() : -1L, booleanValue ? zzcnoVar2.zze.zzv() : -1L, booleanValue ? zzcnoVar2.zze.zzz() : -1L, zzcky.zzq(), zzcky.zzs());
                                        j6 = zzt;
                                        j5 = zzx;
                                        str3 = j7;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        zzcnoVar = this;
                                        str3 = str;
                                        str2 = str4;
                                        try {
                                            throw th;
                                        } catch (Exception e2) {
                                            e = e2;
                                            String str7 = str6;
                                            String message = e.getMessage();
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
                                            sb2.append("Failed to preload url ");
                                            sb2.append(str3);
                                            sb2.append(" Exception: ");
                                            sb2.append(message);
                                            zzciz.zzj(sb2.toString());
                                            com.google.android.gms.ads.internal.zzt.zzo().zzr(e, "VideoStreamExoPlayerCache.preload");
                                            release();
                                            zzcnoVar.zzc(str3, str2, str7, zzw(str7, e));
                                            return false;
                                        }
                                    }
                                } else {
                                    j2 = intValue;
                                    j = longValue2;
                                    j4 = longValue;
                                    str4 = zzu;
                                    j5 = zzx;
                                    j6 = j8;
                                    str3 = intValue;
                                }
                                zzcnoVar = (zzt > j5 ? 1 : (zzt == j5 ? 0 : -1));
                                if (zzcnoVar >= 0) {
                                    zze(str, str4, j5);
                                } else {
                                    try {
                                        zzcno zzcnoVar3 = this;
                                        str3 = str;
                                        str2 = str4;
                                        if (zzcnoVar3.zze.zzu() < j2 || zzt <= 0) {
                                            j3 = j4;
                                            r1 = j6;
                                            zzcnoVar = zzcnoVar3;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        throw th;
                                    }
                                }
                            } else {
                                j2 = intValue;
                                j = longValue2;
                                str3 = str5;
                                str2 = zzu;
                                zzcnoVar = zzcnoVar2;
                                j3 = longValue;
                                r1 = j8;
                            }
                            try {
                                try {
                                    zzcnoVar.wait(j3);
                                } catch (InterruptedException unused) {
                                    throw new IOException("Wait interrupted.");
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str6 = r1;
                                throw th;
                            }
                        } else {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str3 = str5;
                        str2 = zzu;
                        zzcnoVar = zzcnoVar2;
                    }
                }
                longValue = j3;
                zzcnoVar2 = zzcnoVar;
                str5 = str3;
                zzu = str2;
                intValue = j2;
                longValue2 = j;
                j8 = r1;
            }
            return true;
        } catch (Exception e3) {
            e = e3;
            str3 = str5;
            str2 = zzu;
            zzcnoVar = zzcnoVar2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcnf
    public final boolean zzs(String str, String[] strArr, zzcmx zzcmxVar) {
        this.zzf = str;
        this.zzi = zzcmxVar;
        String zzu = zzu(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            this.zze.zzA(uriArr, this.zzb);
            zzclh zzclhVar = this.zzc.get();
            if (zzclhVar != null) {
                zzclhVar.zzv(zzu, this);
            }
            this.zzj = com.google.android.gms.ads.internal.zzt.zzA().currentTimeMillis();
            this.zzk = -1L;
            zzx(0L);
            return true;
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
            sb.append("Failed to preload url ");
            sb.append(str);
            sb.append(" Exception: ");
            sb.append(message);
            zzciz.zzj(sb.toString());
            com.google.android.gms.ads.internal.zzt.zzo().zzr(e, "VideoStreamExoPlayerCache.preload");
            release();
            zzc(str, zzu, IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, zzw(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, e));
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [com.google.android.gms.internal.ads.zzcno, com.google.android.gms.internal.ads.zzcnf] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.google.android.gms.internal.ads.zzcno] */
    /* JADX WARN: Type inference failed for: r2v28 */
    public final /* synthetic */ void zzt() {
        zzcno zzcnoVar;
        String str;
        zzcno zzcnoVar2;
        Exception e;
        zzblh zzc;
        long longValue;
        long intValue;
        Throwable th;
        zzcno zzcnoVar3;
        String str2;
        long j;
        long j2;
        long j3;
        String zzu = zzu(this.zzf);
        String str3 = IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR;
        try {
            zzblb<Long> zzblbVar = zzblj.zzs;
            zzc = zzbgq.zzc();
            longValue = ((Long) zzc.zzb(zzblbVar)).longValue() * 1000;
            intValue = ((Integer) zzbgq.zzc().zzb(zzblj.zzr)).intValue();
            zzcnoVar2 = ((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue();
            try {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            str = zzu;
            zzcnoVar2 = this;
        }
        synchronized (this) {
            try {
                int i = ((com.google.android.gms.ads.internal.zzt.zzA().currentTimeMillis() - this.zzj) > longValue ? 1 : ((com.google.android.gms.ads.internal.zzt.zzA().currentTimeMillis() - this.zzj) == longValue ? 0 : -1));
                if (i <= 0) {
                    try {
                        if (!this.zzg) {
                            if (this.zzh) {
                                zzcnoVar = this;
                            } else if (this.zze.zzP()) {
                                long zzx = this.zze.zzx();
                                if (zzx > 0) {
                                    long zzt = this.zze.zzt();
                                    if (zzt != this.zzk) {
                                        try {
                                            j = intValue;
                                            str2 = zzu;
                                            try {
                                                zzg(this.zzf, zzu, zzt, zzx, zzt > 0, zzcnoVar2 != 0 ? this.zze.zzy() : -1L, zzcnoVar2 != 0 ? this.zze.zzv() : -1L, zzcnoVar2 != 0 ? this.zze.zzz() : -1L, zzcky.zzq(), zzcky.zzs());
                                                zzcnoVar2 = this;
                                                j3 = zzt;
                                                try {
                                                    zzcnoVar2.zzk = j3;
                                                    j2 = zzx;
                                                    zzcnoVar2 = zzcnoVar2;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    str = str2;
                                                    throw th;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                zzcnoVar2 = this;
                                                str = str2;
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            zzcnoVar2 = this;
                                            str = zzu;
                                        }
                                    } else {
                                        j3 = zzt;
                                        j = intValue;
                                        str2 = zzu;
                                        zzcnoVar2 = this;
                                        j2 = zzx;
                                    }
                                    if (j3 >= j2) {
                                        zzcnoVar2.zze(zzcnoVar2.zzf, str2, j2);
                                        zzcnoVar = zzcnoVar2;
                                    } else {
                                        int i2 = (zzcnoVar2.zze.zzu() > j ? 1 : (zzcnoVar2.zze.zzu() == j ? 0 : -1));
                                        zzcnoVar3 = zzcnoVar2;
                                        if (i2 >= 0) {
                                            zzcnoVar3 = zzcnoVar2;
                                            if (j3 > 0) {
                                                zzcnoVar = zzcnoVar2;
                                            }
                                        }
                                    }
                                } else {
                                    zzcnoVar3 = this;
                                }
                                zzcnoVar3.zzx(((Long) zzbgq.zzc().zzb(zzblj.zzt)).longValue());
                                return;
                            } else {
                                throw new IOException("ExoPlayer was released during preloading.");
                            }
                            com.google.android.gms.ads.internal.zzt.zzy().zzc(zzcnoVar.zzi);
                        }
                        throw new IOException("Abort requested before buffering finished. ");
                    } catch (Throwable th6) {
                        th = th6;
                        str3 = zzc;
                        str = i;
                    }
                } else {
                    str = zzu;
                    zzcnoVar2 = this;
                    str3 = "downloadTimeout";
                    try {
                        StringBuilder sb = new StringBuilder(47);
                        sb.append("Timeout reached. Limit: ");
                        sb.append(longValue);
                        sb.append(" ms");
                        throw new IOException(sb.toString());
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                str = zzu;
                zzcnoVar2 = this;
            }
            try {
                throw th;
            } catch (Exception e3) {
                e = e3;
                String str4 = str3;
                String str5 = zzcnoVar2.zzf;
                String message = e.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 34 + String.valueOf(message).length());
                sb2.append("Failed to preload url ");
                sb2.append(str5);
                sb2.append(" Exception: ");
                sb2.append(message);
                zzciz.zzj(sb2.toString());
                com.google.android.gms.ads.internal.zzt.zzo().zzr(e, "VideoStreamExoPlayerCache.preload");
                release();
                zzcnoVar2.zzc(zzcnoVar2.zzf, str, str4, zzw(str4, e));
                zzcnoVar = zzcnoVar2;
                com.google.android.gms.ads.internal.zzt.zzy().zzc(zzcnoVar.zzi);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzckx
    public final void zzv() {
        zzciz.zzj("Precache onRenderedFirstFrame");
    }
}
