package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new Parcelable.Creator<ApicFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.ApicFrame.1
        /* renamed from: a */
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        /* renamed from: a */
        public ApicFrame[] newArray(int i) {
            return new ApicFrame[i];
        }
    };

    /* renamed from: a */
    public static final String f15419a = "APIC";

    /* renamed from: b */
    public final String f15420b;

    /* renamed from: c */
    public final String f15421c;

    /* renamed from: d */
    public final int f15422d;

    /* renamed from: e */
    public final byte[] f15423e;

    public ApicFrame(String str, String str2, int i, byte[] bArr) {
        super(f15419a);
        this.f15420b = str;
        this.f15421c = str2;
        this.f15422d = i;
        this.f15423e = bArr;
    }

    ApicFrame(Parcel parcel) {
        super(f15419a);
        this.f15420b = parcel.readString();
        this.f15421c = parcel.readString();
        this.f15422d = parcel.readInt();
        this.f15423e = parcel.createByteArray();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f15422d == apicFrame.f15422d && C2493ab.m20370a((Object) this.f15420b, (Object) apicFrame.f15420b) && C2493ab.m20370a((Object) this.f15421c, (Object) apicFrame.f15421c) && Arrays.equals(this.f15423e, apicFrame.f15423e);
    }

    public int hashCode() {
        int i = (527 + this.f15422d) * 31;
        String str = this.f15420b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15421c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return ((hashCode + i2) * 31) + Arrays.hashCode(this.f15423e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f15447g + ": mimeType=" + this.f15420b + ", description=" + this.f15421c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15420b);
        parcel.writeString(this.f15421c);
        parcel.writeInt(this.f15422d);
        parcel.writeByteArray(this.f15423e);
    }
}
