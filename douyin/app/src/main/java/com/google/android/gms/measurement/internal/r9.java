package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class r9 implements Parcelable.Creator<zzkj> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzkj createFromParcel(Parcel parcel) {
        int b2 = SafeParcelReader.b(parcel);
        String str = null;
        long j = 0;
        Long l = null;
        Float f = null;
        String str2 = null;
        String str3 = null;
        Double d2 = null;
        int i = 0;
        while (parcel.dataPosition() < b2) {
            int a2 = SafeParcelReader.a(parcel);
            switch (SafeParcelReader.a(a2)) {
                case 1:
                    i = SafeParcelReader.T(parcel, a2);
                    break;
                case 2:
                    str = SafeParcelReader.F(parcel, a2);
                    break;
                case 3:
                    j = SafeParcelReader.V(parcel, a2);
                    break;
                case 4:
                    l = SafeParcelReader.W(parcel, a2);
                    break;
                case 5:
                    f = SafeParcelReader.R(parcel, a2);
                    break;
                case 6:
                    str2 = SafeParcelReader.F(parcel, a2);
                    break;
                case 7:
                    str3 = SafeParcelReader.F(parcel, a2);
                    break;
                case 8:
                    d2 = SafeParcelReader.P(parcel, a2);
                    break;
                default:
                    SafeParcelReader.Z(parcel, a2);
                    break;
            }
        }
        SafeParcelReader.J(parcel, b2);
        return new zzkj(i, str, j, l, f, str2, str3, d2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzkj[] newArray(int i) {
        return new zzkj[i];
    }
}
