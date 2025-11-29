package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jy */
/* loaded from: classes.dex */
public final class C4117jy implements Parcelable.Creator<zzm> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzm[] newArray(int i) {
        return new zzm[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzm createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        long j = 0;
        String str = null;
        long j2 = -2147483648L;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        Boolean bool = null;
        ArrayList<String> arrayList = null;
        String str8 = null;
        boolean z = true;
        boolean z2 = false;
        int i = 0;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = false;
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
                    str3 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 5:
                    str4 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 6:
                    j = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 7:
                    j3 = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 8:
                    str5 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 9:
                    z = SafeParcelReader.m21378c(parcel, a);
                    break;
                case 10:
                    z2 = SafeParcelReader.m21378c(parcel, a);
                    break;
                case 11:
                    j2 = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 12:
                    str6 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 13:
                    j4 = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 14:
                    j5 = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 15:
                    i = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 16:
                    z3 = SafeParcelReader.m21378c(parcel, a);
                    break;
                case 17:
                    z4 = SafeParcelReader.m21378c(parcel, a);
                    break;
                case 18:
                    z5 = SafeParcelReader.m21378c(parcel, a);
                    break;
                case 19:
                    str7 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 20:
                default:
                    SafeParcelReader.m21380b(parcel, a);
                    break;
                case 21:
                    bool = SafeParcelReader.m21376d(parcel, a);
                    break;
                case 22:
                    j6 = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 23:
                    arrayList = SafeParcelReader.m21394U(parcel, a);
                    break;
                case 24:
                    str8 = SafeParcelReader.m21361r(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new zzm(str, str2, str3, str4, j, j3, str5, z, z2, j2, str6, j4, j5, i, z3, z4, z5, str7, bool, j6, arrayList, str8);
    }
}
