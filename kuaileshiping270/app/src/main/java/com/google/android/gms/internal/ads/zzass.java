package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import com.google.android.exoplayer2.C1080C;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Stack;

/* loaded from: classes6.dex */
public final class zzass implements zzarj {
    public static final zzarl zza = new zzasp();
    public static final int zzb = zzaxb.zzg("seig");
    public static final byte[] zzc = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public final SparseArray<zzasr> zzd;
    public final zzawu zze;
    public final zzawu zzf;
    public final zzawu zzg;
    public final zzawu zzh;
    public final zzawu zzi;
    public final byte[] zzj;
    public final Stack<zzase> zzk;
    public final LinkedList<zzasq> zzl;
    public int zzm;
    public int zzn;
    public long zzo;
    public int zzp;
    public zzawu zzq;
    public long zzr;
    public long zzs;
    public zzasr zzt;
    public int zzu;
    public int zzv;
    public int zzw;
    public zzark zzx;
    public boolean zzy;

    public zzass() {
        this(0, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzarf zza(java.util.List<com.google.android.gms.internal.ads.zzasf> r14) {
        /*
            int r0 = r14.size()
            r1 = 0
            r2 = 0
            r4 = r2
            r3 = 0
        L8:
            if (r3 >= r0) goto Lac
            java.lang.Object r5 = r14.get(r3)
            com.google.android.gms.internal.ads.zzasf r5 = (com.google.android.gms.internal.ads.zzasf) r5
            int r6 = r5.zzaR
            int r7 = com.google.android.gms.internal.ads.zzasg.zzX
            if (r6 != r7) goto La8
            if (r4 != 0) goto L1d
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L1d:
            com.google.android.gms.internal.ads.zzawu r5 = r5.zza
            byte[] r5 = r5.zza
            com.google.android.gms.internal.ads.zzawu r6 = new com.google.android.gms.internal.ads.zzawu
            r6.<init>(r5)
            int r7 = r6.zzd()
            r8 = 32
            if (r7 >= r8) goto L30
        L2e:
            r6 = r2
            goto L93
        L30:
            r6.zzv(r1)
            int r7 = r6.zze()
            int r8 = r6.zza()
            int r8 = r8 + 4
            if (r7 == r8) goto L40
            goto L2e
        L40:
            int r7 = r6.zze()
            int r8 = com.google.android.gms.internal.ads.zzasg.zzX
            if (r7 == r8) goto L49
            goto L2e
        L49:
            int r7 = r6.zze()
            int r7 = com.google.android.gms.internal.ads.zzasg.zzf(r7)
            r8 = 1
            if (r7 <= r8) goto L67
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r8 = 37
            r6.<init>(r8)
            java.lang.String r8 = "Unsupported pssh version: "
            r6.append(r8)
            r6.append(r7)
            r6.toString()
            goto L2e
        L67:
            java.util.UUID r9 = new java.util.UUID
            long r10 = r6.zzl()
            long r12 = r6.zzl()
            r9.<init>(r10, r12)
            if (r7 != r8) goto L7f
            int r7 = r6.zzi()
            int r7 = r7 * 16
            r6.zzw(r7)
        L7f:
            int r7 = r6.zzi()
            int r8 = r6.zza()
            if (r7 == r8) goto L8a
            goto L2e
        L8a:
            byte[] r8 = new byte[r7]
            r6.zzq(r8, r1, r7)
            android.util.Pair r6 = android.util.Pair.create(r9, r8)
        L93:
            if (r6 != 0) goto L97
            r6 = r2
            goto L9b
        L97:
            java.lang.Object r6 = r6.first
            java.util.UUID r6 = (java.util.UUID) r6
        L9b:
            if (r6 != 0) goto L9e
            goto La8
        L9e:
            com.google.android.gms.internal.ads.zzare r7 = new com.google.android.gms.internal.ads.zzare
            java.lang.String r8 = "video/mp4"
            r7.<init>(r6, r8, r5, r1)
            r4.add(r7)
        La8:
            int r3 = r3 + 1
            goto L8
        Lac:
            if (r4 != 0) goto Laf
            return r2
        Laf:
            com.google.android.gms.internal.ads.zzarf r14 = new com.google.android.gms.internal.ads.zzarf
            r14.<init>(r4)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzass.zza(java.util.List):com.google.android.gms.internal.ads.zzarf");
    }

    private final void zzb() {
        this.zzm = 0;
        this.zzp = 0;
    }

    public static void zzc(zzawu zzawuVar, int i, zzata zzataVar) throws zzapj {
        zzawuVar.zzv(i + 8);
        int zze = zzasg.zze(zzawuVar.zze());
        if ((zze & 1) == 0) {
            boolean z = (zze & 2) != 0;
            int zzi = zzawuVar.zzi();
            int i2 = zzataVar.zze;
            if (zzi == i2) {
                Arrays.fill(zzataVar.zzm, 0, zzi, z);
                zzataVar.zza(zzawuVar.zza());
                zzawuVar.zzq(zzataVar.zzp.zza, 0, zzataVar.zzo);
                zzataVar.zzp.zzv(0);
                zzataVar.zzq = false;
                return;
            }
            StringBuilder sb = new StringBuilder(41);
            sb.append("Length mismatch: ");
            sb.append(zzi);
            sb.append(", ");
            sb.append(i2);
            throw new zzapj(sb.toString());
        }
        throw new zzapj("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x0637, code lost:
        zzb();
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x063b, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x059f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzh(long r50) throws com.google.android.gms.internal.ads.zzapj {
        /*
            Method dump skipped, instructions count: 1596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzass.zzh(long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final void zzd(zzark zzarkVar) {
        this.zzx = zzarkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final void zze(long j, long j2) {
        int size = this.zzd.size();
        for (int i = 0; i < size; i++) {
            this.zzd.valueAt(i).zzb();
        }
        this.zzl.clear();
        this.zzk.clear();
        zzb();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
        r2 = r24.zzt;
        r3 = r2.zza;
        r5 = r3.zzh;
        r9 = r2.zze;
        r5 = r5[r9];
        r24.zzu = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
        if (r3.zzl == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
        r5 = r3.zzp;
        r10 = r3.zza.zza;
        r11 = r3.zzn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
        if (r11 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0093, code lost:
        r11 = r2.zzc.zzh[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
        r10 = r11.zza;
        r3 = r3.zzm[r9];
        r9 = r24.zzh;
        r11 = r9.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
        if (true == r3) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a7, code lost:
        r12 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a9, code lost:
        r11[0] = (byte) (r12 | r10);
        r9.zzv(0);
        r2 = r2.zzb;
        r2.zzb(r24.zzh, 1);
        r2.zzb(r5, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ba, code lost:
        if (r3 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bc, code lost:
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00be, code lost:
        r3 = r5.zzj();
        r5.zzw(-2);
        r3 = (r3 * 6) + 2;
        r2.zzb(r5, r3);
        r10 = (r10 + 1) + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ce, code lost:
        r24.zzv = r10;
        r5 = r24.zzu + r10;
        r24.zzu = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d7, code lost:
        r24.zzv = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00df, code lost:
        if (r24.zzt.zzc.zzg != 1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e1, code lost:
        r24.zzu = r5 - 8;
        r1.zzi(8, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e8, code lost:
        r24.zzm = 4;
        r24.zzw = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ed, code lost:
        r2 = r24.zzt;
        r3 = r2.zza;
        r5 = r2.zzc;
        r9 = r2.zzb;
        r2 = r2.zze;
        r6 = r5.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f9, code lost:
        if (r6 != 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fb, code lost:
        r4 = r24.zzv;
        r6 = r24.zzu;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ff, code lost:
        if (r4 >= r6) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0101, code lost:
        r24.zzv += r9.zzd(r1, r6 - r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010c, code lost:
        r10 = r24.zzf.zza;
        r10[0] = 0;
        r10[1] = 0;
        r10[2] = 0;
        r4 = r6 + 1;
        r6 = 4 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011f, code lost:
        if (r24.zzv >= r24.zzu) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0121, code lost:
        r11 = r24.zzw;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0123, code lost:
        if (r11 != 0) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0125, code lost:
        r1.zzh(r10, r6, r4, false);
        r24.zzf.zzv(0);
        r24.zzw = r24.zzf.zzi() - 1;
        r24.zze.zzv(0);
        r9.zzb(r24.zze, 4);
        r9.zzb(r24.zzf, 1);
        r24.zzv += 5;
        r24.zzu += r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0153, code lost:
        r11 = r9.zzd(r1, r11, false);
        r24.zzv += r11;
        r24.zzw -= r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0162, code lost:
        r10 = (r3.zzj[r2] + r3.zzi[r2]) * 1000;
        r1 = r3.zzl;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0172, code lost:
        if (true == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0174, code lost:
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0176, code lost:
        r4 = 1073741824;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0178, code lost:
        r12 = r4 | (r3.zzk[r2] ? 1 : 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x017e, code lost:
        if (r1 == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0180, code lost:
        r1 = r3.zzn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0182, code lost:
        if (r1 != null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0184, code lost:
        r1 = r5.zzh[r3.zza.zza];
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x018c, code lost:
        r2 = r24.zzt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0190, code lost:
        if (r1 == r2.zzi) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0192, code lost:
        r2 = new com.google.android.gms.internal.ads.zzarr(1, r1.zzb);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019a, code lost:
        r2 = r2.zzh;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019c, code lost:
        r15 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x019e, code lost:
        r1 = null;
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a0, code lost:
        r2 = r24.zzt;
        r2.zzh = r15;
        r2.zzi = r1;
        r9.zzc(r10, r12, r24.zzu, 0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b2, code lost:
        if (r24.zzl.isEmpty() == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01b4, code lost:
        r1 = r24.zzt;
        r1.zze++;
        r2 = r1.zzf + 1;
        r1.zzf = r2;
        r3 = r3.zzg;
        r4 = r1.zzg;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c6, code lost:
        if (r2 != r3[r4]) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01c8, code lost:
        r1.zzg = r4 + 1;
        r1.zzf = 0;
        r24.zzt = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01d0, code lost:
        r24.zzm = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d3, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01d4, code lost:
        r2 = r24.zzl.removeFirst();
        r3 = r2.zzb;
        r2 = r2.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01e1, code lost:
        throw null;
     */
    @Override // com.google.android.gms.internal.ads.zzarj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzf(com.google.android.gms.internal.ads.zzari r25, com.google.android.gms.internal.ads.zzaro r26) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzass.zzf(com.google.android.gms.internal.ads.zzari, com.google.android.gms.internal.ads.zzaro):int");
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final boolean zzg(zzari zzariVar) throws IOException, InterruptedException {
        return zzasx.zza(zzariVar);
    }

    public zzass(int i, zzawy zzawyVar, zzasy zzasyVar) {
        this.zzi = new zzawu(16);
        this.zze = new zzawu(zzaws.zza);
        this.zzf = new zzawu(5);
        this.zzg = new zzawu();
        this.zzh = new zzawu(1);
        this.zzj = new byte[16];
        this.zzk = new Stack<>();
        this.zzl = new LinkedList<>();
        this.zzd = new SparseArray<>();
        this.zzs = C1080C.TIME_UNSET;
        zzb();
    }
}
