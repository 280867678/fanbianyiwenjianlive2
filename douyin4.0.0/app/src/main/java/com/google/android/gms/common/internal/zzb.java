package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ConnectionInfoCreator")
/* loaded from: classes.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new C3182ax();
    @SafeParcelable.Field(m21352id = 1)

    /* renamed from: a */
    Bundle f21623a;
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: b */
    Feature[] f21624b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzb(@SafeParcelable.Param(m21351id = 1) Bundle bundle, @SafeParcelable.Param(m21351id = 2) Feature[] featureArr) {
        this.f21623a = bundle;
        this.f21624b = featureArr;
    }

    public zzb() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21341a(parcel, 1, this.f21623a, false);
        C3253a.m21314a(parcel, 2, (Parcelable[]) this.f21624b, i, false);
        C3253a.m21348a(parcel, a);
    }
}
