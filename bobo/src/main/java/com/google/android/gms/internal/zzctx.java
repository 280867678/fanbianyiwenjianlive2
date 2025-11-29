package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.amazonaws.services.s3.internal.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class zzctx extends zzbfm {
    public static final Parcelable.Creator<zzctx> CREATOR = new zzcud();
    private static byte[][] zzfiz = new byte[0][];
    private static zzctx zzjwk;
    private static final zzcuc zzjwt = new zzcty();
    private static final zzcuc zzjwu = new zzctz();
    private static final zzcuc zzjwv = new zzcua();
    private static final zzcuc zzjww = new zzcub();
    private String zzjwl;
    private byte[] zzjwm;
    private byte[][] zzjwn;
    private byte[][] zzjwo;
    private byte[][] zzjwp;
    private byte[][] zzjwq;
    private int[] zzjwr;
    private byte[][] zzjws;

    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.internal.zzcuc, com.google.android.gms.internal.zzcty] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.gms.internal.zzcuc, com.google.android.gms.internal.zzctz] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.android.gms.internal.zzcuc, com.google.android.gms.internal.zzcua] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.gms.internal.zzcuc, com.google.android.gms.internal.zzcub] */
    static {
        byte[][] bArr = zzfiz;
        zzjwk = new zzctx("", null, bArr, bArr, bArr, bArr, null, null);
    }

    public zzctx(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6) {
        this.zzjwl = str;
        this.zzjwm = bArr;
        this.zzjwn = bArr2;
        this.zzjwo = bArr3;
        this.zzjwp = bArr4;
        this.zzjwq = bArr5;
        this.zzjwr = iArr;
        this.zzjws = bArr6;
    }

    private static void zza(StringBuilder sb, String str, int[] iArr) {
        String str2;
        sb.append(str);
        sb.append("=");
        if (iArr == null) {
            str2 = Constants.NULL_VERSION_ID;
        } else {
            sb.append("(");
            int length = iArr.length;
            int i = 0;
            boolean z = true;
            while (i < length) {
                int i2 = iArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append(i2);
                i++;
                z = false;
            }
            str2 = ")";
        }
        sb.append(str2);
    }

    private static void zza(StringBuilder sb, String str, byte[][] bArr) {
        String str2;
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            str2 = Constants.NULL_VERSION_ID;
        } else {
            sb.append("(");
            int length = bArr.length;
            int i = 0;
            boolean z = true;
            while (i < length) {
                byte[] bArr2 = bArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append("'");
                sb.append(Base64.encodeToString(bArr2, 3));
                sb.append("'");
                i++;
                z = false;
            }
            str2 = ")";
        }
        sb.append(str2);
    }

    private static List<String> zzb(byte[][] bArr) {
        if (bArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte[] bArr2 : bArr) {
            arrayList.add(Base64.encodeToString(bArr2, 3));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static List<Integer> zzd(int[] iArr) {
        if (iArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzctx) {
            zzctx zzctx = (zzctx) obj;
            return zzcuh.equals(this.zzjwl, zzctx.zzjwl) && Arrays.equals(this.zzjwm, zzctx.zzjwm) && zzcuh.equals(zzb(this.zzjwn), zzb(zzctx.zzjwn)) && zzcuh.equals(zzb(this.zzjwo), zzb(zzctx.zzjwo)) && zzcuh.equals(zzb(this.zzjwp), zzb(zzctx.zzjwp)) && zzcuh.equals(zzb(this.zzjwq), zzb(zzctx.zzjwq)) && zzcuh.equals(zzd(this.zzjwr), zzd(zzctx.zzjwr)) && zzcuh.equals(zzb(this.zzjws), zzb(zzctx.zzjws));
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append("(");
        String str2 = this.zzjwl;
        if (str2 == null) {
            str = Constants.NULL_VERSION_ID;
        } else {
            StringBuilder sb2 = new StringBuilder("'".length() + String.valueOf(str2).length() + "'".length());
            sb2.append("'");
            sb2.append(str2);
            sb2.append("'");
            str = sb2.toString();
        }
        sb.append(str);
        sb.append(", ");
        byte[] bArr = this.zzjwm;
        sb.append("direct");
        sb.append("=");
        if (bArr == null) {
            sb.append(Constants.NULL_VERSION_ID);
        } else {
            sb.append("'");
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        zza(sb, "GAIA", this.zzjwn);
        sb.append(", ");
        zza(sb, "PSEUDO", this.zzjwo);
        sb.append(", ");
        zza(sb, "ALWAYS", this.zzjwp);
        sb.append(", ");
        zza(sb, "OTHER", this.zzjwq);
        sb.append(", ");
        zza(sb, "weak", this.zzjwr);
        sb.append(", ");
        zza(sb, "directs", this.zzjws);
        sb.append(")");
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int zze = zzbfp.zze(parcel);
        zzbfp.zza(parcel, 2, this.zzjwl, false);
        zzbfp.zza(parcel, 3, this.zzjwm, false);
        zzbfp.zza(parcel, 4, this.zzjwn, false);
        zzbfp.zza(parcel, 5, this.zzjwo, false);
        zzbfp.zza(parcel, 6, this.zzjwp, false);
        zzbfp.zza(parcel, 7, this.zzjwq, false);
        zzbfp.zza(parcel, 8, this.zzjwr, false);
        zzbfp.zza(parcel, 9, this.zzjws, false);
        zzbfp.zzai(parcel, zze);
    }
}
