package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

@SafeParcelable.Class(creator = "ResolveAccountResponseCreator")
/* loaded from: classes.dex */
public class ResolveAccountResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountResponse> CREATOR = new w0();
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    @SafeParcelable.Field(id = 2)
    private IBinder p0;
    @SafeParcelable.Field(getter = "getConnectionResult", id = 3)
    private ConnectionResult q0;
    @SafeParcelable.Field(getter = "getSaveDefaultAccount", id = 4)
    private boolean r0;
    @SafeParcelable.Field(getter = "isFromCrossClientAuth", id = 5)
    private boolean s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public ResolveAccountResponse(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) IBinder iBinder, @SafeParcelable.Param(id = 3) ConnectionResult connectionResult, @SafeParcelable.Param(id = 4) boolean z, @SafeParcelable.Param(id = 5) boolean z2) {
        this.o0 = i;
        this.p0 = iBinder;
        this.q0 = connectionResult;
        this.r0 = z;
        this.s0 = z2;
    }

    public p X() {
        return p.a.a(this.p0);
    }

    public ConnectionResult Y() {
        return this.q0;
    }

    public boolean Z() {
        return this.r0;
    }

    public ResolveAccountResponse a(p pVar) {
        this.p0 = pVar == null ? null : pVar.asBinder();
        return this;
    }

    public boolean a0() {
        return this.s0;
    }

    public ResolveAccountResponse c(boolean z) {
        this.s0 = z;
        return this;
    }

    public ResolveAccountResponse d(boolean z) {
        this.r0 = z;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolveAccountResponse)) {
            return false;
        }
        ResolveAccountResponse resolveAccountResponse = (ResolveAccountResponse) obj;
        return this.q0.equals(resolveAccountResponse.q0) && X().equals(resolveAccountResponse.X());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, this.p0, false);
        a.a(parcel, 3, (Parcelable) Y(), i, false);
        a.a(parcel, 4, Z());
        a.a(parcel, 5, a0());
        a.a(parcel, a2);
    }

    public ResolveAccountResponse(ConnectionResult connectionResult) {
        this(1, null, connectionResult, false, false);
    }

    public ResolveAccountResponse(int i) {
        this(new ConnectionResult(i, null));
    }
}
