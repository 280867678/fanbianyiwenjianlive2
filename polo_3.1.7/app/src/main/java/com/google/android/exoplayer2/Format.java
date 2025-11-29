package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.video.ColorInfo;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = new a();
    @Nullable
    public final String A;
    public final int B;
    public int C;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f2373b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final String f2374c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2375d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public final String f2376e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final Metadata f2377f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public final String f2378g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final String f2379h;

    /* renamed from: i  reason: collision with root package name */
    public final int f2380i;
    public final List<byte[]> j;
    @Nullable
    public final DrmInitData k;
    public final long l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;
    public final int r;
    @Nullable
    public final byte[] s;
    @Nullable
    public final ColorInfo t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<Format> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Format createFromParcel(Parcel parcel) {
            return new Format(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Format[] newArray(int i2) {
            return new Format[i2];
        }
    }

    public Format(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i2, int i3, int i4, int i5, float f2, int i6, float f3, @Nullable byte[] bArr, int i7, @Nullable ColorInfo colorInfo, int i8, int i9, int i10, int i11, int i12, int i13, @Nullable String str6, int i14, long j, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, @Nullable Metadata metadata) {
        this.f2373b = str;
        this.f2374c = str2;
        this.f2378g = str3;
        this.f2379h = str4;
        this.f2376e = str5;
        this.f2375d = i2;
        this.f2380i = i3;
        this.m = i4;
        this.n = i5;
        this.o = f2;
        int i15 = i6;
        this.p = i15 == -1 ? 0 : i15;
        this.q = f3 == -1.0f ? 1.0f : f3;
        this.s = bArr;
        this.r = i7;
        this.t = colorInfo;
        this.u = i8;
        this.v = i9;
        this.w = i10;
        int i16 = i11;
        this.x = i16 == -1 ? 0 : i16;
        int i17 = i12;
        this.y = i17 == -1 ? 0 : i17;
        this.z = i13;
        this.A = str6;
        this.B = i14;
        this.l = j;
        this.j = list == null ? Collections.emptyList() : list;
        this.k = drmInitData;
        this.f2377f = metadata;
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, String str4, String str5, int i2, int i3, int i4, float f2, @Nullable List<byte[]> list, int i5) {
        return new Format(str, str2, str3, str4, str5, i2, -1, i3, i4, f2, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i5, null, -1, RecyclerView.FOREVER_NS, list, null, null);
    }

    public static Format b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i2, int i3, @Nullable String str6) {
        return a(str, str2, str3, str4, str5, i2, i3, str6, -1);
    }

    public static String c(@Nullable Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.f2373b);
        sb.append(", mimeType=");
        sb.append(format.f2379h);
        if (format.f2375d != -1) {
            sb.append(", bitrate=");
            sb.append(format.f2375d);
        }
        if (format.f2376e != null) {
            sb.append(", codecs=");
            sb.append(format.f2376e);
        }
        if (!(format.m == -1 || format.n == -1)) {
            sb.append(", res=");
            sb.append(format.m);
            sb.append("x");
            sb.append(format.n);
        }
        if (format.o != -1.0f) {
            sb.append(", fps=");
            sb.append(format.o);
        }
        if (format.u != -1) {
            sb.append(", channels=");
            sb.append(format.u);
        }
        if (format.v != -1) {
            sb.append(", sample_rate=");
            sb.append(format.v);
        }
        if (format.A != null) {
            sb.append(", language=");
            sb.append(format.A);
        }
        if (format.f2374c != null) {
            sb.append(", label=");
            sb.append(format.f2374c);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        int i2;
        if (this == obj) {
            return true;
        }
        if (obj == null || Format.class != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        int i3 = this.C;
        return (i3 == 0 || (i2 = format.C) == 0 || i3 == i2) && this.f2375d == format.f2375d && this.f2380i == format.f2380i && this.m == format.m && this.n == format.n && Float.compare(this.o, format.o) == 0 && this.p == format.p && Float.compare(this.q, format.q) == 0 && this.r == format.r && this.u == format.u && this.v == format.v && this.w == format.w && this.x == format.x && this.y == format.y && this.l == format.l && this.z == format.z && i0.a((Object) this.f2373b, (Object) format.f2373b) && i0.a((Object) this.f2374c, (Object) format.f2374c) && i0.a((Object) this.A, (Object) format.A) && this.B == format.B && i0.a((Object) this.f2378g, (Object) format.f2378g) && i0.a((Object) this.f2379h, (Object) format.f2379h) && i0.a((Object) this.f2376e, (Object) format.f2376e) && i0.a(this.k, format.k) && i0.a(this.f2377f, format.f2377f) && i0.a(this.t, format.t) && Arrays.equals(this.s, format.s) && b(format);
    }

    public int hashCode() {
        if (this.C == 0) {
            String str = this.f2373b;
            int i2 = 0;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f2378g;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f2379h;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f2376e;
            int hashCode4 = (((((((((((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f2375d) * 31) + this.m) * 31) + this.n) * 31) + this.u) * 31) + this.v) * 31;
            String str5 = this.A;
            int hashCode5 = (((hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.B) * 31;
            DrmInitData drmInitData = this.k;
            int hashCode6 = (hashCode5 + (drmInitData == null ? 0 : drmInitData.hashCode())) * 31;
            Metadata metadata = this.f2377f;
            int hashCode7 = (hashCode6 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str6 = this.f2374c;
            if (str6 != null) {
                i2 = str6.hashCode();
            }
            this.C = ((((((((((((((((((((hashCode7 + i2) * 31) + this.f2380i) * 31) + ((int) this.l)) * 31) + Float.floatToIntBits(this.o)) * 31) + Float.floatToIntBits(this.q)) * 31) + this.p) * 31) + this.r) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31) + this.z;
        }
        return this.C;
    }

    public int n() {
        int i2;
        int i3 = this.m;
        if (i3 == -1 || (i2 = this.n) == -1) {
            return -1;
        }
        return i3 * i2;
    }

    public String toString() {
        return "Format(" + this.f2373b + ", " + this.f2374c + ", " + this.f2378g + ", " + this.f2379h + ", " + this.f2376e + ", " + this.f2375d + ", " + this.A + ", [" + this.m + ", " + this.n + ", " + this.o + "], [" + this.u + ", " + this.v + "])";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2373b);
        parcel.writeString(this.f2374c);
        parcel.writeString(this.f2378g);
        parcel.writeString(this.f2379h);
        parcel.writeString(this.f2376e);
        parcel.writeInt(this.f2375d);
        parcel.writeInt(this.f2380i);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeFloat(this.o);
        parcel.writeInt(this.p);
        parcel.writeFloat(this.q);
        i0.a(parcel, this.s != null);
        byte[] bArr = this.s;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.r);
        parcel.writeParcelable(this.t, i2);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeInt(this.z);
        parcel.writeString(this.A);
        parcel.writeInt(this.B);
        parcel.writeLong(this.l);
        int size = this.j.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            parcel.writeByteArray(this.j.get(i3));
        }
        parcel.writeParcelable(this.k, 0);
        parcel.writeParcelable(this.f2377f, 0);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, int i4, int i5, float f2, @Nullable List<byte[]> list, int i6, float f3, @Nullable DrmInitData drmInitData) {
        return a(str, str2, str3, i2, i3, i4, i5, f2, list, i6, f3, (byte[]) null, -1, (ColorInfo) null, drmInitData);
    }

    public boolean b(Format format) {
        if (this.j.size() != format.j.size()) {
            return false;
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            if (!Arrays.equals(this.j.get(i2), format.j.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, int i4, int i5, float f2, @Nullable List<byte[]> list, int i6, float f3, byte[] bArr, int i7, @Nullable ColorInfo colorInfo, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, null, str2, str3, i2, i3, i4, i5, f2, i6, f3, bArr, i7, colorInfo, -1, -1, -1, -1, -1, 0, null, -1, RecyclerView.FOREVER_NS, list, drmInitData, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i2, int i3, int i4, @Nullable List<byte[]> list, int i5, @Nullable String str6) {
        return new Format(str, str2, str3, str4, str5, i2, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i3, i4, -1, -1, -1, i5, str6, -1, RecyclerView.FOREVER_NS, list, null, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, int i4, int i5, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, int i6, @Nullable String str4) {
        return a(str, str2, str3, i2, i3, i4, i5, -1, list, drmInitData, i6, str4);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, int i4, int i5, int i6, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, int i7, @Nullable String str4) {
        return a(str, str2, str3, i2, i3, i4, i5, i6, -1, -1, list, drmInitData, i7, str4, (Metadata) null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, int i9, @Nullable String str4, @Nullable Metadata metadata) {
        return new Format(str, null, null, str2, str3, i2, i3, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i4, i5, i6, i7, i8, i9, str4, -1, RecyclerView.FOREVER_NS, list, drmInitData, metadata);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i2, int i3, @Nullable String str6, int i4) {
        return new Format(str, str2, str3, str4, str5, i2, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i3, str6, i4, RecyclerView.FOREVER_NS, null, null, null);
    }

    public static Format a(@Nullable String str, String str2, int i2, @Nullable String str3) {
        return a(str, str2, i2, str3, (DrmInitData) null);
    }

    public static Format a(@Nullable String str, String str2, int i2, @Nullable String str3, @Nullable DrmInitData drmInitData) {
        return a(str, str2, null, -1, i2, str3, -1, drmInitData, RecyclerView.FOREVER_NS, Collections.emptyList());
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, @Nullable String str4, @Nullable DrmInitData drmInitData, long j) {
        return a(str, str2, str3, i2, i3, str4, -1, drmInitData, j, Collections.emptyList());
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, @Nullable String str4, int i4, @Nullable DrmInitData drmInitData, long j, List<byte[]> list) {
        return new Format(str, null, null, str2, str3, i2, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i3, str4, i4, j, list, drmInitData, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, @Nullable List<byte[]> list, @Nullable String str4, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, null, str2, str3, i2, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i3, str4, -1, RecyclerView.FOREVER_NS, list, drmInitData, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i2, int i3, @Nullable String str6) {
        return new Format(str, str2, str3, str4, str5, i2, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i3, str6, -1, RecyclerView.FOREVER_NS, null, null, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, long j) {
        return new Format(str, null, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, j, null, null, null);
    }

    public static Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, null, str2, str3, i2, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, RecyclerView.FOREVER_NS, null, drmInitData, null);
    }

    public Format a(int i2) {
        return new Format(this.f2373b, this.f2374c, this.f2378g, this.f2379h, this.f2376e, this.f2375d, i2, this.m, this.n, this.o, this.p, this.q, this.s, this.r, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.l, this.j, this.k, this.f2377f);
    }

    public Format a(long j) {
        return new Format(this.f2373b, this.f2374c, this.f2378g, this.f2379h, this.f2376e, this.f2375d, this.f2380i, this.m, this.n, this.o, this.p, this.q, this.s, this.r, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, j, this.j, this.k, this.f2377f);
    }

    public Format a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, int i3, int i4, int i5, @Nullable String str5) {
        return new Format(str, str2, this.f2378g, str3, str4, i2, this.f2380i, i3, i4, this.o, this.p, this.q, this.s, this.r, this.t, this.u, this.v, this.w, this.x, this.y, i5, str5, this.B, this.l, this.j, this.k, this.f2377f);
    }

    public Format a(Format format) {
        String str;
        String str2;
        if (this == format) {
            return this;
        }
        int f2 = r.f(this.f2379h);
        String str3 = format.f2373b;
        String str4 = format.f2374c;
        if (str4 == null) {
            str4 = this.f2374c;
        }
        String str5 = ((f2 == 3 || f2 == 1) && (str2 = format.A) != null) ? str2 : this.A;
        int i2 = this.f2375d;
        if (i2 == -1) {
            i2 = format.f2375d;
        }
        String str6 = this.f2376e;
        if (str6 == null) {
            String a2 = i0.a(format.f2376e, f2);
            if (i0.i(a2).length == 1) {
                str = a2;
                float f3 = this.o;
                return new Format(str3, str4, this.f2378g, this.f2379h, str, i2, this.f2380i, this.m, this.n, (f3 == -1.0f || f2 != 2) ? f3 : format.o, this.p, this.q, this.s, this.r, this.t, this.u, this.v, this.w, this.x, this.y, this.z | format.z, str5, this.B, this.l, this.j, DrmInitData.a(format.k, this.k), this.f2377f);
            }
        }
        str = str6;
        float f32 = this.o;
        return new Format(str3, str4, this.f2378g, this.f2379h, str, i2, this.f2380i, this.m, this.n, (f32 == -1.0f || f2 != 2) ? f32 : format.o, this.p, this.q, this.s, this.r, this.t, this.u, this.v, this.w, this.x, this.y, this.z | format.z, str5, this.B, this.l, this.j, DrmInitData.a(format.k, this.k), this.f2377f);
    }

    public Format(Parcel parcel) {
        this.f2373b = parcel.readString();
        this.f2374c = parcel.readString();
        this.f2378g = parcel.readString();
        this.f2379h = parcel.readString();
        this.f2376e = parcel.readString();
        this.f2375d = parcel.readInt();
        this.f2380i = parcel.readInt();
        this.m = parcel.readInt();
        this.n = parcel.readInt();
        this.o = parcel.readFloat();
        this.p = parcel.readInt();
        this.q = parcel.readFloat();
        this.s = i0.a(parcel) ? parcel.createByteArray() : null;
        this.r = parcel.readInt();
        this.t = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.u = parcel.readInt();
        this.v = parcel.readInt();
        this.w = parcel.readInt();
        this.x = parcel.readInt();
        this.y = parcel.readInt();
        this.z = parcel.readInt();
        this.A = parcel.readString();
        this.B = parcel.readInt();
        this.l = parcel.readLong();
        int readInt = parcel.readInt();
        this.j = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            this.j.add(parcel.createByteArray());
        }
        this.k = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.f2377f = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
    }

    public Format a(int i2, int i3) {
        return new Format(this.f2373b, this.f2374c, this.f2378g, this.f2379h, this.f2376e, this.f2375d, this.f2380i, this.m, this.n, this.o, this.p, this.q, this.s, this.r, this.t, this.u, this.v, this.w, i2, i3, this.z, this.A, this.B, this.l, this.j, this.k, this.f2377f);
    }

    public Format a(@Nullable DrmInitData drmInitData) {
        return new Format(this.f2373b, this.f2374c, this.f2378g, this.f2379h, this.f2376e, this.f2375d, this.f2380i, this.m, this.n, this.o, this.p, this.q, this.s, this.r, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.l, this.j, drmInitData, this.f2377f);
    }

    public Format a(@Nullable Metadata metadata) {
        return new Format(this.f2373b, this.f2374c, this.f2378g, this.f2379h, this.f2376e, this.f2375d, this.f2380i, this.m, this.n, this.o, this.p, this.q, this.s, this.r, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.l, this.j, this.k, metadata);
    }
}
