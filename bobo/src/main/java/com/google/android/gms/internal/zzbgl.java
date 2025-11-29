package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class zzbgl implements Parcelable.Creator<zzbgj> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbgj createFromParcel(Parcel parcel) {
        int zzd = zzbfn.zzd(parcel);
        int i = 0;
        ArrayList arrayList = null;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbfn.zzg(parcel, readInt);
            } else if (i2 != 2) {
                zzbfn.zzb(parcel, readInt);
            } else {
                arrayList = zzbfn.zzc(parcel, readInt, zzbgk.CREATOR);
            }
        }
        zzbfn.zzaf(parcel, zzd);
        return new zzbgj(i, arrayList);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbgj[] newArray(int i) {
        return new zzbgj[i];
    }
}
