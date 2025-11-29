package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class zzabu {
    public static final byte[] zza = zzfn.zzW("OpusHead");

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
        if (r3 != 13) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d3, code lost:
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<com.google.android.gms.internal.ads.zzdd, com.google.android.gms.internal.ads.zzdd> zza(com.google.android.gms.internal.ads.zzabm r11) {
        /*
            com.google.android.gms.internal.ads.zzfd r11 = r11.zza
            r0 = 8
            r11.zzF(r0)
            r1 = 0
            r2 = r1
            r3 = r2
        La:
            int r4 = r11.zza()
            if (r4 < r0) goto Lda
            int r4 = r11.zzc()
            int r5 = r11.zze()
            int r6 = r11.zze()
            r7 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r6 != r7) goto L75
            r11.zzF(r4)
            int r2 = r4 + r5
            r11.zzG(r0)
            zzd(r11)
        L2c:
            int r6 = r11.zzc()
            if (r6 >= r2) goto L73
            int r6 = r11.zzc()
            int r7 = r11.zze()
            int r8 = r11.zze()
            r9 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r8 != r9) goto L6e
            r11.zzF(r6)
            int r6 = r6 + r7
            r11.zzG(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L4f:
            int r7 = r11.zzc()
            if (r7 >= r6) goto L5f
            com.google.android.gms.internal.ads.zzdc r7 = com.google.android.gms.internal.ads.zzacb.zza(r11)
            if (r7 == 0) goto L4f
            r2.add(r7)
            goto L4f
        L5f:
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L66
            goto L73
        L66:
            com.google.android.gms.internal.ads.zzdd r6 = new com.google.android.gms.internal.ads.zzdd
            r6.<init>(r2)
            r2 = r6
            goto Ld4
        L6e:
            int r6 = r6 + r7
            r11.zzF(r6)
            goto L2c
        L73:
            r2 = r1
            goto Ld4
        L75:
            r7 = 1936553057(0x736d7461, float:1.8813092E31)
            if (r6 != r7) goto Ld4
            r11.zzF(r4)
            int r3 = r4 + r5
            r6 = 12
            r11.zzG(r6)
        L84:
            int r7 = r11.zzc()
            if (r7 >= r3) goto Ld3
            int r7 = r11.zzc()
            int r8 = r11.zze()
            int r9 = r11.zze()
            r10 = 1935766900(0x73617574, float:1.7862687E31)
            if (r9 != r10) goto Lce
            r3 = 14
            if (r8 >= r3) goto La0
            goto Ld3
        La0:
            r3 = 5
            r11.zzG(r3)
            int r3 = r11.zzk()
            r7 = 1123024896(0x42f00000, float:120.0)
            if (r3 == r6) goto Lb1
            r6 = 13
            if (r3 == r6) goto Lb5
            goto Ld3
        Lb1:
            if (r3 != r6) goto Lb5
            r7 = 1131413504(0x43700000, float:240.0)
        Lb5:
            r3 = 1
            r11.zzG(r3)
            int r6 = r11.zzk()
            com.google.android.gms.internal.ads.zzdd r8 = new com.google.android.gms.internal.ads.zzdd
            com.google.android.gms.internal.ads.zzdc[] r3 = new com.google.android.gms.internal.ads.zzdc[r3]
            com.google.android.gms.internal.ads.zzaan r9 = new com.google.android.gms.internal.ads.zzaan
            r9.<init>(r7, r6)
            r6 = 0
            r3[r6] = r9
            r8.<init>(r3)
            r3 = r8
            goto Ld4
        Lce:
            int r7 = r7 + r8
            r11.zzF(r7)
            goto L84
        Ld3:
            r3 = r1
        Ld4:
            int r4 = r4 + r5
            r11.zzF(r4)
            goto La
        Lda:
            android.util.Pair r11 = android.util.Pair.create(r2, r3)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabu.zza(com.google.android.gms.internal.ads.zzabm):android.util.Pair");
    }

    @Nullable
    public static zzdd zzb(zzabl zzablVar) {
        zzaah zzaahVar;
        zzabm zzb = zzablVar.zzb(Atom.TYPE_hdlr);
        zzabm zzb2 = zzablVar.zzb(Atom.TYPE_keys);
        zzabm zzb3 = zzablVar.zzb(Atom.TYPE_ilst);
        if (zzb == null || zzb2 == null || zzb3 == null || zzg(zzb.zza) != 1835299937) {
            return null;
        }
        zzfd zzfdVar = zzb2.zza;
        zzfdVar.zzF(12);
        int zze = zzfdVar.zze();
        String[] strArr = new String[zze];
        for (int i = 0; i < zze; i++) {
            int zze2 = zzfdVar.zze();
            zzfdVar.zzG(4);
            strArr[i] = zzfdVar.zzx(zze2 - 8, zzfpt.zzc);
        }
        zzfd zzfdVar2 = zzb3.zza;
        zzfdVar2.zzF(8);
        ArrayList arrayList = new ArrayList();
        while (zzfdVar2.zza() > 8) {
            int zzc = zzfdVar2.zzc();
            int zze3 = zzfdVar2.zze();
            int zze4 = zzfdVar2.zze() - 1;
            if (zze4 < 0 || zze4 >= zze) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(zze4);
                sb.toString();
            } else {
                String str = strArr[zze4];
                int i2 = zzc + zze3;
                int i3 = zzacb.zzb;
                while (true) {
                    int zzc2 = zzfdVar2.zzc();
                    if (zzc2 >= i2) {
                        zzaahVar = null;
                        break;
                    }
                    int zze5 = zzfdVar2.zze();
                    if (zzfdVar2.zze() == 1684108385) {
                        int zze6 = zzfdVar2.zze();
                        int zze7 = zzfdVar2.zze();
                        int i4 = zze5 - 16;
                        byte[] bArr = new byte[i4];
                        zzfdVar2.zzB(bArr, 0, i4);
                        zzaahVar = new zzaah(str, bArr, zze7, zze6);
                        break;
                    }
                    zzfdVar2.zzF(zzc2 + zze5);
                }
                if (zzaahVar != null) {
                    arrayList.add(zzaahVar);
                }
            }
            zzfdVar2.zzF(zzc + zze3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zzdd(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ae, code lost:
        if (r6 == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
        r6 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x094b  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0a25 A[LOOP:13: B:513:0x0a25->B:517:0x0a2f, LOOP_START, PHI: r20 
      PHI: (r20v14 int) = (r20v13 int), (r20v15 int) binds: [B:512:0x0a23, B:517:0x0a2f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0a38  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0a76  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0a87  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0a8a  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0ae4  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0afc  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0bbe  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0c0a  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0c0c  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0c15  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x0d7b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0d67 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0d90 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x0a1b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.google.android.gms.internal.ads.zzacn> zzc(com.google.android.gms.internal.ads.zzabl r47, com.google.android.gms.internal.ads.zzxf r48, long r49, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzs r51, boolean r52, boolean r53, com.google.android.gms.internal.ads.zzfpv<com.google.android.gms.internal.ads.zzack, com.google.android.gms.internal.ads.zzack> r54) throws com.google.android.gms.internal.ads.zzbj {
        /*
            Method dump skipped, instructions count: 3484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabu.zzc(com.google.android.gms.internal.ads.zzabl, com.google.android.gms.internal.ads.zzxf, long, com.google.android.gms.internal.ads.zzs, boolean, boolean, com.google.android.gms.internal.ads.zzfpv):java.util.List");
    }

    public static void zzd(zzfd zzfdVar) {
        int zzc = zzfdVar.zzc();
        zzfdVar.zzG(4);
        if (zzfdVar.zze() != 1751411826) {
            zzc += 4;
        }
        zzfdVar.zzF(zzc);
    }

    public static int zze(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    public static int zzf(zzfd zzfdVar) {
        int zzk = zzfdVar.zzk();
        int i = zzk & 127;
        while ((zzk & 128) == 128) {
            zzk = zzfdVar.zzk();
            i = (i << 7) | (zzk & 127);
        }
        return i;
    }

    public static int zzg(zzfd zzfdVar) {
        zzfdVar.zzF(16);
        return zzfdVar.zze();
    }

    public static Pair<String, byte[]> zzh(zzfd zzfdVar, int i) {
        zzfdVar.zzF(i + 12);
        zzfdVar.zzG(1);
        zzf(zzfdVar);
        zzfdVar.zzG(2);
        int zzk = zzfdVar.zzk();
        if ((zzk & 128) != 0) {
            zzfdVar.zzG(2);
        }
        if ((zzk & 64) != 0) {
            zzfdVar.zzG(zzfdVar.zzo());
        }
        if ((zzk & 32) != 0) {
            zzfdVar.zzG(2);
        }
        zzfdVar.zzG(1);
        zzf(zzfdVar);
        String zzd = zzbi.zzd(zzfdVar.zzk());
        if (MimeTypes.AUDIO_MPEG.equals(zzd) || MimeTypes.AUDIO_DTS.equals(zzd) || MimeTypes.AUDIO_DTS_HD.equals(zzd)) {
            return Pair.create(zzd, null);
        }
        zzfdVar.zzG(12);
        zzfdVar.zzG(1);
        int zzf = zzf(zzfdVar);
        byte[] bArr = new byte[zzf];
        zzfdVar.zzB(bArr, 0, zzf);
        return Pair.create(zzd, bArr);
    }

    @Nullable
    public static Pair<Integer, zzacl> zzi(zzfd zzfdVar, int i, int i2) throws zzbj {
        Pair<Integer, zzacl> pair;
        Integer num;
        zzacl zzaclVar;
        int i3;
        int i4;
        byte[] bArr;
        int zzc = zzfdVar.zzc();
        while (zzc - i < i2) {
            zzfdVar.zzF(zzc);
            int zze = zzfdVar.zze();
            boolean z = true;
            zzwt.zzb(zze > 0, "childAtomSize must be positive");
            if (zzfdVar.zze() == 1936289382) {
                int i5 = zzc + 8;
                int i6 = -1;
                int i7 = 0;
                String str = null;
                Integer num2 = null;
                while (i5 - zzc < zze) {
                    zzfdVar.zzF(i5);
                    int zze2 = zzfdVar.zze();
                    int zze3 = zzfdVar.zze();
                    if (zze3 == 1718775137) {
                        num2 = Integer.valueOf(zzfdVar.zze());
                    } else if (zze3 == 1935894637) {
                        zzfdVar.zzG(4);
                        str = zzfdVar.zzx(4, zzfpt.zzc);
                    } else if (zze3 == 1935894633) {
                        i6 = i5;
                        i7 = zze2;
                    }
                    i5 += zze2;
                }
                if ("cenc".equals(str) || C1080C.CENC_TYPE_cbc1.equals(str) || C1080C.CENC_TYPE_cens.equals(str) || C1080C.CENC_TYPE_cbcs.equals(str)) {
                    zzwt.zzb(num2 != null, "frma atom is mandatory");
                    zzwt.zzb(i6 != -1, "schi atom is mandatory");
                    int i8 = i6 + 8;
                    while (true) {
                        if (i8 - i6 >= i7) {
                            num = num2;
                            zzaclVar = null;
                            break;
                        }
                        zzfdVar.zzF(i8);
                        int zze4 = zzfdVar.zze();
                        if (zzfdVar.zze() == 1952804451) {
                            int zze5 = zzfdVar.zze();
                            zzfdVar.zzG(1);
                            if (zzabn.zze(zze5) == 0) {
                                zzfdVar.zzG(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int zzk = zzfdVar.zzk();
                                i3 = (zzk & 240) >> 4;
                                i4 = zzk & 15;
                            }
                            boolean z2 = zzfdVar.zzk() == 1;
                            int zzk2 = zzfdVar.zzk();
                            byte[] bArr2 = new byte[16];
                            zzfdVar.zzB(bArr2, 0, 16);
                            if (!z2 || zzk2 != 0) {
                                bArr = null;
                            } else {
                                int zzk3 = zzfdVar.zzk();
                                byte[] bArr3 = new byte[zzk3];
                                zzfdVar.zzB(bArr3, 0, zzk3);
                                bArr = bArr3;
                            }
                            num = num2;
                            zzaclVar = new zzacl(z2, str, zzk2, bArr2, i3, i4, bArr);
                        } else {
                            i8 += zze4;
                        }
                    }
                    if (zzaclVar == null) {
                        z = false;
                    }
                    zzwt.zzb(z, "tenc atom is mandatory");
                    int i9 = zzfn.zza;
                    pair = Pair.create(num, zzaclVar);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    return pair;
                }
            }
            zzc += zze;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0152  */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void zzj(com.google.android.gms.internal.ads.zzfd r21, int r22, int r23, int r24, int r25, java.lang.String r26, boolean r27, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzs r28, com.google.android.gms.internal.ads.zzabq r29, int r30) throws com.google.android.gms.internal.ads.zzbj {
        /*
            Method dump skipped, instructions count: 882
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabu.zzj(com.google.android.gms.internal.ads.zzfd, int, int, int, int, java.lang.String, boolean, com.google.android.gms.internal.ads.zzs, com.google.android.gms.internal.ads.zzabq, int):void");
    }
}
