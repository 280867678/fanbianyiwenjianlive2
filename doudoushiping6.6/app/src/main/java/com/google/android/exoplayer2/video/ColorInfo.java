package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* loaded from: classes4.dex */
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
    public final int f22671a;

    /* renamed from: b */
    public final int f22672b;

    /* renamed from: c */
    public final int f22673c;

    /* renamed from: d */
    public final byte[] f22674d;

    /* renamed from: e */
    private int f22675e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ColorInfo(int i, int i2, int i3, byte[] bArr) {
        this.f22671a = i;
        this.f22672b = i2;
        this.f22673c = i3;
        this.f22674d = bArr;
    }

    ColorInfo(Parcel parcel) {
        this.f22671a = parcel.readInt();
        this.f22672b = parcel.readInt();
        this.f22673c = parcel.readInt();
        this.f22674d = C6812ad.m47785a(parcel) ? parcel.createByteArray() : null;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.f22671a == colorInfo.f22671a && this.f22672b == colorInfo.f22672b && this.f22673c == colorInfo.f22673c && Arrays.equals(this.f22674d, colorInfo.f22674d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.f22671a);
        sb.append(", ");
        sb.append(this.f22672b);
        sb.append(", ");
        sb.append(this.f22673c);
        sb.append(", ");
        sb.append(this.f22674d != null);
        sb.append(")");
        return sb.toString();
    }

    public int hashCode() {
        if (this.f22675e == 0) {
            this.f22675e = ((((((527 + this.f22671a) * 31) + this.f22672b) * 31) + this.f22673c) * 31) + Arrays.hashCode(this.f22674d);
        }
        return this.f22675e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f22671a);
        parcel.writeInt(this.f22672b);
        parcel.writeInt(this.f22673c);
        C6812ad.m47784a(parcel, this.f22674d != null);
        byte[] bArr = this.f22674d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }
}
