package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.AbstractC2526a;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "GoogleSignInOptionsExtensionCreator")
/* loaded from: classes.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new C2533c();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f18734a;
    @SafeParcelable.Field(getter = "getType", m18767id = 2)

    /* renamed from: b */
    private int f18735b;
    @SafeParcelable.Field(getter = "getBundle", m18767id = 3)

    /* renamed from: c */
    private Bundle f18736c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GoogleSignInOptionsExtensionParcelable(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) int i2, @SafeParcelable.Param(m18766id = 3) Bundle bundle) {
        this.f18734a = i;
        this.f18735b = i2;
        this.f18736c = bundle;
    }

    public GoogleSignInOptionsExtensionParcelable(AbstractC2526a aVar) {
        this(1, aVar.m19940a(), aVar.m19939b());
    }

    @KeepForSdk
    /* renamed from: a */
    public int m19937a() {
        return this.f18735b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f18734a);
        C2890a.m18758a(parcel, 2, m19937a());
        C2890a.m18756a(parcel, 3, this.f18736c, false);
        C2890a.m18763a(parcel, a);
    }
}
