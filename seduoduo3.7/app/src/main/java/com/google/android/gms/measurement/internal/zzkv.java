package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkv implements Parcelable.Creator<zzkw> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzkw createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        String str = null;
        long j = 0;
        Long l = null;
        Float f = null;
        String str2 = null;
        String str3 = null;
        Double d = null;
        int i = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            switch (SafeParcelReader.m24846a(a)) {
                case 1:
                    i = SafeParcelReader.m24829k(parcel, a);
                    break;
                case 2:
                    str = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 3:
                    j = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 4:
                    l = SafeParcelReader.m24827m(parcel, a);
                    break;
                case 5:
                    f = SafeParcelReader.m24831i(parcel, a);
                    break;
                case 6:
                    str2 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 7:
                    str3 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 8:
                    d = SafeParcelReader.m24833g(parcel, a);
                    break;
                default:
                    SafeParcelReader.m24825o(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new zzkw(i, str, j, l, f, str2, str3, d);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzkw[] newArray(int i) {
        return new zzkw[i];
    }
}
