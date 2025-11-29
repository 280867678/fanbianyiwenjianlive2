package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzw> CREATOR = new zzz();

    /* renamed from: a */
    public String f22021a;

    /* renamed from: b */
    public String f22022b;

    /* renamed from: c */
    public zzkw f22023c;

    /* renamed from: d */
    public long f22024d;

    /* renamed from: e */
    public boolean f22025e;

    /* renamed from: f */
    public String f22026f;

    /* renamed from: g */
    public zzar f22027g;

    /* renamed from: h */
    public long f22028h;

    /* renamed from: i */
    public zzar f22029i;

    /* renamed from: j */
    public long f22030j;

    /* renamed from: k */
    public zzar f22031k;

    public zzw(zzw zzwVar) {
        Preconditions.m24858a(zzwVar);
        this.f22021a = zzwVar.f22021a;
        this.f22022b = zzwVar.f22022b;
        this.f22023c = zzwVar.f22023c;
        this.f22024d = zzwVar.f22024d;
        this.f22025e = zzwVar.f22025e;
        this.f22026f = zzwVar.f22026f;
        this.f22027g = zzwVar.f22027g;
        this.f22028h = zzwVar.f22028h;
        this.f22029i = zzwVar.f22029i;
        this.f22030j = zzwVar.f22030j;
        this.f22031k = zzwVar.f22031k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24812a(parcel, 2, this.f22021a, false);
        SafeParcelWriter.m24812a(parcel, 3, this.f22022b, false);
        SafeParcelWriter.m24817a(parcel, 4, (Parcelable) this.f22023c, i, false);
        SafeParcelWriter.m24820a(parcel, 5, this.f22024d);
        SafeParcelWriter.m24810a(parcel, 6, this.f22025e);
        SafeParcelWriter.m24812a(parcel, 7, this.f22026f, false);
        SafeParcelWriter.m24817a(parcel, 8, (Parcelable) this.f22027g, i, false);
        SafeParcelWriter.m24820a(parcel, 9, this.f22028h);
        SafeParcelWriter.m24817a(parcel, 10, (Parcelable) this.f22029i, i, false);
        SafeParcelWriter.m24820a(parcel, 11, this.f22030j);
        SafeParcelWriter.m24817a(parcel, 12, (Parcelable) this.f22031k, i, false);
        SafeParcelWriter.m24823a(parcel, a);
    }

    @SafeParcelable.Constructor
    public zzw(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) zzkw zzkwVar, @SafeParcelable.Param(id = 5) long j, @SafeParcelable.Param(id = 6) boolean z, @SafeParcelable.Param(id = 7) String str3, @SafeParcelable.Param(id = 8) zzar zzarVar, @SafeParcelable.Param(id = 9) long j2, @SafeParcelable.Param(id = 10) zzar zzarVar2, @SafeParcelable.Param(id = 11) long j3, @SafeParcelable.Param(id = 12) zzar zzarVar3) {
        this.f22021a = str;
        this.f22022b = str2;
        this.f22023c = zzkwVar;
        this.f22024d = j;
        this.f22025e = z;
        this.f22026f = str3;
        this.f22027g = zzarVar;
        this.f22028h = j2;
        this.f22029i = zzarVar2;
        this.f22030j = j3;
        this.f22031k = zzarVar3;
    }
}
