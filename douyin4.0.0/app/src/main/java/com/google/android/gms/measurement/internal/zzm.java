package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "AppMetadataCreator")
@SafeParcelable.Reserved({1, 20})
/* loaded from: classes.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new C4117jy();
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: a */
    public final String f23546a;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: b */
    public final String f23547b;
    @SafeParcelable.Field(m21352id = 4)

    /* renamed from: c */
    public final String f23548c;
    @SafeParcelable.Field(m21352id = 5)

    /* renamed from: d */
    public final String f23549d;
    @SafeParcelable.Field(m21352id = 6)

    /* renamed from: e */
    public final long f23550e;
    @SafeParcelable.Field(m21352id = 7)

    /* renamed from: f */
    public final long f23551f;
    @SafeParcelable.Field(m21352id = 8)

    /* renamed from: g */
    public final String f23552g;
    @SafeParcelable.Field(defaultValue = "true", m21352id = 9)

    /* renamed from: h */
    public final boolean f23553h;
    @SafeParcelable.Field(m21352id = 10)

    /* renamed from: i */
    public final boolean f23554i;
    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MIN_VALUE", m21352id = 11)

    /* renamed from: j */
    public final long f23555j;
    @SafeParcelable.Field(m21352id = 12)

    /* renamed from: k */
    public final String f23556k;
    @SafeParcelable.Field(m21352id = 13)

    /* renamed from: l */
    public final long f23557l;
    @SafeParcelable.Field(m21352id = 14)

    /* renamed from: m */
    public final long f23558m;
    @SafeParcelable.Field(m21352id = 15)

    /* renamed from: n */
    public final int f23559n;
    @SafeParcelable.Field(defaultValue = "true", m21352id = 16)

    /* renamed from: o */
    public final boolean f23560o;
    @SafeParcelable.Field(defaultValue = "true", m21352id = 17)

    /* renamed from: p */
    public final boolean f23561p;
    @SafeParcelable.Field(m21352id = 18)

    /* renamed from: q */
    public final boolean f23562q;
    @SafeParcelable.Field(m21352id = 19)

    /* renamed from: r */
    public final String f23563r;
    @SafeParcelable.Field(m21352id = 21)

    /* renamed from: s */
    public final Boolean f23564s;
    @SafeParcelable.Field(m21352id = 22)

    /* renamed from: t */
    public final long f23565t;
    @SafeParcelable.Field(m21352id = 23)

    /* renamed from: u */
    public final List<String> f23566u;
    @SafeParcelable.Field(m21352id = 24)

    /* renamed from: v */
    public final String f23567v;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzm(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, boolean z5, String str7, Boolean bool, long j6, List<String> list, String str8) {
        C3156aa.m21633a(str);
        this.f23546a = str;
        this.f23547b = TextUtils.isEmpty(str2) ? null : str2;
        this.f23548c = str3;
        this.f23555j = j;
        this.f23549d = str4;
        this.f23550e = j2;
        this.f23551f = j3;
        this.f23552g = str5;
        this.f23553h = z;
        this.f23554i = z2;
        this.f23556k = str6;
        this.f23557l = j4;
        this.f23558m = j5;
        this.f23559n = i;
        this.f23560o = z3;
        this.f23561p = z4;
        this.f23562q = z5;
        this.f23563r = str7;
        this.f23564s = bool;
        this.f23565t = j6;
        this.f23566u = list;
        this.f23567v = str8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzm(@SafeParcelable.Param(m21351id = 2) String str, @SafeParcelable.Param(m21351id = 3) String str2, @SafeParcelable.Param(m21351id = 4) String str3, @SafeParcelable.Param(m21351id = 5) String str4, @SafeParcelable.Param(m21351id = 6) long j, @SafeParcelable.Param(m21351id = 7) long j2, @SafeParcelable.Param(m21351id = 8) String str5, @SafeParcelable.Param(m21351id = 9) boolean z, @SafeParcelable.Param(m21351id = 10) boolean z2, @SafeParcelable.Param(m21351id = 11) long j3, @SafeParcelable.Param(m21351id = 12) String str6, @SafeParcelable.Param(m21351id = 13) long j4, @SafeParcelable.Param(m21351id = 14) long j5, @SafeParcelable.Param(m21351id = 15) int i, @SafeParcelable.Param(m21351id = 16) boolean z3, @SafeParcelable.Param(m21351id = 17) boolean z4, @SafeParcelable.Param(m21351id = 18) boolean z5, @SafeParcelable.Param(m21351id = 19) String str7, @SafeParcelable.Param(m21351id = 21) Boolean bool, @SafeParcelable.Param(m21351id = 22) long j6, @SafeParcelable.Param(m21351id = 23) List<String> list, @SafeParcelable.Param(m21351id = 24) String str8) {
        this.f23546a = str;
        this.f23547b = str2;
        this.f23548c = str3;
        this.f23555j = j3;
        this.f23549d = str4;
        this.f23550e = j;
        this.f23551f = j2;
        this.f23552g = str5;
        this.f23553h = z;
        this.f23554i = z2;
        this.f23556k = str6;
        this.f23557l = j4;
        this.f23558m = j5;
        this.f23559n = i;
        this.f23560o = z3;
        this.f23561p = z4;
        this.f23562q = z5;
        this.f23563r = str7;
        this.f23564s = bool;
        this.f23565t = j6;
        this.f23566u = list;
        this.f23567v = str8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21328a(parcel, 2, this.f23546a, false);
        C3253a.m21328a(parcel, 3, this.f23547b, false);
        C3253a.m21328a(parcel, 4, this.f23548c, false);
        C3253a.m21328a(parcel, 5, this.f23549d, false);
        C3253a.m21342a(parcel, 6, this.f23550e);
        C3253a.m21342a(parcel, 7, this.f23551f);
        C3253a.m21328a(parcel, 8, this.f23552g, false);
        C3253a.m21323a(parcel, 9, this.f23553h);
        C3253a.m21323a(parcel, 10, this.f23554i);
        C3253a.m21342a(parcel, 11, this.f23555j);
        C3253a.m21328a(parcel, 12, this.f23556k, false);
        C3253a.m21342a(parcel, 13, this.f23557l);
        C3253a.m21342a(parcel, 14, this.f23558m);
        C3253a.m21343a(parcel, 15, this.f23559n);
        C3253a.m21323a(parcel, 16, this.f23560o);
        C3253a.m21323a(parcel, 17, this.f23561p);
        C3253a.m21323a(parcel, 18, this.f23562q);
        C3253a.m21328a(parcel, 19, this.f23563r, false);
        C3253a.m21333a(parcel, 21, this.f23564s, false);
        C3253a.m21342a(parcel, 22, this.f23565t);
        C3253a.m21295f(parcel, 23, this.f23566u, false);
        C3253a.m21328a(parcel, 24, this.f23567v, false);
        C3253a.m21348a(parcel, a);
    }
}
