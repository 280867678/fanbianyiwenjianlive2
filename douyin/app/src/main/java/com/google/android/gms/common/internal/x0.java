package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class x0 implements Parcelable.Creator<SignInButtonConfig> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SignInButtonConfig createFromParcel(Parcel parcel) {
        int b2 = SafeParcelReader.b(parcel);
        int i = 0;
        Scope[] scopeArr = null;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < b2) {
            int a2 = SafeParcelReader.a(parcel);
            int a3 = SafeParcelReader.a(a2);
            if (a3 == 1) {
                i = SafeParcelReader.T(parcel, a2);
            } else if (a3 == 2) {
                i2 = SafeParcelReader.T(parcel, a2);
            } else if (a3 == 3) {
                i3 = SafeParcelReader.T(parcel, a2);
            } else if (a3 != 4) {
                SafeParcelReader.Z(parcel, a2);
            } else {
                scopeArr = (Scope[]) SafeParcelReader.b(parcel, a2, Scope.CREATOR);
            }
        }
        SafeParcelReader.J(parcel, b2);
        return new SignInButtonConfig(i, i2, i3, scopeArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SignInButtonConfig[] newArray(int i) {
        return new SignInButtonConfig[i];
    }
}
