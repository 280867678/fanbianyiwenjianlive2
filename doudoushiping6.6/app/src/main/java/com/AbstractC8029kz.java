package com;

import android.os.Parcel;
import android.os.Parcelable;
import arm.o0;

/* compiled from: ۖۢۢۖۖۢۖۢۢۢۖۖۖۖۢۖۖۢۢۢۢۢۢۖۖۖۢۖۖۖ */
/* renamed from: com.kz */
/* loaded from: classes6.dex */
public abstract class AbstractC8029kz implements Parcelable {

    /* renamed from: a */
    public final Parcelable f26168a;

    /* renamed from: b */
    public static final AbstractC8029kz f26167b = new C7978kA();
    public static final Parcelable.Creator<o0> CREATOR = new C7979kB();

    public AbstractC8029kz(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f26168a = readParcelable == null ? f26167b : readParcelable;
    }

    public AbstractC8029kz(Parcelable parcelable) {
        if (parcelable != null) {
            this.f26168a = parcelable == f26167b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f26168a, i);
    }
}
