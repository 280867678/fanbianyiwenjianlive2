package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "FeatureCreator")
/* loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new C2908n();
    @SafeParcelable.Field(getter = "getName", m18767id = 1)

    /* renamed from: a */
    private final String f18788a;
    @SafeParcelable.Field(getter = "getOldVersion", m18767id = 2)
    @Deprecated

    /* renamed from: b */
    private final int f18789b;
    @SafeParcelable.Field(defaultValue = "-1", getter = "getVersion", m18767id = 3)

    /* renamed from: c */
    private final long f18790c;

    @KeepForSdk
    public Feature(String str, long j) {
        this.f18788a = str;
        this.f18790c = j;
        this.f18789b = -1;
    }

    @SafeParcelable.Constructor
    public Feature(@SafeParcelable.Param(m18766id = 1) String str, @SafeParcelable.Param(m18766id = 2) int i, @SafeParcelable.Param(m18766id = 3) long j) {
        this.f18788a = str;
        this.f18789b = i;
        this.f18790c = j;
    }

    @KeepForSdk
    /* renamed from: a */
    public String m19893a() {
        return this.f18788a;
    }

    @KeepForSdk
    /* renamed from: b */
    public long m19892b() {
        long j = this.f18790c;
        return j == -1 ? this.f18789b : j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18743a(parcel, 1, m19893a(), false);
        C2890a.m18758a(parcel, 2, this.f18789b);
        C2890a.m18757a(parcel, 3, m19892b());
        C2890a.m18763a(parcel, a);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Feature)) {
            return false;
        }
        Feature feature = (Feature) obj;
        return ((m19893a() != null && m19893a().equals(feature.m19893a())) || (m19893a() == null && feature.m19893a() == null)) && m19892b() == feature.m19892b();
    }

    public int hashCode() {
        return C2899y.m18675a(m19893a(), Long.valueOf(m19892b()));
    }

    public String toString() {
        return C2899y.m18677a(this).m18674a("name", m19893a()).m18674a("version", Long.valueOf(m19892b())).toString();
    }
}
