package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new Parcelable.Creator<GeobFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.GeobFrame.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GeobFrame[] newArray(int i) {
            return new GeobFrame[i];
        }
    };

    /* renamed from: b */
    public final String f16263b;

    /* renamed from: c */
    public final String f16264c;

    /* renamed from: d */
    public final String f16265d;

    /* renamed from: e */
    public final byte[] f16266e;

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f16263b = str;
        this.f16264c = str2;
        this.f16265d = str3;
        this.f16266e = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return Util.m25334a((Object) this.f16263b, (Object) geobFrame.f16263b) && Util.m25334a((Object) this.f16264c, (Object) geobFrame.f16264c) && Util.m25334a((Object) this.f16265d, (Object) geobFrame.f16265d) && Arrays.equals(this.f16266e, geobFrame.f16266e);
    }

    public int hashCode() {
        String str = this.f16263b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16264c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f16265d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + Arrays.hashCode(this.f16266e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.f16272a;
        String str2 = this.f16263b;
        String str3 = this.f16264c;
        String str4 = this.f16265d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", filename=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16263b);
        parcel.writeString(this.f16264c);
        parcel.writeString(this.f16265d);
        parcel.writeByteArray(this.f16266e);
    }

    public GeobFrame(Parcel parcel) {
        super("GEOB");
        String readString = parcel.readString();
        Util.m25335a(readString);
        this.f16263b = readString;
        String readString2 = parcel.readString();
        Util.m25335a(readString2);
        this.f16264c = readString2;
        String readString3 = parcel.readString();
        Util.m25335a(readString3);
        this.f16265d = readString3;
        byte[] createByteArray = parcel.createByteArray();
        Util.m25335a(createByteArray);
        this.f16266e = createByteArray;
    }
}
