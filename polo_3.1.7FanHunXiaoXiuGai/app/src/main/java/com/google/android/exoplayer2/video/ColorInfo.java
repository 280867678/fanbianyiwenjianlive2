package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator<ColorInfo> CREATOR = new C1519a();

    /* renamed from: b */
    public final int f3814b;

    /* renamed from: c */
    public final int f3815c;

    /* renamed from: d */
    public final int f3816d;
    @Nullable

    /* renamed from: e */
    public final byte[] f3817e;

    /* renamed from: f */
    public int f3818f;

    /* renamed from: com.google.android.exoplayer2.video.ColorInfo$a */
    /* loaded from: classes.dex */
    public static class C1519a implements Parcelable.Creator<ColorInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ColorInfo[] newArray(int i) {
            return new ColorInfo[0];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ColorInfo createFromParcel(Parcel parcel) {
            return new ColorInfo(parcel);
        }
    }

    public ColorInfo(int i, int i2, int i3, @Nullable byte[] bArr) {
        this.f3814b = i;
        this.f3815c = i2;
        this.f3816d = i3;
        this.f3817e = bArr;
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
        return this.f3814b == colorInfo.f3814b && this.f3815c == colorInfo.f3815c && this.f3816d == colorInfo.f3816d && Arrays.equals(this.f3817e, colorInfo.f3817e);
    }

    public int hashCode() {
        if (this.f3818f == 0) {
            this.f3818f = ((((((527 + this.f3814b) * 31) + this.f3815c) * 31) + this.f3816d) * 31) + Arrays.hashCode(this.f3817e);
        }
        return this.f3818f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.f3814b);
        sb.append(", ");
        sb.append(this.f3815c);
        sb.append(", ");
        sb.append(this.f3816d);
        sb.append(", ");
        sb.append(this.f3817e != null);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3814b);
        parcel.writeInt(this.f3815c);
        parcel.writeInt(this.f3816d);
        C4643i0.m6269a(parcel, this.f3817e != null);
        byte[] bArr = this.f3817e;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    public ColorInfo(Parcel parcel) {
        this.f3814b = parcel.readInt();
        this.f3815c = parcel.readInt();
        this.f3816d = parcel.readInt();
        this.f3817e = C4643i0.m6270a(parcel) ? parcel.createByteArray() : null;
    }
}
