package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class ha implements Parcelable.Creator<zzv> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzv createFromParcel(Parcel parcel) {
        int b2 = SafeParcelReader.b(parcel);
        long j = 0;
        String str = null;
        long j2 = 0;
        long j3 = 0;
        String str2 = null;
        zzkj zzkjVar = null;
        String str3 = null;
        zzan zzanVar = null;
        zzan zzanVar2 = null;
        zzan zzanVar3 = null;
        boolean z = false;
        while (parcel.dataPosition() < b2) {
            int a2 = SafeParcelReader.a(parcel);
            switch (SafeParcelReader.a(a2)) {
                case 2:
                    str = SafeParcelReader.F(parcel, a2);
                    break;
                case 3:
                    str2 = SafeParcelReader.F(parcel, a2);
                    break;
                case 4:
                    zzkjVar = (zzkj) SafeParcelReader.a(parcel, a2, zzkj.CREATOR);
                    break;
                case 5:
                    j = SafeParcelReader.V(parcel, a2);
                    break;
                case 6:
                    z = SafeParcelReader.K(parcel, a2);
                    break;
                case 7:
                    str3 = SafeParcelReader.F(parcel, a2);
                    break;
                case 8:
                    zzanVar = (zzan) SafeParcelReader.a(parcel, a2, zzan.CREATOR);
                    break;
                case 9:
                    j2 = SafeParcelReader.V(parcel, a2);
                    break;
                case 10:
                    zzanVar2 = (zzan) SafeParcelReader.a(parcel, a2, zzan.CREATOR);
                    break;
                case 11:
                    j3 = SafeParcelReader.V(parcel, a2);
                    break;
                case 12:
                    zzanVar3 = (zzan) SafeParcelReader.a(parcel, a2, zzan.CREATOR);
                    break;
                default:
                    SafeParcelReader.Z(parcel, a2);
                    break;
            }
        }
        SafeParcelReader.J(parcel, b2);
        return new zzv(str, str2, zzkjVar, j, z, str3, zzanVar, j2, zzanVar2, j3, zzanVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzv[] newArray(int i) {
        return new zzv[i];
    }
}
