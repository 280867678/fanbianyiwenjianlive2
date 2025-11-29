package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
@SafeParcelable.Class(creator = "InitializationParamsCreator")
/* loaded from: classes.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new C3423mj();
    @SafeParcelable.Field(m18767id = 1)

    /* renamed from: a */
    public final long f20598a;
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: b */
    public final long f20599b;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: c */
    public final boolean f20600c;
    @SafeParcelable.Field(m18767id = 4)

    /* renamed from: d */
    public final String f20601d;
    @SafeParcelable.Field(m18767id = 5)

    /* renamed from: e */
    public final String f20602e;
    @SafeParcelable.Field(m18767id = 6)

    /* renamed from: f */
    public final String f20603f;
    @SafeParcelable.Field(m18767id = 7)

    /* renamed from: g */
    public final Bundle f20604g;

    @SafeParcelable.Constructor
    public zzv(@SafeParcelable.Param(m18766id = 1) long j, @SafeParcelable.Param(m18766id = 2) long j2, @SafeParcelable.Param(m18766id = 3) boolean z, @SafeParcelable.Param(m18766id = 4) String str, @SafeParcelable.Param(m18766id = 5) String str2, @SafeParcelable.Param(m18766id = 6) String str3, @SafeParcelable.Param(m18766id = 7) Bundle bundle) {
        this.f20598a = j;
        this.f20599b = j2;
        this.f20600c = z;
        this.f20601d = str;
        this.f20602e = str2;
        this.f20603f = str3;
        this.f20604g = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18757a(parcel, 1, this.f20598a);
        C2890a.m18757a(parcel, 2, this.f20599b);
        C2890a.m18738a(parcel, 3, this.f20600c);
        C2890a.m18743a(parcel, 4, this.f20601d, false);
        C2890a.m18743a(parcel, 5, this.f20602e, false);
        C2890a.m18743a(parcel, 6, this.f20603f, false);
        C2890a.m18756a(parcel, 7, this.f20604g, false);
        C2890a.m18763a(parcel, a);
    }
}
