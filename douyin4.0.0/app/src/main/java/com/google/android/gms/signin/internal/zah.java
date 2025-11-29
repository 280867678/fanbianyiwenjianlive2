package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "SignInRequestCreator")
/* loaded from: classes.dex */
public final class zah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zah> CREATOR = new C4159h();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f23613a;
    @SafeParcelable.Field(getter = "getResolveAccountRequest", m21352id = 2)

    /* renamed from: b */
    private final ResolveAccountRequest f23614b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zah(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) ResolveAccountRequest resolveAccountRequest) {
        this.f23613a = i;
        this.f23614b = resolveAccountRequest;
    }

    public zah(ResolveAccountRequest resolveAccountRequest) {
        this(1, resolveAccountRequest);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f23613a);
        C3253a.m21338a(parcel, 2, (Parcelable) this.f23614b, i, false);
        C3253a.m21348a(parcel, a);
    }
}
