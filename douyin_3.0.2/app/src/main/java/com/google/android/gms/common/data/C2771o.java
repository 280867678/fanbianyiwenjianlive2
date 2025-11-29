package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.data.o */
/* loaded from: classes.dex */
public final class C2771o implements Parcelable.Creator<DataHolder> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        String[] strArr = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundle = null;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            int a2 = SafeParcelReader.m18803a(a);
            if (a2 != 1000) {
                switch (a2) {
                    case 1:
                        strArr = SafeParcelReader.m18825E(parcel, a);
                        continue;
                    case 2:
                        cursorWindowArr = (CursorWindow[]) SafeParcelReader.m18792c(parcel, a, CursorWindow.CREATOR);
                        continue;
                    case 3:
                        i2 = SafeParcelReader.m18786h(parcel, a);
                        continue;
                    case 4:
                        bundle = SafeParcelReader.m18774t(parcel, a);
                        continue;
                    default:
                        SafeParcelReader.m18795b(parcel, a);
                        continue;
                }
            } else {
                i = SafeParcelReader.m18786h(parcel, a);
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        DataHolder dataHolder = new DataHolder(i, strArr, cursorWindowArr, i2, bundle);
        dataHolder.m19273a();
        return dataHolder;
    }
}
