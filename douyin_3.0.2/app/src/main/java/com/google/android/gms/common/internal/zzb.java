package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ConnectionInfoCreator")
/* loaded from: classes.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new C2819ax();
    @SafeParcelable.Field(m18767id = 1)

    /* renamed from: a */
    Bundle f19597a;
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: b */
    Feature[] f19598b;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzb(@SafeParcelable.Param(m18766id = 1) Bundle bundle, @SafeParcelable.Param(m18766id = 2) Feature[] featureArr) {
        this.f19597a = bundle;
        this.f19598b = featureArr;
    }

    public zzb() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18756a(parcel, 1, this.f19597a, false);
        C2890a.m18729a(parcel, 2, (Parcelable[]) this.f19598b, i, false);
        C2890a.m18763a(parcel, a);
    }
}
