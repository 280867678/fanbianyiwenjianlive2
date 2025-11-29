package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.internal.au */
/* loaded from: classes.dex */
public final class C2816au implements Parcelable.Creator<ResolveAccountResponse> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ResolveAccountResponse[] newArray(int i) {
        return new ResolveAccountResponse[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ResolveAccountResponse createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        IBinder iBinder = null;
        ConnectionResult connectionResult = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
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
                    connectionResult = (ConnectionResult) SafeParcelReader.m18798a(parcel, a, ConnectionResult.CREATOR);
                    break;
                case 4:
                    z = SafeParcelReader.m18793c(parcel, a);
                    break;
                case 5:
                    z2 = SafeParcelReader.m18793c(parcel, a);
                    break;
                default:
                    SafeParcelReader.m18795b(parcel, a);
                    break;
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new ResolveAccountResponse(i, iBinder, connectionResult, z, z2);
    }
}
