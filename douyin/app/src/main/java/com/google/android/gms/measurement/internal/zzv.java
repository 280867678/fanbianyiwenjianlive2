package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "ConditionalUserPropertyParcelCreator")
/* loaded from: classes.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new ha();
    @SafeParcelable.Field(id = 2)
    public String o0;
    @SafeParcelable.Field(id = 3)
    public String p0;
    @SafeParcelable.Field(id = 4)
    public zzkj q0;
    @SafeParcelable.Field(id = 5)
    public long r0;
    @SafeParcelable.Field(id = 6)
    public boolean s0;
    @SafeParcelable.Field(id = 7)
    public String t0;
    @SafeParcelable.Field(id = 8)
    public zzan u0;
    @SafeParcelable.Field(id = 9)
    public long v0;
    @SafeParcelable.Field(id = 10)
    public zzan w0;
    @SafeParcelable.Field(id = 11)
    public long x0;
    @SafeParcelable.Field(id = 12)
    public zzan y0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzv(zzv zzvVar) {
        a0.a(zzvVar);
        this.o0 = zzvVar.o0;
        this.p0 = zzvVar.p0;
        this.q0 = zzvVar.q0;
        this.r0 = zzvVar.r0;
        this.s0 = zzvVar.s0;
        this.t0 = zzvVar.t0;
        this.u0 = zzvVar.u0;
        this.v0 = zzvVar.v0;
        this.w0 = zzvVar.w0;
        this.x0 = zzvVar.x0;
        this.y0 = zzvVar.y0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 2, this.o0, false);
        a.a(parcel, 3, this.p0, false);
        a.a(parcel, 4, (Parcelable) this.q0, i, false);
        a.a(parcel, 5, this.r0);
        a.a(parcel, 6, this.s0);
        a.a(parcel, 7, this.t0, false);
        a.a(parcel, 8, (Parcelable) this.u0, i, false);
        a.a(parcel, 9, this.v0);
        a.a(parcel, 10, (Parcelable) this.w0, i, false);
        a.a(parcel, 11, this.x0);
        a.a(parcel, 12, (Parcelable) this.y0, i, false);
        a.a(parcel, a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzv(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) zzkj zzkjVar, @SafeParcelable.Param(id = 5) long j, @SafeParcelable.Param(id = 6) boolean z, @SafeParcelable.Param(id = 7) String str3, @SafeParcelable.Param(id = 8) zzan zzanVar, @SafeParcelable.Param(id = 9) long j2, @SafeParcelable.Param(id = 10) zzan zzanVar2, @SafeParcelable.Param(id = 11) long j3, @SafeParcelable.Param(id = 12) zzan zzanVar3) {
        this.o0 = str;
        this.p0 = str2;
        this.q0 = zzkjVar;
        this.r0 = j;
        this.s0 = z;
        this.t0 = str3;
        this.u0 = zzanVar;
        this.v0 = j2;
        this.w0 = zzanVar2;
        this.x0 = j3;
        this.y0 = zzanVar3;
    }
}
