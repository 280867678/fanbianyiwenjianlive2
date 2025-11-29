package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;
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
    public static final String f17468a = "GEOB";

    /* renamed from: b */
    public final String f17469b;

    /* renamed from: c */
    public final String f17470c;

    /* renamed from: d */
    public final String f17471d;

    /* renamed from: e */
    public final byte[] f17472e;

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super(f17468a);
        this.f17469b = str;
        this.f17470c = str2;
        this.f17471d = str3;
        this.f17472e = bArr;
    }

    GeobFrame(Parcel parcel) {
        super(f17468a);
        this.f17469b = parcel.readString();
        this.f17470c = parcel.readString();
        this.f17471d = parcel.readString();
        this.f17472e = parcel.createByteArray();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return C2855ab.m22955a((Object) this.f17469b, (Object) geobFrame.f17469b) && C2855ab.m22955a((Object) this.f17470c, (Object) geobFrame.f17470c) && C2855ab.m22955a((Object) this.f17471d, (Object) geobFrame.f17471d) && Arrays.equals(this.f17472e, geobFrame.f17472e);
    }

    public int hashCode() {
        String str = this.f17469b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17470c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f17471d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + Arrays.hashCode(this.f17472e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f17473g + ": mimeType=" + this.f17469b + ", filename=" + this.f17470c + ", description=" + this.f17471d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17469b);
        parcel.writeString(this.f17470c);
        parcel.writeString(this.f17471d);
        parcel.writeByteArray(this.f17472e);
    }
}
