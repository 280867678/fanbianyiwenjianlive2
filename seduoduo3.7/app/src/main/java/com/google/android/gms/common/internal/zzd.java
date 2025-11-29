package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzd implements Parcelable.Creator<GetServiceRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GetServiceRequest createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        String str = null;
        IBinder iBinder = null;
        Scope[] scopeArr = null;
        Bundle bundle = null;
        Account account = null;
        Feature[] featureArr = null;
        Feature[] featureArr2 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            switch (SafeParcelReader.m24846a(a)) {
                case 1:
                    i = SafeParcelReader.m24829k(parcel, a);
                    break;
                case 2:
                    i2 = SafeParcelReader.m24829k(parcel, a);
                    break;
                case 3:
                    i3 = SafeParcelReader.m24829k(parcel, a);
                    break;
                case 4:
                    str = SafeParcelReader.m24839b(parcel, a);
                    break;
                case 5:
                    iBinder = SafeParcelReader.m24830j(parcel, a);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.m24838b(parcel, a, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.m24844a(parcel, a);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.m24841a(parcel, a, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.m24825o(parcel, a);
                    break;
                case 10:
                    featureArr = (Feature[]) SafeParcelReader.m24838b(parcel, a, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) SafeParcelReader.m24838b(parcel, a, Feature.CREATOR);
                    break;
                case 12:
                    z = SafeParcelReader.m24835e(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new GetServiceRequest(i, i2, i3, str, iBinder, scopeArr, bundle, account, featureArr, featureArr2, z);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GetServiceRequest[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
