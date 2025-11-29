package com;

import android.os.Parcel;
import android.os.Parcelable;
import arm.o0;

/* compiled from: ۢۢۢۖۢۢۖۢۖۖۖۢۖۖۢۢۢۖۢۖۖۖۢۖۖۖۖۢۖۢ */
/* renamed from: com.kB */
/* loaded from: classes6.dex */
public class C7979kB implements Parcelable.ClassLoaderCreator<o0> {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        if (parcel.readParcelable(null) == null) {
            return AbstractC8029kz.f26167b;
        }
        throw new IllegalStateException("superState must be null");
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i) {
        return new AbstractC8029kz[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public o0 createFromParcel(Parcel parcel, ClassLoader classLoader) {
        if (parcel.readParcelable(classLoader) == null) {
            return AbstractC8029kz.f26167b;
        }
        throw new IllegalStateException("superState must be null");
    }
}
