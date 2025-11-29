package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzpg implements zzpy, zzpx {
    public final zzpy zza;
    public long zzb;
    @Nullable
    public zzpx zzc;
    public zzpf[] zzd = new zzpf[0];
    public long zze = 0;

    public zzpg(zzpy zzpyVar, boolean z, long j, long j2) {
        this.zza = zzpyVar;
        this.zzb = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final long zza(long j, zzio zzioVar) {
        if (j == 0) {
            return 0L;
        }
        long zzo = zzfn.zzo(zzioVar.zzf, 0L, j);
        long j2 = zzioVar.zzg;
        long j3 = this.zzb;
        long zzo2 = zzfn.zzo(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        if (!(zzo == zzioVar.zzf && zzo2 == zzioVar.zzg)) {
            zzioVar = new zzio(zzo, zzo2);
        }
        return this.zza.zza(j, zzioVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final long zzb() {
        long zzb = this.zza.zzb();
        if (zzb != Long.MIN_VALUE) {
            long j = this.zzb;
            if (j == Long.MIN_VALUE || zzb < j) {
                return zzb;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final long zzc() {
        long zzc = this.zza.zzc();
        if (zzc != Long.MIN_VALUE) {
            long j = this.zzb;
            if (j == Long.MIN_VALUE || zzc < j) {
                return zzc;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final long zzd() {
        if (zzp()) {
            long j = this.zze;
            this.zze = C1080C.TIME_UNSET;
            long zzd = zzd();
            return zzd != C1080C.TIME_UNSET ? zzd : j;
        }
        long zzd2 = this.zza.zzd();
        if (zzd2 == C1080C.TIME_UNSET) {
            return C1080C.TIME_UNSET;
        }
        boolean z = false;
        zzdy.zzf(zzd2 >= 0);
        long j2 = this.zzb;
        if (j2 == Long.MIN_VALUE || zzd2 <= j2) {
            z = true;
        }
        zzdy.zzf(z);
        return zzd2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        if (r0 > r8) goto L17;
     */
    @Override // com.google.android.gms.internal.ads.zzpy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long zze(long r8) {
        /*
            r7 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7.zze = r0
            com.google.android.gms.internal.ads.zzpf[] r0 = r7.zzd
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.zzc()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.android.gms.internal.ads.zzpy r0 = r7.zza
            long r0 = r0.zze(r8)
            r3 = 1
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 == 0) goto L35
            r8 = 0
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 < 0) goto L36
            long r8 = r7.zzb
            r4 = -9223372036854775808
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 == 0) goto L35
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 > 0) goto L36
        L35:
            r2 = 1
        L36:
            com.google.android.gms.internal.ads.zzdy.zzf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpg.zze(long):long");
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final zzch zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzro
    public final /* bridge */ /* synthetic */ void zzg(zzpy zzpyVar) {
        zzpx zzpxVar = this.zzc;
        if (zzpxVar != null) {
            zzpxVar.zzg(this);
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final void zzh(long j, boolean z) {
        this.zza.zzh(j, false);
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final void zzi(zzpy zzpyVar) {
        zzpx zzpxVar = this.zzc;
        if (zzpxVar != null) {
            zzpxVar.zzi(this);
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final void zzj() throws IOException {
        this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final void zzk(zzpx zzpxVar, long j) {
        this.zzc = zzpxVar;
        this.zza.zzk(this, j);
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final void zzl(long j) {
        this.zza.zzl(j);
    }

    public final void zzm(long j, long j2) {
        this.zzb = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final boolean zzn(long j) {
        return this.zza.zzn(j);
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final boolean zzo() {
        return this.zza.zzo();
    }

    public final boolean zzp() {
        return this.zze != C1080C.TIME_UNSET;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        if (r4 > r7) goto L17;
     */
    @Override // com.google.android.gms.internal.ads.zzpy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long zzq(com.google.android.gms.internal.ads.zzsb[] r14, boolean[] r15, com.google.android.gms.internal.ads.zzrn[] r16, boolean[] r17, long r18) {
        /*
            r13 = this;
            r0 = r13
            r1 = r16
            int r2 = r1.length
            com.google.android.gms.internal.ads.zzpf[] r3 = new com.google.android.gms.internal.ads.zzpf[r2]
            r0.zzd = r3
            com.google.android.gms.internal.ads.zzrn[] r2 = new com.google.android.gms.internal.ads.zzrn[r2]
            r3 = 0
            r4 = 0
        Lc:
            int r5 = r1.length
            r11 = 0
            if (r4 >= r5) goto L21
            com.google.android.gms.internal.ads.zzpf[] r5 = r0.zzd
            r6 = r1[r4]
            com.google.android.gms.internal.ads.zzpf r6 = (com.google.android.gms.internal.ads.zzpf) r6
            r5[r4] = r6
            if (r6 == 0) goto L1c
            com.google.android.gms.internal.ads.zzrn r11 = r6.zza
        L1c:
            r2[r4] = r11
            int r4 = r4 + 1
            goto Lc
        L21:
            com.google.android.gms.internal.ads.zzpy r4 = r0.zza
            r5 = r14
            r6 = r15
            r7 = r2
            r8 = r17
            r9 = r18
            long r4 = r4.zzq(r5, r6, r7, r8, r9)
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.zze = r6
            r6 = 1
            int r7 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r7 == 0) goto L4e
            r7 = 0
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 < 0) goto L4d
            long r7 = r0.zzb
            r9 = -9223372036854775808
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 == 0) goto L4e
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 > 0) goto L4d
            goto L4e
        L4d:
            r6 = 0
        L4e:
            com.google.android.gms.internal.ads.zzdy.zzf(r6)
        L51:
            int r6 = r1.length
            if (r3 >= r6) goto L77
            r6 = r2[r3]
            if (r6 != 0) goto L5d
            com.google.android.gms.internal.ads.zzpf[] r6 = r0.zzd
            r6[r3] = r11
            goto L6e
        L5d:
            com.google.android.gms.internal.ads.zzpf[] r7 = r0.zzd
            r8 = r7[r3]
            if (r8 == 0) goto L67
            com.google.android.gms.internal.ads.zzrn r8 = r8.zza
            if (r8 == r6) goto L6e
        L67:
            com.google.android.gms.internal.ads.zzpf r8 = new com.google.android.gms.internal.ads.zzpf
            r8.<init>(r13, r6)
            r7[r3] = r8
        L6e:
            com.google.android.gms.internal.ads.zzpf[] r6 = r0.zzd
            r6 = r6[r3]
            r1[r3] = r6
            int r3 = r3 + 1
            goto L51
        L77:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpg.zzq(com.google.android.gms.internal.ads.zzsb[], boolean[], com.google.android.gms.internal.ads.zzrn[], boolean[], long):long");
    }
}
