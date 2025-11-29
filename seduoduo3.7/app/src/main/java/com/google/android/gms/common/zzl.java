package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzl implements Parcelable.Creator<zzk> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzk createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        String str = null;
        IBinder iBinder = null;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            int a2 = SafeParcelReader.m24846a(a);
            if (a2 == 1) {
                str = SafeParcelReader.m24839b(parcel, a);
            } else if (a2 == 2) {
                iBinder = SafeParcelReader.m24830j(parcel, a);
            } else if (a2 == 3) {
                z = SafeParcelReader.m24835e(parcel, a);
            } else if (a2 != 4) {
                SafeParcelReader.m24825o(parcel, a);
            } else {
                z2 = SafeParcelReader.m24835e(parcel, a);
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new zzk(str, iBinder, z, z2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzk[] newArray(int i) {
        return new zzk[i];
    }
}
