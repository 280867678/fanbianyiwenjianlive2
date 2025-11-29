package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.internal.ah */
/* loaded from: classes.dex */
public final class C2803ah implements Parcelable.Creator<AuthAccountRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ AuthAccountRequest[] newArray(int i) {
        return new AuthAccountRequest[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ AuthAccountRequest createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        IBinder iBinder = null;
        Scope[] scopeArr = null;
        Integer num = null;
        Integer num2 = null;
        Account account = null;
        int i = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            switch (SafeParcelReader.m18803a(a)) {
                case 1:
                    i = SafeParcelReader.m18786h(parcel, a);
                    break;
                case 2:
                    iBinder = SafeParcelReader.m18775s(parcel, a);
                    break;
                case 3:
                    scopeArr = (Scope[]) SafeParcelReader.m18792c(parcel, a, Scope.CREATOR);
                    break;
                case 4:
                    num = SafeParcelReader.m18785i(parcel, a);
                    break;
                case 5:
                    num2 = SafeParcelReader.m18785i(parcel, a);
                    break;
                case 6:
                    account = (Account) SafeParcelReader.m18798a(parcel, a, Account.CREATOR);
                    break;
                default:
                    SafeParcelReader.m18795b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new AuthAccountRequest(i, iBinder, scopeArr, num, num2, account);
    }
}
