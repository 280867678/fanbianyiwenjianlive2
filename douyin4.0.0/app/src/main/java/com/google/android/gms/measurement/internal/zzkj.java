package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "UserAttributeParcelCreator")
/* loaded from: classes.dex */
public final class zzkj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzkj> CREATOR = new C4110jr();
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: a */
    public final String f23538a;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: b */
    public final long f23539b;
    @SafeParcelable.Field(m21352id = 4)

    /* renamed from: c */
    public final Long f23540c;
    @SafeParcelable.Field(m21352id = 6)

    /* renamed from: d */
    public final String f23541d;
    @SafeParcelable.Field(m21352id = 7)

    /* renamed from: e */
    public final String f23542e;
    @SafeParcelable.Field(m21352id = 8)

    /* renamed from: f */
    public final Double f23543f;
    @SafeParcelable.Field(m21352id = 1)

    /* renamed from: g */
    private final int f23544g;
    @SafeParcelable.Field(m21352id = 5)

    /* renamed from: h */
    private final Float f23545h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkj(C4112jt jtVar) {
        this(jtVar.f23366c, jtVar.f23367d, jtVar.f23368e, jtVar.f23365b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkj(String str, long j, Object obj, String str2) {
        C3156aa.m21633a(str);
        this.f23544g = 2;
        this.f23538a = str;
        this.f23539b = j;
        this.f23542e = str2;
        if (obj == null) {
            this.f23540c = null;
            this.f23545h = null;
            this.f23543f = null;
            this.f23541d = null;
        } else if (obj instanceof Long) {
            this.f23540c = (Long) obj;
            this.f23545h = null;
            this.f23543f = null;
            this.f23541d = null;
        } else if (obj instanceof String) {
            this.f23540c = null;
            this.f23545h = null;
            this.f23543f = null;
            this.f23541d = (String) obj;
        } else if (obj instanceof Double) {
            this.f23540c = null;
            this.f23545h = null;
            this.f23543f = (Double) obj;
            this.f23541d = null;
        } else {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkj(String str, long j, String str2) {
        C3156aa.m21633a(str);
        this.f23544g = 2;
        this.f23538a = str;
        this.f23539b = 0L;
        this.f23540c = null;
        this.f23545h = null;
        this.f23543f = null;
        this.f23541d = null;
        this.f23542e = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzkj(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) String str, @SafeParcelable.Param(m21351id = 3) long j, @SafeParcelable.Param(m21351id = 4) Long l, @SafeParcelable.Param(m21351id = 5) Float f, @SafeParcelable.Param(m21351id = 6) String str2, @SafeParcelable.Param(m21351id = 7) String str3, @SafeParcelable.Param(m21351id = 8) Double d) {
        this.f23544g = i;
        this.f23538a = str;
        this.f23539b = j;
        this.f23540c = l;
        Double d2 = null;
        this.f23545h = null;
        if (i == 1) {
            this.f23543f = f != null ? Double.valueOf(f.doubleValue()) : d2;
        } else {
            this.f23543f = d;
        }
        this.f23541d = str2;
        this.f23542e = str3;
    }

    /* renamed from: a */
    public final Object m18239a() {
        Long l = this.f23540c;
        if (l != null) {
            return l;
        }
        Double d = this.f23543f;
        if (d != null) {
            return d;
        }
        String str = this.f23541d;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f23544g);
        C3253a.m21328a(parcel, 2, this.f23538a, false);
        C3253a.m21342a(parcel, 3, this.f23539b);
        C3253a.m21329a(parcel, 4, this.f23540c, false);
        C3253a.m21331a(parcel, 5, (Float) null, false);
        C3253a.m21328a(parcel, 6, this.f23541d, false);
        C3253a.m21328a(parcel, 7, this.f23542e, false);
        C3253a.m21332a(parcel, 8, this.f23543f, false);
        C3253a.m21348a(parcel, a);
    }
}
