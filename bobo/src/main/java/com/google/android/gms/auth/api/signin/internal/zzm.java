package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.zzbfn;

public final class zzm implements Parcelable.Creator<zzn> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzn createFromParcel(Parcel parcel) {
        int zzd = zzbfn.zzd(parcel);
        int i = 0;
        Bundle bundle = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i3 = 65535 & readInt;
            if (i3 == 1) {
                i = zzbfn.zzg(parcel, readInt);
            } else if (i3 == 2) {
                i2 = zzbfn.zzg(parcel, readInt);
            } else if (i3 != 3) {
                zzbfn.zzb(parcel, readInt);
            } else {
                bundle = zzbfn.zzs(parcel, readInt);
            }
        }
        zzbfn.zzaf(parcel, zzd);
        return new zzn(i, i2, bundle);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzn[] newArray(int i) {
        return new zzn[i];
    }
}
