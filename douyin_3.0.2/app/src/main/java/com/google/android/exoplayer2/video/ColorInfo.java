package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator<ColorInfo> CREATOR = new Parcelable.Creator<ColorInfo>() { // from class: com.google.android.exoplayer2.video.ColorInfo.1
        /* renamed from: a */
        public ColorInfo createFromParcel(Parcel parcel) {
            return new ColorInfo(parcel);
        }

        /* renamed from: a */
        public ColorInfo[] newArray(int i) {
            return new ColorInfo[0];
        }
    };

    /* renamed from: a */
    public final int f18517a;

    /* renamed from: b */
    public final int f18518b;

    /* renamed from: c */
    public final int f18519c;

    /* renamed from: d */
    public final byte[] f18520d;

    /* renamed from: e */
    private int f18521e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ColorInfo(int i, int i2, int i3, byte[] bArr) {
        this.f18517a = i;
        this.f18518b = i2;
        this.f18519c = i3;
        this.f18520d = bArr;
    }

    ColorInfo(Parcel parcel) {
        this.f18517a = parcel.readInt();
        this.f18518b = parcel.readInt();
        this.f18519c = parcel.readInt();
        this.f18520d = C2493ab.m20377a(parcel) ? parcel.createByteArray() : null;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.f18517a == colorInfo.f18517a && this.f18518b == colorInfo.f18518b && this.f18519c == colorInfo.f18519c && Arrays.equals(this.f18520d, colorInfo.f18520d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.f18517a);
        sb.append(", ");
        sb.append(this.f18518b);
        sb.append(", ");
        sb.append(this.f18519c);
        sb.append(", ");
        sb.append(this.f18520d != null);
        sb.append(")");
        return sb.toString();
    }

    public int hashCode() {
        if (this.f18521e == 0) {
            this.f18521e = ((((((527 + this.f18517a) * 31) + this.f18518b) * 31) + this.f18519c) * 31) + Arrays.hashCode(this.f18520d);
        }
        return this.f18521e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f18517a);
        parcel.writeInt(this.f18518b);
        parcel.writeInt(this.f18519c);
        C2493ab.m20376a(parcel, this.f18520d != null);
        byte[] bArr = this.f18520d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }
}
