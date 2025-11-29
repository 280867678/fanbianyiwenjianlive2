package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzb implements Parcelable.Creator<Feature> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Feature createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        String str = null;
        int i = 0;
        long j = -1;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            int a2 = SafeParcelReader.m24846a(a);
            if (a2 == 1) {
                str = SafeParcelReader.m24839b(parcel, a);
            } else if (a2 == 2) {
                i = SafeParcelReader.m24829k(parcel, a);
            } else if (a2 != 3) {
                SafeParcelReader.m24825o(parcel, a);
            } else {
                j = SafeParcelReader.m24828l(parcel, a);
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new Feature(str, i, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Feature[] newArray(int i) {
        return new Feature[i];
    }
}
