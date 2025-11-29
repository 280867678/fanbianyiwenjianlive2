package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.m */
/* loaded from: classes.dex */
public final class C2907m implements Parcelable.Creator<ConnectionResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ConnectionResult[] newArray(int i) {
        return new ConnectionResult[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ConnectionResult createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        PendingIntent pendingIntent = null;
        int i = 0;
        String str = null;
        int i2 = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            switch (SafeParcelReader.m18803a(a)) {
                case 1:
                    i = SafeParcelReader.m18786h(parcel, a);
                    break;
                case 2:
                    i2 = SafeParcelReader.m18786h(parcel, a);
                    break;
                case 3:
                    pendingIntent = (PendingIntent) SafeParcelReader.m18798a(parcel, a, PendingIntent.CREATOR);
                    break;
                case 4:
                    str = SafeParcelReader.m18776r(parcel, a);
                    break;
                default:
                    SafeParcelReader.m18795b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new ConnectionResult(i, i2, pendingIntent, str);
    }
}
