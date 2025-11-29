package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;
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
    public static final String f17445a = "APIC";

    /* renamed from: b */
    public final String f17446b;

    /* renamed from: c */
    public final String f17447c;

    /* renamed from: d */
    public final int f17448d;

    /* renamed from: e */
    public final byte[] f17449e;

    public ApicFrame(String str, String str2, int i, byte[] bArr) {
        super(f17445a);
        this.f17446b = str;
        this.f17447c = str2;
        this.f17448d = i;
        this.f17449e = bArr;
    }

    ApicFrame(Parcel parcel) {
        super(f17445a);
        this.f17446b = parcel.readString();
        this.f17447c = parcel.readString();
        this.f17448d = parcel.readInt();
        this.f17449e = parcel.createByteArray();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f17448d == apicFrame.f17448d && C2855ab.m22955a((Object) this.f17446b, (Object) apicFrame.f17446b) && C2855ab.m22955a((Object) this.f17447c, (Object) apicFrame.f17447c) && Arrays.equals(this.f17449e, apicFrame.f17449e);
    }

    public int hashCode() {
        int i = (527 + this.f17448d) * 31;
        String str = this.f17446b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17447c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return ((hashCode + i2) * 31) + Arrays.hashCode(this.f17449e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f17473g + ": mimeType=" + this.f17446b + ", description=" + this.f17447c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17446b);
        parcel.writeString(this.f17447c);
        parcel.writeInt(this.f17448d);
        parcel.writeByteArray(this.f17449e);
    }
}
