package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.internal.at */
/* loaded from: classes.dex */
public final class C3178at implements Parcelable.Creator<ResolveAccountRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ResolveAccountRequest[] newArray(int i) {
        return new ResolveAccountRequest[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ResolveAccountRequest createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        Account account = null;
        int i = 0;
        GoogleSignInAccount googleSignInAccount = null;
        int i2 = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            switch (SafeParcelReader.m21388a(a)) {
                case 1:
                    i = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 2:
                    account = (Account) SafeParcelReader.m21383a(parcel, a, Account.CREATOR);
                    break;
                case 3:
                    i2 = SafeParcelReader.m21371h(parcel, a);
                    break;
                case 4:
                    googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.m21383a(parcel, a, GoogleSignInAccount.CREATOR);
                    break;
                default:
                    SafeParcelReader.m21380b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new ResolveAccountRequest(i, account, i2, googleSignInAccount);
    }
}
