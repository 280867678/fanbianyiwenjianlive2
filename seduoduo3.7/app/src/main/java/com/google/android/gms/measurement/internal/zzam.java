package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzam extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzam> CREATOR = new zzao();

    /* renamed from: a */
    public final Bundle f21099a;

    @SafeParcelable.Constructor
    public zzam(@SafeParcelable.Param(id = 2) Bundle bundle) {
        this.f21099a = bundle;
    }

    /* renamed from: a */
    public final Object m22741a(String str) {
        return this.f21099a.get(str);
    }

    /* renamed from: b */
    public final Long m22739b(String str) {
        return Long.valueOf(this.f21099a.getLong(str));
    }

    /* renamed from: c */
    public final Double m22738c(String str) {
        return Double.valueOf(this.f21099a.getDouble(str));
    }

    /* renamed from: d */
    public final String m22737d(String str) {
        return this.f21099a.getString(str);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new zzap(this);
    }

    /* renamed from: l */
    public final Bundle m22736l() {
        return new Bundle(this.f21099a);
    }

    public final String toString() {
        return this.f21099a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24819a(parcel, 2, m22736l(), false);
        SafeParcelWriter.m24823a(parcel, a);
    }

    /* renamed from: b */
    public final int m22740b() {
        return this.f21099a.size();
    }
}
