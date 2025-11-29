package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.server.converter.a */
/* loaded from: classes.dex */
public final class C2914a implements Parcelable.Creator<zaa> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zaa[] newArray(int i) {
        return new zaa[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zaa createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        int i = 0;
        StringToIntConverter stringToIntConverter = null;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            switch (SafeParcelReader.m18803a(a)) {
                case 1:
                    i = SafeParcelReader.m18786h(parcel, a);
                    break;
                case 2:
                    stringToIntConverter = (StringToIntConverter) SafeParcelReader.m18798a(parcel, a, StringToIntConverter.CREATOR);
                    break;
                default:
                    SafeParcelReader.m18795b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new zaa(i, stringToIntConverter);
    }
}
