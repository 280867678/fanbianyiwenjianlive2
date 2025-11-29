package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;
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
    public final int f20543a;

    /* renamed from: b */
    public final int f20544b;

    /* renamed from: c */
    public final int f20545c;

    /* renamed from: d */
    public final byte[] f20546d;

    /* renamed from: e */
    private int f20547e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ColorInfo(int i, int i2, int i3, byte[] bArr) {
        this.f20543a = i;
        this.f20544b = i2;
        this.f20545c = i3;
        this.f20546d = bArr;
    }

    ColorInfo(Parcel parcel) {
        this.f20543a = parcel.readInt();
        this.f20544b = parcel.readInt();
        this.f20545c = parcel.readInt();
        this.f20546d = C2855ab.m22962a(parcel) ? parcel.createByteArray() : null;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.f20543a == colorInfo.f20543a && this.f20544b == colorInfo.f20544b && this.f20545c == colorInfo.f20545c && Arrays.equals(this.f20546d, colorInfo.f20546d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.f20543a);
        sb.append(", ");
        sb.append(this.f20544b);
        sb.append(", ");
        sb.append(this.f20545c);
        sb.append(", ");
        sb.append(this.f20546d != null);
        sb.append(")");
        return sb.toString();
    }

    public int hashCode() {
        if (this.f20547e == 0) {
            this.f20547e = ((((((527 + this.f20543a) * 31) + this.f20544b) * 31) + this.f20545c) * 31) + Arrays.hashCode(this.f20546d);
        }
        return this.f20547e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f20543a);
        parcel.writeInt(this.f20544b);
        parcel.writeInt(this.f20545c);
        C2855ab.m22961a(parcel, this.f20546d != null);
        byte[] bArr = this.f20546d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }
}
