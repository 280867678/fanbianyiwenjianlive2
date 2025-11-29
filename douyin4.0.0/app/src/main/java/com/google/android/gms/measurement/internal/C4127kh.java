package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.kh */
/* loaded from: classes.dex */
public final class C4127kh implements Parcelable.Creator<zzv> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzv[] newArray(int i) {
        return new zzv[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzv createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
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
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            switch (SafeParcelReader.m21388a(a)) {
                case 2:
                    str = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 3:
                    str2 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 4:
                    zzkjVar = (zzkj) SafeParcelReader.m21383a(parcel, a, zzkj.CREATOR);
                    break;
                case 5:
                    j = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 6:
                    z = SafeParcelReader.m21378c(parcel, a);
                    break;
                case 7:
                    str3 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 8:
                    zzanVar = (zzan) SafeParcelReader.m21383a(parcel, a, zzan.CREATOR);
                    break;
                case 9:
                    j2 = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 10:
                    zzanVar2 = (zzan) SafeParcelReader.m21383a(parcel, a, zzan.CREATOR);
                    break;
                case 11:
                    j3 = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 12:
                    zzanVar3 = (zzan) SafeParcelReader.m21383a(parcel, a, zzan.CREATOR);
                    break;
                default:
                    SafeParcelReader.m21380b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new zzv(str, str2, zzkjVar, j, z, str3, zzanVar, j2, zzanVar2, j3, zzanVar3);
    }
}
