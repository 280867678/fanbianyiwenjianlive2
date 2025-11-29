package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "ScopeCreator")
/* loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C2744x();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f18811a;
    @SafeParcelable.Field(getter = "getScopeUri", m18767id = 2)

    /* renamed from: b */
    private final String f18812b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public Scope(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) String str) {
        C2793aa.m19047a(str, (Object) "scopeUri must not be null or empty");
        this.f18811a = i;
        this.f18812b = str;
    }

    public Scope(String str) {
        this(1, str);
    }

    @KeepForSdk
    /* renamed from: a */
    public final String m19869a() {
        return this.f18812b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f18812b.equals(((Scope) obj).f18812b);
    }

    public final int hashCode() {
        return this.f18812b.hashCode();
    }

    public final String toString() {
        return this.f18812b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f18811a);
        C2890a.m18743a(parcel, 2, m19869a(), false);
        C2890a.m18763a(parcel, a);
    }
}
