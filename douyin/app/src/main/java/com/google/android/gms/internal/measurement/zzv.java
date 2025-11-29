package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
@SafeParcelable.Class(creator = "InitializationParamsCreator")
/* loaded from: classes.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new jc();
    @SafeParcelable.Field(id = 1)
    public final long o0;
    @SafeParcelable.Field(id = 2)
    public final long p0;
    @SafeParcelable.Field(id = 3)
    public final boolean q0;
    @SafeParcelable.Field(id = 4)
    public final String r0;
    @SafeParcelable.Field(id = 5)
    public final String s0;
    @SafeParcelable.Field(id = 6)
    public final String t0;
    @SafeParcelable.Field(id = 7)
    public final Bundle u0;

    @SafeParcelable.Constructor
    public zzv(@SafeParcelable.Param(id = 1) long j, @SafeParcelable.Param(id = 2) long j2, @SafeParcelable.Param(id = 3) boolean z, @SafeParcelable.Param(id = 4) String str, @SafeParcelable.Param(id = 5) String str2, @SafeParcelable.Param(id = 6) String str3, @SafeParcelable.Param(id = 7) Bundle bundle) {
        this.o0 = j;
        this.p0 = j2;
        this.q0 = z;
        this.r0 = str;
        this.s0 = str2;
        this.t0 = str3;
        this.u0 = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, this.p0);
        a.a(parcel, 3, this.q0);
        a.a(parcel, 4, this.r0, false);
        a.a(parcel, 5, this.s0, false);
        a.a(parcel, 6, this.t0, false);
        a.a(parcel, 7, this.u0, false);
        a.a(parcel, a2);
    }
}
