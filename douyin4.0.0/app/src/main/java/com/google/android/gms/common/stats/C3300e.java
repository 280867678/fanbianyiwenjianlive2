package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.common.stats.e */
/* loaded from: classes.dex */
public final class C3300e implements Parcelable.Creator<WakeLockEvent> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WakeLockEvent[] newArray(int i) {
        return new WakeLockEvent[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WakeLockEvent createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        long j = 0;
        String str = null;
        long j2 = 0;
        long j3 = 0;
        ArrayList<String> arrayList = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        boolean z = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            switch (SafeParcelReader.m21388a(a)) {
                case 1:
                    i = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 2:
                    j = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    SafeParcelReader.m21380b(parcel, a);
                    break;
                case 4:
                    str = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 5:
                    i3 = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 6:
                    arrayList = SafeParcelReader.m21394U(parcel, a);
                    break;
                case 8:
                    j2 = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 10:
                    str3 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 11:
                    i2 = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 12:
                    str2 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 13:
                    str4 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 14:
                    i4 = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 15:
                    f = SafeParcelReader.m21366m(parcel, a);
                    break;
                case 16:
                    j3 = SafeParcelReader.m21369j(parcel, a);
                    break;
                case 17:
                    str5 = SafeParcelReader.m21361r(parcel, a);
                    break;
                case 18:
                    z = SafeParcelReader.m21378c(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new WakeLockEvent(i, j, i2, str, i3, arrayList, str2, j2, i4, str3, str4, f, j3, str5, z);
    }
}
