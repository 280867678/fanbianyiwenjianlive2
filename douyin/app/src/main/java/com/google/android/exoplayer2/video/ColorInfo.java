package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.b0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator<ColorInfo> CREATOR = new a();
    public final int o0;
    public final int p0;
    public final int q0;
    public final byte[] r0;
    private int s0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<ColorInfo> {
        a() {
        }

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

    public ColorInfo(int i, int i2, int i3, byte[] bArr) {
        this.o0 = i;
        this.p0 = i2;
        this.q0 = i3;
        this.r0 = bArr;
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
        return this.o0 == colorInfo.o0 && this.p0 == colorInfo.p0 && this.q0 == colorInfo.q0 && Arrays.equals(this.r0, colorInfo.r0);
    }

    public int hashCode() {
        if (this.s0 == 0) {
            this.s0 = ((((((527 + this.o0) * 31) + this.p0) * 31) + this.q0) * 31) + Arrays.hashCode(this.r0);
        }
        return this.s0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.o0);
        sb.append(", ");
        sb.append(this.p0);
        sb.append(", ");
        sb.append(this.q0);
        sb.append(", ");
        sb.append(this.r0 != null);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0);
        parcel.writeInt(this.p0);
        parcel.writeInt(this.q0);
        b0.a(parcel, this.r0 != null);
        byte[] bArr = this.r0;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    ColorInfo(Parcel parcel) {
        this.o0 = parcel.readInt();
        this.p0 = parcel.readInt();
        this.q0 = parcel.readInt();
        this.r0 = b0.a(parcel) ? parcel.createByteArray() : null;
    }
}
