package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new Parcelable.Creator<PrivFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.PrivFrame.1
        /* renamed from: a */
        public PrivFrame createFromParcel(Parcel parcel) {
            return new PrivFrame(parcel);
        }

        /* renamed from: a */
        public PrivFrame[] newArray(int i) {
            return new PrivFrame[i];
        }
    };

    /* renamed from: a */
    public static final String f15452a = "PRIV";

    /* renamed from: b */
    public final String f15453b;

    /* renamed from: c */
    public final byte[] f15454c;

    public PrivFrame(String str, byte[] bArr) {
        super(f15452a);
        this.f15453b = str;
        this.f15454c = bArr;
    }

    PrivFrame(Parcel parcel) {
        super(f15452a);
        this.f15453b = parcel.readString();
        this.f15454c = parcel.createByteArray();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PrivFrame privFrame = (PrivFrame) obj;
        return C2493ab.m20370a((Object) this.f15453b, (Object) privFrame.f15453b) && Arrays.equals(this.f15454c, privFrame.f15454c);
    }

    public int hashCode() {
        String str = this.f15453b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f15454c);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f15447g + ": owner=" + this.f15453b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15453b);
        parcel.writeByteArray(this.f15454c);
    }
}
