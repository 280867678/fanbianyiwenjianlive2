package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
/* loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new zza();

    /* renamed from: a */
    public final int f19893a;

    /* renamed from: b */
    public final String f19894b;

    @SafeParcelable.Constructor
    public Scope(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) String str) {
        Preconditions.m24855a(str, (Object) "scopeUri must not be null or empty");
        this.f19893a = i;
        this.f19894b = str;
    }

    @KeepForSdk
    /* renamed from: a */
    public final String m24960a() {
        return this.f19894b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f19894b.equals(((Scope) obj).f19894b);
    }

    public final int hashCode() {
        return this.f19894b.hashCode();
    }

    public final String toString() {
        return this.f19894b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24821a(parcel, 1, this.f19893a);
        SafeParcelWriter.m24812a(parcel, 2, m24960a(), false);
        SafeParcelWriter.m24823a(parcel, a);
    }
}
