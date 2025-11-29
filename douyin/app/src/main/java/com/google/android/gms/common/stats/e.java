package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e implements Parcelable.Creator<WakeLockEvent> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WakeLockEvent createFromParcel(Parcel parcel) {
        int b2 = SafeParcelReader.b(parcel);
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
        while (parcel.dataPosition() < b2) {
            int a2 = SafeParcelReader.a(parcel);
            switch (SafeParcelReader.a(a2)) {
                case 1:
                    i = SafeParcelReader.T(parcel, a2);
                    break;
                case 2:
                    j = SafeParcelReader.V(parcel, a2);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    SafeParcelReader.Z(parcel, a2);
                    break;
                case 4:
                    str = SafeParcelReader.F(parcel, a2);
                    break;
                case 5:
                    i3 = SafeParcelReader.T(parcel, a2);
                    break;
                case 6:
                    arrayList = SafeParcelReader.H(parcel, a2);
                    break;
                case 8:
                    j2 = SafeParcelReader.V(parcel, a2);
                    break;
                case 10:
                    str3 = SafeParcelReader.F(parcel, a2);
                    break;
                case 11:
                    i2 = SafeParcelReader.T(parcel, a2);
                    break;
                case 12:
                    str2 = SafeParcelReader.F(parcel, a2);
                    break;
                case 13:
                    str4 = SafeParcelReader.F(parcel, a2);
                    break;
                case 14:
                    i4 = SafeParcelReader.T(parcel, a2);
                    break;
                case 15:
                    f = SafeParcelReader.Q(parcel, a2);
                    break;
                case 16:
                    j3 = SafeParcelReader.V(parcel, a2);
                    break;
                case 17:
                    str5 = SafeParcelReader.F(parcel, a2);
                    break;
                case 18:
                    z = SafeParcelReader.K(parcel, a2);
                    break;
            }
        }
        SafeParcelReader.J(parcel, b2);
        return new WakeLockEvent(i, j, i2, str, i3, arrayList, str2, j2, i4, str3, str4, f, j3, str5, z);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WakeLockEvent[] newArray(int i) {
        return new WakeLockEvent[i];
    }
}
