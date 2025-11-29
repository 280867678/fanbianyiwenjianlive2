package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC2879p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ResolveAccountResponseCreator")
/* loaded from: classes.dex */
public class ResolveAccountResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountResponse> CREATOR = new C2816au();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19416a;
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: b */
    private IBinder f19417b;
    @SafeParcelable.Field(getter = "getConnectionResult", m18767id = 3)

    /* renamed from: c */
    private ConnectionResult f19418c;
    @SafeParcelable.Field(getter = "getSaveDefaultAccount", m18767id = 4)

    /* renamed from: d */
    private boolean f19419d;
    @SafeParcelable.Field(getter = "isFromCrossClientAuth", m18767id = 5)

    /* renamed from: e */
    private boolean f19420e;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public ResolveAccountResponse(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) IBinder iBinder, @SafeParcelable.Param(m18766id = 3) ConnectionResult connectionResult, @SafeParcelable.Param(m18766id = 4) boolean z, @SafeParcelable.Param(m18766id = 5) boolean z2) {
        this.f19416a = i;
        this.f19417b = iBinder;
        this.f19418c = connectionResult;
        this.f19419d = z;
        this.f19420e = z2;
    }

    public ResolveAccountResponse(ConnectionResult connectionResult) {
        this(1, null, connectionResult, false, false);
    }

    public ResolveAccountResponse(int i) {
        this(new ConnectionResult(i, null));
    }

    /* renamed from: a */
    public AbstractC2879p m19071a() {
        return AbstractC2879p.AbstractBinderC2880a.m18837a(this.f19417b);
    }

    /* renamed from: a */
    public ResolveAccountResponse m19070a(AbstractC2879p pVar) {
        this.f19417b = pVar == null ? null : pVar.asBinder();
        return this;
    }

    /* renamed from: b */
    public ConnectionResult m19068b() {
        return this.f19418c;
    }

    /* renamed from: c */
    public boolean m19066c() {
        return this.f19419d;
    }

    /* renamed from: a */
    public ResolveAccountResponse m19069a(boolean z) {
        this.f19419d = z;
        return this;
    }

    /* renamed from: d */
    public boolean m19065d() {
        return this.f19420e;
    }

    /* renamed from: b */
    public ResolveAccountResponse m19067b(boolean z) {
        this.f19420e = z;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19416a);
        C2890a.m18755a(parcel, 2, this.f19417b, false);
        C2890a.m18753a(parcel, 3, (Parcelable) m19068b(), i, false);
        C2890a.m18738a(parcel, 4, m19066c());
        C2890a.m18738a(parcel, 5, m19065d());
        C2890a.m18763a(parcel, a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolveAccountResponse)) {
            return false;
        }
        ResolveAccountResponse resolveAccountResponse = (ResolveAccountResponse) obj;
        return this.f19418c.equals(resolveAccountResponse.f19418c) && m19071a().equals(resolveAccountResponse.m19071a());
    }
}
