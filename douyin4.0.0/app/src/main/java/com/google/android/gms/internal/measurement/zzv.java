package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
@SafeParcelable.Class(creator = "InitializationParamsCreator")
/* loaded from: classes.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new C3786mj();
    @SafeParcelable.Field(m21352id = 1)

    /* renamed from: a */
    public final long f22624a;
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: b */
    public final long f22625b;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: c */
    public final boolean f22626c;
    @SafeParcelable.Field(m21352id = 4)

    /* renamed from: d */
    public final String f22627d;
    @SafeParcelable.Field(m21352id = 5)

    /* renamed from: e */
    public final String f22628e;
    @SafeParcelable.Field(m21352id = 6)

    /* renamed from: f */
    public final String f22629f;
    @SafeParcelable.Field(m21352id = 7)

    /* renamed from: g */
    public final Bundle f22630g;

    @SafeParcelable.Constructor
    public zzv(@SafeParcelable.Param(m21351id = 1) long j, @SafeParcelable.Param(m21351id = 2) long j2, @SafeParcelable.Param(m21351id = 3) boolean z, @SafeParcelable.Param(m21351id = 4) String str, @SafeParcelable.Param(m21351id = 5) String str2, @SafeParcelable.Param(m21351id = 6) String str3, @SafeParcelable.Param(m21351id = 7) Bundle bundle) {
        this.f22624a = j;
        this.f22625b = j2;
        this.f22626c = z;
        this.f22627d = str;
        this.f22628e = str2;
        this.f22629f = str3;
        this.f22630g = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21342a(parcel, 1, this.f22624a);
        C3253a.m21342a(parcel, 2, this.f22625b);
        C3253a.m21323a(parcel, 3, this.f22626c);
        C3253a.m21328a(parcel, 4, this.f22627d, false);
        C3253a.m21328a(parcel, 5, this.f22628e, false);
        C3253a.m21328a(parcel, 6, this.f22629f, false);
        C3253a.m21341a(parcel, 7, this.f22630g, false);
        C3253a.m21348a(parcel, a);
    }
}
