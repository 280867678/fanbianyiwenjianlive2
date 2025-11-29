package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "SignInRequestCreator")
/* loaded from: classes.dex */
public final class zah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zah> CREATOR = new C3796h();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f21587a;
    @SafeParcelable.Field(getter = "getResolveAccountRequest", m18767id = 2)

    /* renamed from: b */
    private final ResolveAccountRequest f21588b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zah(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) ResolveAccountRequest resolveAccountRequest) {
        this.f21587a = i;
        this.f21588b = resolveAccountRequest;
    }

    public zah(ResolveAccountRequest resolveAccountRequest) {
        this(1, resolveAccountRequest);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f21587a);
        C2890a.m18753a(parcel, 2, (Parcelable) this.f21588b, i, false);
        C2890a.m18763a(parcel, a);
    }
}
