package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zza implements Parcelable.Creator<Scope> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Scope createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        int i = 0;
        String str = null;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            int a2 = SafeParcelReader.m24846a(a);
            if (a2 == 1) {
                i = SafeParcelReader.m24829k(parcel, a);
            } else if (a2 != 2) {
                SafeParcelReader.m24825o(parcel, a);
            } else {
                str = SafeParcelReader.m24839b(parcel, a);
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new Scope(i, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Scope[] newArray(int i) {
        return new Scope[i];
    }
}
