package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator<ColorInfo> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final int f2698b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2699c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2700d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f2701e;

    /* renamed from: f  reason: collision with root package name */
    public int f2702f;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<ColorInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ColorInfo[] newArray(int i2) {
            return new ColorInfo[0];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ColorInfo createFromParcel(Parcel parcel) {
            return new ColorInfo(parcel);
        }
    }

    public ColorInfo(int i2, int i3, int i4, @Nullable byte[] bArr) {
        this.f2698b = i2;
        this.f2699c = i3;
        this.f2700d = i4;
        this.f2701e = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ColorInfo.class != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.f2698b == colorInfo.f2698b && this.f2699c == colorInfo.f2699c && this.f2700d == colorInfo.f2700d && Arrays.equals(this.f2701e, colorInfo.f2701e);
    }

    public int hashCode() {
        if (this.f2702f == 0) {
            this.f2702f = ((((((527 + this.f2698b) * 31) + this.f2699c) * 31) + this.f2700d) * 31) + Arrays.hashCode(this.f2701e);
        }
        return this.f2702f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.f2698b);
        sb.append(", ");
        sb.append(this.f2699c);
        sb.append(", ");
        sb.append(this.f2700d);
        sb.append(", ");
        sb.append(this.f2701e != null);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f2698b);
        parcel.writeInt(this.f2699c);
        parcel.writeInt(this.f2700d);
        i0.a(parcel, this.f2701e != null);
        byte[] bArr = this.f2701e;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    public ColorInfo(Parcel parcel) {
        this.f2698b = parcel.readInt();
        this.f2699c = parcel.readInt();
        this.f2700d = parcel.readInt();
        this.f2701e = i0.a(parcel) ? parcel.createByteArray() : null;
    }
}
