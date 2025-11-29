package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.x */
/* loaded from: classes.dex */
public final class C2979x implements Parcelable.Creator<zzk> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzk[] newArray(int i) {
        return new zzk[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzk createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        String str = null;
        IBinder iBinder = null;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            switch (SafeParcelReader.m18803a(a)) {
                case 1:
                    str = SafeParcelReader.m18776r(parcel, a);
                    break;
                case 2:
                    iBinder = SafeParcelReader.m18775s(parcel, a);
                    break;
                case 3:
                    z = SafeParcelReader.m18793c(parcel, a);
                    break;
                case 4:
                    z2 = SafeParcelReader.m18793c(parcel, a);
                    break;
                default:
                    SafeParcelReader.m18795b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new zzk(str, iBinder, z, z2);
    }
}
