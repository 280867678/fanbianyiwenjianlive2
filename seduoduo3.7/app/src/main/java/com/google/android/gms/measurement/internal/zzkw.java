package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzkw> CREATOR = new zzkv();

    /* renamed from: a */
    public final int f21943a;

    /* renamed from: b */
    public final String f21944b;

    /* renamed from: c */
    public final long f21945c;

    /* renamed from: d */
    public final Long f21946d;

    /* renamed from: e */
    public final Float f21947e;

    /* renamed from: f */
    public final String f21948f;

    /* renamed from: g */
    public final String f21949g;

    /* renamed from: h */
    public final Double f21950h;

    public zzkw(zzky zzkyVar) {
        this(zzkyVar.f21959c, zzkyVar.f21960d, zzkyVar.f21961e, zzkyVar.f21958b);
    }

    /* renamed from: b */
    public final Object m22033b() {
        Long l = this.f21946d;
        if (l != null) {
            return l;
        }
        Double d = this.f21950h;
        if (d != null) {
            return d;
        }
        String str = this.f21948f;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24821a(parcel, 1, this.f21943a);
        SafeParcelWriter.m24812a(parcel, 2, this.f21944b, false);
        SafeParcelWriter.m24820a(parcel, 3, this.f21945c);
        SafeParcelWriter.m24813a(parcel, 4, this.f21946d, false);
        SafeParcelWriter.m24814a(parcel, 5, (Float) null, false);
        SafeParcelWriter.m24812a(parcel, 6, this.f21948f, false);
        SafeParcelWriter.m24812a(parcel, 7, this.f21949g, false);
        SafeParcelWriter.m24815a(parcel, 8, this.f21950h, false);
        SafeParcelWriter.m24823a(parcel, a);
    }

    public zzkw(String str, long j, Object obj, String str2) {
        Preconditions.m24851b(str);
        this.f21943a = 2;
        this.f21944b = str;
        this.f21945c = j;
        this.f21949g = str2;
        if (obj == null) {
            this.f21946d = null;
            this.f21947e = null;
            this.f21950h = null;
            this.f21948f = null;
        } else if (obj instanceof Long) {
            this.f21946d = (Long) obj;
            this.f21947e = null;
            this.f21950h = null;
            this.f21948f = null;
        } else if (obj instanceof String) {
            this.f21946d = null;
            this.f21947e = null;
            this.f21950h = null;
            this.f21948f = (String) obj;
        } else if (obj instanceof Double) {
            this.f21946d = null;
            this.f21947e = null;
            this.f21950h = (Double) obj;
            this.f21948f = null;
        } else {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    @SafeParcelable.Constructor
    public zzkw(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) long j, @SafeParcelable.Param(id = 4) Long l, @SafeParcelable.Param(id = 5) Float f, @SafeParcelable.Param(id = 6) String str2, @SafeParcelable.Param(id = 7) String str3, @SafeParcelable.Param(id = 8) Double d) {
        this.f21943a = i;
        this.f21944b = str;
        this.f21945c = j;
        this.f21946d = l;
        Double d2 = null;
        this.f21947e = null;
        if (i == 1) {
            this.f21950h = f != null ? Double.valueOf(f.doubleValue()) : d2;
        } else {
            this.f21950h = d;
        }
        this.f21948f = str2;
        this.f21949g = str3;
    }
}
