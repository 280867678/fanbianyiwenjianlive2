package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class zzavj extends zzavn {
    public final AtomicReference<zzavi> zza;

    public zzavj() {
        this(null);
    }

    public static boolean zza(int i, boolean z) {
        int i2 = i & 3;
        return i2 == 3 || (z && i2 == 2);
    }

    public static int zzh(int i, int i2) {
        if (i == -1) {
            return i2 != -1 ? -1 : 0;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final zzavh[] zzb(zzapm[] zzapmVarArr, zzavd[] zzavdVarArr, int[][][] iArr) throws zzaos {
        int[] iArr2;
        ArrayList arrayList;
        zzavc zzavcVar;
        boolean z;
        int i;
        int i2;
        int i3 = 2;
        zzavh[] zzavhVarArr = new zzavh[2];
        zzavi zzaviVar = this.zza.get();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            int i5 = 1;
            if (i4 >= i3) {
                break;
            }
            if (zzapmVarArr[i4].zzc() == i3) {
                if (!z2) {
                    zzapm zzapmVar = zzapmVarArr[i4];
                    zzavd zzavdVar = zzavdVarArr[i4];
                    int[][] iArr3 = iArr[i4];
                    int i6 = zzaviVar.zzd;
                    int i7 = zzaviVar.zze;
                    int i8 = zzaviVar.zzf;
                    boolean z3 = zzaviVar.zzc;
                    boolean z4 = zzaviVar.zzb;
                    int i9 = zzaviVar.zzi;
                    int i10 = zzaviVar.zzj;
                    boolean z5 = zzaviVar.zzk;
                    boolean z6 = zzaviVar.zzg;
                    boolean z7 = zzaviVar.zzh;
                    int i11 = 0;
                    zzavc zzavcVar2 = null;
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = -1;
                    int i15 = -1;
                    while (i11 < zzavdVar.zzb) {
                        zzavc zzb = zzavdVar.zzb(i11);
                        int i16 = zzb.zza;
                        ArrayList arrayList2 = new ArrayList(i5);
                        int i17 = 0;
                        while (true) {
                            int i18 = zzb.zza;
                            if (i17 > 0) {
                                break;
                            }
                            arrayList2.add(Integer.valueOf(i17));
                            i17++;
                        }
                        int[] iArr4 = iArr3[i11];
                        int i19 = i15;
                        int i20 = 0;
                        while (true) {
                            int i21 = zzb.zza;
                            if (i20 <= 0) {
                                zzavdVar = zzavdVar;
                                if (zza(iArr4[i20], true)) {
                                    zzapg zzb2 = zzb.zzb(i20);
                                    if (arrayList2.contains(Integer.valueOf(i20))) {
                                        int i22 = zzb2.zzj;
                                        int i23 = zzb2.zzk;
                                        int i24 = zzb2.zzb;
                                        zzavcVar = zzb;
                                        z = true;
                                    } else {
                                        zzavcVar = zzb;
                                        z = false;
                                    }
                                    if (true != z) {
                                        arrayList = arrayList2;
                                        i = 1;
                                    } else {
                                        arrayList = arrayList2;
                                        i = 2;
                                    }
                                    iArr2 = iArr4;
                                    boolean zza = zza(iArr4[i20], false);
                                    if (zza) {
                                        i += 1000;
                                    }
                                    boolean z8 = i > i13;
                                    if (i == i13) {
                                        if (zzb2.zza() != i19) {
                                            i2 = zzh(zzb2.zza(), i19);
                                        } else {
                                            i2 = zzh(zzb2.zzb, i14);
                                        }
                                        z8 = !zza || !z ? i2 < 0 : i2 > 0;
                                    }
                                    if (z8) {
                                        i14 = zzb2.zzb;
                                        i19 = zzb2.zza();
                                        i13 = i;
                                        i12 = i20;
                                        zzavcVar2 = zzavcVar;
                                    }
                                } else {
                                    zzavcVar = zzb;
                                    iArr2 = iArr4;
                                    arrayList = arrayList2;
                                }
                                i20++;
                                zzb = zzavcVar;
                                arrayList2 = arrayList;
                                iArr4 = iArr2;
                            }
                        }
                        i11++;
                        i15 = i19;
                        i5 = 1;
                    }
                    zzavk zzavkVar = zzavcVar2 == null ? null : new zzavk(zzavcVar2, i12, 0, null);
                    zzavhVarArr[i4] = zzavkVar;
                    z2 = zzavkVar != null;
                }
                int i25 = zzavdVarArr[i4].zzb;
            }
            i4++;
            i3 = 2;
        }
        int i26 = 0;
        boolean z9 = false;
        while (i26 < i3) {
            if (zzapmVarArr[i26].zzc() == 1 && !z9) {
                zzavd zzavdVar2 = zzavdVarArr[i26];
                int[][] iArr5 = iArr[i26];
                String str = zzaviVar.zza;
                boolean z10 = zzaviVar.zzh;
                boolean z11 = zzaviVar.zzb;
                int i27 = -1;
                int i28 = -1;
                int i29 = 0;
                int i30 = 0;
                while (i29 < zzavdVar2.zzb) {
                    zzavc zzb3 = zzavdVar2.zzb(i29);
                    int[] iArr6 = iArr5[i29];
                    int i31 = i30;
                    int i32 = i28;
                    int i33 = i27;
                    int i34 = 0;
                    while (true) {
                        int i35 = zzb3.zza;
                        if (i34 <= 0) {
                            if (zza(iArr6[i34], true)) {
                                zzapg zzb4 = zzb3.zzb(i34);
                                int i36 = iArr6[i34];
                                int i37 = 1 != (zzb4.zzx & 1) ? 1 : 2;
                                if (zza(i36, false)) {
                                    i37 += 1000;
                                }
                                if (i37 > i31) {
                                    i32 = i34;
                                    i33 = i29;
                                    i31 = i37;
                                }
                            }
                            i34++;
                        }
                    }
                    i29++;
                    i27 = i33;
                    i28 = i32;
                    i30 = i31;
                }
                zzavk zzavkVar2 = i27 == -1 ? null : new zzavk(zzavdVar2.zzb(i27), i28, 0, null);
                zzavhVarArr[i26] = zzavkVar2;
                z9 = zzavkVar2 != null;
            }
            i26++;
            i3 = 2;
        }
        return zzavhVarArr;
    }

    public zzavj(zzavo zzavoVar) {
        this.zza = new AtomicReference<>(new zzavi());
    }
}
