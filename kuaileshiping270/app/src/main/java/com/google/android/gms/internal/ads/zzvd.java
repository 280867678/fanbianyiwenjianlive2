package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.video.VideoFrameReleaseTimeHelper;

/* loaded from: classes6.dex */
public final class zzvd {
    public final zzus zza = new zzus();
    @Nullable
    public final zzuz zzb;
    @Nullable
    public final zzvc zzc;
    public boolean zzd;
    @Nullable
    public Surface zze;
    public float zzf;
    public float zzg;
    public float zzh;
    public float zzi;
    public int zzj;
    public long zzk;
    public long zzl;
    public long zzm;
    public long zzn;
    public long zzo;
    public long zzp;
    public long zzq;

    public zzvd(@Nullable Context context) {
        zzuz zzuzVar;
        zzvc zzvcVar = null;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            zzuzVar = zzfn.zza >= 17 ? zzvb.zzc(applicationContext) : null;
            if (zzuzVar == null) {
                zzuzVar = zzva.zzc(applicationContext);
            }
        } else {
            zzuzVar = null;
        }
        this.zzb = zzuzVar;
        this.zzc = zzuzVar != null ? zzvc.zza() : zzvcVar;
        this.zzk = C1080C.TIME_UNSET;
        this.zzl = C1080C.TIME_UNSET;
        this.zzf = -1.0f;
        this.zzi = 1.0f;
        this.zzj = 0;
    }

    public static /* synthetic */ void zzb(zzvd zzvdVar, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            zzvdVar.zzk = refreshRate;
            zzvdVar.zzl = (refreshRate * 80) / 100;
            return;
        }
        zzvdVar.zzk = C1080C.TIME_UNSET;
        zzvdVar.zzl = C1080C.TIME_UNSET;
    }

    private final void zzm() {
        Surface surface;
        if (zzfn.zza >= 30 && (surface = this.zze) != null && this.zzj != Integer.MIN_VALUE && this.zzh != 0.0f) {
            this.zzh = 0.0f;
            zzuy.zza(surface, 0.0f);
        }
    }

    private final void zzn() {
        this.zzm = 0L;
        this.zzp = -1L;
        this.zzn = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
        if (java.lang.Math.abs(r0 - r10.zzg) >= r2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
        if (r10.zza.zzb() >= 30) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
        if (r3 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzo() {
        /*
            r10 = this;
            int r0 = com.google.android.gms.internal.ads.zzfn.zza
            r1 = 30
            if (r0 < r1) goto L6d
            android.view.Surface r0 = r10.zze
            if (r0 != 0) goto Lb
            goto L6d
        Lb:
            com.google.android.gms.internal.ads.zzus r0 = r10.zza
            boolean r0 = r0.zzg()
            if (r0 == 0) goto L1a
            com.google.android.gms.internal.ads.zzus r0 = r10.zza
            float r0 = r0.zza()
            goto L1c
        L1a:
            float r0 = r10.zzf
        L1c:
            float r2 = r10.zzg
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L23
            return
        L23:
            r3 = 1
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 == 0) goto L58
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L58
            com.google.android.gms.internal.ads.zzus r1 = r10.zza
            boolean r1 = r1.zzg()
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L4b
            com.google.android.gms.internal.ads.zzus r1 = r10.zza
            long r6 = r1.zzd()
            r8 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 < 0) goto L4b
            r2 = 1017370378(0x3ca3d70a, float:0.02)
        L4b:
            float r1 = r10.zzg
            float r1 = r0 - r1
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L63
            goto L64
        L58:
            if (r6 != 0) goto L68
            com.google.android.gms.internal.ads.zzus r2 = r10.zza
            int r2 = r2.zzb()
            if (r2 < r1) goto L63
            goto L64
        L63:
            r3 = 0
        L64:
            if (r3 == 0) goto L67
            goto L68
        L67:
            return
        L68:
            r10.zzg = r0
            r10.zzp(r5)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvd.zzo():void");
    }

    private final void zzp(boolean z) {
        Surface surface;
        if (zzfn.zza >= 30 && (surface = this.zze) != null && this.zzj != Integer.MIN_VALUE) {
            float f = 0.0f;
            if (this.zzd) {
                float f2 = this.zzg;
                if (f2 != -1.0f) {
                    f = this.zzi * f2;
                }
            }
            if (z || this.zzh != f) {
                this.zzh = f;
                zzuy.zza(surface, f);
            }
        }
    }

    public final long zza(long j) {
        long j2;
        if (this.zzp != -1 && this.zza.zzg()) {
            long zzc = this.zzq + (((float) (this.zza.zzc() * (this.zzm - this.zzp))) / this.zzi);
            if (Math.abs(j - zzc) <= VideoFrameReleaseTimeHelper.MAX_ALLOWED_DRIFT_NS) {
                j = zzc;
            } else {
                zzn();
            }
        }
        this.zzn = this.zzm;
        this.zzo = j;
        zzvc zzvcVar = this.zzc;
        if (zzvcVar == null || this.zzk == C1080C.TIME_UNSET) {
            return j;
        }
        long j3 = zzvcVar.zza;
        if (j3 == C1080C.TIME_UNSET) {
            return j;
        }
        long j4 = this.zzk;
        long j5 = j3 + (((j - j3) / j4) * j4);
        if (j <= j5) {
            j2 = j5 - j4;
        } else {
            j5 = j4 + j5;
            j2 = j5;
        }
        if (j5 - j >= j - j2) {
            j5 = j2;
        }
        return j5 - this.zzl;
    }

    public final void zzc() {
        zzuz zzuzVar = this.zzb;
        if (zzuzVar != null) {
            zzuzVar.zza();
            zzvc zzvcVar = this.zzc;
            if (zzvcVar != null) {
                zzvcVar.zzc();
                return;
            }
            throw null;
        }
    }

    public final void zzd() {
        if (this.zzb != null) {
            zzvc zzvcVar = this.zzc;
            if (zzvcVar != null) {
                zzvcVar.zzb();
                this.zzb.zzb(new zzux(this));
                return;
            }
            throw null;
        }
    }

    public final void zze(float f) {
        this.zzf = f;
        this.zza.zzf();
        zzo();
    }

    public final void zzf(long j) {
        long j2 = this.zzn;
        if (j2 != -1) {
            this.zzp = j2;
            this.zzq = this.zzo;
        }
        this.zzm++;
        this.zza.zze(j * 1000);
        zzo();
    }

    public final void zzg(float f) {
        this.zzi = f;
        zzn();
        zzp(false);
    }

    public final void zzh() {
        zzn();
    }

    public final void zzi() {
        this.zzd = true;
        zzn();
        zzp(false);
    }

    public final void zzj() {
        this.zzd = false;
        zzm();
    }

    public final void zzk(@Nullable Surface surface) {
        if (true == (surface instanceof zzuq)) {
            surface = null;
        }
        if (this.zze != surface) {
            zzm();
            this.zze = surface;
            zzp(true);
        }
    }

    public final void zzl(int i) {
        if (this.zzj != i) {
            this.zzj = i;
            zzp(true);
        }
    }
}
