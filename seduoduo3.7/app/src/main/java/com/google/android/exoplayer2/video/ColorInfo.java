package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator<ColorInfo> CREATOR = new Parcelable.Creator<ColorInfo>() { // from class: com.google.android.exoplayer2.video.ColorInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ColorInfo createFromParcel(Parcel parcel) {
            return new ColorInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ColorInfo[] newArray(int i) {
            return new ColorInfo[i];
        }
    };

    /* renamed from: a */
    public final int f19598a;

    /* renamed from: b */
    public final int f19599b;

    /* renamed from: c */
    public final int f19600c;
    @Nullable

    /* renamed from: d */
    public final byte[] f19601d;

    /* renamed from: e */
    public int f19602e;

    public ColorInfo(int i, int i2, int i3, @Nullable byte[] bArr) {
        this.f19598a = i;
        this.f19599b = i2;
        this.f19600c = i3;
        this.f19601d = bArr;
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
        return this.f19598a == colorInfo.f19598a && this.f19599b == colorInfo.f19599b && this.f19600c == colorInfo.f19600c && Arrays.equals(this.f19601d, colorInfo.f19601d);
    }

    public int hashCode() {
        if (this.f19602e == 0) {
            this.f19602e = ((((((527 + this.f19598a) * 31) + this.f19599b) * 31) + this.f19600c) * 31) + Arrays.hashCode(this.f19601d);
        }
        return this.f19602e;
    }

    public String toString() {
        int i = this.f19598a;
        int i2 = this.f19599b;
        int i3 = this.f19600c;
        boolean z = this.f19601d != null;
        StringBuilder sb = new StringBuilder(55);
        sb.append("ColorInfo(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f19598a);
        parcel.writeInt(this.f19599b);
        parcel.writeInt(this.f19600c);
        Util.m25344a(parcel, this.f19601d != null);
        byte[] bArr = this.f19601d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    public ColorInfo(Parcel parcel) {
        this.f19598a = parcel.readInt();
        this.f19599b = parcel.readInt();
        this.f19600c = parcel.readInt();
        this.f19601d = Util.m25345a(parcel) ? parcel.createByteArray() : null;
    }
}
