package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzb implements Parcelable.Creator<Status> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        String str = null;
        int i = 0;
        PendingIntent pendingIntent = null;
        int i2 = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            int a2 = SafeParcelReader.m24846a(a);
            if (a2 == 1) {
                i2 = SafeParcelReader.m24829k(parcel, a);
            } else if (a2 == 2) {
                str = SafeParcelReader.m24839b(parcel, a);
            } else if (a2 == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.m24841a(parcel, a, PendingIntent.CREATOR);
            } else if (a2 != 1000) {
                SafeParcelReader.m24825o(parcel, a);
            } else {
                i = SafeParcelReader.m24829k(parcel, a);
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new Status(i, i2, str, pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status[] newArray(int i) {
        return new Status[i];
    }
}
