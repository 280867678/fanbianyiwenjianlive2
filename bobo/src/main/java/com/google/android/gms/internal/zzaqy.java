package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

final class zzaqy implements Parcelable.Creator<zzaqx> {
    zzaqy() {
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    @Deprecated
    public final /* synthetic */ zzaqx createFromParcel(Parcel parcel) {
        return new zzaqx(parcel);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    @Deprecated
    public final /* synthetic */ zzaqx[] newArray(int i) {
        return new zzaqx[i];
    }
}
