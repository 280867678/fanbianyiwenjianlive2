package com.gen.p172mh.webapp_extensions.views.camera.smartCamera;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.util.SparseArrayCompat;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatio */
/* loaded from: classes4.dex */
public class AspectRatio implements Parcelable, Comparable<AspectRatio> {

    /* renamed from: b */
    private final int f16100b;

    /* renamed from: c */
    private final int f16101c;

    /* renamed from: a */
    private static final SparseArrayCompat<SparseArrayCompat<AspectRatio>> f16099a = new SparseArrayCompat<>(16);
    public static final Parcelable.Creator<AspectRatio> CREATOR = new Parcelable.Creator<AspectRatio>() { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatio.1
        /* renamed from: a */
        public AspectRatio createFromParcel(Parcel parcel) {
            return AspectRatio.m51978a(parcel.readInt(), parcel.readInt());
        }

        /* renamed from: a */
        public AspectRatio[] newArray(int i) {
            return new AspectRatio[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public static AspectRatio m51978a(int i, int i2) {
        int b = m51973b(i, i2);
        int i3 = i / b;
        int i4 = i2 / b;
        SparseArrayCompat<AspectRatio> sparseArrayCompat = f16099a.get(i3);
        if (sparseArrayCompat == null) {
            AspectRatio aspectRatio = new AspectRatio(i3, i4);
            SparseArrayCompat<AspectRatio> sparseArrayCompat2 = new SparseArrayCompat<>();
            sparseArrayCompat2.put(i4, aspectRatio);
            f16099a.put(i3, sparseArrayCompat2);
            return aspectRatio;
        }
        AspectRatio aspectRatio2 = sparseArrayCompat.get(i4);
        if (aspectRatio2 != null) {
            return aspectRatio2;
        }
        AspectRatio aspectRatio3 = new AspectRatio(i3, i4);
        sparseArrayCompat.put(i4, aspectRatio3);
        return aspectRatio3;
    }

    /* renamed from: a */
    public static AspectRatio m51975a(String str) {
        int indexOf = str.indexOf(58);
        if (indexOf != -1) {
            try {
                return m51978a(Integer.parseInt(str.substring(0, indexOf)), Integer.parseInt(str.substring(indexOf + 1)));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed aspect ratio: " + str, e);
            }
        } else {
            throw new IllegalArgumentException("Malformed aspect ratio: " + str);
        }
    }

    private AspectRatio(int i, int i2) {
        this.f16100b = i;
        this.f16101c = i2;
    }

    /* renamed from: a */
    public int m51979a() {
        return this.f16100b;
    }

    /* renamed from: b */
    public int m51974b() {
        return this.f16101c;
    }

    /* renamed from: a */
    public boolean m51976a(C5555e eVar) {
        int b = m51973b(eVar.m51896a(), eVar.m51894b());
        return this.f16100b == eVar.m51896a() / b && this.f16101c == eVar.m51894b() / b;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AspectRatio)) {
            return false;
        }
        AspectRatio aspectRatio = (AspectRatio) obj;
        return this.f16100b == aspectRatio.f16100b && this.f16101c == aspectRatio.f16101c;
    }

    public String toString() {
        return this.f16100b + C16737c.f52579I + this.f16101c;
    }

    /* renamed from: c */
    public float m51972c() {
        return this.f16100b / this.f16101c;
    }

    public int hashCode() {
        int i = this.f16101c;
        int i2 = this.f16100b;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    /* renamed from: a */
    public int compareTo(@AbstractC0208af AspectRatio aspectRatio) {
        if (equals(aspectRatio)) {
            return 0;
        }
        return m51972c() - aspectRatio.m51972c() > 0.0f ? 1 : -1;
    }

    /* renamed from: d */
    public AspectRatio m51971d() {
        return m51978a(this.f16101c, this.f16100b);
    }

    /* renamed from: b */
    private static int m51973b(int i, int i2) {
        while (true) {
            int i3 = i2;
            int i4 = i;
            i = i3;
            if (i == 0) {
                return i4;
            }
            i2 = i4 % i;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16100b);
        parcel.writeInt(this.f16101c);
    }
}
