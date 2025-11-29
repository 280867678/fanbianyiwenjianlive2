package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {

    /* renamed from: h */
    public final int f19902h;

    /* renamed from: i */
    public final int f19903i;
    @Nullable

    /* renamed from: j */
    public final String f19904j;
    @Nullable

    /* renamed from: k */
    public final PendingIntent f19905k;
    @VisibleForTesting
    @KeepForSdk

    /* renamed from: a */
    public static final Status f19895a = new Status(0);
    @KeepForSdk

    /* renamed from: b */
    public static final Status f19896b = new Status(14);
    @KeepForSdk

    /* renamed from: c */
    public static final Status f19897c = new Status(8);
    @KeepForSdk

    /* renamed from: d */
    public static final Status f19898d = new Status(15);
    @KeepForSdk

    /* renamed from: e */
    public static final Status f19899e = new Status(16);

    /* renamed from: f */
    public static final Status f19900f = new Status(17);
    @KeepForSdk

    /* renamed from: g */
    public static final Status f19901g = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new zzb();

    @SafeParcelable.Constructor
    @KeepForSdk
    public Status(@SafeParcelable.Param(id = 1000) int i, @SafeParcelable.Param(id = 1) int i2, @Nullable @SafeParcelable.Param(id = 2) String str, @Nullable @SafeParcelable.Param(id = 3) PendingIntent pendingIntent) {
        this.f19902h = i;
        this.f19903i = i2;
        this.f19904j = str;
        this.f19905k = pendingIntent;
    }

    /* renamed from: a */
    public final int m24959a() {
        return this.f19903i;
    }

    @Nullable
    /* renamed from: e */
    public final String m24958e() {
        return this.f19904j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f19902h == status.f19902h && this.f19903i == status.f19903i && Objects.m24863a(this.f19904j, status.f19904j) && Objects.m24863a(this.f19905k, status.f19905k);
    }

    /* renamed from: h */
    public final boolean m24957h() {
        return this.f19903i <= 0;
    }

    public final int hashCode() {
        return Objects.m24862a(Integer.valueOf(this.f19902h), Integer.valueOf(this.f19903i), this.f19904j, this.f19905k);
    }

    /* renamed from: i */
    public final String m24956i() {
        String str = this.f19904j;
        return str != null ? str : CommonStatusCodes.m24961a(this.f19903i);
    }

    public final String toString() {
        return Objects.m24864a(this).m24861a("statusCode", m24956i()).m24861a("resolution", this.f19905k).toString();
    }

    @Override // android.os.Parcelable
    @KeepForSdk
    public final void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24821a(parcel, 1, m24959a());
        SafeParcelWriter.m24812a(parcel, 2, m24958e(), false);
        SafeParcelWriter.m24817a(parcel, 3, (Parcelable) this.f19905k, i, false);
        SafeParcelWriter.m24821a(parcel, 1000, this.f19902h);
        SafeParcelWriter.m24823a(parcel, a);
    }

    @KeepForSdk
    public Status(int i) {
        this(i, null);
    }

    @KeepForSdk
    public Status(int i, @Nullable String str) {
        this(1, i, str, null);
    }
}
