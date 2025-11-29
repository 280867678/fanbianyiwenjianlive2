package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzm implements Parcelable.Creator<zzn> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzn createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        long j = 0;
        String str = null;
        long j2 = -2147483648L;
        String str2 = "";
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Boolean bool = null;
        ArrayList<String> arrayList = null;
        String str9 = null;
        boolean z = true;
        boolean z2 = false;
        int i = 0;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            switch (SafeParcelReader.m24846a(a)) {
                case 2:
                    str = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 3:
                    str3 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 4:
                    str4 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 5:
                    str5 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 6:
                    j = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 7:
                    j3 = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 8:
                    str6 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 9:
                    z = SafeParcelReader.m24835e(parcel, a);
                    break;
                case 10:
                    z2 = SafeParcelReader.m24835e(parcel, a);
                    break;
                case 11:
                    j2 = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 12:
                    str7 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 13:
                    j4 = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 14:
                    j5 = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 15:
                    i = SafeParcelReader.m24829k(parcel, a);
                    break;
                case 16:
                    z3 = SafeParcelReader.m24835e(parcel, a);
                    break;
                case 17:
                    z4 = SafeParcelReader.m24835e(parcel, a);
                    break;
                case 18:
                    z5 = SafeParcelReader.m24835e(parcel, a);
                    break;
                case 19:
                    str8 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 20:
                default:
                    SafeParcelReader.m24825o(parcel, a);
                    break;
                case 21:
                    bool = SafeParcelReader.m24834f(parcel, a);
                    break;
                case 22:
                    j6 = SafeParcelReader.m24828l(parcel, a);
                    break;
                case 23:
                    arrayList = SafeParcelReader.m24837c(parcel, a);
                    break;
                case 24:
                    str9 = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 25:
                    str2 = SafeParcelReader.m24839b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new zzn(str, str3, str4, str5, j, j3, str6, z, z2, j2, str7, j4, j5, i, z3, z4, z5, str8, bool, j6, arrayList, str9, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzn[] newArray(int i) {
        return new zzn[i];
    }
}
