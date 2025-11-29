package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzs implements Comparator<zzr>, Parcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new zzp();
    @Nullable
    public final String zza;
    public final zzr[] zzb;
    public int zzc;

    public zzs(Parcel parcel) {
        this.zza = parcel.readString();
        zzr[] zzrVarArr = (zzr[]) zzfn.zzC((zzr[]) parcel.createTypedArray(zzr.CREATOR));
        this.zzb = zzrVarArr;
        int length = zzrVarArr.length;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzr zzrVar, zzr zzrVar2) {
        zzr zzrVar3 = zzrVar;
        zzr zzrVar4 = zzrVar2;
        if (zzk.zza.equals(zzrVar3.zza)) {
            return !zzk.zza.equals(zzrVar4.zza) ? 1 : 0;
        }
        return zzrVar3.zza.compareTo(zzrVar4.zza);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzs.class == obj.getClass()) {
            zzs zzsVar = (zzs) obj;
            if (zzfn.zzP(this.zza, zzsVar.zza) && Arrays.equals(this.zzb, zzsVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzc;
        if (i != 0) {
            return i;
        }
        String str = this.zza;
        int hashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.zzb);
        this.zzc = hashCode;
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zza);
        parcel.writeTypedArray(this.zzb, 0);
    }

    public final zzs zza(@Nullable String str) {
        return zzfn.zzP(this.zza, str) ? this : new zzs(str, false, this.zzb);
    }

    public zzs(@Nullable String str, boolean z, zzr... zzrVarArr) {
        this.zza = str;
        zzrVarArr = z ? (zzr[]) zzrVarArr.clone() : zzrVarArr;
        this.zzb = zzrVarArr;
        int length = zzrVarArr.length;
        Arrays.sort(zzrVarArr, this);
    }

    public zzs(@Nullable String str, zzr... zzrVarArr) {
        this(null, true, zzrVarArr);
    }

    public zzs(List<zzr> list) {
        this(null, false, (zzr[]) list.toArray(new zzr[0]));
    }
}
