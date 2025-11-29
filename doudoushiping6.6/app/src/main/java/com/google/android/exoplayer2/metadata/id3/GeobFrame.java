package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new Parcelable.Creator<GeobFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.GeobFrame.1
        /* renamed from: a */
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        /* renamed from: a */
        public GeobFrame[] newArray(int i) {
            return new GeobFrame[i];
        }
    };

    /* renamed from: a */
    public static final String f19595a = "GEOB";

    /* renamed from: b */
    public final String f19596b;

    /* renamed from: c */
    public final String f19597c;

    /* renamed from: d */
    public final String f19598d;

    /* renamed from: e */
    public final byte[] f19599e;

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super(f19595a);
        this.f19596b = str;
        this.f19597c = str2;
        this.f19598d = str3;
        this.f19599e = bArr;
    }

    GeobFrame(Parcel parcel) {
        super(f19595a);
        this.f19596b = parcel.readString();
        this.f19597c = parcel.readString();
        this.f19598d = parcel.readString();
        this.f19599e = parcel.createByteArray();
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return C6812ad.m47778a((Object) this.f19596b, (Object) geobFrame.f19596b) && C6812ad.m47778a((Object) this.f19597c, (Object) geobFrame.f19597c) && C6812ad.m47778a((Object) this.f19598d, (Object) geobFrame.f19598d) && Arrays.equals(this.f19599e, geobFrame.f19599e);
    }

    public int hashCode() {
        String str = this.f19596b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19597c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f19598d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + Arrays.hashCode(this.f19599e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f19600g + ": mimeType=" + this.f19596b + ", filename=" + this.f19597c + ", description=" + this.f19598d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f19596b);
        parcel.writeString(this.f19597c);
        parcel.writeString(this.f19598d);
        parcel.writeByteArray(this.f19599e);
    }
}
