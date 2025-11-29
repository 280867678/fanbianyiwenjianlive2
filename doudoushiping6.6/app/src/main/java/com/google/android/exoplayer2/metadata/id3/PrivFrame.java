package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* loaded from: classes4.dex */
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
    public static final String f19605a = "PRIV";

    /* renamed from: b */
    public final String f19606b;

    /* renamed from: c */
    public final byte[] f19607c;

    public PrivFrame(String str, byte[] bArr) {
        super(f19605a);
        this.f19606b = str;
        this.f19607c = bArr;
    }

    PrivFrame(Parcel parcel) {
        super(f19605a);
        this.f19606b = parcel.readString();
        this.f19607c = parcel.createByteArray();
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PrivFrame privFrame = (PrivFrame) obj;
        return C6812ad.m47778a((Object) this.f19606b, (Object) privFrame.f19606b) && Arrays.equals(this.f19607c, privFrame.f19607c);
    }

    public int hashCode() {
        String str = this.f19606b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f19607c);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f19600g + ": owner=" + this.f19606b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19606b);
        parcel.writeByteArray(this.f19607c);
    }
}
