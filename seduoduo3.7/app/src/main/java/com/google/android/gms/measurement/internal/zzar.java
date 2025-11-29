package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzar extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzar> CREATOR = new zzaq();

    /* renamed from: a */
    public final String f21113a;

    /* renamed from: b */
    public final zzam f21114b;

    /* renamed from: c */
    public final String f21115c;

    /* renamed from: d */
    public final long f21116d;

    @SafeParcelable.Constructor
    public zzar(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) zzam zzamVar, @SafeParcelable.Param(id = 4) String str2, @SafeParcelable.Param(id = 5) long j) {
        this.f21113a = str;
        this.f21114b = zzamVar;
        this.f21115c = str2;
        this.f21116d = j;
    }

    public final String toString() {
        String str = this.f21115c;
        String str2 = this.f21113a;
        String valueOf = String.valueOf(this.f21114b);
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
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24812a(parcel, 2, this.f21113a, false);
        SafeParcelWriter.m24817a(parcel, 3, (Parcelable) this.f21114b, i, false);
        SafeParcelWriter.m24812a(parcel, 4, this.f21115c, false);
        SafeParcelWriter.m24820a(parcel, 5, this.f21116d);
        SafeParcelWriter.m24823a(parcel, a);
    }

    public zzar(zzar zzarVar, long j) {
        Preconditions.m24858a(zzarVar);
        this.f21113a = zzarVar.f21113a;
        this.f21114b = zzarVar.f21114b;
        this.f21115c = zzarVar.f21115c;
        this.f21116d = j;
    }
}
