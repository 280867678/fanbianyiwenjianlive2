package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.x */
/* loaded from: classes.dex */
public final class C3342x implements Parcelable.Creator<zzk> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzk[] newArray(int i) {
        return new zzk[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzk createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        String str = null;
        IBinder iBinder = null;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            switch (SafeParcelReader.m21388a(a)) {
                case 1:
                    str = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 2:
                    iBinder = SafeParcelReader.m21360s(parcel, a);
                    break;
                case 3:
                    z = SafeParcelReader.m21378c(parcel, a);
                    break;
                case 4:
                    z2 = SafeParcelReader.m21378c(parcel, a);
                    break;
                default:
                    SafeParcelReader.m21380b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new zzk(str, iBinder, z, z2);
    }
}
