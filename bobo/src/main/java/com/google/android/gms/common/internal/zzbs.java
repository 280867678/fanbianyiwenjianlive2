package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.internal.zzbfn;

public final class zzbs implements Parcelable.Creator<zzbr> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbr createFromParcel(Parcel parcel) {
        int zzd = zzbfn.zzd(parcel);
        Account account = null;
        int i = 0;
        GoogleSignInAccount googleSignInAccount = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i3 = 65535 & readInt;
            if (i3 == 1) {
                i = zzbfn.zzg(parcel, readInt);
            } else if (i3 == 2) {
                account = (Account) zzbfn.zza(parcel, readInt, Account.CREATOR);
            } else if (i3 == 3) {
                i2 = zzbfn.zzg(parcel, readInt);
            } else if (i3 != 4) {
                zzbfn.zzb(parcel, readInt);
            } else {
                googleSignInAccount = (GoogleSignInAccount) zzbfn.zza(parcel, readInt, GoogleSignInAccount.CREATOR);
            }
        }
        zzbfn.zzaf(parcel, zzd);
        return new zzbr(i, account, i2, googleSignInAccount);
    }

    /* Return type fixed from 'java.lang.Object[]' to match base method */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbr[] newArray(int i) {
        return new zzbr[i];
    }
}
