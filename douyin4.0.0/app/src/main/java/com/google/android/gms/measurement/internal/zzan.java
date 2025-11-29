package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "EventParcelCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new C4133p();
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: a */
    public final String f23534a;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: b */
    public final zzam f23535b;
    @SafeParcelable.Field(m21352id = 4)

    /* renamed from: c */
    public final String f23536c;
    @SafeParcelable.Field(m21352id = 5)

    /* renamed from: d */
    public final long f23537d;

    @SafeParcelable.Constructor
    public zzan(@SafeParcelable.Param(m21351id = 2) String str, @SafeParcelable.Param(m21351id = 3) zzam zzamVar, @SafeParcelable.Param(m21351id = 4) String str2, @SafeParcelable.Param(m21351id = 5) long j) {
        this.f23534a = str;
        this.f23535b = zzamVar;
        this.f23536c = str2;
        this.f23537d = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzan(zzan zzanVar, long j) {
        C3156aa.m21635a(zzanVar);
        this.f23534a = zzanVar.f23534a;
        this.f23535b = zzanVar.f23535b;
        this.f23536c = zzanVar.f23536c;
        this.f23537d = j;
    }

    public final String toString() {
        String str = this.f23536c;
        String str2 = this.f23534a;
        String valueOf = String.valueOf(this.f23535b);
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
        int a = C3253a.m21349a(parcel);
        C3253a.m21328a(parcel, 2, this.f23534a, false);
        C3253a.m21338a(parcel, 3, (Parcelable) this.f23535b, i, false);
        C3253a.m21328a(parcel, 4, this.f23536c, false);
        C3253a.m21342a(parcel, 5, this.f23537d);
        C3253a.m21348a(parcel, a);
    }
}
