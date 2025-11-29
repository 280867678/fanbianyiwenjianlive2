package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.internal.bm */
/* loaded from: classes.dex */
public final class C3212bm implements Parcelable.Creator<zzr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr[] newArray(int i) {
        return new zzr[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m21381b(parcel);
        int i = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m21387a(parcel);
            if (SafeParcelReader.m21388a(a) != 1) {
                SafeParcelReader.m21380b(parcel, a);
            } else {
                i = SafeParcelReader.m21371h(parcel, a);
            }
        }
        SafeParcelReader.m21389Z(parcel, b);
        return new zzr(i);
    }
}
