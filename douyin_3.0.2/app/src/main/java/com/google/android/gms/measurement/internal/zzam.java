package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "EventParamsCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes.dex */
public final class zzam extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzam> CREATOR = new C3768n();
    @SafeParcelable.Field(getter = "z", m18767id = 2)

    /* renamed from: a */
    private final Bundle f21507a;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzam(@SafeParcelable.Param(m18766id = 2) Bundle bundle) {
        this.f21507a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18756a(parcel, 2, m15658b(), false);
        C2890a.m18763a(parcel, a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Object m15659a(String str) {
        return this.f21507a.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final Long m15657b(String str) {
        return Long.valueOf(this.f21507a.getLong(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final Double m15656c(String str) {
        return Double.valueOf(this.f21507a.getDouble(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final String m15655d(String str) {
        return this.f21507a.getString(str);
    }

    /* renamed from: a */
    public final int m15661a() {
        return this.f21507a.size();
    }

    public final String toString() {
        return this.f21507a.toString();
    }

    /* renamed from: b */
    public final Bundle m15658b() {
        return new Bundle(this.f21507a);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new C3767m(this);
    }
}
