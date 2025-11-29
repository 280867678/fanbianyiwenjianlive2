package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;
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
    public static final String f17478a = "PRIV";

    /* renamed from: b */
    public final String f17479b;

    /* renamed from: c */
    public final byte[] f17480c;

    public PrivFrame(String str, byte[] bArr) {
        super(f17478a);
        this.f17479b = str;
        this.f17480c = bArr;
    }

    PrivFrame(Parcel parcel) {
        super(f17478a);
        this.f17479b = parcel.readString();
        this.f17480c = parcel.createByteArray();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PrivFrame privFrame = (PrivFrame) obj;
        return C2855ab.m22955a((Object) this.f17479b, (Object) privFrame.f17479b) && Arrays.equals(this.f17480c, privFrame.f17480c);
    }

    public int hashCode() {
        String str = this.f17479b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f17480c);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f17473g + ": owner=" + this.f17479b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17479b);
        parcel.writeByteArray(this.f17480c);
    }
}
