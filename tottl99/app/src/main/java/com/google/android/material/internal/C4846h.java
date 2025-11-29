package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* renamed from: com.google.android.material.internal.h */
/* loaded from: classes.dex */
public class C4846h extends SparseArray<Parcelable> implements Parcelable {
    public static final Parcelable.Creator<C4846h> CREATOR = new C4847a();

    /* renamed from: com.google.android.material.internal.h$a */
    /* loaded from: classes.dex */
    static class C4847a implements Parcelable.ClassLoaderCreator<C4846h> {
        C4847a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4846h createFromParcel(Parcel parcel) {
            return new C4846h(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b */
        public C4846h createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new C4846h(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public C4846h[] newArray(int i) {
            return new C4846h[i];
        }
    }

    public C4846h() {
    }

    public C4846h(Parcel parcel, ClassLoader classLoader) {
        int readInt = parcel.readInt();
        int[] iArr = new int[readInt];
        parcel.readIntArray(iArr);
        Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
        for (int i = 0; i < readInt; i++) {
            put(iArr[i], readParcelableArray[i]);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = size();
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = keyAt(i2);
            parcelableArr[i2] = valueAt(i2);
        }
        parcel.writeInt(size);
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i);
    }
}
