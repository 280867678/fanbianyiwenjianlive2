package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.internal.bm */
/* loaded from: classes.dex */
public final class C2849bm implements Parcelable.Creator<zzr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr[] newArray(int i) {
        return new zzr[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr createFromParcel(Parcel parcel) {
        int b = SafeParcelReader.m18796b(parcel);
        int i = 0;
        while (parcel.dataPosition() < b) {
            int a = SafeParcelReader.m18802a(parcel);
            if (SafeParcelReader.m18803a(a) != 1) {
                SafeParcelReader.m18795b(parcel, a);
            } else {
                i = SafeParcelReader.m18786h(parcel, a);
            }
        }
        SafeParcelReader.m18804Z(parcel, b);
        return new zzr(i);
    }
}
