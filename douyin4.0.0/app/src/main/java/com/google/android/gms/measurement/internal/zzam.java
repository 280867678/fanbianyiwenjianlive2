package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@SafeParcelable.Class(creator = "EventParamsCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes.dex */
public final class zzam extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzam> CREATOR = new C4131n();
    @SafeParcelable.Field(getter = "z", m21352id = 2)

    /* renamed from: a */
    private final Bundle f23533a;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzam(@SafeParcelable.Param(m21351id = 2) Bundle bundle) {
        this.f23533a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21341a(parcel, 2, m18243b(), false);
        C3253a.m21348a(parcel, a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Object m18244a(String str) {
        return this.f23533a.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final Long m18242b(String str) {
        return Long.valueOf(this.f23533a.getLong(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final Double m18241c(String str) {
        return Double.valueOf(this.f23533a.getDouble(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final String m18240d(String str) {
        return this.f23533a.getString(str);
    }

    /* renamed from: a */
    public final int m18246a() {
        return this.f23533a.size();
    }

    public final String toString() {
        return this.f23533a.toString();
    }

    /* renamed from: b */
    public final Bundle m18243b() {
        return new Bundle(this.f23533a);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new C4130m(this);
    }
}
