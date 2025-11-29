package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* loaded from: classes4.dex */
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
    public static final String f19572a = "APIC";

    /* renamed from: b */
    public final String f19573b;

    /* renamed from: c */
    public final String f19574c;

    /* renamed from: d */
    public final int f19575d;

    /* renamed from: e */
    public final byte[] f19576e;

    public ApicFrame(String str, String str2, int i, byte[] bArr) {
        super(f19572a);
        this.f19573b = str;
        this.f19574c = str2;
        this.f19575d = i;
        this.f19576e = bArr;
    }

    ApicFrame(Parcel parcel) {
        super(f19572a);
        this.f19573b = parcel.readString();
        this.f19574c = parcel.readString();
        this.f19575d = parcel.readInt();
        this.f19576e = parcel.createByteArray();
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f19575d == apicFrame.f19575d && C6812ad.m47778a((Object) this.f19573b, (Object) apicFrame.f19573b) && C6812ad.m47778a((Object) this.f19574c, (Object) apicFrame.f19574c) && Arrays.equals(this.f19576e, apicFrame.f19576e);
    }

    public int hashCode() {
        int i = (527 + this.f19575d) * 31;
        String str = this.f19573b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19574c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return ((hashCode + i2) * 31) + Arrays.hashCode(this.f19576e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f19600g + ": mimeType=" + this.f19573b + ", description=" + this.f19574c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19573b);
        parcel.writeString(this.f19574c);
        parcel.writeInt(this.f19575d);
        parcel.writeByteArray(this.f19576e);
    }
}
