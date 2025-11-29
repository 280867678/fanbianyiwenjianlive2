package com.gen.mh.webapp_extensions.views.camera.smartCamera;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.v4.util.SparseArrayCompat;

/* loaded from: classes.dex */
public class a implements Parcelable, Comparable<a> {
    private final int a;
    private final int b;
    private static final SparseArrayCompat<SparseArrayCompat<a>> c = new SparseArrayCompat<>(16);
    public static final Parcelable.Creator<a> CREATOR = new C0044a();

    /* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0044a implements Parcelable.Creator<a> {
        C0044a() {
        }

        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return a.a(parcel.readInt(), parcel.readInt());
        }

        /* renamed from: a */
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    private a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static a a(int i, int i2) {
        int b = b(i, i2);
        int i3 = i / b;
        int i4 = i2 / b;
        SparseArrayCompat<a> sparseArrayCompat = c.get(i3);
        if (sparseArrayCompat == null) {
            a aVar = new a(i3, i4);
            SparseArrayCompat<a> sparseArrayCompat2 = new SparseArrayCompat<>();
            sparseArrayCompat2.put(i4, aVar);
            c.put(i3, sparseArrayCompat2);
            return aVar;
        }
        a aVar2 = sparseArrayCompat.get(i4);
        if (aVar2 != null) {
            return aVar2;
        }
        a aVar3 = new a(i3, i4);
        sparseArrayCompat.put(i4, aVar3);
        return aVar3;
    }

    public static a a(String str) {
        int indexOf = str.indexOf(58);
        if (indexOf != -1) {
            try {
                return a(Integer.parseInt(str.substring(0, indexOf)), Integer.parseInt(str.substring(indexOf + 1)));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed aspect ratio: " + str, e);
            }
        } else {
            throw new IllegalArgumentException("Malformed aspect ratio: " + str);
        }
    }

    private static int b(int i, int i2) {
        while (true) {
            i = i2;
            int i3 = i;
            if (i == 0) {
                return i3;
            }
            i2 = i3 % i;
        }
    }

    public int a() {
        return this.a;
    }

    /* renamed from: a */
    public int compareTo(@NonNull a aVar) {
        if (equals(aVar)) {
            return 0;
        }
        return c() - aVar.c() > 0.0f ? 1 : -1;
    }

    public boolean a(f fVar) {
        int b = b(fVar.a(), fVar.b());
        return this.a == fVar.a() / b && this.b == fVar.b() / b;
    }

    public int b() {
        return this.b;
    }

    public float c() {
        return this.a / this.b;
    }

    public a d() {
        return a(this.b, this.a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b;
    }

    public int hashCode() {
        int i = this.b;
        int i2 = this.a;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    public String toString() {
        return this.a + ":" + this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
    }
}
