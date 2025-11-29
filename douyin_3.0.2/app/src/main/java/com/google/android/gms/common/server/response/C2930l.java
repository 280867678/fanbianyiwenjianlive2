package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.common.server.response.l */
/* loaded from: classes.dex */
public final class C2930l implements Parcelable.Creator<zal> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zal[] newArray(int i) {
        return new zal[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zal createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        String str = null;
        int i = 0;
        ArrayList arrayList = null;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            switch (SafeParcelReader.m18803a(a)) {
                case 1:
                    i = SafeParcelReader.m18786h(parcel, a);
                    break;
                case 2:
                    str = SafeParcelReader.m18776r(parcel, a);
                    break;
                case 3:
                    arrayList = SafeParcelReader.m18790d(parcel, a, zam.CREATOR);
                    break;
                default:
                    SafeParcelReader.m18795b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new zal(i, str, arrayList);
    }
}
