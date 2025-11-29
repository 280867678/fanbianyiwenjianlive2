package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "ConditionalUserPropertyParcelCreator")
/* loaded from: classes.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new C3764kh();
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: a */
    public String f21542a;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: b */
    public String f21543b;
    @SafeParcelable.Field(m18767id = 4)

    /* renamed from: c */
    public zzkj f21544c;
    @SafeParcelable.Field(m18767id = 5)

    /* renamed from: d */
    public long f21545d;
    @SafeParcelable.Field(m18767id = 6)

    /* renamed from: e */
    public boolean f21546e;
    @SafeParcelable.Field(m18767id = 7)

    /* renamed from: f */
    public String f21547f;
    @SafeParcelable.Field(m18767id = 8)

    /* renamed from: g */
    public zzan f21548g;
    @SafeParcelable.Field(m18767id = 9)

    /* renamed from: h */
    public long f21549h;
    @SafeParcelable.Field(m18767id = 10)

    /* renamed from: i */
    public zzan f21550i;
    @SafeParcelable.Field(m18767id = 11)

    /* renamed from: j */
    public long f21551j;
    @SafeParcelable.Field(m18767id = 12)

    /* renamed from: k */
    public zzan f21552k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzv(zzv zzvVar) {
        C2793aa.m19050a(zzvVar);
        this.f21542a = zzvVar.f21542a;
        this.f21543b = zzvVar.f21543b;
        this.f21544c = zzvVar.f21544c;
        this.f21545d = zzvVar.f21545d;
        this.f21546e = zzvVar.f21546e;
        this.f21547f = zzvVar.f21547f;
        this.f21548g = zzvVar.f21548g;
        this.f21549h = zzvVar.f21549h;
        this.f21550i = zzvVar.f21550i;
        this.f21551j = zzvVar.f21551j;
        this.f21552k = zzvVar.f21552k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzv(@SafeParcelable.Param(m18766id = 2) String str, @SafeParcelable.Param(m18766id = 3) String str2, @SafeParcelable.Param(m18766id = 4) zzkj zzkjVar, @SafeParcelable.Param(m18766id = 5) long j, @SafeParcelable.Param(m18766id = 6) boolean z, @SafeParcelable.Param(m18766id = 7) String str3, @SafeParcelable.Param(m18766id = 8) zzan zzanVar, @SafeParcelable.Param(m18766id = 9) long j2, @SafeParcelable.Param(m18766id = 10) zzan zzanVar2, @SafeParcelable.Param(m18766id = 11) long j3, @SafeParcelable.Param(m18766id = 12) zzan zzanVar3) {
        this.f21542a = str;
        this.f21543b = str2;
        this.f21544c = zzkjVar;
        this.f21545d = j;
        this.f21546e = z;
        this.f21547f = str3;
        this.f21548g = zzanVar;
        this.f21549h = j2;
        this.f21550i = zzanVar2;
        this.f21551j = j3;
        this.f21552k = zzanVar3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18743a(parcel, 2, this.f21542a, false);
        C2890a.m18743a(parcel, 3, this.f21543b, false);
        C2890a.m18753a(parcel, 4, (Parcelable) this.f21544c, i, false);
        C2890a.m18757a(parcel, 5, this.f21545d);
        C2890a.m18738a(parcel, 6, this.f21546e);
        C2890a.m18743a(parcel, 7, this.f21547f, false);
        C2890a.m18753a(parcel, 8, (Parcelable) this.f21548g, i, false);
        C2890a.m18757a(parcel, 9, this.f21549h);
        C2890a.m18753a(parcel, 10, (Parcelable) this.f21550i, i, false);
        C2890a.m18757a(parcel, 11, this.f21551j);
        C2890a.m18753a(parcel, 12, (Parcelable) this.f21552k, i, false);
        C2890a.m18763a(parcel, a);
    }
}
