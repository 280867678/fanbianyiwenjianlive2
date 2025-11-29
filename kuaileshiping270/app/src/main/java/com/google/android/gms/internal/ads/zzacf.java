package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.MetadataUtil;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzacf implements zzwp, zzxp {
    public static final zzww zza = zzacc.zza;
    public final zzfd zzb;
    public final zzfd zzc;
    public final zzfd zzd;
    public final zzfd zze;
    public final ArrayDeque<zzabl> zzf;
    public final zzaci zzg;
    public final List<zzdc> zzh;
    public int zzi;
    public int zzj;
    public long zzk;
    public int zzl;
    @Nullable
    public zzfd zzm;
    public int zzn;
    public int zzo;
    public int zzp;
    public int zzq;
    public zzws zzr;
    public zzace[] zzs;
    public long[][] zzt;
    public int zzu;
    public long zzv;
    public int zzw;
    @Nullable
    public zzaak zzx;

    public zzacf() {
        this(0);
    }

    public static int zzf(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    public static int zzi(zzacn zzacnVar, long j) {
        int zza2 = zzacnVar.zza(j);
        return zza2 == -1 ? zzacnVar.zzb(j) : zza2;
    }

    public static long zzj(zzacn zzacnVar, long j, long j2) {
        int zzi = zzi(zzacnVar, j);
        return zzi == -1 ? j2 : Math.min(zzacnVar.zzc[zzi], j2);
    }

    private final void zzk() {
        this.zzi = 0;
        this.zzl = 0;
    }

    private final void zzl(long j) throws zzbj {
        zzacf zzacfVar;
        zzdd zzddVar;
        zzdd zzddVar2;
        long j2;
        int i;
        List<zzacn> list;
        zzacf zzacfVar2;
        zzdd zzddVar3;
        char c;
        int i2;
        zzacf zzacfVar3 = this;
        while (!zzacfVar3.zzf.isEmpty() && zzacfVar3.zzf.peek().zza == j) {
            zzabl pop = zzacfVar3.zzf.pop();
            if (pop.zzd == 1836019574) {
                ArrayList arrayList = new ArrayList();
                boolean z = zzacfVar3.zzw == 1;
                zzxf zzxfVar = new zzxf();
                zzabm zzb = pop.zzb(Atom.TYPE_udta);
                if (zzb != null) {
                    Pair<zzdd, zzdd> zza2 = zzabu.zza(zzb);
                    zzdd zzddVar4 = (zzdd) zza2.first;
                    zzddVar2 = (zzdd) zza2.second;
                    if (zzddVar4 != null) {
                        zzxfVar.zzb(zzddVar4);
                    }
                    zzddVar = zzddVar4;
                } else {
                    zzddVar2 = null;
                    zzddVar = null;
                }
                zzabl zza3 = pop.zza(1835365473);
                zzdd zzb2 = zza3 != null ? zzabu.zzb(zza3) : null;
                List<zzacn> zzc = zzabu.zzc(pop, zzxfVar, C1080C.TIME_UNSET, null, false, z, zzacd.zza);
                zzws zzwsVar = zzacfVar3.zzr;
                if (zzwsVar != null) {
                    int size = zzc.size();
                    long j3 = C1080C.TIME_UNSET;
                    long j4 = -9223372036854775807L;
                    int i3 = 0;
                    int i4 = -1;
                    while (true) {
                        j2 = 0;
                        if (i3 >= size) {
                            break;
                        }
                        zzacn zzacnVar = zzc.get(i3);
                        if (zzacnVar.zzb == 0) {
                            zzacfVar2 = zzacfVar3;
                            list = zzc;
                            i = size;
                        } else {
                            zzack zzackVar = zzacnVar.zza;
                            ArrayList arrayList2 = arrayList;
                            long j5 = zzackVar.zze;
                            if (j5 == j3) {
                                j5 = zzacnVar.zzh;
                            }
                            long max = Math.max(j4, j5);
                            zzace zzaceVar = new zzace(zzackVar, zzacnVar, zzwsVar.zzv(i3, zzackVar.zzb));
                            int i5 = zzacnVar.zze;
                            list = zzc;
                            zzz zzb3 = zzackVar.zzf.zzb();
                            zzb3.zzL(i5 + 30);
                            i = size;
                            if (zzackVar.zzb == 2 && j5 > 0 && (i2 = zzacnVar.zzb) > 1) {
                                zzb3.zzE(i2 / (((float) j5) / 1000000.0f));
                            }
                            int i6 = zzackVar.zzb;
                            int i7 = zzacb.zzb;
                            if (i6 == 1 && zzxfVar.zza()) {
                                zzb3.zzC(zzxfVar.zza);
                                zzb3.zzD(zzxfVar.zzb);
                            }
                            int i8 = zzackVar.zzb;
                            zzdd[] zzddVarArr = new zzdd[2];
                            zzddVarArr[0] = zzddVar2;
                            zzacfVar2 = this;
                            if (zzacfVar2.zzh.isEmpty()) {
                                c = 1;
                                zzddVar3 = null;
                            } else {
                                zzddVar3 = new zzdd(zzacfVar2.zzh);
                                c = 1;
                            }
                            zzddVarArr[c] = zzddVar3;
                            zzdd zzddVar5 = new zzdd(new zzdc[0]);
                            if (i8 == 1) {
                                if (zzddVar != null) {
                                    zzddVar5 = zzddVar;
                                }
                            } else if (i8 == 2 && zzb2 != null) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= zzb2.zza()) {
                                        break;
                                    }
                                    zzdc zzb4 = zzb2.zzb(i9);
                                    if (zzb4 instanceof zzaah) {
                                        zzaah zzaahVar = (zzaah) zzb4;
                                        if (MetadataUtil.MDTA_KEY_ANDROID_CAPTURE_FPS.equals(zzaahVar.zza)) {
                                            zzddVar5 = new zzdd(zzaahVar);
                                            break;
                                        }
                                    }
                                    i9++;
                                }
                            }
                            for (int i10 = 0; i10 < 2; i10++) {
                                zzddVar5 = zzddVar5.zzd(zzddVarArr[i10]);
                            }
                            if (zzddVar5.zza() > 0) {
                                zzb3.zzM(zzddVar5);
                            }
                            zzaceVar.zzc.zzk(zzb3.zzY());
                            if (zzackVar.zzb == 2 && i4 == -1) {
                                i4 = arrayList2.size();
                            }
                            arrayList = arrayList2;
                            arrayList.add(zzaceVar);
                            j4 = max;
                        }
                        i3++;
                        zzacfVar3 = zzacfVar2;
                        zzc = list;
                        size = i;
                        j3 = C1080C.TIME_UNSET;
                    }
                    zzacfVar = zzacfVar3;
                    zzacfVar.zzu = i4;
                    zzacfVar.zzv = j4;
                    zzace[] zzaceVarArr = (zzace[]) arrayList.toArray(new zzace[0]);
                    zzacfVar.zzs = zzaceVarArr;
                    int length = zzaceVarArr.length;
                    long[][] jArr = new long[length];
                    int[] iArr = new int[length];
                    long[] jArr2 = new long[length];
                    boolean[] zArr = new boolean[length];
                    for (int i11 = 0; i11 < zzaceVarArr.length; i11++) {
                        jArr[i11] = new long[zzaceVarArr[i11].zzb.zzb];
                        jArr2[i11] = zzaceVarArr[i11].zzb.zzf[0];
                    }
                    int i12 = 0;
                    while (i12 < zzaceVarArr.length) {
                        long j6 = Long.MAX_VALUE;
                        int i13 = -1;
                        for (int i14 = 0; i14 < zzaceVarArr.length; i14++) {
                            if (!zArr[i14]) {
                                long j7 = jArr2[i14];
                                if (j7 <= j6) {
                                    i13 = i14;
                                    j6 = j7;
                                }
                            }
                        }
                        int i15 = iArr[i13];
                        long[] jArr3 = jArr[i13];
                        jArr3[i15] = j2;
                        zzacn zzacnVar2 = zzaceVarArr[i13].zzb;
                        j2 += zzacnVar2.zzd[i15];
                        int i16 = i15 + 1;
                        iArr[i13] = i16;
                        if (i16 < jArr3.length) {
                            jArr2[i13] = zzacnVar2.zzf[i16];
                        } else {
                            zArr[i13] = true;
                            i12++;
                        }
                    }
                    zzacfVar.zzt = jArr;
                    zzwsVar.zzB();
                    zzwsVar.zzL(zzacfVar);
                    zzacfVar.zzf.clear();
                    zzacfVar.zzi = 2;
                } else {
                    throw null;
                }
            } else {
                zzacfVar = zzacfVar3;
                if (!zzacfVar.zzf.isEmpty()) {
                    zzacfVar.zzf.peek().zzc(pop);
                }
            }
            zzacfVar3 = zzacfVar;
        }
        if (zzacfVar3.zzi != 2) {
            zzk();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x035c, code lost:
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    @Override // com.google.android.gms.internal.ads.zzwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(com.google.android.gms.internal.ads.zzwq r33, com.google.android.gms.internal.ads.zzxm r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 998
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacf.zza(com.google.android.gms.internal.ads.zzwq, com.google.android.gms.internal.ads.zzxm):int");
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzr = zzwsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzc(long j, long j2) {
        this.zzf.clear();
        this.zzl = 0;
        this.zzn = -1;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        if (j == 0) {
            zzk();
            return;
        }
        zzace[] zzaceVarArr = this.zzs;
        if (zzaceVarArr != null) {
            for (zzace zzaceVar : zzaceVarArr) {
                zzacn zzacnVar = zzaceVar.zzb;
                int zza2 = zzacnVar.zza(j2);
                if (zza2 == -1) {
                    zza2 = zzacnVar.zzb(j2);
                }
                zzaceVar.zzd = zza2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final boolean zzd(zzwq zzwqVar) throws IOException {
        return zzacj.zzb(zzwqVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final long zze() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final zzxn zzg(long j) {
        long j2;
        long j3;
        int zzb;
        zzace[] zzaceVarArr = this.zzs;
        if (zzaceVarArr == null) {
            throw null;
        } else if (zzaceVarArr.length == 0) {
            zzxq zzxqVar = zzxq.zza;
            return new zzxn(zzxqVar, zzxqVar);
        } else {
            int i = this.zzu;
            long j4 = -1;
            if (i != -1) {
                zzacn zzacnVar = zzaceVarArr[i].zzb;
                int zzi = zzi(zzacnVar, j);
                if (zzi == -1) {
                    zzxq zzxqVar2 = zzxq.zza;
                    return new zzxn(zzxqVar2, zzxqVar2);
                }
                long j5 = zzacnVar.zzf[zzi];
                j2 = zzacnVar.zzc[zzi];
                if (j5 >= j || zzi >= zzacnVar.zzb - 1 || (zzb = zzacnVar.zzb(j)) == -1 || zzb == zzi) {
                    j3 = -9223372036854775807L;
                } else {
                    j3 = zzacnVar.zzf[zzb];
                    j4 = zzacnVar.zzc[zzb];
                }
                j = j5;
            } else {
                j2 = Long.MAX_VALUE;
                j3 = -9223372036854775807L;
            }
            int i2 = 0;
            while (true) {
                zzace[] zzaceVarArr2 = this.zzs;
                if (i2 >= zzaceVarArr2.length) {
                    break;
                }
                if (i2 != this.zzu) {
                    zzacn zzacnVar2 = zzaceVarArr2[i2].zzb;
                    long zzj = zzj(zzacnVar2, j, j2);
                    if (j3 != C1080C.TIME_UNSET) {
                        j4 = zzj(zzacnVar2, j3, j4);
                    }
                    j2 = zzj;
                }
                i2++;
            }
            zzxq zzxqVar3 = new zzxq(j, j2);
            return j3 == C1080C.TIME_UNSET ? new zzxn(zzxqVar3, zzxqVar3) : new zzxn(zzxqVar3, new zzxq(j3, j4));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final boolean zzh() {
        return true;
    }

    public zzacf(int i) {
        this.zzi = 0;
        this.zzg = new zzaci();
        this.zzh = new ArrayList();
        this.zze = new zzfd(16);
        this.zzf = new ArrayDeque<>();
        this.zzb = new zzfd(zzeu.zza);
        this.zzc = new zzfd(4);
        this.zzd = new zzfd();
        this.zzn = -1;
    }
}
