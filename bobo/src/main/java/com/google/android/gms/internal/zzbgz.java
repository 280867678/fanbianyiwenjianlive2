package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

public final class zzbgz implements Parcelable.Creator<zzbgy> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbgy createFromParcel(Parcel parcel) {
        int zzd = zzbfn.zzd(parcel);
        Parcel parcel2 = null;
        int i = 0;
        zzbgt zzbgt = null;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbfn.zzg(parcel, readInt);
            } else if (i2 == 2) {
                parcel2 = zzbfn.zzad(parcel, readInt);
            } else if (i2 != 3) {
                zzbfn.zzb(parcel, readInt);
            } else {
                zzbgt = (zzbgt) zzbfn.zza(parcel, readInt, zzbgt.CREATOR);
            }
        }
        zzbfn.zzaf(parcel, zzd);
        return new zzbgy(i, parcel2, zzbgt);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbgy[] newArray(int i) {
        return new zzbgy[i];
    }
}
