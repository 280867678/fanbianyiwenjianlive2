package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzah implements Parcelable.Creator<zzae> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzae createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        long j = 0;
        String str = null;
        long j2 = 0;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        boolean z = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            switch (SafeParcelReader.m24846a(a)) {
                case 1:
                    j = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 2:
                    j2 = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 3:
                    z = SafeParcelReader.m24835e(parcel, a);
                    break;
                case 4:
                    str = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 5:
                    str2 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 6:
                    str3 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 7:
                    bundle = SafeParcelReader.m24844a(parcel, a);
                    break;
                default:
                    SafeParcelReader.m24825o(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new zzae(j, j2, z, str, str2, str3, bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzae[] newArray(int i) {
        return new zzae[i];
    }
}
