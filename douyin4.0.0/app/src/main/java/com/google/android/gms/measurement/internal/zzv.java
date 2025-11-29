package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "ConditionalUserPropertyParcelCreator")
/* loaded from: classes.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new C4127kh();
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: a */
    public String f23568a;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: b */
    public String f23569b;
    @SafeParcelable.Field(m21352id = 4)

    /* renamed from: c */
    public zzkj f23570c;
    @SafeParcelable.Field(m21352id = 5)

    /* renamed from: d */
    public long f23571d;
    @SafeParcelable.Field(m21352id = 6)

    /* renamed from: e */
    public boolean f23572e;
    @SafeParcelable.Field(m21352id = 7)

    /* renamed from: f */
    public String f23573f;
    @SafeParcelable.Field(m21352id = 8)

    /* renamed from: g */
    public zzan f23574g;
    @SafeParcelable.Field(m21352id = 9)

    /* renamed from: h */
    public long f23575h;
    @SafeParcelable.Field(m21352id = 10)

    /* renamed from: i */
    public zzan f23576i;
    @SafeParcelable.Field(m21352id = 11)

    /* renamed from: j */
    public long f23577j;
    @SafeParcelable.Field(m21352id = 12)

    /* renamed from: k */
    public zzan f23578k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzv(zzv zzvVar) {
        C3156aa.m21635a(zzvVar);
        this.f23568a = zzvVar.f23568a;
        this.f23569b = zzvVar.f23569b;
        this.f23570c = zzvVar.f23570c;
        this.f23571d = zzvVar.f23571d;
        this.f23572e = zzvVar.f23572e;
        this.f23573f = zzvVar.f23573f;
        this.f23574g = zzvVar.f23574g;
        this.f23575h = zzvVar.f23575h;
        this.f23576i = zzvVar.f23576i;
        this.f23577j = zzvVar.f23577j;
        this.f23578k = zzvVar.f23578k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzv(@SafeParcelable.Param(m21351id = 2) String str, @SafeParcelable.Param(m21351id = 3) String str2, @SafeParcelable.Param(m21351id = 4) zzkj zzkjVar, @SafeParcelable.Param(m21351id = 5) long j, @SafeParcelable.Param(m21351id = 6) boolean z, @SafeParcelable.Param(m21351id = 7) String str3, @SafeParcelable.Param(m21351id = 8) zzan zzanVar, @SafeParcelable.Param(m21351id = 9) long j2, @SafeParcelable.Param(m21351id = 10) zzan zzanVar2, @SafeParcelable.Param(m21351id = 11) long j3, @SafeParcelable.Param(m21351id = 12) zzan zzanVar3) {
        this.f23568a = str;
        this.f23569b = str2;
        this.f23570c = zzkjVar;
        this.f23571d = j;
        this.f23572e = z;
        this.f23573f = str3;
        this.f23574g = zzanVar;
        this.f23575h = j2;
        this.f23576i = zzanVar2;
        this.f23577j = j3;
        this.f23578k = zzanVar3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21328a(parcel, 2, this.f23568a, false);
        C3253a.m21328a(parcel, 3, this.f23569b, false);
        C3253a.m21338a(parcel, 4, (Parcelable) this.f23570c, i, false);
        C3253a.m21342a(parcel, 5, this.f23571d);
        C3253a.m21323a(parcel, 6, this.f23572e);
        C3253a.m21328a(parcel, 7, this.f23573f, false);
        C3253a.m21338a(parcel, 8, (Parcelable) this.f23574g, i, false);
        C3253a.m21342a(parcel, 9, this.f23575h);
        C3253a.m21338a(parcel, 10, (Parcelable) this.f23576i, i, false);
        C3253a.m21342a(parcel, 11, this.f23577j);
        C3253a.m21338a(parcel, 12, (Parcelable) this.f23578k, i, false);
        C3253a.m21348a(parcel, a);
    }
}
