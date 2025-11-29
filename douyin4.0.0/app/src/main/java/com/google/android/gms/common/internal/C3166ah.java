package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.internal.ah */
/* loaded from: classes.dex */
public final class C3166ah implements Parcelable.Creator<AuthAccountRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ AuthAccountRequest[] newArray(int i) {
        return new AuthAccountRequest[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ AuthAccountRequest createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        IBinder iBinder = null;
        Scope[] scopeArr = null;
        Integer num = null;
        Integer num2 = null;
        Account account = null;
        int i = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            switch (SafeParcelReader.m21388a(a)) {
                case 1:
                    i = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 2:
                    iBinder = SafeParcelReader.m21360s(parcel, a);
                    break;
                case 3:
                    scopeArr = (Scope[]) SafeParcelReader.m21377c(parcel, a, Scope.CREATOR);
                    break;
                case 4:
                    num = SafeParcelReader.m21370i(parcel, a);
                    break;
                case 5:
                    num2 = SafeParcelReader.m21370i(parcel, a);
                    break;
                case 6:
                    account = (Account) SafeParcelReader.m21383a(parcel, a, Account.CREATOR);
                    break;
                default:
                    SafeParcelReader.m21380b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new AuthAccountRequest(i, iBinder, scopeArr, num, num2, account);
    }
}
