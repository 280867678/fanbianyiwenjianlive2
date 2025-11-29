package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.util.zza;
import com.google.android.gms.common.util.zzb;
import com.google.android.gms.common.util.zzo;
import com.google.android.gms.common.util.zzp;
import com.microsoft.appcenter.Constants;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class zzbgy extends zzbgq {
    public static final Parcelable.Creator<zzbgy> CREATOR = new zzbgz();
    private final String mClassName;
    private final int zzeck;
    private final zzbgt zzgcm;
    private final Parcel zzgct;
    private final int zzgcu = 2;
    private int zzgcv;
    private int zzgcw;

    zzbgy(int i, Parcel parcel, zzbgt zzbgt) {
        this.zzeck = i;
        this.zzgct = (Parcel) zzbq.checkNotNull(parcel);
        this.zzgcm = zzbgt;
        zzbgt zzbgt2 = this.zzgcm;
        this.mClassName = zzbgt2 == null ? null : zzbgt2.zzalz();
        this.zzgcv = 2;
    }

    private static void zza(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(zzo.zzgr(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(zzb.zzk((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(zzb.zzl((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                zzp.zza(sb, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unknown type = ");
                sb2.append(i);
                throw new IllegalArgumentException(sb2.toString());
        }
    }

    private final void zza(StringBuilder sb, zzbgo<?, ?> zzbgo, Parcel parcel, int i) {
        int i2 = 0;
        if (zzbgo.zzgch) {
            sb.append("[");
            BigInteger[] bigIntegerArr = null;
            double[] dArr = null;
            switch (zzbgo.zzgcg) {
                case 0:
                    int[] zzw = zzbfn.zzw(parcel, i);
                    int length = zzw.length;
                    while (i2 < length) {
                        if (i2 != 0) {
                            sb.append(",");
                        }
                        sb.append(Integer.toString(zzw[i2]));
                        i2++;
                    }
                    break;
                case 1:
                    int zza = zzbfn.zza(parcel, i);
                    int dataPosition = parcel.dataPosition();
                    if (zza != 0) {
                        int readInt = parcel.readInt();
                        bigIntegerArr = new BigInteger[readInt];
                        while (i2 < readInt) {
                            bigIntegerArr[i2] = new BigInteger(parcel.createByteArray());
                            i2++;
                        }
                        parcel.setDataPosition(dataPosition + zza);
                    }
                    zza.zza(sb, bigIntegerArr);
                    break;
                case 2:
                    zza.zza(sb, zzbfn.zzx(parcel, i));
                    break;
                case 3:
                    zza.zza(sb, zzbfn.zzy(parcel, i));
                    break;
                case 4:
                    int zza2 = zzbfn.zza(parcel, i);
                    int dataPosition2 = parcel.dataPosition();
                    if (zza2 != 0) {
                        dArr = parcel.createDoubleArray();
                        parcel.setDataPosition(dataPosition2 + zza2);
                    }
                    zza.zza(sb, dArr);
                    break;
                case 5:
                    zza.zza(sb, zzbfn.zzz(parcel, i));
                    break;
                case 6:
                    zza.zza(sb, zzbfn.zzv(parcel, i));
                    break;
                case 7:
                    zza.zza(sb, zzbfn.zzaa(parcel, i));
                    break;
                case 8:
                case 9:
                case 10:
                    throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                case 11:
                    Parcel[] zzae = zzbfn.zzae(parcel, i);
                    int length2 = zzae.length;
                    for (int i3 = 0; i3 < length2; i3++) {
                        if (i3 > 0) {
                            sb.append(",");
                        }
                        zzae[i3].setDataPosition(0);
                        zza(sb, zzbgo.zzalx(), zzae[i3]);
                    }
                    break;
                default:
                    throw new IllegalStateException("Unknown field type out.");
            }
            sb.append("]");
            return;
        }
        switch (zzbgo.zzgcg) {
            case 0:
                sb.append(zzbfn.zzg(parcel, i));
                return;
            case 1:
                sb.append(zzbfn.zzk(parcel, i));
                return;
            case 2:
                sb.append(zzbfn.zzi(parcel, i));
                return;
            case 3:
                sb.append(zzbfn.zzl(parcel, i));
                return;
            case 4:
                sb.append(zzbfn.zzn(parcel, i));
                return;
            case 5:
                sb.append(zzbfn.zzp(parcel, i));
                return;
            case 6:
                sb.append(zzbfn.zzc(parcel, i));
                return;
            case 7:
                String zzq = zzbfn.zzq(parcel, i);
                sb.append("\"");
                sb.append(zzo.zzgr(zzq));
                sb.append("\"");
                return;
            case 8:
                byte[] zzt = zzbfn.zzt(parcel, i);
                sb.append("\"");
                sb.append(zzb.zzk(zzt));
                sb.append("\"");
                return;
            case 9:
                byte[] zzt2 = zzbfn.zzt(parcel, i);
                sb.append("\"");
                sb.append(zzb.zzl(zzt2));
                sb.append("\"");
                return;
            case 10:
                Bundle zzs = zzbfn.zzs(parcel, i);
                Set<String> keySet = zzs.keySet();
                keySet.size();
                sb.append("{");
                boolean z = true;
                for (String str : keySet) {
                    if (!z) {
                        sb.append(",");
                    }
                    sb.append("\"");
                    sb.append(str);
                    sb.append("\"");
                    sb.append(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR);
                    sb.append("\"");
                    sb.append(zzo.zzgr(zzs.getString(str)));
                    sb.append("\"");
                    z = false;
                }
                sb.append("}");
                return;
            case 11:
                Parcel zzad = zzbfn.zzad(parcel, i);
                zzad.setDataPosition(0);
                zza(sb, zzbgo.zzalx(), zzad);
                return;
            default:
                throw new IllegalStateException("Unknown field type out");
        }
    }

    private final void zza(StringBuilder sb, Map<String, zzbgo<?, ?>> map, Parcel parcel) {
        Object obj;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry<String, zzbgo<?, ?>> entry : map.entrySet()) {
            sparseArray.put(entry.getValue().zzgcj, entry);
        }
        sb.append('{');
        int zzd = zzbfn.zzd(parcel);
        boolean z = false;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get(65535 & readInt);
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                zzbgo<?, ?> zzbgo = (zzbgo) entry2.getValue();
                sb.append("\"");
                sb.append((String) entry2.getKey());
                sb.append("\":");
                if (zzbgo.zzalw()) {
                    switch (zzbgo.zzgcg) {
                        case 0:
                            obj = Integer.valueOf(zzbfn.zzg(parcel, readInt));
                            break;
                        case 1:
                            obj = zzbfn.zzk(parcel, readInt);
                            break;
                        case 2:
                            obj = Long.valueOf(zzbfn.zzi(parcel, readInt));
                            break;
                        case 3:
                            obj = Float.valueOf(zzbfn.zzl(parcel, readInt));
                            break;
                        case 4:
                            obj = Double.valueOf(zzbfn.zzn(parcel, readInt));
                            break;
                        case 5:
                            obj = zzbfn.zzp(parcel, readInt);
                            break;
                        case 6:
                            obj = Boolean.valueOf(zzbfn.zzc(parcel, readInt));
                            break;
                        case 7:
                            obj = zzbfn.zzq(parcel, readInt);
                            break;
                        case 8:
                        case 9:
                            obj = zzbfn.zzt(parcel, readInt);
                            break;
                        case 10:
                            obj = zzl(zzbfn.zzs(parcel, readInt));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            int i = zzbgo.zzgcg;
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unknown field out type = ");
                            sb2.append(i);
                            throw new IllegalArgumentException(sb2.toString());
                    }
                    zzb(sb, zzbgo, zza(zzbgo, obj));
                } else {
                    zza(sb, zzbgo, parcel, readInt);
                }
                z = true;
            }
        }
        if (parcel.dataPosition() == zzd) {
            sb.append('}');
            return;
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("Overread allowed size end=");
        sb3.append(zzd);
        throw new zzbfo(sb3.toString(), parcel);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0005, code lost:
        if (r0 != 1) goto L_0x001a;
     */
    private Parcel zzamb() {
        int i = this.zzgcv;
        if (i == 0) {
            this.zzgcw = zzbfp.zze(this.zzgct);
        }
        zzbfp.zzai(this.zzgct, this.zzgcw);
        this.zzgcv = 2;
        return this.zzgct;
    }

    private final void zzb(StringBuilder sb, zzbgo<?, ?> zzbgo, Object obj) {
        if (zzbgo.zzgcf) {
            ArrayList arrayList = (ArrayList) obj;
            sb.append("[");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (i != 0) {
                    sb.append(",");
                }
                zza(sb, zzbgo.zzgce, arrayList.get(i));
            }
            sb.append("]");
            return;
        }
        zza(sb, zzbgo.zzgce, obj);
    }

    private static HashMap<String, String> zzl(Bundle bundle) {
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str : bundle.keySet()) {
            hashMap.put(str, bundle.getString(str));
        }
        return hashMap;
    }

    @Override // com.google.android.gms.internal.zzbgn
    public String toString() {
        zzbq.checkNotNull(this.zzgcm, "Cannot convert to JSON on client side.");
        Parcel zzamb = zzamb();
        zzamb.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        zza(sb, this.zzgcm.zzgq(this.mClassName), zzamb);
        return sb.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        zzbgt zzbgt;
        int zze = zzbfp.zze(parcel);
        zzbfp.zzc(parcel, 1, this.zzeck);
        zzbfp.zza(parcel, 2, zzamb(), false);
        int i2 = this.zzgcu;
        if (i2 == 0) {
            zzbgt = null;
        } else if (i2 == 1 || i2 == 2) {
            zzbgt = this.zzgcm;
        } else {
            StringBuilder sb = new StringBuilder(34);
            sb.append("Invalid creation type: ");
            sb.append(i2);
            throw new IllegalStateException(sb.toString());
        }
        zzbfp.zza(parcel, 3, (Parcelable) zzbgt, i, false);
        zzbfp.zzai(parcel, zze);
    }

    @Override // com.google.android.gms.internal.zzbgn
    public final Map<String, zzbgo<?, ?>> zzaav() {
        zzbgt zzbgt = this.zzgcm;
        if (zzbgt == null) {
            return null;
        }
        return zzbgt.zzgq(this.mClassName);
    }

    @Override // com.google.android.gms.internal.zzbgq, com.google.android.gms.internal.zzbgn
    public final Object zzgo(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.internal.zzbgq, com.google.android.gms.internal.zzbgn
    public final boolean zzgp(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }
}
