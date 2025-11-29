package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class o implements Parcelable.Creator<DataHolder> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder createFromParcel(Parcel parcel) {
        int b2 = SafeParcelReader.b(parcel);
        String[] strArr = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundle = null;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < b2) {
            int a2 = SafeParcelReader.a(parcel);
            int a3 = SafeParcelReader.a(a2);
            if (a3 == 1) {
                strArr = SafeParcelReader.G(parcel, a2);
            } else if (a3 == 2) {
                cursorWindowArr = (CursorWindow[]) SafeParcelReader.b(parcel, a2, CursorWindow.CREATOR);
            } else if (a3 == 3) {
                i2 = SafeParcelReader.T(parcel, a2);
            } else if (a3 == 4) {
                bundle = SafeParcelReader.g(parcel, a2);
            } else if (a3 != 1000) {
                SafeParcelReader.Z(parcel, a2);
            } else {
                i = SafeParcelReader.T(parcel, a2);
            }
        }
        SafeParcelReader.J(parcel, b2);
        DataHolder dataHolder = new DataHolder(i, strArr, cursorWindowArr, i2, bundle);
        dataHolder.Y();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }
}
