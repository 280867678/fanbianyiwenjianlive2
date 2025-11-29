package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "UserAttributeParcelCreator")
/* loaded from: classes.dex */
public final class zzkj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzkj> CREATOR = new r9();
    @SafeParcelable.Field(id = 1)
    private final int o0;
    @SafeParcelable.Field(id = 2)
    public final String p0;
    @SafeParcelable.Field(id = 3)
    public final long q0;
    @SafeParcelable.Field(id = 4)
    public final Long r0;
    @SafeParcelable.Field(id = 5)
    private final Float s0;
    @SafeParcelable.Field(id = 6)
    public final String t0;
    @SafeParcelable.Field(id = 7)
    public final String u0;
    @SafeParcelable.Field(id = 8)
    public final Double v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkj(t9 t9Var) {
        this(t9Var.f6647c, t9Var.f6648d, t9Var.e, t9Var.f6646b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, this.p0, false);
        a.a(parcel, 3, this.q0);
        a.a(parcel, 4, this.r0, false);
        a.a(parcel, 5, (Float) null, false);
        a.a(parcel, 6, this.t0, false);
        a.a(parcel, 7, this.u0, false);
        a.a(parcel, 8, this.v0, false);
        a.a(parcel, a2);
    }

    public final Object zza() {
        Long l = this.r0;
        if (l != null) {
            return l;
        }
        Double d2 = this.v0;
        if (d2 != null) {
            return d2;
        }
        String str = this.t0;
        if (str != null) {
            return str;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkj(String str, long j, Object obj, String str2) {
        a0.b(str);
        this.o0 = 2;
        this.p0 = str;
        this.q0 = j;
        this.u0 = str2;
        if (obj == null) {
            this.r0 = null;
            this.s0 = null;
            this.v0 = null;
            this.t0 = null;
        } else if (obj instanceof Long) {
            this.r0 = (Long) obj;
            this.s0 = null;
            this.v0 = null;
            this.t0 = null;
        } else if (obj instanceof String) {
            this.r0 = null;
            this.s0 = null;
            this.v0 = null;
            this.t0 = (String) obj;
        } else if (obj instanceof Double) {
            this.r0 = null;
            this.s0 = null;
            this.v0 = (Double) obj;
            this.t0 = null;
        } else {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkj(String str, long j, String str2) {
        a0.b(str);
        this.o0 = 2;
        this.p0 = str;
        this.q0 = 0L;
        this.r0 = null;
        this.s0 = null;
        this.v0 = null;
        this.t0 = null;
        this.u0 = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzkj(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) long j, @SafeParcelable.Param(id = 4) Long l, @SafeParcelable.Param(id = 5) Float f, @SafeParcelable.Param(id = 6) String str2, @SafeParcelable.Param(id = 7) String str3, @SafeParcelable.Param(id = 8) Double d2) {
        this.o0 = i;
        this.p0 = str;
        this.q0 = j;
        this.r0 = l;
        Double d3 = null;
        this.s0 = null;
        if (i == 1) {
            this.v0 = f != null ? Double.valueOf(f.doubleValue()) : d3;
        } else {
            this.v0 = d2;
        }
        this.t0 = str2;
        this.u0 = str3;
    }
}
