package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzaq implements Parcelable.Creator<zzar> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzar createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        String str = null;
        long j = 0;
        zzam zzamVar = null;
        String str2 = null;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            int a2 = SafeParcelReader.m24846a(a);
            if (a2 == 2) {
                str = SafeParcelReader.m24839b(parcel, a);
            } else if (a2 == 3) {
                zzamVar = (zzam) SafeParcelReader.m24841a(parcel, a, zzam.CREATOR);
            } else if (a2 == 4) {
                str2 = SafeParcelReader.m24839b(parcel, a);
            } else if (a2 != 5) {
                SafeParcelReader.m24825o(parcel, a);
            } else {
                j = SafeParcelReader.m24828l(parcel, a);
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new zzar(str, zzamVar, str2, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzar[] newArray(int i) {
        return new zzar[i];
    }
}
