package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzn> CREATOR = new zzm();

    /* renamed from: a */
    public final String f21968a;

    /* renamed from: b */
    public final String f21969b;

    /* renamed from: c */
    public final String f21970c;

    /* renamed from: d */
    public final String f21971d;

    /* renamed from: e */
    public final long f21972e;

    /* renamed from: f */
    public final long f21973f;

    /* renamed from: g */
    public final String f21974g;

    /* renamed from: h */
    public final boolean f21975h;

    /* renamed from: i */
    public final boolean f21976i;

    /* renamed from: j */
    public final long f21977j;

    /* renamed from: k */
    public final String f21978k;

    /* renamed from: l */
    public final long f21979l;

    /* renamed from: m */
    public final long f21980m;

    /* renamed from: n */
    public final int f21981n;

    /* renamed from: o */
    public final boolean f21982o;

    /* renamed from: p */
    public final boolean f21983p;

    /* renamed from: q */
    public final boolean f21984q;

    /* renamed from: r */
    public final String f21985r;

    /* renamed from: s */
    public final Boolean f21986s;

    /* renamed from: t */
    public final long f21987t;

    /* renamed from: u */
    public final List<String> f21988u;

    /* renamed from: v */
    public final String f21989v;

    /* renamed from: w */
    public final String f21990w;

    public zzn(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, boolean z5, String str7, Boolean bool, long j6, List<String> list, String str8, String str9) {
        Preconditions.m24851b(str);
        this.f21968a = str;
        this.f21969b = TextUtils.isEmpty(str2) ? null : str2;
        this.f21970c = str3;
        this.f21977j = j;
        this.f21971d = str4;
        this.f21972e = j2;
        this.f21973f = j3;
        this.f21974g = str5;
        this.f21975h = z;
        this.f21976i = z2;
        this.f21978k = str6;
        this.f21979l = j4;
        this.f21980m = j5;
        this.f21981n = i;
        this.f21982o = z3;
        this.f21983p = z4;
        this.f21984q = z5;
        this.f21985r = str7;
        this.f21986s = bool;
        this.f21987t = j6;
        this.f21988u = list;
        this.f21989v = str8;
        this.f21990w = str9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24812a(parcel, 2, this.f21968a, false);
        SafeParcelWriter.m24812a(parcel, 3, this.f21969b, false);
        SafeParcelWriter.m24812a(parcel, 4, this.f21970c, false);
        SafeParcelWriter.m24812a(parcel, 5, this.f21971d, false);
        SafeParcelWriter.m24820a(parcel, 6, this.f21972e);
        SafeParcelWriter.m24820a(parcel, 7, this.f21973f);
        SafeParcelWriter.m24812a(parcel, 8, this.f21974g, false);
        SafeParcelWriter.m24810a(parcel, 9, this.f21975h);
        SafeParcelWriter.m24810a(parcel, 10, this.f21976i);
        SafeParcelWriter.m24820a(parcel, 11, this.f21977j);
        SafeParcelWriter.m24812a(parcel, 12, this.f21978k, false);
        SafeParcelWriter.m24820a(parcel, 13, this.f21979l);
        SafeParcelWriter.m24820a(parcel, 14, this.f21980m);
        SafeParcelWriter.m24821a(parcel, 15, this.f21981n);
        SafeParcelWriter.m24810a(parcel, 16, this.f21982o);
        SafeParcelWriter.m24810a(parcel, 17, this.f21983p);
        SafeParcelWriter.m24810a(parcel, 18, this.f21984q);
        SafeParcelWriter.m24812a(parcel, 19, this.f21985r, false);
        SafeParcelWriter.m24816a(parcel, 21, this.f21986s, false);
        SafeParcelWriter.m24820a(parcel, 22, this.f21987t);
        SafeParcelWriter.m24811a(parcel, 23, this.f21988u, false);
        SafeParcelWriter.m24812a(parcel, 24, this.f21989v, false);
        SafeParcelWriter.m24812a(parcel, 25, this.f21990w, false);
        SafeParcelWriter.m24823a(parcel, a);
    }

    @SafeParcelable.Constructor
    public zzn(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) String str3, @SafeParcelable.Param(id = 5) String str4, @SafeParcelable.Param(id = 6) long j, @SafeParcelable.Param(id = 7) long j2, @SafeParcelable.Param(id = 8) String str5, @SafeParcelable.Param(id = 9) boolean z, @SafeParcelable.Param(id = 10) boolean z2, @SafeParcelable.Param(id = 11) long j3, @SafeParcelable.Param(id = 12) String str6, @SafeParcelable.Param(id = 13) long j4, @SafeParcelable.Param(id = 14) long j5, @SafeParcelable.Param(id = 15) int i, @SafeParcelable.Param(id = 16) boolean z3, @SafeParcelable.Param(id = 17) boolean z4, @SafeParcelable.Param(id = 18) boolean z5, @SafeParcelable.Param(id = 19) String str7, @SafeParcelable.Param(id = 21) Boolean bool, @SafeParcelable.Param(id = 22) long j6, @SafeParcelable.Param(id = 23) List<String> list, @SafeParcelable.Param(id = 24) String str8, @SafeParcelable.Param(id = 25) String str9) {
        this.f21968a = str;
        this.f21969b = str2;
        this.f21970c = str3;
        this.f21977j = j3;
        this.f21971d = str4;
        this.f21972e = j;
        this.f21973f = j2;
        this.f21974g = str5;
        this.f21975h = z;
        this.f21976i = z2;
        this.f21978k = str6;
        this.f21979l = j4;
        this.f21980m = j5;
        this.f21981n = i;
        this.f21982o = z3;
        this.f21983p = z4;
        this.f21984q = z5;
        this.f21985r = str7;
        this.f21986s = bool;
        this.f21987t = j6;
        this.f21988u = list;
        this.f21989v = str8;
        this.f21990w = str9;
    }
}
