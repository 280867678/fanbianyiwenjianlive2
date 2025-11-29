package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "AppMetadataCreator")
@SafeParcelable.Reserved({1, 20})
/* loaded from: classes.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new y9();
    @SafeParcelable.Field(id = 14)
    public final long A0;
    @SafeParcelable.Field(id = 15)
    public final int B0;
    @SafeParcelable.Field(defaultValue = "true", id = 16)
    public final boolean C0;
    @SafeParcelable.Field(defaultValue = "true", id = 17)
    public final boolean D0;
    @SafeParcelable.Field(id = 18)
    public final boolean E0;
    @SafeParcelable.Field(id = 19)
    public final String F0;
    @SafeParcelable.Field(id = 21)
    public final Boolean G0;
    @SafeParcelable.Field(id = 22)
    public final long H0;
    @SafeParcelable.Field(id = 23)
    public final List<String> I0;
    @SafeParcelable.Field(id = 24)
    public final String J0;
    @SafeParcelable.Field(id = 2)
    public final String o0;
    @SafeParcelable.Field(id = 3)
    public final String p0;
    @SafeParcelable.Field(id = 4)
    public final String q0;
    @SafeParcelable.Field(id = 5)
    public final String r0;
    @SafeParcelable.Field(id = 6)
    public final long s0;
    @SafeParcelable.Field(id = 7)
    public final long t0;
    @SafeParcelable.Field(id = 8)
    public final String u0;
    @SafeParcelable.Field(defaultValue = "true", id = 9)
    public final boolean v0;
    @SafeParcelable.Field(id = 10)
    public final boolean w0;
    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MIN_VALUE", id = 11)
    public final long x0;
    @SafeParcelable.Field(id = 12)
    public final String y0;
    @SafeParcelable.Field(id = 13)
    public final long z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzm(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, boolean z5, String str7, Boolean bool, long j6, List<String> list, String str8) {
        a0.b(str);
        this.o0 = str;
        this.p0 = TextUtils.isEmpty(str2) ? null : str2;
        this.q0 = str3;
        this.x0 = j;
        this.r0 = str4;
        this.s0 = j2;
        this.t0 = j3;
        this.u0 = str5;
        this.v0 = z;
        this.w0 = z2;
        this.y0 = str6;
        this.z0 = j4;
        this.A0 = j5;
        this.B0 = i;
        this.C0 = z3;
        this.D0 = z4;
        this.E0 = z5;
        this.F0 = str7;
        this.G0 = bool;
        this.H0 = j6;
        this.I0 = list;
        this.J0 = str8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 2, this.o0, false);
        a.a(parcel, 3, this.p0, false);
        a.a(parcel, 4, this.q0, false);
        a.a(parcel, 5, this.r0, false);
        a.a(parcel, 6, this.s0);
        a.a(parcel, 7, this.t0);
        a.a(parcel, 8, this.u0, false);
        a.a(parcel, 9, this.v0);
        a.a(parcel, 10, this.w0);
        a.a(parcel, 11, this.x0);
        a.a(parcel, 12, this.y0, false);
        a.a(parcel, 13, this.z0);
        a.a(parcel, 14, this.A0);
        a.a(parcel, 15, this.B0);
        a.a(parcel, 16, this.C0);
        a.a(parcel, 17, this.D0);
        a.a(parcel, 18, this.E0);
        a.a(parcel, 19, this.F0, false);
        a.a(parcel, 21, this.G0, false);
        a.a(parcel, 22, this.H0);
        a.i(parcel, 23, this.I0, false);
        a.a(parcel, 24, this.J0, false);
        a.a(parcel, a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzm(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) String str3, @SafeParcelable.Param(id = 5) String str4, @SafeParcelable.Param(id = 6) long j, @SafeParcelable.Param(id = 7) long j2, @SafeParcelable.Param(id = 8) String str5, @SafeParcelable.Param(id = 9) boolean z, @SafeParcelable.Param(id = 10) boolean z2, @SafeParcelable.Param(id = 11) long j3, @SafeParcelable.Param(id = 12) String str6, @SafeParcelable.Param(id = 13) long j4, @SafeParcelable.Param(id = 14) long j5, @SafeParcelable.Param(id = 15) int i, @SafeParcelable.Param(id = 16) boolean z3, @SafeParcelable.Param(id = 17) boolean z4, @SafeParcelable.Param(id = 18) boolean z5, @SafeParcelable.Param(id = 19) String str7, @SafeParcelable.Param(id = 21) Boolean bool, @SafeParcelable.Param(id = 22) long j6, @SafeParcelable.Param(id = 23) List<String> list, @SafeParcelable.Param(id = 24) String str8) {
        this.o0 = str;
        this.p0 = str2;
        this.q0 = str3;
        this.x0 = j3;
        this.r0 = str4;
        this.s0 = j;
        this.t0 = j2;
        this.u0 = str5;
        this.v0 = z;
        this.w0 = z2;
        this.y0 = str6;
        this.z0 = j4;
        this.A0 = j5;
        this.B0 = i;
        this.C0 = z3;
        this.D0 = z4;
        this.E0 = z5;
        this.F0 = str7;
        this.G0 = bool;
        this.H0 = j6;
        this.I0 = list;
        this.J0 = str8;
    }
}
