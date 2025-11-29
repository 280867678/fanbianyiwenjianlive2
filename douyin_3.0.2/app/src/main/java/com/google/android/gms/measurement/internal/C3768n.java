package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.n */
/* loaded from: classes.dex */
public final class C3768n implements Parcelable.Creator<zzam> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzam[] newArray(int i) {
        return new zzam[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzam createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        Bundle bundle = null;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            if (SafeParcelReader.m18803a(a) != 2) {
                SafeParcelReader.m18795b(parcel, a);
            } else {
                bundle = SafeParcelReader.m18774t(parcel, a);
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new zzam(bundle);
    }
}
