package com.google.android.gms.internal;

import com.google.android.gms.internal.zzbi;
import com.google.android.gms.tagmanager.zzdj;
import com.google.android.gms.tagmanager.zzgk;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class zzdja {
    private static zzbs zza(int i, zzbo zzbo, zzbs[] zzbsArr, Set<Integer> set) throws zzdji {
        if (set.contains(Integer.valueOf(i))) {
            String valueOf = String.valueOf(set);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 90);
            sb.append("Value cycle detected.  Current value reference: ");
            sb.append(i);
            sb.append(".  Previous value references: ");
            sb.append(valueOf);
            sb.append(".");
            zzmu(sb.toString());
        }
        zzbs zzbs = (zzbs) zza(zzbo.zzww, i, "values");
        if (zzbsArr[i] != null) {
            return zzbsArr[i];
        }
        zzbs zzbs2 = null;
        set.add(Integer.valueOf(i));
        int i2 = 0;
        switch (zzbs.type) {
            case 1:
            case 5:
            case 6:
            case 8:
                zzbs2 = zzbs;
                break;
            case 2:
                zzbi.zza zzk = zzk(zzbs);
                zzbs zzj = zzj(zzbs);
                zzj.zzyl = new zzbs[zzk.zzxx.length];
                int[] iArr = zzk.zzxx;
                int length = iArr.length;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = i3 + 1;
                    zzj.zzyl[i3] = zza(iArr[i2], zzbo, zzbsArr, set);
                    i2++;
                    i3 = i4;
                }
                zzbs2 = zzj;
                break;
            case 3:
                zzbs2 = zzj(zzbs);
                zzbi.zza zzk2 = zzk(zzbs);
                if (zzk2.zzxy.length != zzk2.zzxz.length) {
                    int length2 = zzk2.zzxy.length;
                    int length3 = zzk2.zzxz.length;
                    StringBuilder sb2 = new StringBuilder(58);
                    sb2.append("Uneven map keys (");
                    sb2.append(length2);
                    sb2.append(") and map values (");
                    sb2.append(length3);
                    sb2.append(")");
                    zzmu(sb2.toString());
                }
                zzbs2.zzym = new zzbs[zzk2.zzxy.length];
                zzbs2.zzyn = new zzbs[zzk2.zzxy.length];
                int[] iArr2 = zzk2.zzxy;
                int length4 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length4) {
                    zzbs2.zzym[i6] = zza(iArr2[i5], zzbo, zzbsArr, set);
                    i5++;
                    i6++;
                }
                int[] iArr3 = zzk2.zzxz;
                int length5 = iArr3.length;
                int i7 = 0;
                while (i2 < length5) {
                    zzbs2.zzyn[i7] = zza(iArr3[i2], zzbo, zzbsArr, set);
                    i2++;
                    i7++;
                }
                break;
            case 4:
                zzbs2 = zzj(zzbs);
                zzbs2.zzyo = zzgk.zzb(zza(zzk(zzbs).zzyc, zzbo, zzbsArr, set));
                break;
            case 7:
                zzbs2 = zzj(zzbs);
                zzbi.zza zzk3 = zzk(zzbs);
                zzbs2.zzys = new zzbs[zzk3.zzyb.length];
                int[] iArr4 = zzk3.zzyb;
                int length6 = iArr4.length;
                int i8 = 0;
                while (i2 < length6) {
                    zzbs2.zzys[i8] = zza(iArr4[i2], zzbo, zzbsArr, set);
                    i2++;
                    i8++;
                }
                break;
        }
        if (zzbs2 == null) {
            String valueOf2 = String.valueOf(zzbs);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 15);
            sb3.append("Invalid value: ");
            sb3.append(valueOf2);
            zzmu(sb3.toString());
        }
        zzbsArr[i] = zzbs2;
        set.remove(Integer.valueOf(i));
        return zzbs2;
    }

    private static zzdjc zza(zzbk zzbk, zzbo zzbo, zzbs[] zzbsArr, int i) throws zzdji {
        zzdjd zzbjb = zzdjc.zzbjb();
        for (int i2 : zzbk.zzwh) {
            zzbn zzbn = (zzbn) zza(zzbo.zzwx, Integer.valueOf(i2).intValue(), "properties");
            String str = (String) zza(zzbo.zzwv, zzbn.key, "keys");
            zzbs zzbs = (zzbs) zza(zzbsArr, zzbn.value, "values");
            if (zzbh.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzbjb.zzl(zzbs);
            } else {
                zzbjb.zzb(str, zzbs);
            }
        }
        return zzbjb.zzbjc();
    }

    public static zzdje zza(zzbo zzbo) throws zzdji {
        zzbs[] zzbsArr = new zzbs[zzbo.zzww.length];
        for (int i = 0; i < zzbo.zzww.length; i++) {
            zza(i, zzbo, zzbsArr, new HashSet(0));
        }
        zzdjf zzbjd = zzdje.zzbjd();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < zzbo.zzwz.length; i2++) {
            arrayList.add(zza(zzbo.zzwz[i2], zzbo, zzbsArr, i2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < zzbo.zzxa.length; i3++) {
            arrayList2.add(zza(zzbo.zzxa[i3], zzbo, zzbsArr, i3));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < zzbo.zzwy.length; i4++) {
            zzdjc zza = zza(zzbo.zzwy[i4], zzbo, zzbsArr, i4);
            zzbjd.zzc(zza);
            arrayList3.add(zza);
        }
        for (zzbp zzbp : zzbo.zzxb) {
            zzbjd.zzb(zza(zzbp, arrayList, arrayList3, arrayList2, zzbo));
        }
        zzbjd.zznh(zzbo.version);
        zzbjd.zzev(zzbo.zzxj);
        return zzbjd.zzbjf();
    }

    private static zzdjg zza(zzbp zzbp, List<zzdjc> list, List<zzdjc> list2, List<zzdjc> list3, zzbo zzbo) {
        zzdjh zzdjh = new zzdjh();
        for (int i : zzbp.zzxl) {
            zzdjh.zzd(list3.get(Integer.valueOf(i).intValue()));
        }
        for (int i2 : zzbp.zzxm) {
            zzdjh.zze(list3.get(Integer.valueOf(i2).intValue()));
        }
        for (int i3 : zzbp.zzxn) {
            zzdjh.zzf(list.get(Integer.valueOf(i3).intValue()));
        }
        for (int i4 : zzbp.zzxp) {
            zzdjh.zzni(zzbo.zzww[Integer.valueOf(i4).intValue()].string);
        }
        for (int i5 : zzbp.zzxo) {
            zzdjh.zzg(list.get(Integer.valueOf(i5).intValue()));
        }
        for (int i6 : zzbp.zzxq) {
            zzdjh.zznj(zzbo.zzww[Integer.valueOf(i6).intValue()].string);
        }
        for (int i7 : zzbp.zzxr) {
            zzdjh.zzh(list2.get(Integer.valueOf(i7).intValue()));
        }
        for (int i8 : zzbp.zzxt) {
            zzdjh.zznk(zzbo.zzww[Integer.valueOf(i8).intValue()].string);
        }
        for (int i9 : zzbp.zzxs) {
            zzdjh.zzi(list2.get(Integer.valueOf(i9).intValue()));
        }
        for (int i10 : zzbp.zzxu) {
            zzdjh.zznl(zzbo.zzww[Integer.valueOf(i10).intValue()].string);
        }
        return zzdjh.zzbji();
    }

    private static <T> T zza(T[] tArr, int i, String str) throws zzdji {
        if (i < 0 || i >= tArr.length) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45);
            sb.append("Index out of bounds detected: ");
            sb.append(i);
            sb.append(" in ");
            sb.append(str);
            zzmu(sb.toString());
        }
        return tArr[i];
    }

    public static void zzb(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    public static zzbs zzj(zzbs zzbs) {
        zzbs zzbs2 = new zzbs();
        zzbs2.type = zzbs.type;
        zzbs2.zzyt = (int[]) zzbs.zzyt.clone();
        if (zzbs.zzyu) {
            zzbs2.zzyu = zzbs.zzyu;
        }
        return zzbs2;
    }

    private static zzbi.zza zzk(zzbs zzbs) throws zzdji {
        if (((zzbi.zza) zzbs.zza(zzbi.zza.zzxv)) == null) {
            String valueOf = String.valueOf(zzbs);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 54);
            sb.append("Expected a ServingValue and didn't get one. Value is: ");
            sb.append(valueOf);
            zzmu(sb.toString());
        }
        return (zzbi.zza) zzbs.zza(zzbi.zza.zzxv);
    }

    private static void zzmu(String str) throws zzdji {
        zzdj.e(str);
        throw new zzdji(str);
    }
}
