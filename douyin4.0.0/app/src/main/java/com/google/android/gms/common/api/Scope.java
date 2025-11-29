package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "ScopeCreator")
/* loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C3107x();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f20837a;
    @SafeParcelable.Field(getter = "getScopeUri", m21352id = 2)

    /* renamed from: b */
    private final String f20838b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public Scope(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) String str) {
        C3156aa.m21632a(str, (Object) "scopeUri must not be null or empty");
        this.f20837a = i;
        this.f20838b = str;
    }

    public Scope(String str) {
        this(1, str);
    }

    @KeepForSdk
    /* renamed from: a */
    public final String m22454a() {
        return this.f20838b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f20838b.equals(((Scope) obj).f20838b);
    }

    public final int hashCode() {
        return this.f20838b.hashCode();
    }

    public final String toString() {
        return this.f20838b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f20837a);
        C3253a.m21328a(parcel, 2, m22454a(), false);
        C3253a.m21348a(parcel, a);
    }
}
