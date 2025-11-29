package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.signin.internal.b */
/* loaded from: classes.dex */
public final class C4153b implements Parcelable.Creator<zaa> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zaa[] newArray(int i) {
        return new zaa[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zaa createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        int i = 0;
        Intent intent = null;
        int i2 = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            switch (SafeParcelReader.m21388a(a)) {
                case 1:
                    i = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 2:
                    i2 = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 3:
                    intent = (Intent) SafeParcelReader.m21383a(parcel, a, Intent.CREATOR);
                    break;
                default:
                    SafeParcelReader.m21380b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new zaa(i, i2, intent);
    }
}
