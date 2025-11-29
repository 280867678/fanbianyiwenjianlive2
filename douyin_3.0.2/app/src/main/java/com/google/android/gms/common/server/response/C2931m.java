package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.server.response.m */
/* loaded from: classes.dex */
public final class C2931m implements Parcelable.Creator<SafeParcelResponse> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SafeParcelResponse[] newArray(int i) {
        return new SafeParcelResponse[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SafeParcelResponse createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        Parcel parcel2 = null;
        int i = 0;
        zak zakVar = null;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            switch (SafeParcelReader.m18803a(a)) {
                case 1:
                    i = SafeParcelReader.m18786h(parcel, a);
                    break;
                case 2:
                    parcel2 = SafeParcelReader.m18807W(parcel, a);
                    break;
                case 3:
                    zakVar = (zak) SafeParcelReader.m18798a(parcel, a, zak.CREATOR);
                    break;
                default:
                    SafeParcelReader.m18795b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new SafeParcelResponse(i, parcel2, zakVar);
    }
}
