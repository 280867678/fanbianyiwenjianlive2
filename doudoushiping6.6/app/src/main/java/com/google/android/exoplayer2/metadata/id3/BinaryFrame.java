package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import java.util.Arrays;

/* loaded from: classes4.dex */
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
    public final byte[] f19577a;

    public BinaryFrame(String str, byte[] bArr) {
        super(str);
        this.f19577a = bArr;
    }

    BinaryFrame(Parcel parcel) {
        super(parcel.readString());
        this.f19577a = parcel.createByteArray();
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BinaryFrame binaryFrame = (BinaryFrame) obj;
        return this.f19600g.equals(binaryFrame.f19600g) && Arrays.equals(this.f19577a, binaryFrame.f19577a);
    }

    public int hashCode() {
        return ((527 + this.f19600g.hashCode()) * 31) + Arrays.hashCode(this.f19577a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19600g);
        parcel.writeByteArray(this.f19577a);
    }
}
