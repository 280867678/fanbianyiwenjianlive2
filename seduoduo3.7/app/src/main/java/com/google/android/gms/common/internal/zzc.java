package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzc implements Parcelable.Creator<zzb> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzb createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m24840b(parcel);
        Bundle bundle = null;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m24845a(parcel);
            int a2 = SafeParcelReader.m24846a(a);
            if (a2 == 1) {
                bundle = SafeParcelReader.m24844a(parcel, a);
            } else if (a2 != 2) {
                SafeParcelReader.m24825o(parcel, a);
            } else {
                featureArr = (Feature[]) SafeParcelReader.m24838b(parcel, a, Feature.CREATOR);
            }
        }
        SafeParcelReader.m24836d(parcel, b);
        return new zzb(bundle, featureArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzb[] newArray(int i) {
        return new zzb[i];
    }
}
