package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes6.dex */
public final class zzaca implements zzwp {
    public static final zzww zza = zzabw.zza;
    public static final byte[] zzb = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final zzab zzc;
    public int zzA;
    public int zzB;
    public boolean zzC;
    public zzws zzD;
    public zzxt[] zzE;
    public zzxt[] zzF;
    public boolean zzG;
    public final List<zzab> zzd;
    public final SparseArray<zzabz> zze;
    public final zzfd zzf;
    public final zzfd zzg;
    public final zzfd zzh;
    public final byte[] zzi;
    public final zzfd zzj;
    public final zzyx zzk;
    public final zzfd zzl;
    public final ArrayDeque<zzabl> zzm;
    public final ArrayDeque<zzaby> zzn;
    public int zzo;
    public int zzp;
    public long zzq;
    public int zzr;
    @Nullable
    public zzfd zzs;
    public long zzt;
    public int zzu;
    public long zzv;
    public long zzw;
    public long zzx;
    @Nullable
    public zzabz zzy;
    public int zzz;

    static {
        zzz zzzVar = new zzz();
        zzzVar.zzS(MimeTypes.APPLICATION_EMSG);
        zzc = zzzVar.zzY();
    }

    public zzaca() {
        this(0, null);
    }

    public static int zze(int i) throws zzbj {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw zzbj.zza(sb.toString(), null);
    }

