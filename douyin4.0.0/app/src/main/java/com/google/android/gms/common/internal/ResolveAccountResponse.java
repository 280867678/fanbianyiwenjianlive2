package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC3242p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ResolveAccountResponseCreator")
/* loaded from: classes.dex */
public class ResolveAccountResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountResponse> CREATOR = new C3179au();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21442a;
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: b */
    private IBinder f21443b;
    @SafeParcelable.Field(getter = "getConnectionResult", m21352id = 3)

    /* renamed from: c */
    private ConnectionResult f21444c;
    @SafeParcelable.Field(getter = "getSaveDefaultAccount", m21352id = 4)

    /* renamed from: d */
    private boolean f21445d;
    @SafeParcelable.Field(getter = "isFromCrossClientAuth", m21352id = 5)

    /* renamed from: e */
    private boolean f21446e;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public ResolveAccountResponse(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) IBinder iBinder, @SafeParcelable.Param(m21351id = 3) ConnectionResult connectionResult, @SafeParcelable.Param(m21351id = 4) boolean z, @SafeParcelable.Param(m21351id = 5) boolean z2) {
        this.f21442a = i;
        this.f21443b = iBinder;
        this.f21444c = connectionResult;
        this.f21445d = z;
        this.f21446e = z2;
    }

    public ResolveAccountResponse(ConnectionResult connectionResult) {
        this(1, null, connectionResult, false, false);
    }

    public ResolveAccountResponse(int i) {
        this(new ConnectionResult(i, null));
    }

    /* renamed from: a */
    public AbstractC3242p m21656a() {
        return AbstractC3242p.AbstractBinderC3243a.m21422a(this.f21443b);
    }

    /* renamed from: a */
    public ResolveAccountResponse m21655a(AbstractC3242p pVar) {
        this.f21443b = pVar == null ? null : pVar.asBinder();
        return this;
    }

    /* renamed from: b */
    public ConnectionResult m21653b() {
        return this.f21444c;
    }

    /* renamed from: c */
    public boolean m21651c() {
        return this.f21445d;
    }

    /* renamed from: a */
    public ResolveAccountResponse m21654a(boolean z) {
        this.f21445d = z;
        return this;
    }

    /* renamed from: d */
    public boolean m21650d() {
        return this.f21446e;
    }

    /* renamed from: b */
    public ResolveAccountResponse m21652b(boolean z) {
        this.f21446e = z;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21442a);
        C3253a.m21340a(parcel, 2, this.f21443b, false);
        C3253a.m21338a(parcel, 3, (Parcelable) m21653b(), i, false);
        C3253a.m21323a(parcel, 4, m21651c());
        C3253a.m21323a(parcel, 5, m21650d());
        C3253a.m21348a(parcel, a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolveAccountResponse)) {
            return false;
        }
        ResolveAccountResponse resolveAccountResponse = (ResolveAccountResponse) obj;
        return this.f21444c.equals(resolveAccountResponse.f21444c) && m21656a().equals(resolveAccountResponse.m21656a());
    }
}
