package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C2493ab;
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
    public static final int f13177a = -1;

    /* renamed from: b */
    public static final long f13178b = Long.MAX_VALUE;
    @Nullable

    /* renamed from: A */
    public final String f13179A;

    /* renamed from: B */
    public final int f13180B;

    /* renamed from: C */
    private int f13181C;
    @Nullable

    /* renamed from: c */
    public final String f13182c;

    /* renamed from: d */
    public final int f13183d;
    @Nullable

    /* renamed from: e */
    public final String f13184e;
    @Nullable

    /* renamed from: f */
    public final Metadata f13185f;
    @Nullable

    /* renamed from: g */
    public final String f13186g;
    @Nullable

    /* renamed from: h */
    public final String f13187h;

    /* renamed from: i */
    public final int f13188i;

    /* renamed from: j */
    public final List<byte[]> f13189j;
    @Nullable

    /* renamed from: k */
    public final DrmInitData f13190k;

    /* renamed from: l */
    public final long f13191l;

    /* renamed from: m */
    public final int f13192m;

    /* renamed from: n */
    public final int f13193n;

    /* renamed from: o */
    public final float f13194o;

    /* renamed from: p */
    public final int f13195p;

    /* renamed from: q */
    public final float f13196q;

    /* renamed from: r */
    public final int f13197r;
    @Nullable

    /* renamed from: s */
    public final byte[] f13198s;
    @Nullable

    /* renamed from: t */
    public final ColorInfo f13199t;

    /* renamed from: u */
    public final int f13200u;

    /* renamed from: v */
    public final int f13201v;

    /* renamed from: w */
    public final int f13202w;

    /* renamed from: x */
    public final int f13203x;

    /* renamed from: y */
    public final int f13204y;

    /* renamed from: z */
    public final int f13205z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public static Format m23774a(@Nullable String str, @Nullable String str2, String str3, String str4, int i, int i2, int i3, float f, List<byte[]> list, int i4) {
        return new Format(str, str2, str3, str4, i, -1, i2, i3, f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i4, null, -1, Long.MAX_VALUE, list, null, null);
    }

    /* renamed from: a */
    public static Format m23784a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, @Nullable DrmInitData drmInitData) {
        return m23786a(str, str2, str3, i, i2, i3, i4, f, list, -1, -1.0f, drmInitData);
    }

    /* renamed from: a */
    public static Format m23786a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, @Nullable DrmInitData drmInitData) {
        return m23785a(str, str2, str3, i, i2, i3, i4, f, list, i5, f2, (byte[]) null, -1, (ColorInfo) null, drmInitData);
    }

    /* renamed from: a */
    public static Format m23785a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, byte[] bArr, int i6, @Nullable ColorInfo colorInfo, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, i2, i3, i4, f, i5, f2, bArr, i6, colorInfo, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    /* renamed from: a */
    public static Format m23773a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, List<byte[]> list, int i4, @Nullable String str5) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i2, i3, -1, -1, -1, i4, str5, -1, Long.MAX_VALUE, list, null, null);
    }

    /* renamed from: a */
    public static Format m23780a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, List<byte[]> list, @Nullable DrmInitData drmInitData, int i5, @Nullable String str4) {
        return m23782a(str, str2, str3, i, i2, i3, i4, -1, list, drmInitData, i5, str4);
    }

    /* renamed from: a */
    public static Format m23782a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, List<byte[]> list, @Nullable DrmInitData drmInitData, int i6, @Nullable String str4) {
        return m23783a(str, str2, str3, i, i2, i3, i4, i5, -1, -1, list, drmInitData, i6, str4, (Metadata) null);
    }

    /* renamed from: a */
    public static Format m23783a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, List<byte[]> list, @Nullable DrmInitData drmInitData, int i8, @Nullable String str4, @Nullable Metadata metadata) {
        return new Format(str, null, str2, str3, i, i2, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i3, i4, i5, i6, i7, i8, str4, -1, Long.MAX_VALUE, list, drmInitData, metadata);
    }

    /* renamed from: a */
    public static Format m23772a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return m23771a(str, str2, str3, str4, i, i2, str5, -1);
    }

    /* renamed from: a */
    public static Format m23771a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5, int i3) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, i3, Long.MAX_VALUE, null, null, null);
    }

    /* renamed from: a */
    public static Format m23789a(@Nullable String str, String str2, int i, @Nullable String str3) {
        return m23788a(str, str2, i, str3, (DrmInitData) null);
    }

    /* renamed from: a */
    public static Format m23788a(@Nullable String str, String str2, int i, @Nullable String str3, @Nullable DrmInitData drmInitData) {
        return m23778a(str, str2, (String) null, -1, i, str3, -1, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m23779a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable DrmInitData drmInitData) {
        return m23778a(str, str2, str3, i, i2, str4, i3, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m23777a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, @Nullable DrmInitData drmInitData, long j) {
        return m23778a(str, str2, str3, i, i2, str4, -1, drmInitData, j, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m23778a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable DrmInitData drmInitData, long j, List<byte[]> list) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, i3, j, list, drmInitData, null);
    }

    /* renamed from: a */
    public static Format m23776a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, List<byte[]> list, @Nullable String str4, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    /* renamed from: b */
    public static Format m23768b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, -1, Long.MAX_VALUE, null, null, null);
    }

    /* renamed from: a */
    public static Format m23787a(@Nullable String str, @Nullable String str2, long j) {
        return new Format(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, j, null, null, null);
    }

    /* renamed from: a */
    public static Format m23775a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, drmInitData, null);
    }

    Format(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, int i4, float f, int i5, float f2, @Nullable byte[] bArr, int i6, @Nullable ColorInfo colorInfo, int i7, int i8, int i9, int i10, int i11, int i12, @Nullable String str5, int i13, long j, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, @Nullable Metadata metadata) {
        this.f13182c = str;
        this.f13186g = str2;
        this.f13187h = str3;
        this.f13184e = str4;
        this.f13183d = i;
        this.f13188i = i2;
        this.f13192m = i3;
        this.f13193n = i4;
        this.f13194o = f;
        int i14 = 0;
        int i15 = i5;
        this.f13195p = i15 == -1 ? 0 : i15;
        this.f13196q = f2 == -1.0f ? 1.0f : f2;
        this.f13198s = bArr;
        this.f13197r = i6;
        this.f13199t = colorInfo;
        this.f13200u = i7;
        this.f13201v = i8;
        this.f13202w = i9;
        int i16 = i10;
        this.f13203x = i16 == -1 ? 0 : i16;
        this.f13204y = i11 != -1 ? i11 : i14;
        this.f13205z = i12;
        this.f13179A = str5;
        this.f13180B = i13;
        this.f13191l = j;
        this.f13189j = list == null ? Collections.emptyList() : list;
        this.f13190k = drmInitData;
        this.f13185f = metadata;
    }

    Format(Parcel parcel) {
        this.f13182c = parcel.readString();
        this.f13186g = parcel.readString();
        this.f13187h = parcel.readString();
        this.f13184e = parcel.readString();
        this.f13183d = parcel.readInt();
        this.f13188i = parcel.readInt();
        this.f13192m = parcel.readInt();
        this.f13193n = parcel.readInt();
        this.f13194o = parcel.readFloat();
        this.f13195p = parcel.readInt();
        this.f13196q = parcel.readFloat();
        this.f13198s = C2493ab.m20377a(parcel) ? parcel.createByteArray() : null;
        this.f13197r = parcel.readInt();
        this.f13199t = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.f13200u = parcel.readInt();
        this.f13201v = parcel.readInt();
        this.f13202w = parcel.readInt();
        this.f13203x = parcel.readInt();
        this.f13204y = parcel.readInt();
        this.f13205z = parcel.readInt();
        this.f13179A = parcel.readString();
        this.f13180B = parcel.readInt();
        this.f13191l = parcel.readLong();
        int readInt = parcel.readInt();
        this.f13189j = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f13189j.add(parcel.createByteArray());
        }
        this.f13190k = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.f13185f = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
    }

    /* renamed from: a */
    public Format m23795a(int i) {
        return new Format(this.f13182c, this.f13186g, this.f13187h, this.f13184e, this.f13183d, i, this.f13192m, this.f13193n, this.f13194o, this.f13195p, this.f13196q, this.f13198s, this.f13197r, this.f13199t, this.f13200u, this.f13201v, this.f13202w, this.f13203x, this.f13204y, this.f13205z, this.f13179A, this.f13180B, this.f13191l, this.f13189j, this.f13190k, this.f13185f);
    }

    /* renamed from: a */
    public Format m23793a(long j) {
        return new Format(this.f13182c, this.f13186g, this.f13187h, this.f13184e, this.f13183d, this.f13188i, this.f13192m, this.f13193n, this.f13194o, this.f13195p, this.f13196q, this.f13198s, this.f13197r, this.f13199t, this.f13200u, this.f13201v, this.f13202w, this.f13203x, this.f13204y, this.f13205z, this.f13179A, this.f13180B, j, this.f13189j, this.f13190k, this.f13185f);
    }

    /* renamed from: a */
    public Format m23781a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, @Nullable String str4) {
        return new Format(str, this.f13186g, str2, str3, i, this.f13188i, i2, i3, this.f13194o, this.f13195p, this.f13196q, this.f13198s, this.f13197r, this.f13199t, this.f13200u, this.f13201v, this.f13202w, this.f13203x, this.f13204y, i4, str4, this.f13180B, this.f13191l, this.f13189j, this.f13190k, this.f13185f);
    }

    /* renamed from: a */
    public Format m23792a(Format format) {
        if (this == format) {
            return this;
        }
        String str = format.f13182c;
        String str2 = this.f13184e;
        if (str2 == null) {
            str2 = format.f13184e;
        }
        int i = this.f13183d;
        if (i == -1) {
            i = format.f13183d;
        }
        float f = this.f13194o;
        if (f == -1.0f) {
            f = format.f13194o;
        }
        int i2 = this.f13205z | format.f13205z;
        String str3 = this.f13179A;
        if (str3 == null) {
            str3 = format.f13179A;
        }
        return new Format(str, this.f13186g, this.f13187h, str2, i, this.f13188i, this.f13192m, this.f13193n, f, this.f13195p, this.f13196q, this.f13198s, this.f13197r, this.f13199t, this.f13200u, this.f13201v, this.f13202w, this.f13203x, this.f13204y, i2, str3, this.f13180B, this.f13191l, this.f13189j, DrmInitData.m23365a(format.f13190k, this.f13190k), this.f13185f);
    }

    /* renamed from: a */
    public Format m23794a(int i, int i2) {
        return new Format(this.f13182c, this.f13186g, this.f13187h, this.f13184e, this.f13183d, this.f13188i, this.f13192m, this.f13193n, this.f13194o, this.f13195p, this.f13196q, this.f13198s, this.f13197r, this.f13199t, this.f13200u, this.f13201v, this.f13202w, i, i2, this.f13205z, this.f13179A, this.f13180B, this.f13191l, this.f13189j, this.f13190k, this.f13185f);
    }

    /* renamed from: a */
    public Format m23791a(@Nullable DrmInitData drmInitData) {
        return new Format(this.f13182c, this.f13186g, this.f13187h, this.f13184e, this.f13183d, this.f13188i, this.f13192m, this.f13193n, this.f13194o, this.f13195p, this.f13196q, this.f13198s, this.f13197r, this.f13199t, this.f13200u, this.f13201v, this.f13202w, this.f13203x, this.f13204y, this.f13205z, this.f13179A, this.f13180B, this.f13191l, this.f13189j, drmInitData, this.f13185f);
    }

    /* renamed from: a */
    public Format m23790a(@Nullable Metadata metadata) {
        return new Format(this.f13182c, this.f13186g, this.f13187h, this.f13184e, this.f13183d, this.f13188i, this.f13192m, this.f13193n, this.f13194o, this.f13195p, this.f13196q, this.f13198s, this.f13197r, this.f13199t, this.f13200u, this.f13201v, this.f13202w, this.f13203x, this.f13204y, this.f13205z, this.f13179A, this.f13180B, this.f13191l, this.f13189j, this.f13190k, metadata);
    }

    /* renamed from: b */
    public Format m23770b(int i) {
        return new Format(this.f13182c, this.f13186g, this.f13187h, this.f13184e, this.f13183d, this.f13188i, this.f13192m, this.f13193n, this.f13194o, i, this.f13196q, this.f13198s, this.f13197r, this.f13199t, this.f13200u, this.f13201v, this.f13202w, this.f13203x, this.f13204y, this.f13205z, this.f13179A, this.f13180B, this.f13191l, this.f13189j, this.f13190k, this.f13185f);
    }

    /* renamed from: a */
    public int m23796a() {
        int i;
        int i2 = this.f13192m;
        if (i2 == -1 || (i = this.f13193n) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public String toString() {
        return "Format(" + this.f13182c + ", " + this.f13186g + ", " + this.f13187h + ", " + this.f13183d + ", " + this.f13179A + ", [" + this.f13192m + ", " + this.f13193n + ", " + this.f13194o + "], [" + this.f13200u + ", " + this.f13201v + "])";
    }

    public int hashCode() {
        if (this.f13181C == 0) {
            String str = this.f13182c;
            int i = 0;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f13186g;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f13187h;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f13184e;
            int hashCode4 = (((((((((((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f13183d) * 31) + this.f13192m) * 31) + this.f13193n) * 31) + this.f13200u) * 31) + this.f13201v) * 31;
            String str5 = this.f13179A;
            int hashCode5 = (((hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.f13180B) * 31;
            DrmInitData drmInitData = this.f13190k;
            int hashCode6 = (hashCode5 + (drmInitData == null ? 0 : drmInitData.hashCode())) * 31;
            Metadata metadata = this.f13185f;
            if (metadata != null) {
                i = metadata.hashCode();
            }
            this.f13181C = hashCode6 + i;
        }
        return this.f13181C;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        return this.f13183d == format.f13183d && this.f13188i == format.f13188i && this.f13192m == format.f13192m && this.f13193n == format.f13193n && this.f13194o == format.f13194o && this.f13195p == format.f13195p && this.f13196q == format.f13196q && this.f13197r == format.f13197r && this.f13200u == format.f13200u && this.f13201v == format.f13201v && this.f13202w == format.f13202w && this.f13203x == format.f13203x && this.f13204y == format.f13204y && this.f13191l == format.f13191l && this.f13205z == format.f13205z && C2493ab.m20370a((Object) this.f13182c, (Object) format.f13182c) && C2493ab.m20370a((Object) this.f13179A, (Object) format.f13179A) && this.f13180B == format.f13180B && C2493ab.m20370a((Object) this.f13186g, (Object) format.f13186g) && C2493ab.m20370a((Object) this.f13187h, (Object) format.f13187h) && C2493ab.m20370a((Object) this.f13184e, (Object) format.f13184e) && C2493ab.m20370a(this.f13190k, format.f13190k) && C2493ab.m20370a(this.f13185f, format.f13185f) && C2493ab.m20370a(this.f13199t, format.f13199t) && Arrays.equals(this.f13198s, format.f13198s) && m23769b(format);
    }

    /* renamed from: b */
    public boolean m23769b(Format format) {
        if (this.f13189j.size() != format.f13189j.size()) {
            return false;
        }
        for (int i = 0; i < this.f13189j.size(); i++) {
            if (!Arrays.equals(this.f13189j.get(i), format.f13189j.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static String m23767c(Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.f13182c);
        sb.append(", mimeType=");
        sb.append(format.f13187h);
        if (format.f13183d != -1) {
            sb.append(", bitrate=");
            sb.append(format.f13183d);
        }
        if (!(format.f13192m == -1 || format.f13193n == -1)) {
            sb.append(", res=");
            sb.append(format.f13192m);
            sb.append("x");
            sb.append(format.f13193n);
        }
        if (format.f13194o != -1.0f) {
            sb.append(", fps=");
            sb.append(format.f13194o);
        }
        if (format.f13200u != -1) {
            sb.append(", channels=");
            sb.append(format.f13200u);
        }
        if (format.f13201v != -1) {
            sb.append(", sample_rate=");
            sb.append(format.f13201v);
        }
        if (format.f13179A != null) {
            sb.append(", language=");
            sb.append(format.f13179A);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f13182c);
        parcel.writeString(this.f13186g);
        parcel.writeString(this.f13187h);
        parcel.writeString(this.f13184e);
        parcel.writeInt(this.f13183d);
        parcel.writeInt(this.f13188i);
        parcel.writeInt(this.f13192m);
        parcel.writeInt(this.f13193n);
        parcel.writeFloat(this.f13194o);
        parcel.writeInt(this.f13195p);
        parcel.writeFloat(this.f13196q);
        C2493ab.m20376a(parcel, this.f13198s != null);
        byte[] bArr = this.f13198s;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f13197r);
        parcel.writeParcelable(this.f13199t, i);
        parcel.writeInt(this.f13200u);
        parcel.writeInt(this.f13201v);
        parcel.writeInt(this.f13202w);
        parcel.writeInt(this.f13203x);
        parcel.writeInt(this.f13204y);
        parcel.writeInt(this.f13205z);
        parcel.writeString(this.f13179A);
        parcel.writeInt(this.f13180B);
        parcel.writeLong(this.f13191l);
        int size = this.f13189j.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.f13189j.get(i2));
        }
        parcel.writeParcelable(this.f13190k, 0);
        parcel.writeParcelable(this.f13185f, 0);
    }
}
