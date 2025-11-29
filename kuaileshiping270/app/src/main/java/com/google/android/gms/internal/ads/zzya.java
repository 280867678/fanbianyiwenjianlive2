package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzya implements zzwp {
    public static final zzww zza = zzxz.zza;
    public static final int[] zzb = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] zzc = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] zzd = zzfn.zzW("#!AMR\n");
    public static final byte[] zze = zzfn.zzW("#!AMR-WB\n");
    public static final int zzf = zzc[8];
    public final byte[] zzg;
    public boolean zzh;
    public long zzi;
    public int zzj;
    public int zzk;
    public boolean zzl;
    public int zzm;
    public int zzn;
    public long zzo;
    public zzws zzp;
    public zzxt zzq;
    public zzxp zzr;
    public boolean zzs;

    public zzya() {
        this(0);
    }

    public zzya(int i) {
        this.zzg = new byte[1];
        this.zzm = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039 A[Catch: EOFException -> 0x0098, TryCatch #0 {EOFException -> 0x0098, blocks: (B:4:0x0007, B:6:0x001b, B:20:0x0039, B:21:0x003e, B:22:0x0042, B:31:0x005c, B:32:0x007f, B:33:0x0080, B:34:0x0097), top: B:44:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[Catch: EOFException -> 0x0098, TryCatch #0 {EOFException -> 0x0098, blocks: (B:4:0x0007, B:6:0x001b, B:20:0x0039, B:21:0x003e, B:22:0x0042, B:31:0x005c, B:32:0x007f, B:33:0x0080, B:34:0x0097), top: B:44:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"trackOutput"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zze(com.google.android.gms.internal.ads.zzwq r12) throws java.io.IOException {
        /*
            r11 = this;
            int r0 = r11.zzk
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L99
            r12.zzj()     // Catch: java.io.EOFException -> L98
            byte[] r0 = r11.zzg     // Catch: java.io.EOFException -> L98
            r4 = r12
            com.google.android.gms.internal.ads.zzwk r4 = (com.google.android.gms.internal.ads.zzwk) r4     // Catch: java.io.EOFException -> L98
            r4.zzm(r0, r3, r2, r3)     // Catch: java.io.EOFException -> L98
            byte[] r0 = r11.zzg     // Catch: java.io.EOFException -> L98
            r0 = r0[r3]     // Catch: java.io.EOFException -> L98
            r4 = r0 & 131(0x83, float:1.84E-43)
            r5 = 0
            if (r4 > 0) goto L80
            int r0 = r0 >> 3
            r0 = r0 & 15
            boolean r4 = r11.zzh     // Catch: java.io.EOFException -> L98
            if (r4 == 0) goto L2c
            r6 = 10
            if (r0 < r6) goto L37
            r6 = 13
            if (r0 <= r6) goto L2c
            goto L37
        L2c:
            if (r4 != 0) goto L55
            r6 = 12
            if (r0 < r6) goto L37
            r6 = 14
            if (r0 > r6) goto L37
            goto L55
        L37:
            if (r4 == 0) goto L3e
            int[] r4 = com.google.android.gms.internal.ads.zzya.zzc     // Catch: java.io.EOFException -> L98
            r0 = r4[r0]     // Catch: java.io.EOFException -> L98
            goto L42
        L3e:
            int[] r4 = com.google.android.gms.internal.ads.zzya.zzb     // Catch: java.io.EOFException -> L98
            r0 = r4[r0]     // Catch: java.io.EOFException -> L98
        L42:
            r11.zzj = r0     // Catch: java.io.EOFException -> L98
            r11.zzk = r0
            int r4 = r11.zzm
            if (r4 != r1) goto L4d
            r11.zzm = r0
            r4 = r0
        L4d:
            if (r4 != r0) goto L99
            int r4 = r11.zzn
            int r4 = r4 + r2
            r11.zzn = r4
            goto L99
        L55:
            java.lang.String r12 = "WB"
            java.lang.String r3 = "NB"
            if (r2 == r4) goto L5c
            r12 = r3
        L5c:
            int r2 = r12.length()     // Catch: java.io.EOFException -> L98
            int r2 = r2 + 35
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.EOFException -> L98
            r3.<init>(r2)     // Catch: java.io.EOFException -> L98
            java.lang.String r2 = "Illegal AMR "
            r3.append(r2)     // Catch: java.io.EOFException -> L98
            r3.append(r12)     // Catch: java.io.EOFException -> L98
            java.lang.String r12 = " frame type "
            r3.append(r12)     // Catch: java.io.EOFException -> L98
            r3.append(r0)     // Catch: java.io.EOFException -> L98
            java.lang.String r12 = r3.toString()     // Catch: java.io.EOFException -> L98
            com.google.android.gms.internal.ads.zzbj r12 = com.google.android.gms.internal.ads.zzbj.zza(r12, r5)     // Catch: java.io.EOFException -> L98
            throw r12     // Catch: java.io.EOFException -> L98
        L80:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.io.EOFException -> L98
            r2 = 42
            r12.<init>(r2)     // Catch: java.io.EOFException -> L98
            java.lang.String r2 = "Invalid padding bits for frame header "
            r12.append(r2)     // Catch: java.io.EOFException -> L98
            r12.append(r0)     // Catch: java.io.EOFException -> L98
            java.lang.String r12 = r12.toString()     // Catch: java.io.EOFException -> L98
            com.google.android.gms.internal.ads.zzbj r12 = com.google.android.gms.internal.ads.zzbj.zza(r12, r5)     // Catch: java.io.EOFException -> L98
            throw r12     // Catch: java.io.EOFException -> L98
        L98:
            return r1
        L99:
            com.google.android.gms.internal.ads.zzxt r4 = r11.zzq
            int r12 = com.google.android.gms.internal.ads.zzxr.zza(r4, r12, r0, r2)
            if (r12 != r1) goto La2
            return r1
        La2:
            int r0 = r11.zzk
            int r0 = r0 - r12
            r11.zzk = r0
            if (r0 <= 0) goto Laa
            return r3
        Laa:
            com.google.android.gms.internal.ads.zzxt r4 = r11.zzq
            long r5 = r11.zzi
            r7 = 1
            int r8 = r11.zzj
            r9 = 0
            r10 = 0
            r4.zzs(r5, r7, r8, r9, r10)
            long r0 = r11.zzi
            r4 = 20000(0x4e20, double:9.8813E-320)
            long r0 = r0 + r4
            r11.zzi = r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzya.zze(com.google.android.gms.internal.ads.zzwq):int");
    }

    public static boolean zzf(zzwq zzwqVar, byte[] bArr) throws IOException {
        zzwqVar.zzj();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        ((zzwk) zzwqVar).zzm(bArr2, 0, length, false);
        return Arrays.equals(bArr2, bArr);
    }

    private final boolean zzg(zzwq zzwqVar) throws IOException {
        if (zzf(zzwqVar, zzd)) {
            this.zzh = false;
            ((zzwk) zzwqVar).zzo(zzd.length, false);
            return true;
        } else if (!zzf(zzwqVar, zze)) {
            return false;
        } else {
            this.zzh = true;
            ((zzwk) zzwqVar).zzo(zze.length, false);
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final int zza(zzwq zzwqVar, zzxm zzxmVar) throws IOException {
        zzdy.zzb(this.zzq);
        int i = zzfn.zza;
        if (zzwqVar.zze() != 0 || zzg(zzwqVar)) {
            if (!this.zzs) {
                this.zzs = true;
                boolean z = this.zzh;
                String str = true != z ? MimeTypes.AUDIO_AMR_NB : MimeTypes.AUDIO_AMR_WB;
                int i2 = true != z ? 8000 : AmrExtractor.SAMPLE_RATE_WB;
                zzxt zzxtVar = this.zzq;
                zzz zzzVar = new zzz();
                zzzVar.zzS(str);
                zzzVar.zzL(zzf);
                zzzVar.zzw(1);
                zzzVar.zzT(i2);
                zzxtVar.zzk(zzzVar.zzY());
            }
            int zze2 = zze(zzwqVar);
            if (this.zzl) {
                return zze2;
            }
            zzxo zzxoVar = new zzxo(C1080C.TIME_UNSET, 0L);
            this.zzr = zzxoVar;
            this.zzp.zzL(zzxoVar);
            this.zzl = true;
            return zze2;
        }
        throw zzbj.zza("Could not find AMR header.", null);
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzp = zzwsVar;
        this.zzq = zzwsVar.zzv(0, 1);
        zzwsVar.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzc(long j, long j2) {
        this.zzi = 0L;
        this.zzj = 0;
        this.zzk = 0;
        this.zzo = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final boolean zzd(zzwq zzwqVar) throws IOException {
        return zzg(zzwqVar);
    }
}
