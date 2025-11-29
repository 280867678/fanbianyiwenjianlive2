package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.p */
/* loaded from: classes.dex */
public final class C4133p implements Parcelable.Creator<zzan> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzan[] newArray(int i) {
        return new zzan[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzan createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        String str = null;
        long j = 0;
        zzam zzamVar = null;
        String str2 = null;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            switch (SafeParcelReader.m21388a(a)) {
                case 2:
                    str = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 3:
                    zzamVar = (zzam) SafeParcelReader.m21383a(parcel, a, zzam.CREATOR);
                    break;
                case 4:
                    str2 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 5:
                    j = SafeParcelReader.m21369j(parcel, a);
                    break;
                default:
                    SafeParcelReader.m21380b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new zzan(str, zzamVar, str2, j);
    }
}
