package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jr */
/* loaded from: classes.dex */
public final class C3747jr implements Parcelable.Creator<zzkj> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzkj[] newArray(int i) {
        return new zzkj[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzkj createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        String str = null;
        long j = 0;
        Long l = null;
        Float f = null;
        String str2 = null;
        String str3 = null;
        Double d = null;
        int i = 0;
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
                    j = SafeParcelReader.m18784j(parcel, a);
                    break;
                case 4:
                    l = SafeParcelReader.m18783k(parcel, a);
                    break;
                case 5:
                    f = SafeParcelReader.m18780n(parcel, a);
                    break;
                case 6:
                    str2 = SafeParcelReader.m18776r(parcel, a);
                    break;
                case 7:
                    str3 = SafeParcelReader.m18776r(parcel, a);
                    break;
                case 8:
                    d = SafeParcelReader.m18778p(parcel, a);
                    break;
                default:
                    SafeParcelReader.m18795b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new zzkj(i, str, j, l, f, str2, str3, d);
    }
}
