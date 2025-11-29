package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.video.ColorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = new a();
    public static final int P0 = -1;
    public static final long Q0 = Long.MAX_VALUE;
    public final float A0;
    public final int B0;
    public final float C0;
    public final int D0;
    @Nullable
    public final byte[] E0;
    @Nullable
    public final ColorInfo F0;
    public final int G0;
    public final int H0;
    public final int I0;
    public final int J0;
    public final int K0;
    public final int L0;
    @Nullable
    public final String M0;
    public final int N0;
    private int O0;
    @Nullable
    public final String o0;
    public final int p0;
    @Nullable
    public final String q0;
    @Nullable
    public final Metadata r0;
    @Nullable
    public final String s0;
    @Nullable
    public final String t0;
    public final int u0;
    public final List<byte[]> v0;
    @Nullable
    public final DrmInitData w0;
    public final long x0;
    public final int y0;
    public final int z0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<Format> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Format createFromParcel(Parcel parcel) {
            return new Format(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Format[] newArray(int i) {
            return new Format[i];
        }
    }

    Format(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, int i4, float f, int i5, float f2, @Nullable byte[] bArr, int i6, @Nullable ColorInfo colorInfo, int i7, int i8, int i9, int i10, int i11, int i12, @Nullable String str5, int i13, long j, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, @Nullable Metadata metadata) {
        this.o0 = str;
        this.s0 = str2;
        this.t0 = str3;
        this.q0 = str4;
        this.p0 = i;
        this.u0 = i2;
        this.y0 = i3;
        this.z0 = i4;
        this.A0 = f;
        int i14 = 0;
        int i15 = i5;
        this.B0 = i15 == -1 ? 0 : i15;
        this.C0 = f2 == -1.0f ? 1.0f : f2;
        this.E0 = bArr;
        this.D0 = i6;
        this.F0 = colorInfo;
        this.G0 = i7;
        this.H0 = i8;
        this.I0 = i9;
        int i16 = i10;
        this.J0 = i16 == -1 ? 0 : i16;
        this.K0 = i11 != -1 ? i11 : i14;
        this.L0 = i12;
        this.M0 = str5;
        this.N0 = i13;
        this.x0 = j;
        this.v0 = list == null ? Collections.emptyList() : list;
        this.w0 = drmInitData;
        this.r0 = metadata;
    }

    public static Format a(@Nullable String str, @Nullable String str2, String str3, String str4, int i, int i2, int i3, float f, List<byte[]> list, int i4) {
        return new Format(str, str2, str3, str4, i, -1, i2, i3, f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i4, null, -1, Long.MAX_VALUE, list, null, null);
    }

    public static Format b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return a(str, str2, str3, str4, i, i2, str5, -1);
    }

    public static String c(Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.o0);
        sb.append(", mimeType=");
        sb.append(format.t0);
        if (format.p0 != -1) {
            sb.append(", bitrate=");
            sb.append(format.p0);
        }
        if (!(format.y0 == -1 || format.z0 == -1)) {
            sb.append(", res=");
            sb.append(format.y0);
            sb.append("x");
            sb.append(format.z0);
        }
        if (format.A0 != -1.0f) {
            sb.append(", fps=");
            sb.append(format.A0);
        }
        if (format.G0 != -1) {
            sb.append(", channels=");
            sb.append(format.G0);
        }
        if (format.H0 != -1) {
            sb.append(", sample_rate=");
            sb.append(format.H0);
        }
        if (format.M0 != null) {
            sb.append(", language=");
            sb.append(format.M0);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Format.class != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        return this.p0 == format.p0 && this.u0 == format.u0 && this.y0 == format.y0 && this.z0 == format.z0 && this.A0 == format.A0 && this.B0 == format.B0 && this.C0 == format.C0 && this.D0 == format.D0 && this.G0 == format.G0 && this.H0 == format.H0 && this.I0 == format.I0 && this.J0 == format.J0 && this.K0 == format.K0 && this.x0 == format.x0 && this.L0 == format.L0 && b0.a((Object) this.o0, (Object) format.o0) && b0.a((Object) this.M0, (Object) format.M0) && this.N0 == format.N0 && b0.a((Object) this.s0, (Object) format.s0) && b0.a((Object) this.t0, (Object) format.t0) && b0.a((Object) this.q0, (Object) format.q0) && b0.a(this.w0, format.w0) && b0.a(this.r0, format.r0) && b0.a(this.F0, format.F0) && Arrays.equals(this.E0, format.E0) && b(format);
    }

    public int hashCode() {
        if (this.O0 == 0) {
            String str = this.o0;
            int i = 0;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.s0;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.t0;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.q0;
            int hashCode4 = (((((((((((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.p0) * 31) + this.y0) * 31) + this.z0) * 31) + this.G0) * 31) + this.H0) * 31;
            String str5 = this.M0;
            int hashCode5 = (((hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.N0) * 31;
            DrmInitData drmInitData = this.w0;
            int hashCode6 = (hashCode5 + (drmInitData == null ? 0 : drmInitData.hashCode())) * 31;
            Metadata metadata = this.r0;
            if (metadata != null) {
                i = metadata.hashCode();
            }
            this.O0 = hashCode6 + i;
        }
        return this.O0;
    }

    public String toString() {
        return "Format(" + this.o0 + ", " + this.s0 + ", " + this.t0 + ", " + this.p0 + ", " + this.M0 + ", [" + this.y0 + ", " + this.z0 + ", " + this.A0 + "], [" + this.G0 + ", " + this.H0 + "])";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0);
        parcel.writeString(this.s0);
        parcel.writeString(this.t0);
        parcel.writeString(this.q0);
        parcel.writeInt(this.p0);
        parcel.writeInt(this.u0);
        parcel.writeInt(this.y0);
        parcel.writeInt(this.z0);
        parcel.writeFloat(this.A0);
        parcel.writeInt(this.B0);
        parcel.writeFloat(this.C0);
        b0.a(parcel, this.E0 != null);
        byte[] bArr = this.E0;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.D0);
        parcel.writeParcelable(this.F0, i);
        parcel.writeInt(this.G0);
        parcel.writeInt(this.H0);
        parcel.writeInt(this.I0);
        parcel.writeInt(this.J0);
        parcel.writeInt(this.K0);
        parcel.writeInt(this.L0);
        parcel.writeString(this.M0);
        parcel.writeInt(this.N0);
        parcel.writeLong(this.x0);
        int size = this.v0.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.v0.get(i2));
        }
        parcel.writeParcelable(this.w0, 0);
        parcel.writeParcelable(this.r0, 0);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, @Nullable DrmInitData drmInitData) {
        return a(str, str2, str3, i, i2, i3, i4, f, list, -1, -1.0f, drmInitData);
    }

    public Format b(int i) {
        return new Format(this.o0, this.s0, this.t0, this.q0, this.p0, this.u0, this.y0, this.z0, this.A0, i, this.C0, this.E0, this.D0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, this.L0, this.M0, this.N0, this.x0, this.v0, this.w0, this.r0);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, @Nullable DrmInitData drmInitData) {
        return a(str, str2, str3, i, i2, i3, i4, f, list, i5, f2, (byte[]) null, -1, (ColorInfo) null, drmInitData);
    }

    public boolean b(Format format) {
        if (this.v0.size() != format.v0.size()) {
            return false;
        }
        for (int i = 0; i < this.v0.size(); i++) {
            if (!Arrays.equals(this.v0.get(i), format.v0.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, byte[] bArr, int i6, @Nullable ColorInfo colorInfo, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, i2, i3, i4, f, i5, f2, bArr, i6, colorInfo, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, List<byte[]> list, int i4, @Nullable String str5) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i2, i3, -1, -1, -1, i4, str5, -1, Long.MAX_VALUE, list, null, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, List<byte[]> list, @Nullable DrmInitData drmInitData, int i5, @Nullable String str4) {
        return a(str, str2, str3, i, i2, i3, i4, -1, list, drmInitData, i5, str4);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, List<byte[]> list, @Nullable DrmInitData drmInitData, int i6, @Nullable String str4) {
        return a(str, str2, str3, i, i2, i3, i4, i5, -1, -1, list, drmInitData, i6, str4, (Metadata) null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, List<byte[]> list, @Nullable DrmInitData drmInitData, int i8, @Nullable String str4, @Nullable Metadata metadata) {
        return new Format(str, null, str2, str3, i, i2, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i3, i4, i5, i6, i7, i8, str4, -1, Long.MAX_VALUE, list, drmInitData, metadata);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5, int i3) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, i3, Long.MAX_VALUE, null, null, null);
    }

    public static Format a(@Nullable String str, String str2, int i, @Nullable String str3) {
        return a(str, str2, i, str3, (DrmInitData) null);
    }

    public static Format a(@Nullable String str, String str2, int i, @Nullable String str3, @Nullable DrmInitData drmInitData) {
        return a(str, str2, (String) null, -1, i, str3, -1, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable DrmInitData drmInitData) {
        return a(str, str2, str3, i, i2, str4, i3, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, @Nullable DrmInitData drmInitData, long j) {
        return a(str, str2, str3, i, i2, str4, -1, drmInitData, j, Collections.emptyList());
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable DrmInitData drmInitData, long j, List<byte[]> list) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, i3, j, list, drmInitData, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, List<byte[]> list, @Nullable String str4, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, -1, Long.MAX_VALUE, null, null, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, long j) {
        return new Format(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, j, null, null, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, drmInitData, null);
    }

    public Format a(int i) {
        return new Format(this.o0, this.s0, this.t0, this.q0, this.p0, i, this.y0, this.z0, this.A0, this.B0, this.C0, this.E0, this.D0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, this.L0, this.M0, this.N0, this.x0, this.v0, this.w0, this.r0);
    }

    public Format a(long j) {
        return new Format(this.o0, this.s0, this.t0, this.q0, this.p0, this.u0, this.y0, this.z0, this.A0, this.B0, this.C0, this.E0, this.D0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, this.L0, this.M0, this.N0, j, this.v0, this.w0, this.r0);
    }

    public Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, @Nullable String str4) {
        return new Format(str, this.s0, str2, str3, i, this.u0, i2, i3, this.A0, this.B0, this.C0, this.E0, this.D0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, i4, str4, this.N0, this.x0, this.v0, this.w0, this.r0);
    }

    public Format a(Format format) {
        if (this == format) {
            return this;
        }
        String str = format.o0;
        String str2 = this.q0;
        if (str2 == null) {
            str2 = format.q0;
        }
        int i = this.p0;
        if (i == -1) {
            i = format.p0;
        }
        float f = this.A0;
        if (f == -1.0f) {
            f = format.A0;
        }
        int i2 = this.L0 | format.L0;
        String str3 = this.M0;
        if (str3 == null) {
            str3 = format.M0;
        }
        return new Format(str, this.s0, this.t0, str2, i, this.u0, this.y0, this.z0, f, this.B0, this.C0, this.E0, this.D0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, i2, str3, this.N0, this.x0, this.v0, DrmInitData.a(format.w0, this.w0), this.r0);
    }

    Format(Parcel parcel) {
        this.o0 = parcel.readString();
        this.s0 = parcel.readString();
        this.t0 = parcel.readString();
        this.q0 = parcel.readString();
        this.p0 = parcel.readInt();
        this.u0 = parcel.readInt();
        this.y0 = parcel.readInt();
        this.z0 = parcel.readInt();
        this.A0 = parcel.readFloat();
        this.B0 = parcel.readInt();
        this.C0 = parcel.readFloat();
        this.E0 = b0.a(parcel) ? parcel.createByteArray() : null;
        this.D0 = parcel.readInt();
        this.F0 = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.G0 = parcel.readInt();
        this.H0 = parcel.readInt();
        this.I0 = parcel.readInt();
        this.J0 = parcel.readInt();
        this.K0 = parcel.readInt();
        this.L0 = parcel.readInt();
        this.M0 = parcel.readString();
        this.N0 = parcel.readInt();
        this.x0 = parcel.readLong();
        int readInt = parcel.readInt();
        this.v0 = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            this.v0.add(parcel.createByteArray());
        }
        this.w0 = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.r0 = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
    }

    public Format a(int i, int i2) {
        return new Format(this.o0, this.s0, this.t0, this.q0, this.p0, this.u0, this.y0, this.z0, this.A0, this.B0, this.C0, this.E0, this.D0, this.F0, this.G0, this.H0, this.I0, i, i2, this.L0, this.M0, this.N0, this.x0, this.v0, this.w0, this.r0);
    }

    public Format a(@Nullable DrmInitData drmInitData) {
        return new Format(this.o0, this.s0, this.t0, this.q0, this.p0, this.u0, this.y0, this.z0, this.A0, this.B0, this.C0, this.E0, this.D0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, this.L0, this.M0, this.N0, this.x0, this.v0, drmInitData, this.r0);
    }

    public Format a(@Nullable Metadata metadata) {
        return new Format(this.o0, this.s0, this.t0, this.q0, this.p0, this.u0, this.y0, this.z0, this.A0, this.B0, this.C0, this.E0, this.D0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, this.L0, this.M0, this.N0, this.x0, this.v0, this.w0, metadata);
    }

    public int a() {
        int i;
        int i2 = this.y0;
        if (i2 == -1 || (i = this.z0) == -1) {
            return -1;
        }
        return i2 * i;
    }
}
