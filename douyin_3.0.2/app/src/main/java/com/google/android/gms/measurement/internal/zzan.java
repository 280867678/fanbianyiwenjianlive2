package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "EventParcelCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new C3770p();
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: a */
    public final String f21508a;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: b */
    public final zzam f21509b;
    @SafeParcelable.Field(m18767id = 4)

    /* renamed from: c */
    public final String f21510c;
    @SafeParcelable.Field(m18767id = 5)

    /* renamed from: d */
    public final long f21511d;

    @SafeParcelable.Constructor
    public zzan(@SafeParcelable.Param(m18766id = 2) String str, @SafeParcelable.Param(m18766id = 3) zzam zzamVar, @SafeParcelable.Param(m18766id = 4) String str2, @SafeParcelable.Param(m18766id = 5) long j) {
        this.f21508a = str;
        this.f21509b = zzamVar;
        this.f21510c = str2;
        this.f21511d = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzan(zzan zzanVar, long j) {
        C2793aa.m19050a(zzanVar);
        this.f21508a = zzanVar.f21508a;
        this.f21509b = zzanVar.f21509b;
        this.f21510c = zzanVar.f21510c;
        this.f21511d = j;
    }

    public final String toString() {
        String str = this.f21510c;
        String str2 = this.f21508a;
        String valueOf = String.valueOf(this.f21509b);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length() + String.valueOf(valueOf).length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(valueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18743a(parcel, 2, this.f21508a, false);
        C2890a.m18753a(parcel, 3, (Parcelable) this.f21509b, i, false);
        C2890a.m18743a(parcel, 4, this.f21510c, false);
        C2890a.m18757a(parcel, 5, this.f21511d);
        C2890a.m18763a(parcel, a);
    }
}
