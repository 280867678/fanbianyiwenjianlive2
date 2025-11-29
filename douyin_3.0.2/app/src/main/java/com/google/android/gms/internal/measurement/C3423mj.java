package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mj */
/* loaded from: classes.dex */
public final class C3423mj implements Parcelable.Creator<zzv> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzv[] newArray(int i) {
        return new zzv[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzv createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        long j = 0;
        String str = null;
        long j2 = 0;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        boolean z = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            switch (SafeParcelReader.m18803a(a)) {
                case 1:
                    j = SafeParcelReader.m18784j(parcel, a);
                    break;
                case 2:
                    j2 = SafeParcelReader.m18784j(parcel, a);
                    break;
                case 3:
                    z = SafeParcelReader.m18793c(parcel, a);
                    break;
                case 4:
                    str = SafeParcelReader.m18776r(parcel, a);
                    break;
                case 5:
                    str2 = SafeParcelReader.m18776r(parcel, a);
                    break;
                case 6:
                    str3 = SafeParcelReader.m18776r(parcel, a);
                    break;
                case 7:
                    bundle = SafeParcelReader.m18774t(parcel, a);
                    break;
                default:
                    SafeParcelReader.m18795b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new zzv(j, j2, z, str, str2, str3, bundle);
    }
}
