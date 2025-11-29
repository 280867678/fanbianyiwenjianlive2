package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "SignInResponseCreator")
/* loaded from: classes.dex */
public final class zaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaj> CREATOR = new C3797i();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f21589a;
    @SafeParcelable.Field(getter = "getConnectionResult", m18767id = 2)

    /* renamed from: b */
    private final ConnectionResult f21590b;
    @SafeParcelable.Field(getter = "getResolveAccountResponse", m18767id = 3)

    /* renamed from: c */
    private final ResolveAccountResponse f21591c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zaj(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) ConnectionResult connectionResult, @SafeParcelable.Param(m18766id = 3) ResolveAccountResponse resolveAccountResponse) {
        this.f21589a = i;
        this.f21590b = connectionResult;
        this.f21591c = resolveAccountResponse;
    }

    public zaj(int i) {
        this(new ConnectionResult(8, null), null);
    }

    private zaj(ConnectionResult connectionResult, ResolveAccountResponse resolveAccountResponse) {
        this(1, connectionResult, null);
    }

    /* renamed from: a */
    public final ConnectionResult m15623a() {
        return this.f21590b;
    }

    /* renamed from: b */
    public final ResolveAccountResponse m15622b() {
        return this.f21591c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f21589a);
        C2890a.m18753a(parcel, 2, (Parcelable) this.f21590b, i, false);
        C2890a.m18753a(parcel, 3, (Parcelable) this.f21591c, i, false);
        C2890a.m18763a(parcel, a);
    }
}
