package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.video.ColorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = new Parcelable.Creator<Format>() { // from class: com.google.android.exoplayer2.Format.1
        /* renamed from: a */
        public Format createFromParcel(Parcel parcel) {
            return new Format(parcel);
        }

        /* renamed from: a */
        public Format[] newArray(int i) {
            return new Format[i];
        }
    };

    /* renamed from: a */
    public static final int f15203a = -1;

    /* renamed from: b */
    public static final long f15204b = Long.MAX_VALUE;
    @Nullable

    /* renamed from: A */
    public final String f15205A;

    /* renamed from: B */
    public final int f15206B;

    /* renamed from: C */
    private int f15207C;
    @Nullable

    /* renamed from: c */
    public final String f15208c;

    /* renamed from: d */
    public final int f15209d;
    @Nullable

    /* renamed from: e */
    public final String f15210e;
    @Nullable

    /* renamed from: f */
    public final Metadata f15211f;
    @Nullable

    /* renamed from: g */
    public final String f15212g;
    @Nullable

    /* renamed from: h */
    public final String f15213h;

    /* renamed from: i */
    public final int f15214i;

    /* renamed from: j */
    public final List<byte[]> f15215j;
    @Nullable

    /* renamed from: k */
    public final DrmInitData f15216k;

    /* renamed from: l */
    public final long f15217l;

    /* renamed from: m */
    public final int f15218m;

    /* renamed from: n */
    public final int f15219n;

    /* renamed from: o */
    public final float f15220o;

    /* renamed from: p */
    public final int f15221p;

    /* renamed from: q */
    public final float f15222q;

    /* renamed from: r */
    public final int f15223r;
    @Nullable

    /* renamed from: s */
    public final byte[] f15224s;
    @Nullable

    /* renamed from: t */
    public final ColorInfo f15225t;

    /* renamed from: u */
    public final int f15226u;

    /* renamed from: v */
    public final int f15227v;

    /* renamed from: w */
    public final int f15228w;

    /* renamed from: x */
    public final int f15229x;

    /* renamed from: y */
    public final int f15230y;

    /* renamed from: z */
    public final int f15231z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public static Format m26359a(@Nullable String str, @Nullable String str2, String str3, String str4, int i, int i2, int i3, float f, List<byte[]> list, int i4) {
        return new Format(str, str2, str3, str4, i, -1, i2, i3, f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i4, null, -1, Long.MAX_VALUE, list, null, null);
    }

    /* renamed from: a */
    public static Format m26369a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, @Nullable DrmInitData drmInitData) {
        return m26371a(str, str2, str3, i, i2, i3, i4, f, list, -1, -1.0f, drmInitData);
    }

    /* renamed from: a */
    public static Format m26371a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, @Nullable DrmInitData drmInitData) {
        return m26370a(str, str2, str3, i, i2, i3, i4, f, list, i5, f2, (byte[]) null, -1, (ColorInfo) null, drmInitData);
    }

    /* renamed from: a */
    public static Format m26370a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, byte[] bArr, int i6, @Nullable ColorInfo colorInfo, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, i2, i3, i4, f, i5, f2, bArr, i6, colorInfo, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    /* renamed from: a */
    public static Format m26358a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, List<byte[]> list, int i4, @Nullable String str5) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i2, i3, -1, -1, -1, i4, str5, -1, Long.MAX_VALUE, list, null, null);
    }

    /* renamed from: a */
    public static Format m26365a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, List<byte[]> list, @Nullable DrmInitData drmInitData, int i5, @Nullable String str4) {
        return m26367a(str, str2, str3, i, i2, i3, i4, -1, list, drmInitData, i5, str4);
    }

    /* renamed from: a */
    public static Format m26367a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, List<byte[]> list, @Nullable DrmInitData drmInitData, int i6, @Nullable String str4) {
        return m26368a(str, str2, str3, i, i2, i3, i4, i5, -1, -1, list, drmInitData, i6, str4, (Metadata) null);
    }

    /* renamed from: a */
    public static Format m26368a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, List<byte[]> list, @Nullable DrmInitData drmInitData, int i8, @Nullable String str4, @Nullable Metadata metadata) {
        return new Format(str, null, str2, str3, i, i2, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i3, i4, i5, i6, i7, i8, str4, -1, Long.MAX_VALUE, list, drmInitData, metadata);
    }

    /* renamed from: a */
    public static Format m26357a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return m26356a(str, str2, str3, str4, i, i2, str5, -1);
    }

    /* renamed from: a */
    public static Format m26356a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5, int i3) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, i3, Long.MAX_VALUE, null, null, null);
    }

    /* renamed from: a */
    public static Format m26374a(@Nullable String str, String str2, int i, @Nullable String str3) {
        return m26373a(str, str2, i, str3, (DrmInitData) null);
    }

    /* renamed from: a */
    public static Format m26373a(@Nullable String str, String str2, int i, @Nullable String str3, @Nullable DrmInitData drmInitData) {
        return m26363a(str, str2, (String) null, -1, i, str3, -1, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m26364a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable DrmInitData drmInitData) {
        return m26363a(str, str2, str3, i, i2, str4, i3, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m26362a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, @Nullable DrmInitData drmInitData, long j) {
        return m26363a(str, str2, str3, i, i2, str4, -1, drmInitData, j, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m26363a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable DrmInitData drmInitData, long j, List<byte[]> list) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, i3, j, list, drmInitData, null);
    }

    /* renamed from: a */
    public static Format m26361a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, List<byte[]> list, @Nullable String str4, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    /* renamed from: b */
    public static Format m26353b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, -1, Long.MAX_VALUE, null, null, null);
    }

    /* renamed from: a */
    public static Format m26372a(@Nullable String str, @Nullable String str2, long j) {
        return new Format(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, j, null, null, null);
    }

    /* renamed from: a */
    public static Format m26360a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, drmInitData, null);
    }

    Format(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, int i4, float f, int i5, float f2, @Nullable byte[] bArr, int i6, @Nullable ColorInfo colorInfo, int i7, int i8, int i9, int i10, int i11, int i12, @Nullable String str5, int i13, long j, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, @Nullable Metadata metadata) {
        this.f15208c = str;
        this.f15212g = str2;
        this.f15213h = str3;
        this.f15210e = str4;
        this.f15209d = i;
        this.f15214i = i2;
        this.f15218m = i3;
        this.f15219n = i4;
        this.f15220o = f;
        int i14 = 0;
        int i15 = i5;
        this.f15221p = i15 == -1 ? 0 : i15;
        this.f15222q = f2 == -1.0f ? 1.0f : f2;
        this.f15224s = bArr;
        this.f15223r = i6;
        this.f15225t = colorInfo;
        this.f15226u = i7;
        this.f15227v = i8;
        this.f15228w = i9;
        int i16 = i10;
        this.f15229x = i16 == -1 ? 0 : i16;
        this.f15230y = i11 != -1 ? i11 : i14;
        this.f15231z = i12;
        this.f15205A = str5;
        this.f15206B = i13;
        this.f15217l = j;
        this.f15215j = list == null ? Collections.emptyList() : list;
        this.f15216k = drmInitData;
        this.f15211f = metadata;
    }

    Format(Parcel parcel) {
        this.f15208c = parcel.readString();
        this.f15212g = parcel.readString();
        this.f15213h = parcel.readString();
        this.f15210e = parcel.readString();
        this.f15209d = parcel.readInt();
        this.f15214i = parcel.readInt();
        this.f15218m = parcel.readInt();
        this.f15219n = parcel.readInt();
        this.f15220o = parcel.readFloat();
        this.f15221p = parcel.readInt();
        this.f15222q = parcel.readFloat();
        this.f15224s = C2855ab.m22962a(parcel) ? parcel.createByteArray() : null;
        this.f15223r = parcel.readInt();
        this.f15225t = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.f15226u = parcel.readInt();
        this.f15227v = parcel.readInt();
        this.f15228w = parcel.readInt();
        this.f15229x = parcel.readInt();
        this.f15230y = parcel.readInt();
        this.f15231z = parcel.readInt();
        this.f15205A = parcel.readString();
        this.f15206B = parcel.readInt();
        this.f15217l = parcel.readLong();
        int readInt = parcel.readInt();
        this.f15215j = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f15215j.add(parcel.createByteArray());
        }
        this.f15216k = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.f15211f = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
    }

    /* renamed from: a */
    public Format m26380a(int i) {
        return new Format(this.f15208c, this.f15212g, this.f15213h, this.f15210e, this.f15209d, i, this.f15218m, this.f15219n, this.f15220o, this.f15221p, this.f15222q, this.f15224s, this.f15223r, this.f15225t, this.f15226u, this.f15227v, this.f15228w, this.f15229x, this.f15230y, this.f15231z, this.f15205A, this.f15206B, this.f15217l, this.f15215j, this.f15216k, this.f15211f);
    }

    /* renamed from: a */
    public Format m26378a(long j) {
        return new Format(this.f15208c, this.f15212g, this.f15213h, this.f15210e, this.f15209d, this.f15214i, this.f15218m, this.f15219n, this.f15220o, this.f15221p, this.f15222q, this.f15224s, this.f15223r, this.f15225t, this.f15226u, this.f15227v, this.f15228w, this.f15229x, this.f15230y, this.f15231z, this.f15205A, this.f15206B, j, this.f15215j, this.f15216k, this.f15211f);
    }

    /* renamed from: a */
    public Format m26366a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, @Nullable String str4) {
        return new Format(str, this.f15212g, str2, str3, i, this.f15214i, i2, i3, this.f15220o, this.f15221p, this.f15222q, this.f15224s, this.f15223r, this.f15225t, this.f15226u, this.f15227v, this.f15228w, this.f15229x, this.f15230y, i4, str4, this.f15206B, this.f15217l, this.f15215j, this.f15216k, this.f15211f);
    }

    /* renamed from: a */
    public Format m26377a(Format format) {
        if (this == format) {
            return this;
        }
        String str = format.f15208c;
        String str2 = this.f15210e;
        if (str2 == null) {
            str2 = format.f15210e;
        }
        int i = this.f15209d;
        if (i == -1) {
            i = format.f15209d;
        }
        float f = this.f15220o;
        if (f == -1.0f) {
            f = format.f15220o;
        }
        int i2 = this.f15231z | format.f15231z;
        String str3 = this.f15205A;
        if (str3 == null) {
            str3 = format.f15205A;
        }
        return new Format(str, this.f15212g, this.f15213h, str2, i, this.f15214i, this.f15218m, this.f15219n, f, this.f15221p, this.f15222q, this.f15224s, this.f15223r, this.f15225t, this.f15226u, this.f15227v, this.f15228w, this.f15229x, this.f15230y, i2, str3, this.f15206B, this.f15217l, this.f15215j, DrmInitData.m25950a(format.f15216k, this.f15216k), this.f15211f);
    }

    /* renamed from: a */
    public Format m26379a(int i, int i2) {
        return new Format(this.f15208c, this.f15212g, this.f15213h, this.f15210e, this.f15209d, this.f15214i, this.f15218m, this.f15219n, this.f15220o, this.f15221p, this.f15222q, this.f15224s, this.f15223r, this.f15225t, this.f15226u, this.f15227v, this.f15228w, i, i2, this.f15231z, this.f15205A, this.f15206B, this.f15217l, this.f15215j, this.f15216k, this.f15211f);
    }

    /* renamed from: a */
    public Format m26376a(@Nullable DrmInitData drmInitData) {
        return new Format(this.f15208c, this.f15212g, this.f15213h, this.f15210e, this.f15209d, this.f15214i, this.f15218m, this.f15219n, this.f15220o, this.f15221p, this.f15222q, this.f15224s, this.f15223r, this.f15225t, this.f15226u, this.f15227v, this.f15228w, this.f15229x, this.f15230y, this.f15231z, this.f15205A, this.f15206B, this.f15217l, this.f15215j, drmInitData, this.f15211f);
    }

    /* renamed from: a */
    public Format m26375a(@Nullable Metadata metadata) {
        return new Format(this.f15208c, this.f15212g, this.f15213h, this.f15210e, this.f15209d, this.f15214i, this.f15218m, this.f15219n, this.f15220o, this.f15221p, this.f15222q, this.f15224s, this.f15223r, this.f15225t, this.f15226u, this.f15227v, this.f15228w, this.f15229x, this.f15230y, this.f15231z, this.f15205A, this.f15206B, this.f15217l, this.f15215j, this.f15216k, metadata);
    }

    /* renamed from: b */
    public Format m26355b(int i) {
        return new Format(this.f15208c, this.f15212g, this.f15213h, this.f15210e, this.f15209d, this.f15214i, this.f15218m, this.f15219n, this.f15220o, i, this.f15222q, this.f15224s, this.f15223r, this.f15225t, this.f15226u, this.f15227v, this.f15228w, this.f15229x, this.f15230y, this.f15231z, this.f15205A, this.f15206B, this.f15217l, this.f15215j, this.f15216k, this.f15211f);
    }

    /* renamed from: a */
    public int m26381a() {
        int i;
        int i2 = this.f15218m;
        if (i2 == -1 || (i = this.f15219n) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public String toString() {
        return "Format(" + this.f15208c + ", " + this.f15212g + ", " + this.f15213h + ", " + this.f15209d + ", " + this.f15205A + ", [" + this.f15218m + ", " + this.f15219n + ", " + this.f15220o + "], [" + this.f15226u + ", " + this.f15227v + "])";
    }

    public int hashCode() {
        if (this.f15207C == 0) {
            String str = this.f15208c;
            int i = 0;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f15212g;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f15213h;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f15210e;
            int hashCode4 = (((((((((((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f15209d) * 31) + this.f15218m) * 31) + this.f15219n) * 31) + this.f15226u) * 31) + this.f15227v) * 31;
            String str5 = this.f15205A;
            int hashCode5 = (((hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.f15206B) * 31;
            DrmInitData drmInitData = this.f15216k;
            int hashCode6 = (hashCode5 + (drmInitData == null ? 0 : drmInitData.hashCode())) * 31;
            Metadata metadata = this.f15211f;
            if (metadata != null) {
                i = metadata.hashCode();
            }
            this.f15207C = hashCode6 + i;
        }
        return this.f15207C;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        return this.f15209d == format.f15209d && this.f15214i == format.f15214i && this.f15218m == format.f15218m && this.f15219n == format.f15219n && this.f15220o == format.f15220o && this.f15221p == format.f15221p && this.f15222q == format.f15222q && this.f15223r == format.f15223r && this.f15226u == format.f15226u && this.f15227v == format.f15227v && this.f15228w == format.f15228w && this.f15229x == format.f15229x && this.f15230y == format.f15230y && this.f15217l == format.f15217l && this.f15231z == format.f15231z && C2855ab.m22955a((Object) this.f15208c, (Object) format.f15208c) && C2855ab.m22955a((Object) this.f15205A, (Object) format.f15205A) && this.f15206B == format.f15206B && C2855ab.m22955a((Object) this.f15212g, (Object) format.f15212g) && C2855ab.m22955a((Object) this.f15213h, (Object) format.f15213h) && C2855ab.m22955a((Object) this.f15210e, (Object) format.f15210e) && C2855ab.m22955a(this.f15216k, format.f15216k) && C2855ab.m22955a(this.f15211f, format.f15211f) && C2855ab.m22955a(this.f15225t, format.f15225t) && Arrays.equals(this.f15224s, format.f15224s) && m26354b(format);
    }

    /* renamed from: b */
    public boolean m26354b(Format format) {
        if (this.f15215j.size() != format.f15215j.size()) {
            return false;
        }
        for (int i = 0; i < this.f15215j.size(); i++) {
            if (!Arrays.equals(this.f15215j.get(i), format.f15215j.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static String m26352c(Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.f15208c);
        sb.append(", mimeType=");
        sb.append(format.f15213h);
        if (format.f15209d != -1) {
            sb.append(", bitrate=");
            sb.append(format.f15209d);
        }
        if (!(format.f15218m == -1 || format.f15219n == -1)) {
            sb.append(", res=");
            sb.append(format.f15218m);
            sb.append("x");
            sb.append(format.f15219n);
        }
        if (format.f15220o != -1.0f) {
            sb.append(", fps=");
            sb.append(format.f15220o);
        }
        if (format.f15226u != -1) {
            sb.append(", channels=");
            sb.append(format.f15226u);
        }
        if (format.f15227v != -1) {
            sb.append(", sample_rate=");
            sb.append(format.f15227v);
        }
        if (format.f15205A != null) {
            sb.append(", language=");
            sb.append(format.f15205A);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f15208c);
        parcel.writeString(this.f15212g);
        parcel.writeString(this.f15213h);
        parcel.writeString(this.f15210e);
        parcel.writeInt(this.f15209d);
        parcel.writeInt(this.f15214i);
        parcel.writeInt(this.f15218m);
        parcel.writeInt(this.f15219n);
        parcel.writeFloat(this.f15220o);
        parcel.writeInt(this.f15221p);
        parcel.writeFloat(this.f15222q);
        C2855ab.m22961a(parcel, this.f15224s != null);
        byte[] bArr = this.f15224s;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f15223r);
        parcel.writeParcelable(this.f15225t, i);
        parcel.writeInt(this.f15226u);
        parcel.writeInt(this.f15227v);
        parcel.writeInt(this.f15228w);
        parcel.writeInt(this.f15229x);
        parcel.writeInt(this.f15230y);
        parcel.writeInt(this.f15231z);
        parcel.writeString(this.f15205A);
        parcel.writeInt(this.f15206B);
        parcel.writeLong(this.f15217l);
        int size = this.f15215j.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.f15215j.get(i2));
        }
        parcel.writeParcelable(this.f15216k, 0);
        parcel.writeParcelable(this.f15211f, 0);
    }
}
