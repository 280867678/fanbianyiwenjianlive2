package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "EventParcelCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new p();
    @SafeParcelable.Field(id = 2)
    public final String o0;
    @SafeParcelable.Field(id = 3)
    public final zzam p0;
    @SafeParcelable.Field(id = 4)
    public final String q0;
    @SafeParcelable.Field(id = 5)
    public final long r0;

    @SafeParcelable.Constructor
    public zzan(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) zzam zzamVar, @SafeParcelable.Param(id = 4) String str2, @SafeParcelable.Param(id = 5) long j) {
        this.o0 = str;
        this.p0 = zzamVar;
        this.q0 = str2;
        this.r0 = j;
    }

    public final String toString() {
        String str = this.q0;
        String str2 = this.o0;
        String valueOf = String.valueOf(this.p0);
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
        int a2 = a.a(parcel);
        a.a(parcel, 2, this.o0, false);
        a.a(parcel, 3, (Parcelable) this.p0, i, false);
        a.a(parcel, 4, this.q0, false);
        a.a(parcel, 5, this.r0);
        a.a(parcel, a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzan(zzan zzanVar, long j) {
        a0.a(zzanVar);
        this.o0 = zzanVar.o0;
        this.p0 = zzanVar.p0;
        this.q0 = zzanVar.q0;
        this.r0 = j;
    }
}
