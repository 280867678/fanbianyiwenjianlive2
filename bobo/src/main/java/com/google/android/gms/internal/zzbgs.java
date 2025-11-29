package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

public final class zzbgs implements Parcelable.Creator<zzbgv> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbgv createFromParcel(Parcel parcel) {
        int zzd = zzbfn.zzd(parcel);
        String str = null;
        int i = 0;
        zzbgo zzbgo = null;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbfn.zzg(parcel, readInt);
            } else if (i2 == 2) {
                str = zzbfn.zzq(parcel, readInt);
            } else if (i2 != 3) {
                zzbfn.zzb(parcel, readInt);
            } else {
                zzbgo = (zzbgo) zzbfn.zza(parcel, readInt, zzbgo.CREATOR);
            }
        }
        zzbfn.zzaf(parcel, zzd);
        return new zzbgv(i, str, zzbgo);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbgv[] newArray(int i) {
        return new zzbgv[i];
    }
}
