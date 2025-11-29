package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class j0 implements Parcelable.Creator<AuthAccountRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ AuthAccountRequest createFromParcel(Parcel parcel) {
        int b2 = SafeParcelReader.b(parcel);
        IBinder iBinder = null;
        Scope[] scopeArr = null;
        Integer num = null;
        Integer num2 = null;
        Account account = null;
        int i = 0;
        while (parcel.dataPosition() < b2) {
            int a2 = SafeParcelReader.a(parcel);
            switch (SafeParcelReader.a(a2)) {
                case 1:
                    i = SafeParcelReader.T(parcel, a2);
                    break;
                case 2:
                    iBinder = SafeParcelReader.S(parcel, a2);
                    break;
                case 3:
                    scopeArr = (Scope[]) SafeParcelReader.b(parcel, a2, Scope.CREATOR);
                    break;
                case 4:
                    num = SafeParcelReader.U(parcel, a2);
                    break;
                case 5:
                    num2 = SafeParcelReader.U(parcel, a2);
                    break;
                case 6:
                    account = (Account) SafeParcelReader.a(parcel, a2, Account.CREATOR);
                    break;
                default:
                    SafeParcelReader.Z(parcel, a2);
                    break;
            }
        }
        SafeParcelReader.J(parcel, b2);
        return new AuthAccountRequest(i, iBinder, scopeArr, num, num2, account);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ AuthAccountRequest[] newArray(int i) {
        return new AuthAccountRequest[i];
    }
}
