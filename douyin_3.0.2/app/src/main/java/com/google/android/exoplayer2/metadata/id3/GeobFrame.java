package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Arrays;

/* loaded from: classes.dex */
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
    public static final String f15442a = "GEOB";

    /* renamed from: b */
    public final String f15443b;

    /* renamed from: c */
    public final String f15444c;

    /* renamed from: d */
    public final String f15445d;

    /* renamed from: e */
    public final byte[] f15446e;

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super(f15442a);
        this.f15443b = str;
        this.f15444c = str2;
        this.f15445d = str3;
        this.f15446e = bArr;
    }

    GeobFrame(Parcel parcel) {
        super(f15442a);
        this.f15443b = parcel.readString();
        this.f15444c = parcel.readString();
        this.f15445d = parcel.readString();
        this.f15446e = parcel.createByteArray();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return C2493ab.m20370a((Object) this.f15443b, (Object) geobFrame.f15443b) && C2493ab.m20370a((Object) this.f15444c, (Object) geobFrame.f15444c) && C2493ab.m20370a((Object) this.f15445d, (Object) geobFrame.f15445d) && Arrays.equals(this.f15446e, geobFrame.f15446e);
    }

    public int hashCode() {
        String str = this.f15443b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15444c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f15445d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + Arrays.hashCode(this.f15446e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f15447g + ": mimeType=" + this.f15443b + ", filename=" + this.f15444c + ", description=" + this.f15445d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15443b);
        parcel.writeString(this.f15444c);
        parcel.writeString(this.f15445d);
        parcel.writeByteArray(this.f15446e);
    }
}
