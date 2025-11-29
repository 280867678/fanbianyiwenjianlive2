package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "SignInResponseCreator")
/* loaded from: classes.dex */
public final class zaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaj> CREATOR = new C4160i();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f23615a;
    @SafeParcelable.Field(getter = "getConnectionResult", m21352id = 2)

    /* renamed from: b */
    private final ConnectionResult f23616b;
    @SafeParcelable.Field(getter = "getResolveAccountResponse", m21352id = 3)

    /* renamed from: c */
    private final ResolveAccountResponse f23617c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zaj(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) ConnectionResult connectionResult, @SafeParcelable.Param(m21351id = 3) ResolveAccountResponse resolveAccountResponse) {
        this.f23615a = i;
        this.f23616b = connectionResult;
        this.f23617c = resolveAccountResponse;
    }

    public zaj(int i) {
        this(new ConnectionResult(8, null), null);
    }

    private zaj(ConnectionResult connectionResult, ResolveAccountResponse resolveAccountResponse) {
        this(1, connectionResult, null);
    }

    /* renamed from: a */
    public final ConnectionResult m18208a() {
        return this.f23616b;
    }

    /* renamed from: b */
    public final ResolveAccountResponse m18207b() {
        return this.f23617c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f23615a);
        C3253a.m21338a(parcel, 2, (Parcelable) this.f23616b, i, false);
        C3253a.m21338a(parcel, 3, (Parcelable) this.f23617c, i, false);
        C3253a.m21348a(parcel, a);
    }
}