    @Nullable
    public static zzs zzf(List<zzabm> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            zzabm zzabmVar = list.get(i);
            if (zzabmVar.zzd == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] zzH = zzabmVar.zza.zzH();
                UUID zza2 = zzach.zza(zzH);
                if (zza2 != null) {
                    arrayList.add(new zzr(zza2, null, MimeTypes.VIDEO_MP4, zzH));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new zzs(arrayList);
    }

    private final void zzg() {
        this.zzo = 0;
        this.zzr = 0;
    }

    public static void zzh(zzfd zzfdVar, int i, zzacm zzacmVar) throws zzbj {
        zzfdVar.zzF(i + 8);
        int zze = zzfdVar.zze() & 16777215;
        if ((zze & 1) == 0) {
            boolean z = (zze & 2) != 0;
            int zzn = zzfdVar.zzn();
            if (zzn == 0) {
                Arrays.fill(zzacmVar.zzm, 0, zzacmVar.zze, false);
                return;
            }
            int i2 = zzacmVar.zze;
            if (zzn == i2) {
                Arrays.fill(zzacmVar.zzm, 0, zzn, z);
                zzacmVar.zzb(zzfdVar.zza());
                zzfdVar.zzB(zzacmVar.zzo.zzH(), 0, zzacmVar.zzo.zzd());
                zzacmVar.zzo.zzF(0);
                zzacmVar.zzp = false;
                return;
            }
            StringBuilder sb = new StringBuilder(80);
            sb.append("Senc sample count ");
            sb.append(zzn);
            sb.append(" is different from fragment sample count");
            sb.append(i2);
            throw zzbj.zza(sb.toString(), null);
        }
        throw zzbj.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0339  */
    /* JADX WARN: Type inference failed for: r14v6, types: [com.google.android.gms.internal.ads.zzabz] */
    /* JADX WARN: Type inference failed for: r14v7, types: [com.google.android.gms.internal.ads.zzabz] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzi(long r48) throws com.google.android.gms.internal.ads.zzbj {
        /*
            Method dump skipped, instructions count: 1818
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaca.zzi(long):void");
    }

    public static final zzabv zzj(SparseArray<zzabv> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        zzabv zzabvVar = sparseArray.get(i);
        if (zzabvVar != null) {
            return zzabvVar;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x026e, code lost:
        if (r8 >= r6) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0270, code lost:
        r5[r8].zzs(r3, 1, r1.zzb, r33.zzu, null);
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0289, code lost:
        if (r2.zzk() != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x028b, code lost:
        r33.zzy = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x028d, code lost:
        r33.zzo = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0092, code lost:
        r4 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
        if (r33.zzo != 3) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
        r3 = r2.zzb();
        r33.zzz = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a1, code lost:
        if (r2.zzf >= r2.zzi) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a3, code lost:
        ((com.google.android.gms.internal.ads.zzwk) r1).zzo(r3, false);
        r1 = r2.zzf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ac, code lost:
        if (r1 != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:?, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00af, code lost:
        r3 = r2.zzb.zzo;
        r1 = r1.zzd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b5, code lost:
        if (r1 == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b7, code lost:
        r3.zzG(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c2, code lost:
        if (r2.zzb.zzc(r2.zzf) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
        r3.zzG(r3.zzo() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d1, code lost:
        if (r2.zzk() != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d3, code lost:
        r33.zzy = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d5, code lost:
        r33.zzo = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d7, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e0, code lost:
        if (r2.zzd.zza.zzg != 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
        r33.zzz = r3 - 8;
        ((com.google.android.gms.internal.ads.zzwk) r1).zzo(8, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fa, code lost:
        if (com.google.android.exoplayer2.util.MimeTypes.AUDIO_AC4.equals(r2.zzd.zza.zzf.zzm) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fc, code lost:
        r33.zzA = r2.zzc(r33.zzz, 7);
        com.google.android.gms.internal.ads.zzvy.zzb(r33.zzz, r33.zzj);
        com.google.android.gms.internal.ads.zzxr.zzb(r2.zza, r33.zzj, 7);
        r3 = r33.zzA + 7;
        r33.zzA = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0119, code lost:
        r3 = r2.zzc(r33.zzz, 0);
        r33.zzA = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0121, code lost:
        r33.zzz += r3;
        r33.zzo = 4;
        r33.zzB = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012b, code lost:
        r3 = r2.zzd.zza;
        r5 = r2.zza;
        r12 = r2.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0137, code lost:
        if (r3.zzj != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0139, code lost:
        r3 = r33.zzA;
        r4 = r33.zzz;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013d, code lost:
        if (r3 >= r4) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013f, code lost:
        r33.zzA += com.google.android.gms.internal.ads.zzxr.zza(r5, r1, r4 - r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x014a, code lost:
        r6 = r33.zzg.zzH();
        r6[0] = 0;
        r6[1] = 0;
        r6[2] = 0;
        r10 = r3.zzj;
        r14 = r10 + 1;
        r10 = 4 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0162, code lost:
        if (r33.zzA >= r33.zzz) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0164, code lost:
        r11 = r33.zzB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0168, code lost:
        if (r11 != 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016a, code lost:
        ((com.google.android.gms.internal.ads.zzwk) r1).zzn(r6, r10, r14, r9);
        r11 = r33.zzg;
        r9 = r9 == true ? 1 : 0;
        r9 = r9 == true ? 1 : 0;
        r11.zzF(r9);
        r11 = r33.zzg.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017b, code lost:
        if (r11 <= 0) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x017d, code lost:
        r33.zzB = r11 - 1;
        r33.zzf.zzF(r9);
        com.google.android.gms.internal.ads.zzxr.zzb(r5, r33.zzf, 4);
        com.google.android.gms.internal.ads.zzxr.zzb(r5, r33.zzg, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0194, code lost:
        if (r33.zzF.length <= 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0196, code lost:
        r11 = r3.zzf.zzm;
        r17 = r6[4];
        r9 = com.google.android.gms.internal.ads.zzeu.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a4, code lost:
        if (com.google.android.exoplayer2.util.MimeTypes.VIDEO_H264.equals(r11) == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a8, code lost:
        if ((r17 & com.google.android.exoplayer2.audio.DtsUtil.FIRST_BYTE_14B_BE) == r4) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ab, code lost:
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01b1, code lost:
        if (com.google.android.exoplayer2.util.MimeTypes.VIDEO_H265.equals(r11) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b8, code lost:
        if (((r17 & 126) >> r8) != 39) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01bb, code lost:
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01bc, code lost:
        r33.zzC = r9;
        r33.zzA += 5;
        r33.zzz += r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01d0, code lost:
        throw com.google.android.gms.internal.ads.zzbj.zza("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d3, code lost:
        if (r33.zzC == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d5, code lost:
        r33.zzh.zzC(r11);
        ((com.google.android.gms.internal.ads.zzwk) r1).zzn(r33.zzh.zzH(), 0, r33.zzB, false);
        com.google.android.gms.internal.ads.zzxr.zzb(r5, r33.zzh, r33.zzB);
        r4 = r33.zzB;
        r8 = com.google.android.gms.internal.ads.zzeu.zzb(r33.zzh.zzH(), r33.zzh.zzd());
        r33.zzh.zzF(com.google.android.exoplayer2.util.MimeTypes.VIDEO_H265.equals(r3.zzf.zzm) ? 1 : 0);
        r33.zzh.zzE(r8);
        com.google.android.gms.internal.ads.zzwh.zza(r12, r33.zzh, r33.zzF);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x021c, code lost:
        r4 = com.google.android.gms.internal.ads.zzxr.zza(r5, r1, r11, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0222, code lost:
        r33.zzA += r4;
        r33.zzB -= r4;
        r4 = 6;
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x022e, code lost:
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0232, code lost:
        r20 = r2.zza();
        r1 = r2.zzf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x023a, code lost:
        if (r1 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x023c, code lost:
        r23 = r1.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0241, code lost:
        r23 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0243, code lost:
        r5.zzs(r12, r20, r33.zzz, 0, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0256, code lost:
        if (r33.zzn.isEmpty() != false) goto L393;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0258, code lost:
        r1 = r33.zzn.removeFirst();
        r33.zzu -= r1.zzb;
        r3 = r1.zza + r12;
        r5 = r33.zzE;
        r6 = r5.length;
        r8 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // com.google.android.gms.internal.ads.zzwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(com.google.android.gms.internal.ads.zzwq r34, com.google.android.gms.internal.ads.zzxm r35) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1823
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaca.zza(com.google.android.gms.internal.ads.zzwq, com.google.android.gms.internal.ads.zzxm):int");
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzD = zzwsVar;
        zzg();
        zzxt[] zzxtVarArr = new zzxt[2];
        this.zzE = zzxtVarArr;
        zzxt[] zzxtVarArr2 = (zzxt[]) zzfn.zzaa(zzxtVarArr, 0);
        this.zzE = zzxtVarArr2;
        for (zzxt zzxtVar : zzxtVarArr2) {
            zzxtVar.zzk(zzc);
        }
        this.zzF = new zzxt[this.zzd.size()];
        int i = 100;
        for (int i2 = 0; i2 < this.zzF.length; i2++) {
            i++;
            zzxt zzv = this.zzD.zzv(i, 3);
            zzv.zzk(this.zzd.get(i2));
            this.zzF[i2] = zzv;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzc(long j, long j2) {
        int size = this.zze.size();
        for (int i = 0; i < size; i++) {
            this.zze.valueAt(i).zzi();
        }
        this.zzn.clear();
        this.zzu = 0;
        this.zzv = j2;
        this.zzm.clear();
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final boolean zzd(zzwq zzwqVar) throws IOException {
        return zzacj.zza(zzwqVar);
    }

    public zzaca(int i, @Nullable zzfk zzfkVar) {
        this.zzd = Collections.unmodifiableList(Collections.emptyList());
        this.zzk = new zzyx();
        this.zzl = new zzfd(16);
        this.zzf = new zzfd(zzeu.zza);
        this.zzg = new zzfd(5);
        this.zzh = new zzfd();
        byte[] bArr = new byte[16];
        this.zzi = bArr;
        this.zzj = new zzfd(bArr);
        this.zzm = new ArrayDeque<>();
        this.zzn = new ArrayDeque<>();
        this.zze = new SparseArray<>();
        this.zzw = C1080C.TIME_UNSET;
        this.zzv = C1080C.TIME_UNSET;
        this.zzx = C1080C.TIME_UNSET;
        this.zzD = zzws.zza;
        this.zzE = new zzxt[0];
        this.zzF = new zzxt[0];
    }
}
