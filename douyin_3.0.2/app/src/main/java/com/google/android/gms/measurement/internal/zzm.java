package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "AppMetadataCreator")
@SafeParcelable.Reserved({1, 20})
/* loaded from: classes.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new C3754jy();
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: a */
    public final String f21520a;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: b */
    public final String f21521b;
    @SafeParcelable.Field(m18767id = 4)

    /* renamed from: c */
    public final String f21522c;
    @SafeParcelable.Field(m18767id = 5)

    /* renamed from: d */
    public final String f21523d;
    @SafeParcelable.Field(m18767id = 6)

    /* renamed from: e */
    public final long f21524e;
    @SafeParcelable.Field(m18767id = 7)

    /* renamed from: f */
    public final long f21525f;
    @SafeParcelable.Field(m18767id = 8)

    /* renamed from: g */
    public final String f21526g;
    @SafeParcelable.Field(defaultValue = "true", m18767id = 9)

    /* renamed from: h */
    public final boolean f21527h;
    @SafeParcelable.Field(m18767id = 10)

    /* renamed from: i */
    public final boolean f21528i;
    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MIN_VALUE", m18767id = 11)

    /* renamed from: j */
    public final long f21529j;
    @SafeParcelable.Field(m18767id = 12)

    /* renamed from: k */
    public final String f21530k;
    @SafeParcelable.Field(m18767id = 13)

    /* renamed from: l */
    public final long f21531l;
    @SafeParcelable.Field(m18767id = 14)

    /* renamed from: m */
    public final long f21532m;
    @SafeParcelable.Field(m18767id = 15)

    /* renamed from: n */
    public final int f21533n;
    @SafeParcelable.Field(defaultValue = "true", m18767id = 16)

    /* renamed from: o */
    public final boolean f21534o;
    @SafeParcelable.Field(defaultValue = "true", m18767id = 17)

    /* renamed from: p */
    public final boolean f21535p;
    @SafeParcelable.Field(m18767id = 18)

    /* renamed from: q */
    public final boolean f21536q;
    @SafeParcelable.Field(m18767id = 19)

    /* renamed from: r */
    public final String f21537r;
    @SafeParcelable.Field(m18767id = 21)

    /* renamed from: s */
    public final Boolean f21538s;
    @SafeParcelable.Field(m18767id = 22)

    /* renamed from: t */
    public final long f21539t;
    @SafeParcelable.Field(m18767id = 23)

    /* renamed from: u */
    public final List<String> f21540u;
    @SafeParcelable.Field(m18767id = 24)

    /* renamed from: v */
    public final String f21541v;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzm(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, boolean z5, String str7, Boolean bool, long j6, List<String> list, String str8) {
        C2793aa.m19048a(str);
        this.f21520a = str;
        this.f21521b = TextUtils.isEmpty(str2) ? null : str2;
        this.f21522c = str3;
        this.f21529j = j;
        this.f21523d = str4;
        this.f21524e = j2;
        this.f21525f = j3;
        this.f21526g = str5;
        this.f21527h = z;
        this.f21528i = z2;
        this.f21530k = str6;
        this.f21531l = j4;
        this.f21532m = j5;
        this.f21533n = i;
        this.f21534o = z3;
        this.f21535p = z4;
        this.f21536q = z5;
        this.f21537r = str7;
        this.f21538s = bool;
        this.f21539t = j6;
        this.f21540u = list;
        this.f21541v = str8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzm(@SafeParcelable.Param(m18766id = 2) String str, @SafeParcelable.Param(m18766id = 3) String str2, @SafeParcelable.Param(m18766id = 4) String str3, @SafeParcelable.Param(m18766id = 5) String str4, @SafeParcelable.Param(m18766id = 6) long j, @SafeParcelable.Param(m18766id = 7) long j2, @SafeParcelable.Param(m18766id = 8) String str5, @SafeParcelable.Param(m18766id = 9) boolean z, @SafeParcelable.Param(m18766id = 10) boolean z2, @SafeParcelable.Param(m18766id = 11) long j3, @SafeParcelable.Param(m18766id = 12) String str6, @SafeParcelable.Param(m18766id = 13) long j4, @SafeParcelable.Param(m18766id = 14) long j5, @SafeParcelable.Param(m18766id = 15) int i, @SafeParcelable.Param(m18766id = 16) boolean z3, @SafeParcelable.Param(m18766id = 17) boolean z4, @SafeParcelable.Param(m18766id = 18) boolean z5, @SafeParcelable.Param(m18766id = 19) String str7, @SafeParcelable.Param(m18766id = 21) Boolean bool, @SafeParcelable.Param(m18766id = 22) long j6, @SafeParcelable.Param(m18766id = 23) List<String> list, @SafeParcelable.Param(m18766id = 24) String str8) {
        this.f21520a = str;
        this.f21521b = str2;
        this.f21522c = str3;
        this.f21529j = j3;
        this.f21523d = str4;
        this.f21524e = j;
        this.f21525f = j2;
        this.f21526g = str5;
        this.f21527h = z;
        this.f21528i = z2;
        this.f21530k = str6;
        this.f21531l = j4;
        this.f21532m = j5;
        this.f21533n = i;
        this.f21534o = z3;
        this.f21535p = z4;
        this.f21536q = z5;
        this.f21537r = str7;
        this.f21538s = bool;
        this.f21539t = j6;
        this.f21540u = list;
        this.f21541v = str8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18743a(parcel, 2, this.f21520a, false);
        C2890a.m18743a(parcel, 3, this.f21521b, false);
        C2890a.m18743a(parcel, 4, this.f21522c, false);
        C2890a.m18743a(parcel, 5, this.f21523d, false);
        C2890a.m18757a(parcel, 6, this.f21524e);
        C2890a.m18757a(parcel, 7, this.f21525f);
        C2890a.m18743a(parcel, 8, this.f21526g, false);
        C2890a.m18738a(parcel, 9, this.f21527h);
        C2890a.m18738a(parcel, 10, this.f21528i);
        C2890a.m18757a(parcel, 11, this.f21529j);
        C2890a.m18743a(parcel, 12, this.f21530k, false);
        C2890a.m18757a(parcel, 13, this.f21531l);
        C2890a.m18757a(parcel, 14, this.f21532m);
        C2890a.m18758a(parcel, 15, this.f21533n);
        C2890a.m18738a(parcel, 16, this.f21534o);
        C2890a.m18738a(parcel, 17, this.f21535p);
        C2890a.m18738a(parcel, 18, this.f21536q);
        C2890a.m18743a(parcel, 19, this.f21537r, false);
        C2890a.m18748a(parcel, 21, this.f21538s, false);
        C2890a.m18757a(parcel, 22, this.f21539t);
        C2890a.m18710f(parcel, 23, this.f21540u, false);
        C2890a.m18743a(parcel, 24, this.f21541v, false);
        C2890a.m18763a(parcel, a);
    }
}
