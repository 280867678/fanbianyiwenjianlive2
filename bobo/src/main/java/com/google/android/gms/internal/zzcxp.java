package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzbr;

public final class zzcxp implements Parcelable.Creator<zzcxo> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzcxo createFromParcel(Parcel parcel) {
        int zzd = zzbfn.zzd(parcel);
        int i = 0;
        zzbr zzbr = null;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbfn.zzg(parcel, readInt);
            } else if (i2 != 2) {
                zzbfn.zzb(parcel, readInt);
            } else {
                zzbr = (zzbr) zzbfn.zza(parcel, readInt, zzbr.CREATOR);
            }
        }
        zzbfn.zzaf(parcel, zzd);
        return new zzcxo(i, zzbr);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzcxo[] newArray(int i) {
        return new zzcxo[i];
    }
}
