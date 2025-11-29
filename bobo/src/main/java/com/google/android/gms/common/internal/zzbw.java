package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.zzbfn;

public final class zzbw implements Parcelable.Creator<zzbv> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbv createFromParcel(Parcel parcel) {
        int zzd = zzbfn.zzd(parcel);
        int i = 0;
        Scope[] scopeArr = null;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i4 = 65535 & readInt;
            if (i4 == 1) {
                i = zzbfn.zzg(parcel, readInt);
            } else if (i4 == 2) {
                i2 = zzbfn.zzg(parcel, readInt);
            } else if (i4 == 3) {
                i3 = zzbfn.zzg(parcel, readInt);
            } else if (i4 != 4) {
                zzbfn.zzb(parcel, readInt);
            } else {
                scopeArr = (Scope[]) zzbfn.zzb(parcel, readInt, Scope.CREATOR);
            }
        }
        zzbfn.zzaf(parcel, zzd);
        return new zzbv(i, i2, i3, scopeArr);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbv[] newArray(int i) {
        return new zzbv[i];
    }
}
