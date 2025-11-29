package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

public final class zzbeg implements Parcelable.Creator<zzbef> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbef createFromParcel(Parcel parcel) {
        int zzd = zzbfn.zzd(parcel);
        long j = 0;
        long j2 = 0;
        boolean z = false;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i == 1) {
                z = zzbfn.zzc(parcel, readInt);
            } else if (i == 2) {
                j2 = zzbfn.zzi(parcel, readInt);
            } else if (i != 3) {
                zzbfn.zzb(parcel, readInt);
            } else {
                j = zzbfn.zzi(parcel, readInt);
            }
        }
        zzbfn.zzaf(parcel, zzd);
        return new zzbef(z, j, j2);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbef[] newArray(int i) {
        return new zzbef[i];
    }
}
