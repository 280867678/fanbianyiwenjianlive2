package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.data.o */
/* loaded from: classes.dex */
public final class C3134o implements Parcelable.Creator<DataHolder> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        String[] strArr = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundle = null;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            int a2 = SafeParcelReader.m21388a(a);
            if (a2 != 1000) {
                switch (a2) {
                    case 1:
                        strArr = SafeParcelReader.m21410E(parcel, a);
                        continue;
                    case 2:
                        cursorWindowArr = (CursorWindow[]) SafeParcelReader.m21377c(parcel, a, CursorWindow.CREATOR);
                        continue;
                    case 3:
                        i2 = SafeParcelReader.m21371h(parcel, a);
                        continue;
                    case 4:
                        bundle = SafeParcelReader.m21359t(parcel, a);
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
        DataHolder dataHolder = new DataHolder(i, strArr, cursorWindowArr, i2, bundle);
        dataHolder.m21858a();
        return dataHolder;
    }
}
