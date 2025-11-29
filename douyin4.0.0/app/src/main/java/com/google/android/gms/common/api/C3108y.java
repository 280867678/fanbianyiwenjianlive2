package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.api.y */
/* loaded from: classes.dex */
public final class C3108y implements Parcelable.Creator<Status> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status[] newArray(int i) {
        return new Status[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        String str = null;
        int i = 0;
        PendingIntent pendingIntent = null;
        int i2 = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            int a2 = SafeParcelReader.m21388a(a);
            if (a2 != 1000) {
                switch (a2) {
                    case 1:
                        i2 = SafeParcelReader.m21371h(parcel, a);
                        continue;
                    case 2:
                        str = SafeParcelReader.m21361r(parcel, a);
                        continue;
                    case 3:
                        pendingIntent = (PendingIntent) SafeParcelReader.m21383a(parcel, a, PendingIntent.CREATOR);
                        continue;
                    default:
                        SafeParcelReader.m21380b(parcel, a);
                        continue;
                }
            } else {
                i = SafeParcelReader.m21371h(parcel, a);
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new Status(i, i2, str, pendingIntent);
    }
}
