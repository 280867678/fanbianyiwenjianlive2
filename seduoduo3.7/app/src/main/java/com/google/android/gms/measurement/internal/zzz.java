package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzz implements Parcelable.Creator<zzw> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzw createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        long j = 0;
        String str = null;
        long j2 = 0;
        long j3 = 0;
        String str2 = null;
        zzkw zzkwVar = null;
        String str3 = null;
        zzar zzarVar = null;
        zzar zzarVar2 = null;
        zzar zzarVar3 = null;
        boolean z = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            switch (SafeParcelReader.m24846a(a)) {
                case 2:
                    str = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 3:
                    str2 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 4:
                    zzkwVar = (zzkw) SafeParcelReader.m24841a(parcel, a, zzkw.CREATOR);
                    break;
                case 5:
                    j = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 6:
                    z = SafeParcelReader.m24835e(parcel, a);
                    break;
                case 7:
                    str3 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 8:
                    zzarVar = (zzar) SafeParcelReader.m24841a(parcel, a, zzar.CREATOR);
                    break;
                case 9:
                    j2 = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 10:
                    zzarVar2 = (zzar) SafeParcelReader.m24841a(parcel, a, zzar.CREATOR);
                    break;
                case 11:
                    j3 = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 12:
                    zzarVar3 = (zzar) SafeParcelReader.m24841a(parcel, a, zzar.CREATOR);
                    break;
                default:
                    SafeParcelReader.m24825o(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new zzw(str, str2, zzkwVar, j, z, str3, zzarVar, j2, zzarVar2, j3, zzarVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzw[] newArray(int i) {
        return new zzw[i];
    }
}
