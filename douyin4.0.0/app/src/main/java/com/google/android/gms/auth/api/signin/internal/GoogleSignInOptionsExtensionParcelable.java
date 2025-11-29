package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.AbstractC2889a;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "GoogleSignInOptionsExtensionCreator")
/* loaded from: classes.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new C2896c();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f20760a;
    @SafeParcelable.Field(getter = "getType", m21352id = 2)

    /* renamed from: b */
    private int f20761b;
    @SafeParcelable.Field(getter = "getBundle", m21352id = 3)

    /* renamed from: c */
    private Bundle f20762c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GoogleSignInOptionsExtensionParcelable(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) int i2, @SafeParcelable.Param(m21351id = 3) Bundle bundle) {
        this.f20760a = i;
        this.f20761b = i2;
        this.f20762c = bundle;
    }

    public GoogleSignInOptionsExtensionParcelable(AbstractC2889a aVar) {
        this(1, aVar.m22525a(), aVar.m22524b());
    }

    @KeepForSdk
    /* renamed from: a */
    public int m22522a() {
        return this.f20761b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f20760a);
        C3253a.m21343a(parcel, 2, m22522a());
        C3253a.m21341a(parcel, 3, this.f20762c, false);
        C3253a.m21348a(parcel, a);
    }
}
