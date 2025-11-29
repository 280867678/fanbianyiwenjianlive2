package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = new Parcelable.Creator<BinaryFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.BinaryFrame.1
        /* renamed from: a */
        public BinaryFrame createFromParcel(Parcel parcel) {
            return new BinaryFrame(parcel);
        }

        /* renamed from: a */
        public BinaryFrame[] newArray(int i) {
            return new BinaryFrame[i];
        }
    };

    /* renamed from: a */
    public final byte[] f15424a;

    public BinaryFrame(String str, byte[] bArr) {
        super(str);
        this.f15424a = bArr;
    }

    BinaryFrame(Parcel parcel) {
        super(parcel.readString());
        this.f15424a = parcel.createByteArray();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BinaryFrame binaryFrame = (BinaryFrame) obj;
        return this.f15447g.equals(binaryFrame.f15447g) && Arrays.equals(this.f15424a, binaryFrame.f15424a);
    }

    public int hashCode() {
        return ((527 + this.f15447g.hashCode()) * 31) + Arrays.hashCode(this.f15424a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15447g);
        parcel.writeByteArray(this.f15424a);
    }
}
