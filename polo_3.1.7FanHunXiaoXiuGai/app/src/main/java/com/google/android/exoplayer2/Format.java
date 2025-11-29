package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.video.ColorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

/* loaded from: classes.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = new C1433a();
    @Nullable

    /* renamed from: A */
    public final String f3241A;

    /* renamed from: B */
    public final int f3242B;

    /* renamed from: C */
    public int f3243C;
    @Nullable

    /* renamed from: b */
    public final String f3244b;
    @Nullable

    /* renamed from: c */
    public final String f3245c;

    /* renamed from: d */
    public final int f3246d;
    @Nullable

    /* renamed from: e */
    public final String f3247e;
    @Nullable

    /* renamed from: f */
    public final Metadata f3248f;
    @Nullable

    /* renamed from: g */
    public final String f3249g;
    @Nullable

    /* renamed from: h */
    public final String f3250h;

    /* renamed from: i */
    public final int f3251i;

    /* renamed from: j */
    public final List<byte[]> f3252j;
    @Nullable

    /* renamed from: k */
    public final DrmInitData f3253k;

    /* renamed from: l */
    public final long f3254l;

    /* renamed from: m */
    public final int f3255m;

    /* renamed from: n */
    public final int f3256n;

    /* renamed from: o */
    public final float f3257o;

    /* renamed from: p */
    public final int f3258p;

    /* renamed from: q */
    public final float f3259q;

    /* renamed from: r */
    public final int f3260r;
    @Nullable

    /* renamed from: s */
    public final byte[] f3261s;
    @Nullable

    /* renamed from: t */
    public final ColorInfo f3262t;

    /* renamed from: u */
    public final int f3263u;

    /* renamed from: v */
    public final int f3264v;

    /* renamed from: w */
    public final int f3265w;

    /* renamed from: x */
    public final int f3266x;

    /* renamed from: y */
    public final int f3267y;

    /* renamed from: z */
    public final int f3268z;

    /* renamed from: com.google.android.exoplayer2.Format$a */
    /* loaded from: classes.dex */
    public static class C1433a implements Parcelable.Creator<Format> {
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

    public Format(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i, int i2, int i3, int i4, float f, int i5, float f2, @Nullable byte[] bArr, int i6, @Nullable ColorInfo colorInfo, int i7, int i8, int i9, int i10, int i11, int i12, @Nullable String str6, int i13, long j, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, @Nullable Metadata metadata) {
        this.f3244b = str;
        this.f3245c = str2;
        this.f3249g = str3;
        this.f3250h = str4;
        this.f3247e = str5;
        this.f3246d = i;
        this.f3251i = i2;
        this.f3255m = i3;
        this.f3256n = i4;
        this.f3257o = f;
        int i14 = i5;
        this.f3258p = i14 == -1 ? 0 : i14;
        this.f3259q = f2 == -1.0f ? 1.0f : f2;
        this.f3261s = bArr;
        this.f3260r = i6;
        this.f3262t = colorInfo;
        this.f3263u = i7;
        this.f3264v = i8;
        this.f3265w = i9;
        int i15 = i10;
        this.f3266x = i15 == -1 ? 0 : i15;
        int i16 = i11;
        this.f3267y = i16 == -1 ? 0 : i16;
        this.f3268z = i12;
        this.f3241A = str6;
        this.f3242B = i13;
        this.f3254l = j;
        this.f3252j = list == null ? Collections.emptyList() : list;
        this.f3253k = drmInitData;
        this.f3248f = metadata;
    }

    /* renamed from: a */
    public static Format m19255a(@Nullable String str, @Nullable String str2, @Nullable String str3, String str4, String str5, int i, int i2, int i3, float f, @Nullable List<byte[]> list, int i4) {
        return new Format(str, str2, str3, str4, str5, i, -1, i2, i3, f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i4, null, -1, RecyclerView.FOREVER_NS, list, null, null);
    }

    /* renamed from: b */
    public static Format m19250b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i, int i2, @Nullable String str6) {
        return m19252a(str, str2, str3, str4, str5, i, i2, str6, -1);
    }

    /* renamed from: c */
    public static String m19249c(@Nullable Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.f3244b);
        sb.append(", mimeType=");
        sb.append(format.f3250h);
        if (format.f3246d != -1) {
            sb.append(", bitrate=");
            sb.append(format.f3246d);
        }
        if (format.f3247e != null) {
            sb.append(", codecs=");
            sb.append(format.f3247e);
        }
        if (!(format.f3255m == -1 || format.f3256n == -1)) {
            sb.append(", res=");
            sb.append(format.f3255m);
            sb.append("x");
            sb.append(format.f3256n);
        }
        if (format.f3257o != -1.0f) {
            sb.append(", fps=");
            sb.append(format.f3257o);
        }
        if (format.f3263u != -1) {
            sb.append(", channels=");
            sb.append(format.f3263u);
        }
        if (format.f3264v != -1) {
            sb.append(", sample_rate=");
            sb.append(format.f3264v);
        }
        if (format.f3241A != null) {
            sb.append(", language=");
            sb.append(format.f3241A);
        }
        if (format.f3245c != null) {
            sb.append(", label=");
            sb.append(format.f3245c);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || Format.class != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        int i2 = this.f3243C;
        return (i2 == 0 || (i = format.f3243C) == 0 || i2 == i) && this.f3246d == format.f3246d && this.f3251i == format.f3251i && this.f3255m == format.f3255m && this.f3256n == format.f3256n && Float.compare(this.f3257o, format.f3257o) == 0 && this.f3258p == format.f3258p && Float.compare(this.f3259q, format.f3259q) == 0 && this.f3260r == format.f3260r && this.f3263u == format.f3263u && this.f3264v == format.f3264v && this.f3265w == format.f3265w && this.f3266x == format.f3266x && this.f3267y == format.f3267y && this.f3254l == format.f3254l && this.f3268z == format.f3268z && C4643i0.m6264a((Object) this.f3244b, (Object) format.f3244b) && C4643i0.m6264a((Object) this.f3245c, (Object) format.f3245c) && C4643i0.m6264a((Object) this.f3241A, (Object) format.f3241A) && this.f3242B == format.f3242B && C4643i0.m6264a((Object) this.f3249g, (Object) format.f3249g) && C4643i0.m6264a((Object) this.f3250h, (Object) format.f3250h) && C4643i0.m6264a((Object) this.f3247e, (Object) format.f3247e) && C4643i0.m6264a(this.f3253k, format.f3253k) && C4643i0.m6264a(this.f3248f, format.f3248f) && C4643i0.m6264a(this.f3262t, format.f3262t) && Arrays.equals(this.f3261s, format.f3261s) && m19251b(format);
    }

    public int hashCode() {
        if (this.f3243C == 0) {
            String str = this.f3244b;
            int i = 0;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f3249g;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f3250h;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f3247e;
            int hashCode4 = (((((((((((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f3246d) * 31) + this.f3255m) * 31) + this.f3256n) * 31) + this.f3263u) * 31) + this.f3264v) * 31;
            String str5 = this.f3241A;
            int hashCode5 = (((hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.f3242B) * 31;
            DrmInitData drmInitData = this.f3253k;
            int hashCode6 = (hashCode5 + (drmInitData == null ? 0 : drmInitData.hashCode())) * 31;
            Metadata metadata = this.f3248f;
            int hashCode7 = (hashCode6 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str6 = this.f3245c;
            if (str6 != null) {
                i = str6.hashCode();
            }
            this.f3243C = ((((((((((((((((((((hashCode7 + i) * 31) + this.f3251i) * 31) + ((int) this.f3254l)) * 31) + Float.floatToIntBits(this.f3257o)) * 31) + Float.floatToIntBits(this.f3259q)) * 31) + this.f3258p) * 31) + this.f3260r) * 31) + this.f3265w) * 31) + this.f3266x) * 31) + this.f3267y) * 31) + this.f3268z;
        }
        return this.f3243C;
    }

    /* renamed from: n */
    public int m19248n() {
        int i;
        int i2 = this.f3255m;
        if (i2 == -1 || (i = this.f3256n) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public String toString() {
        return "Format(" + this.f3244b + ", " + this.f3245c + ", " + this.f3249g + ", " + this.f3250h + ", " + this.f3247e + ", " + this.f3246d + ", " + this.f3241A + ", [" + this.f3255m + ", " + this.f3256n + ", " + this.f3257o + "], [" + this.f3263u + ", " + this.f3264v + "])";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3244b);
        parcel.writeString(this.f3245c);
        parcel.writeString(this.f3249g);
        parcel.writeString(this.f3250h);
        parcel.writeString(this.f3247e);
        parcel.writeInt(this.f3246d);
        parcel.writeInt(this.f3251i);
        parcel.writeInt(this.f3255m);
        parcel.writeInt(this.f3256n);
        parcel.writeFloat(this.f3257o);
        parcel.writeInt(this.f3258p);
        parcel.writeFloat(this.f3259q);
        C4643i0.m6269a(parcel, this.f3261s != null);
        byte[] bArr = this.f3261s;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f3260r);
        parcel.writeParcelable(this.f3262t, i);
        parcel.writeInt(this.f3263u);
        parcel.writeInt(this.f3264v);
        parcel.writeInt(this.f3265w);
        parcel.writeInt(this.f3266x);
        parcel.writeInt(this.f3267y);
        parcel.writeInt(this.f3268z);
        parcel.writeString(this.f3241A);
        parcel.writeInt(this.f3242B);
        parcel.writeLong(this.f3254l);
        int size = this.f3252j.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.f3252j.get(i2));
        }
        parcel.writeParcelable(this.f3253k, 0);
        parcel.writeParcelable(this.f3248f, 0);
    }

    /* renamed from: a */
    public static Format m19265a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, @Nullable List<byte[]> list, int i5, float f2, @Nullable DrmInitData drmInitData) {
        return m19264a(str, str2, str3, i, i2, i3, i4, f, list, i5, f2, (byte[]) null, -1, (ColorInfo) null, drmInitData);
    }

    /* renamed from: b */
    public boolean m19251b(Format format) {
        if (this.f3252j.size() != format.f3252j.size()) {
            return false;
        }
        for (int i = 0; i < this.f3252j.size(); i++) {
            if (!Arrays.equals(this.f3252j.get(i), format.f3252j.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static Format m19264a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, @Nullable List<byte[]> list, int i5, float f2, byte[] bArr, int i6, @Nullable ColorInfo colorInfo, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, null, str2, str3, i, i2, i3, i4, f, i5, f2, bArr, i6, colorInfo, -1, -1, -1, -1, -1, 0, null, -1, RecyclerView.FOREVER_NS, list, drmInitData, null);
    }

    /* renamed from: a */
    public static Format m19254a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i, int i2, int i3, @Nullable List<byte[]> list, int i4, @Nullable String str6) {
        return new Format(str, str2, str3, str4, str5, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i2, i3, -1, -1, -1, i4, str6, -1, RecyclerView.FOREVER_NS, list, null, null);
    }

    /* renamed from: a */
    public static Format m19261a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, int i5, @Nullable String str4) {
        return m19262a(str, str2, str3, i, i2, i3, i4, -1, list, drmInitData, i5, str4);
    }

    /* renamed from: a */
    public static Format m19262a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, int i6, @Nullable String str4) {
        return m19263a(str, str2, str3, i, i2, i3, i4, i5, -1, -1, list, drmInitData, i6, str4, (Metadata) null);
    }

    /* renamed from: a */
    public static Format m19263a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, @Nullable List<byte[]> list, @Nullable DrmInitData drmInitData, int i8, @Nullable String str4, @Nullable Metadata metadata) {
        return new Format(str, null, null, str2, str3, i, i2, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i3, i4, i5, i6, i7, i8, str4, -1, RecyclerView.FOREVER_NS, list, drmInitData, metadata);
    }

    /* renamed from: a */
    public static Format m19252a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i, int i2, @Nullable String str6, int i3) {
        return new Format(str, str2, str3, str4, str5, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str6, i3, RecyclerView.FOREVER_NS, null, null, null);
    }

    /* renamed from: a */
    public static Format m19268a(@Nullable String str, String str2, int i, @Nullable String str3) {
        return m19267a(str, str2, i, str3, (DrmInitData) null);
    }

    /* renamed from: a */
    public static Format m19267a(@Nullable String str, String str2, int i, @Nullable String str3, @Nullable DrmInitData drmInitData) {
        return m19260a(str, str2, null, -1, i, str3, -1, drmInitData, RecyclerView.FOREVER_NS, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m19259a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, @Nullable DrmInitData drmInitData, long j) {
        return m19260a(str, str2, str3, i, i2, str4, -1, drmInitData, j, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m19260a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable DrmInitData drmInitData, long j, List<byte[]> list) {
        return new Format(str, null, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, i3, j, list, drmInitData, null);
    }

    /* renamed from: a */
    public static Format m19258a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable List<byte[]> list, @Nullable String str4, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, -1, RecyclerView.FOREVER_NS, list, drmInitData, null);
    }

    /* renamed from: a */
    public static Format m19253a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i, int i2, @Nullable String str6) {
        return new Format(str, str2, str3, str4, str5, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str6, -1, RecyclerView.FOREVER_NS, null, null, null);
    }

    /* renamed from: a */
    public static Format m19266a(@Nullable String str, @Nullable String str2, long j) {
        return new Format(str, null, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, j, null, null, null);
    }

    /* renamed from: a */
    public static Format m19257a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, @Nullable DrmInitData drmInitData) {
        return new Format(str, null, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, RecyclerView.FOREVER_NS, null, drmInitData, null);
    }

    /* renamed from: a */
    public Format m19274a(int i) {
        return new Format(this.f3244b, this.f3245c, this.f3249g, this.f3250h, this.f3247e, this.f3246d, i, this.f3255m, this.f3256n, this.f3257o, this.f3258p, this.f3259q, this.f3261s, this.f3260r, this.f3262t, this.f3263u, this.f3264v, this.f3265w, this.f3266x, this.f3267y, this.f3268z, this.f3241A, this.f3242B, this.f3254l, this.f3252j, this.f3253k, this.f3248f);
    }

    /* renamed from: a */
    public Format m19272a(long j) {
        return new Format(this.f3244b, this.f3245c, this.f3249g, this.f3250h, this.f3247e, this.f3246d, this.f3251i, this.f3255m, this.f3256n, this.f3257o, this.f3258p, this.f3259q, this.f3261s, this.f3260r, this.f3262t, this.f3263u, this.f3264v, this.f3265w, this.f3266x, this.f3267y, this.f3268z, this.f3241A, this.f3242B, j, this.f3252j, this.f3253k, this.f3248f);
    }

    /* renamed from: a */
    public Format m19256a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, int i4, @Nullable String str5) {
        return new Format(str, str2, this.f3249g, str3, str4, i, this.f3251i, i2, i3, this.f3257o, this.f3258p, this.f3259q, this.f3261s, this.f3260r, this.f3262t, this.f3263u, this.f3264v, this.f3265w, this.f3266x, this.f3267y, i4, str5, this.f3242B, this.f3254l, this.f3252j, this.f3253k, this.f3248f);
    }

    /* renamed from: a */
    public Format m19271a(Format format) {
        String str;
        String str2;
        if (this == format) {
            return this;
        }
        int f = MimeTypes.m6168f(this.f3250h);
        String str3 = format.f3244b;
        String str4 = format.f3245c;
        if (str4 == null) {
            str4 = this.f3245c;
        }
        String str5 = ((f == 3 || f == 1) && (str2 = format.f3241A) != null) ? str2 : this.f3241A;
        int i = this.f3246d;
        if (i == -1) {
            i = format.f3246d;
        }
        String str6 = this.f3247e;
        if (str6 == null) {
            String a = C4643i0.m6262a(format.f3247e, f);
            if (C4643i0.m6220i(a).length == 1) {
                str = a;
                float f2 = this.f3257o;
                return new Format(str3, str4, this.f3249g, this.f3250h, str, i, this.f3251i, this.f3255m, this.f3256n, (f2 == -1.0f || f != 2) ? f2 : format.f3257o, this.f3258p, this.f3259q, this.f3261s, this.f3260r, this.f3262t, this.f3263u, this.f3264v, this.f3265w, this.f3266x, this.f3267y, this.f3268z | format.f3268z, str5, this.f3242B, this.f3254l, this.f3252j, DrmInitData.m19185a(format.f3253k, this.f3253k), this.f3248f);
            }
        }
        str = str6;
        float f22 = this.f3257o;
        return new Format(str3, str4, this.f3249g, this.f3250h, str, i, this.f3251i, this.f3255m, this.f3256n, (f22 == -1.0f || f != 2) ? f22 : format.f3257o, this.f3258p, this.f3259q, this.f3261s, this.f3260r, this.f3262t, this.f3263u, this.f3264v, this.f3265w, this.f3266x, this.f3267y, this.f3268z | format.f3268z, str5, this.f3242B, this.f3254l, this.f3252j, DrmInitData.m19185a(format.f3253k, this.f3253k), this.f3248f);
    }

    public Format(Parcel parcel) {
        this.f3244b = parcel.readString();
        this.f3245c = parcel.readString();
        this.f3249g = parcel.readString();
        this.f3250h = parcel.readString();
        this.f3247e = parcel.readString();
        this.f3246d = parcel.readInt();
        this.f3251i = parcel.readInt();
        this.f3255m = parcel.readInt();
        this.f3256n = parcel.readInt();
        this.f3257o = parcel.readFloat();
        this.f3258p = parcel.readInt();
        this.f3259q = parcel.readFloat();
        this.f3261s = C4643i0.m6270a(parcel) ? parcel.createByteArray() : null;
        this.f3260r = parcel.readInt();
        this.f3262t = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.f3263u = parcel.readInt();
        this.f3264v = parcel.readInt();
        this.f3265w = parcel.readInt();
        this.f3266x = parcel.readInt();
        this.f3267y = parcel.readInt();
        this.f3268z = parcel.readInt();
        this.f3241A = parcel.readString();
        this.f3242B = parcel.readInt();
        this.f3254l = parcel.readLong();
        int readInt = parcel.readInt();
        this.f3252j = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f3252j.add(parcel.createByteArray());
        }
        this.f3253k = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.f3248f = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
    }

    /* renamed from: a */
    public Format m19273a(int i, int i2) {
        return new Format(this.f3244b, this.f3245c, this.f3249g, this.f3250h, this.f3247e, this.f3246d, this.f3251i, this.f3255m, this.f3256n, this.f3257o, this.f3258p, this.f3259q, this.f3261s, this.f3260r, this.f3262t, this.f3263u, this.f3264v, this.f3265w, i, i2, this.f3268z, this.f3241A, this.f3242B, this.f3254l, this.f3252j, this.f3253k, this.f3248f);
    }

    /* renamed from: a */
    public Format m19270a(@Nullable DrmInitData drmInitData) {
        return new Format(this.f3244b, this.f3245c, this.f3249g, this.f3250h, this.f3247e, this.f3246d, this.f3251i, this.f3255m, this.f3256n, this.f3257o, this.f3258p, this.f3259q, this.f3261s, this.f3260r, this.f3262t, this.f3263u, this.f3264v, this.f3265w, this.f3266x, this.f3267y, this.f3268z, this.f3241A, this.f3242B, this.f3254l, this.f3252j, drmInitData, this.f3248f);
    }

    /* renamed from: a */
    public Format m19269a(@Nullable Metadata metadata) {
        return new Format(this.f3244b, this.f3245c, this.f3249g, this.f3250h, this.f3247e, this.f3246d, this.f3251i, this.f3255m, this.f3256n, this.f3257o, this.f3258p, this.f3259q, this.f3261s, this.f3260r, this.f3262t, this.f3263u, this.f3264v, this.f3265w, this.f3266x, this.f3267y, this.f3268z, this.f3241A, this.f3242B, this.f3254l, this.f3252j, this.f3253k, metadata);
    }
}
