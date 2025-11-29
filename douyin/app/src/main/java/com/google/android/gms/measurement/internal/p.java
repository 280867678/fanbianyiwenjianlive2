package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class p implements Parcelable.Creator<zzan> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzan createFromParcel(Parcel parcel) {
        int b2 = SafeParcelReader.b(parcel);
        String str = null;
        long j = 0;
        zzam zzamVar = null;
        String str2 = null;
        while (parcel.dataPosition() < b2) {
            int a2 = SafeParcelReader.a(parcel);
            int a3 = SafeParcelReader.a(a2);
            if (a3 == 2) {
                str = SafeParcelReader.F(parcel, a2);
            } else if (a3 == 3) {
                zzamVar = (zzam) SafeParcelReader.a(parcel, a2, zzam.CREATOR);
            } else if (a3 == 4) {
                str2 = SafeParcelReader.F(parcel, a2);
            } else if (a3 != 5) {
                SafeParcelReader.Z(parcel, a2);
            } else {
                j = SafeParcelReader.V(parcel, a2);
            }
        }
        SafeParcelReader.J(parcel, b2);
        return new zzan(str, zzamVar, str2, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzan[] newArray(int i) {
        return new zzan[i];
    }
}
