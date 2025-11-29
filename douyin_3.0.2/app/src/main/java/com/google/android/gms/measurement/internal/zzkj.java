package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "UserAttributeParcelCreator")
/* loaded from: classes.dex */
public final class zzkj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzkj> CREATOR = new C3747jr();
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: a */
    public final String f21512a;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: b */
    public final long f21513b;
    @SafeParcelable.Field(m18767id = 4)

    /* renamed from: c */
    public final Long f21514c;
    @SafeParcelable.Field(m18767id = 6)

    /* renamed from: d */
    public final String f21515d;
    @SafeParcelable.Field(m18767id = 7)

    /* renamed from: e */
    public final String f21516e;
    @SafeParcelable.Field(m18767id = 8)

    /* renamed from: f */
    public final Double f21517f;
    @SafeParcelable.Field(m18767id = 1)

    /* renamed from: g */
    private final int f21518g;
    @SafeParcelable.Field(m18767id = 5)

    /* renamed from: h */
    private final Float f21519h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkj(C3749jt jtVar) {
        this(jtVar.f21340c, jtVar.f21341d, jtVar.f21342e, jtVar.f21339b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkj(String str, long j, Object obj, String str2) {
        C2793aa.m19048a(str);
        this.f21518g = 2;
        this.f21512a = str;
        this.f21513b = j;
        this.f21516e = str2;
        if (obj == null) {
            this.f21514c = null;
            this.f21519h = null;
            this.f21517f = null;
            this.f21515d = null;
        } else if (obj instanceof Long) {
            this.f21514c = (Long) obj;
            this.f21519h = null;
            this.f21517f = null;
            this.f21515d = null;
        } else if (obj instanceof String) {
            this.f21514c = null;
            this.f21519h = null;
            this.f21517f = null;
            this.f21515d = (String) obj;
        } else if (obj instanceof Double) {
            this.f21514c = null;
            this.f21519h = null;
            this.f21517f = (Double) obj;
            this.f21515d = null;
        } else {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkj(String str, long j, String str2) {
        C2793aa.m19048a(str);
        this.f21518g = 2;
        this.f21512a = str;
        this.f21513b = 0L;
        this.f21514c = null;
        this.f21519h = null;
        this.f21517f = null;
        this.f21515d = null;
        this.f21516e = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzkj(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) String str, @SafeParcelable.Param(m18766id = 3) long j, @SafeParcelable.Param(m18766id = 4) Long l, @SafeParcelable.Param(m18766id = 5) Float f, @SafeParcelable.Param(m18766id = 6) String str2, @SafeParcelable.Param(m18766id = 7) String str3, @SafeParcelable.Param(m18766id = 8) Double d) {
        this.f21518g = i;
        this.f21512a = str;
        this.f21513b = j;
        this.f21514c = l;
        Double d2 = null;
        this.f21519h = null;
        if (i == 1) {
            this.f21517f = f != null ? Double.valueOf(f.doubleValue()) : d2;
        } else {
            this.f21517f = d;
        }
        this.f21515d = str2;
        this.f21516e = str3;
    }

    /* renamed from: a */
    public final Object m15654a() {
        Long l = this.f21514c;
        if (l != null) {
            return l;
        }
        Double d = this.f21517f;
        if (d != null) {
            return d;
        }
        String str = this.f21515d;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f21518g);
        C2890a.m18743a(parcel, 2, this.f21512a, false);
        C2890a.m18757a(parcel, 3, this.f21513b);
        C2890a.m18744a(parcel, 4, this.f21514c, false);
        C2890a.m18746a(parcel, 5, (Float) null, false);
        C2890a.m18743a(parcel, 6, this.f21515d, false);
        C2890a.m18743a(parcel, 7, this.f21516e, false);
        C2890a.m18747a(parcel, 8, this.f21517f, false);
        C2890a.m18763a(parcel, a);
    }
}
