package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.internal.y;

@KeepForSdk
@SafeParcelable.Class(creator = "FeatureCreator")
/* loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new s();
    @SafeParcelable.Field(getter = "getName", id = 1)
    private final String o0;
    @SafeParcelable.Field(getter = "getOldVersion", id = 2)
    @Deprecated
    private final int p0;
    @SafeParcelable.Field(defaultValue = "-1", getter = "getVersion", id = 3)
    private final long q0;

    @KeepForSdk
    public Feature(String str, long j) {
        this.o0 = str;
        this.q0 = j;
        this.p0 = -1;
    }

    @KeepForSdk
    public String X() {
        return this.o0;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((X() != null && X().equals(feature.X())) || (X() == null && feature.X() == null)) && getVersion() == feature.getVersion()) {
                return true;
            }
        }
        return false;
    }

    @KeepForSdk
    public long getVersion() {
        long j = this.q0;
        return j == -1 ? this.p0 : j;
    }

    public int hashCode() {
        return y.a(X(), Long.valueOf(getVersion()));
    }

    public String toString() {
        return y.a(this).a("name", X()).a("version", Long.valueOf(getVersion())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, X(), false);
        a.a(parcel, 2, this.p0);
        a.a(parcel, 3, getVersion());
        a.a(parcel, a2);
    }

    @SafeParcelable.Constructor
    public Feature(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) int i, @SafeParcelable.Param(id = 3) long j) {
        this.o0 = str;
        this.p0 = i;
        this.q0 = j;
    }
}
