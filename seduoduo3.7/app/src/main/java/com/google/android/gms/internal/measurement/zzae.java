package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new zzah();

    /* renamed from: a */
    public final long f20170a;

    /* renamed from: b */
    public final long f20171b;

    /* renamed from: c */
    public final boolean f20172c;

    /* renamed from: d */
    public final String f20173d;

    /* renamed from: e */
    public final String f20174e;

    /* renamed from: f */
    public final String f20175f;

    /* renamed from: g */
    public final Bundle f20176g;

    @SafeParcelable.Constructor
    public zzae(@SafeParcelable.Param(id = 1) long j, @SafeParcelable.Param(id = 2) long j2, @SafeParcelable.Param(id = 3) boolean z, @SafeParcelable.Param(id = 4) String str, @SafeParcelable.Param(id = 5) String str2, @SafeParcelable.Param(id = 6) String str3, @SafeParcelable.Param(id = 7) Bundle bundle) {
        this.f20170a = j;
        this.f20171b = j2;
        this.f20172c = z;
        this.f20173d = str;
        this.f20174e = str2;
        this.f20175f = str3;
        this.f20176g = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24820a(parcel, 1, this.f20170a);
        SafeParcelWriter.m24820a(parcel, 2, this.f20171b);
        SafeParcelWriter.m24810a(parcel, 3, this.f20172c);
        SafeParcelWriter.m24812a(parcel, 4, this.f20173d, false);
        SafeParcelWriter.m24812a(parcel, 5, this.f20174e, false);
        SafeParcelWriter.m24812a(parcel, 6, this.f20175f, false);
        SafeParcelWriter.m24819a(parcel, 7, this.f20176g, false);
        SafeParcelWriter.m24823a(parcel, a);
    }
}
