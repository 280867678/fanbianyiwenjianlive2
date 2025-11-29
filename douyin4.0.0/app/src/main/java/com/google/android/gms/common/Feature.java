package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "FeatureCreator")
/* loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new C3271n();
    @SafeParcelable.Field(getter = "getName", m21352id = 1)

    /* renamed from: a */
    private final String f20814a;
    @SafeParcelable.Field(getter = "getOldVersion", m21352id = 2)
    @Deprecated

    /* renamed from: b */
    private final int f20815b;
    @SafeParcelable.Field(defaultValue = "-1", getter = "getVersion", m21352id = 3)

    /* renamed from: c */
    private final long f20816c;

    @KeepForSdk
    public Feature(String str, long j) {
        this.f20814a = str;
        this.f20816c = j;
        this.f20815b = -1;
    }

    @SafeParcelable.Constructor
    public Feature(@SafeParcelable.Param(m21351id = 1) String str, @SafeParcelable.Param(m21351id = 2) int i, @SafeParcelable.Param(m21351id = 3) long j) {
        this.f20814a = str;
        this.f20815b = i;
        this.f20816c = j;
    }

    @KeepForSdk
    /* renamed from: a */
    public String m22478a() {
        return this.f20814a;
    }

    @KeepForSdk
    /* renamed from: b */
    public long m22477b() {
        long j = this.f20816c;
        return j == -1 ? this.f20815b : j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21328a(parcel, 1, m22478a(), false);
        C3253a.m21343a(parcel, 2, this.f20815b);
        C3253a.m21342a(parcel, 3, m22477b());
        C3253a.m21348a(parcel, a);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Feature)) {
            return false;
        }
        Feature feature = (Feature) obj;
        return ((m22478a() != null && m22478a().equals(feature.m22478a())) || (m22478a() == null && feature.m22478a() == null)) && m22477b() == feature.m22477b();
    }

    public int hashCode() {
        return C3262y.m21260a(m22478a(), Long.valueOf(m22477b()));
    }

    public String toString() {
        return C3262y.m21262a(this).m21259a("name", m22478a()).m21259a("version", Long.valueOf(m22477b())).toString();
    }
}
