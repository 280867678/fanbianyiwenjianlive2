package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.e;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

@KeepForSdk
@SafeParcelable.Class(creator = "GetServiceRequestCreator")
@SafeParcelable.Reserved({9})
/* loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new a1();
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    @SafeParcelable.Field(id = 2)
    private final int p0;
    @SafeParcelable.Field(id = 3)
    private int q0;
    @SafeParcelable.Field(id = 4)
    String r0;
    @SafeParcelable.Field(id = 5)
    IBinder s0;
    @SafeParcelable.Field(id = 6)
    Scope[] t0;
    @SafeParcelable.Field(id = 7)
    Bundle u0;
    @SafeParcelable.Field(id = 8)
    Account v0;
    @SafeParcelable.Field(id = 10)
    Feature[] w0;
    @SafeParcelable.Field(id = 11)
    Feature[] x0;
    @SafeParcelable.Field(id = 12)
    private boolean y0;

    public GetServiceRequest(int i) {
        this.o0 = 4;
        this.q0 = e.f5944a;
        this.p0 = i;
        this.y0 = true;
    }

    @KeepForSdk
    public Bundle X() {
        return this.u0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, this.p0);
        a.a(parcel, 3, this.q0);
        a.a(parcel, 4, this.r0, false);
        a.a(parcel, 5, this.s0, false);
        a.a(parcel, 6, (Parcelable[]) this.t0, i, false);
        a.a(parcel, 7, this.u0, false);
        a.a(parcel, 8, (Parcelable) this.v0, i, false);
        a.a(parcel, 10, (Parcelable[]) this.w0, i, false);
        a.a(parcel, 11, (Parcelable[]) this.x0, i, false);
        a.a(parcel, 12, this.y0);
        a.a(parcel, a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GetServiceRequest(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) int i2, @SafeParcelable.Param(id = 3) int i3, @SafeParcelable.Param(id = 4) String str, @SafeParcelable.Param(id = 5) IBinder iBinder, @SafeParcelable.Param(id = 6) Scope[] scopeArr, @SafeParcelable.Param(id = 7) Bundle bundle, @SafeParcelable.Param(id = 8) Account account, @SafeParcelable.Param(id = 10) Feature[] featureArr, @SafeParcelable.Param(id = 11) Feature[] featureArr2, @SafeParcelable.Param(id = 12) boolean z) {
        this.o0 = i;
        this.p0 = i2;
        this.q0 = i3;
        if ("com.google.android.gms".equals(str)) {
            this.r0 = "com.google.android.gms";
        } else {
            this.r0 = str;
        }
        if (i < 2) {
            this.v0 = iBinder != null ? a.a(p.a.a(iBinder)) : null;
        } else {
            this.s0 = iBinder;
            this.v0 = account;
        }
        this.t0 = scopeArr;
        this.u0 = bundle;
        this.w0 = featureArr;
        this.x0 = featureArr2;
        this.y0 = z;
    }
}
