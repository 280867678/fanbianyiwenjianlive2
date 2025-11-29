package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.amazonaws.services.p092s3.internal.Constants;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.video.ColorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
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
    public static final int f17189a = -1;

    /* renamed from: b */
    public static final long f17190b = Long.MAX_VALUE;
    @AbstractC0209ag

    /* renamed from: A */
    public final String f17191A;

    /* renamed from: B */
    public final int f17192B;

    /* renamed from: C */
    private int f17193C;
    @AbstractC0209ag

    /* renamed from: c */
    public final String f17194c;

    /* renamed from: d */
    public final int f17195d;
    @AbstractC0209ag

    /* renamed from: e */
    public final String f17196e;
    @AbstractC0209ag

    /* renamed from: f */
    public final Metadata f17197f;
    @AbstractC0209ag

    /* renamed from: g */
    public final String f17198g;
    @AbstractC0209ag

    /* renamed from: h */
    public final String f17199h;

    /* renamed from: i */
    public final int f17200i;

    /* renamed from: j */
    public final List<byte[]> f17201j;
    @AbstractC0209ag

    /* renamed from: k */
    public final DrmInitData f17202k;

    /* renamed from: l */
    public final long f17203l;

    /* renamed from: m */
    public final int f17204m;

    /* renamed from: n */
    public final int f17205n;

    /* renamed from: o */
    public final float f17206o;

    /* renamed from: p */
    public final int f17207p;

    /* renamed from: q */
    public final float f17208q;

    /* renamed from: r */
    public final int f17209r;
    @AbstractC0209ag

    /* renamed from: s */
    public final byte[] f17210s;
    @AbstractC0209ag

    /* renamed from: t */
    public final ColorInfo f17211t;

    /* renamed from: u */
    public final int f17212u;

    /* renamed from: v */
    public final int f17213v;

    /* renamed from: w */
    public final int f17214w;

    /* renamed from: x */
    public final int f17215x;

    /* renamed from: y */
    public final int f17216y;

    /* renamed from: z */
    public final int f17217z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public static Format m51124a(@AbstractC0209ag String str, @AbstractC0209ag String str2, String str3, String str4, int i, int i2, int i3, float f, List<byte[]> list, int i4) {
        return new Format(str, str2, str3, str4, i, -1, i2, i3, f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i4, null, -1, Long.MAX_VALUE, list, null, null);
    }

    /* renamed from: a */
    public static Format m51134a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, @AbstractC0209ag DrmInitData drmInitData) {
        return m51136a(str, str2, str3, i, i2, i3, i4, f, list, -1, -1.0f, drmInitData);
    }

    /* renamed from: a */
    public static Format m51136a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, @AbstractC0209ag DrmInitData drmInitData) {
        return m51135a(str, str2, str3, i, i2, i3, i4, f, list, i5, f2, (byte[]) null, -1, (ColorInfo) null, drmInitData);
    }

    /* renamed from: a */
    public static Format m51135a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, byte[] bArr, int i6, @AbstractC0209ag ColorInfo colorInfo, @AbstractC0209ag DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, i2, i3, i4, f, i5, f2, bArr, i6, colorInfo, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    /* renamed from: a */
    public static Format m51123a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, @AbstractC0209ag String str4, int i, int i2, int i3, List<byte[]> list, int i4, @AbstractC0209ag String str5) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i2, i3, -1, -1, -1, i4, str5, -1, Long.MAX_VALUE, list, null, null);
    }

    /* renamed from: a */
    public static Format m51130a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, int i3, int i4, List<byte[]> list, @AbstractC0209ag DrmInitData drmInitData, int i5, @AbstractC0209ag String str4) {
        return m51132a(str, str2, str3, i, i2, i3, i4, -1, list, drmInitData, i5, str4);
    }

    /* renamed from: a */
    public static Format m51132a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, int i3, int i4, int i5, List<byte[]> list, @AbstractC0209ag DrmInitData drmInitData, int i6, @AbstractC0209ag String str4) {
        return m51133a(str, str2, str3, i, i2, i3, i4, i5, -1, -1, list, drmInitData, i6, str4, (Metadata) null);
    }

    /* renamed from: a */
    public static Format m51133a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, List<byte[]> list, @AbstractC0209ag DrmInitData drmInitData, int i8, @AbstractC0209ag String str4, @AbstractC0209ag Metadata metadata) {
        return new Format(str, null, str2, str3, i, i2, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i3, i4, i5, i6, i7, i8, str4, -1, Long.MAX_VALUE, list, drmInitData, metadata);
    }

    /* renamed from: a */
    public static Format m51122a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, @AbstractC0209ag String str4, int i, int i2, @AbstractC0209ag String str5) {
        return m51121a(str, str2, str3, str4, i, i2, str5, -1);
    }

    /* renamed from: a */
    public static Format m51121a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, @AbstractC0209ag String str4, int i, int i2, @AbstractC0209ag String str5, int i3) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, i3, Long.MAX_VALUE, null, null, null);
    }

    /* renamed from: a */
    public static Format m51139a(@AbstractC0209ag String str, String str2, int i, @AbstractC0209ag String str3) {
        return m51138a(str, str2, i, str3, (DrmInitData) null);
    }

    /* renamed from: a */
    public static Format m51138a(@AbstractC0209ag String str, String str2, int i, @AbstractC0209ag String str3, @AbstractC0209ag DrmInitData drmInitData) {
        return m51128a(str, str2, (String) null, -1, i, str3, -1, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m51129a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, @AbstractC0209ag String str4, int i3, @AbstractC0209ag DrmInitData drmInitData) {
        return m51128a(str, str2, str3, i, i2, str4, i3, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m51127a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, @AbstractC0209ag String str4, @AbstractC0209ag DrmInitData drmInitData, long j) {
        return m51128a(str, str2, str3, i, i2, str4, -1, drmInitData, j, Collections.emptyList());
    }

    /* renamed from: a */
    public static Format m51128a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, @AbstractC0209ag String str4, int i3, @AbstractC0209ag DrmInitData drmInitData, long j, List<byte[]> list) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, i3, j, list, drmInitData, null);
    }

    /* renamed from: a */
    public static Format m51126a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, List<byte[]> list, @AbstractC0209ag String str4, @AbstractC0209ag DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    /* renamed from: b */
    public static Format m51118b(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, @AbstractC0209ag String str4, int i, int i2, @AbstractC0209ag String str5) {
        return new Format(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, -1, Long.MAX_VALUE, null, null, null);
    }

    /* renamed from: a */
    public static Format m51137a(@AbstractC0209ag String str, @AbstractC0209ag String str2, long j) {
        return new Format(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, j, null, null, null);
    }

    /* renamed from: a */
    public static Format m51125a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, @AbstractC0209ag DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, drmInitData, null);
    }

    Format(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, @AbstractC0209ag String str4, int i, int i2, int i3, int i4, float f, int i5, float f2, @AbstractC0209ag byte[] bArr, int i6, @AbstractC0209ag ColorInfo colorInfo, int i7, int i8, int i9, int i10, int i11, int i12, @AbstractC0209ag String str5, int i13, long j, @AbstractC0209ag List<byte[]> list, @AbstractC0209ag DrmInitData drmInitData, @AbstractC0209ag Metadata metadata) {
        this.f17194c = str;
        this.f17198g = str2;
        this.f17199h = str3;
        this.f17196e = str4;
        this.f17195d = i;
        this.f17200i = i2;
        this.f17204m = i3;
        this.f17205n = i4;
        this.f17206o = f;
        int i14 = 0;
        int i15 = i5;
        this.f17207p = i15 == -1 ? 0 : i15;
        this.f17208q = f2 == -1.0f ? 1.0f : f2;
        this.f17210s = bArr;
        this.f17209r = i6;
        this.f17211t = colorInfo;
        this.f17212u = i7;
        this.f17213v = i8;
        this.f17214w = i9;
        int i16 = i10;
        this.f17215x = i16 == -1 ? 0 : i16;
        this.f17216y = i11 != -1 ? i11 : i14;
        this.f17217z = i12;
        this.f17191A = str5;
        this.f17192B = i13;
        this.f17203l = j;
        this.f17201j = list == null ? Collections.emptyList() : list;
        this.f17202k = drmInitData;
        this.f17197f = metadata;
    }

    Format(Parcel parcel) {
        this.f17194c = parcel.readString();
        this.f17198g = parcel.readString();
        this.f17199h = parcel.readString();
        this.f17196e = parcel.readString();
        this.f17195d = parcel.readInt();
        this.f17200i = parcel.readInt();
        this.f17204m = parcel.readInt();
        this.f17205n = parcel.readInt();
        this.f17206o = parcel.readFloat();
        this.f17207p = parcel.readInt();
        this.f17208q = parcel.readFloat();
        this.f17210s = C6812ad.m47785a(parcel) ? parcel.createByteArray() : null;
        this.f17209r = parcel.readInt();
        this.f17211t = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.f17212u = parcel.readInt();
        this.f17213v = parcel.readInt();
        this.f17214w = parcel.readInt();
        this.f17215x = parcel.readInt();
        this.f17216y = parcel.readInt();
        this.f17217z = parcel.readInt();
        this.f17191A = parcel.readString();
        this.f17192B = parcel.readInt();
        this.f17203l = parcel.readLong();
        int readInt = parcel.readInt();
        this.f17201j = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f17201j.add(parcel.createByteArray());
        }
        this.f17202k = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.f17197f = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
    }

    /* renamed from: a */
    public Format m51145a(int i) {
        return new Format(this.f17194c, this.f17198g, this.f17199h, this.f17196e, this.f17195d, i, this.f17204m, this.f17205n, this.f17206o, this.f17207p, this.f17208q, this.f17210s, this.f17209r, this.f17211t, this.f17212u, this.f17213v, this.f17214w, this.f17215x, this.f17216y, this.f17217z, this.f17191A, this.f17192B, this.f17203l, this.f17201j, this.f17202k, this.f17197f);
    }

    /* renamed from: a */
    public Format m51143a(long j) {
        return new Format(this.f17194c, this.f17198g, this.f17199h, this.f17196e, this.f17195d, this.f17200i, this.f17204m, this.f17205n, this.f17206o, this.f17207p, this.f17208q, this.f17210s, this.f17209r, this.f17211t, this.f17212u, this.f17213v, this.f17214w, this.f17215x, this.f17216y, this.f17217z, this.f17191A, this.f17192B, j, this.f17201j, this.f17202k, this.f17197f);
    }

    /* renamed from: a */
    public Format m51131a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3, int i, int i2, int i3, int i4, @AbstractC0209ag String str4) {
        return new Format(str, this.f17198g, str2, str3, i, this.f17200i, i2, i3, this.f17206o, this.f17207p, this.f17208q, this.f17210s, this.f17209r, this.f17211t, this.f17212u, this.f17213v, this.f17214w, this.f17215x, this.f17216y, i4, str4, this.f17192B, this.f17203l, this.f17201j, this.f17202k, this.f17197f);
    }

    /* renamed from: a */
    public Format m51142a(Format format) {
        if (this == format) {
            return this;
        }
        String str = format.f17194c;
        String str2 = this.f17196e;
        if (str2 == null) {
            str2 = format.f17196e;
        }
        String str3 = str2;
        int i = this.f17195d;
        if (i == -1) {
            i = format.f17195d;
        }
        int i2 = i;
        float f = this.f17206o;
        if (f == -1.0f) {
            f = format.f17206o;
        }
        float f2 = f;
        int i3 = this.f17217z | format.f17217z;
        String str4 = this.f17191A;
        if (str4 == null) {
            str4 = format.f17191A;
        }
        return new Format(str, this.f17198g, this.f17199h, str3, i2, this.f17200i, this.f17204m, this.f17205n, f2, this.f17207p, this.f17208q, this.f17210s, this.f17209r, this.f17211t, this.f17212u, this.f17213v, this.f17214w, this.f17215x, this.f17216y, i3, str4, this.f17192B, this.f17203l, this.f17201j, DrmInitData.m50728a(format.f17202k, this.f17202k), this.f17197f);
    }

    /* renamed from: a */
    public Format m51144a(int i, int i2) {
        return new Format(this.f17194c, this.f17198g, this.f17199h, this.f17196e, this.f17195d, this.f17200i, this.f17204m, this.f17205n, this.f17206o, this.f17207p, this.f17208q, this.f17210s, this.f17209r, this.f17211t, this.f17212u, this.f17213v, this.f17214w, i, i2, this.f17217z, this.f17191A, this.f17192B, this.f17203l, this.f17201j, this.f17202k, this.f17197f);
    }

    /* renamed from: a */
    public Format m51141a(@AbstractC0209ag DrmInitData drmInitData) {
        return new Format(this.f17194c, this.f17198g, this.f17199h, this.f17196e, this.f17195d, this.f17200i, this.f17204m, this.f17205n, this.f17206o, this.f17207p, this.f17208q, this.f17210s, this.f17209r, this.f17211t, this.f17212u, this.f17213v, this.f17214w, this.f17215x, this.f17216y, this.f17217z, this.f17191A, this.f17192B, this.f17203l, this.f17201j, drmInitData, this.f17197f);
    }

    /* renamed from: a */
    public Format m51140a(@AbstractC0209ag Metadata metadata) {
        return new Format(this.f17194c, this.f17198g, this.f17199h, this.f17196e, this.f17195d, this.f17200i, this.f17204m, this.f17205n, this.f17206o, this.f17207p, this.f17208q, this.f17210s, this.f17209r, this.f17211t, this.f17212u, this.f17213v, this.f17214w, this.f17215x, this.f17216y, this.f17217z, this.f17191A, this.f17192B, this.f17203l, this.f17201j, this.f17202k, metadata);
    }

    /* renamed from: b */
    public Format m51120b(int i) {
        return new Format(this.f17194c, this.f17198g, this.f17199h, this.f17196e, this.f17195d, this.f17200i, this.f17204m, this.f17205n, this.f17206o, i, this.f17208q, this.f17210s, this.f17209r, this.f17211t, this.f17212u, this.f17213v, this.f17214w, this.f17215x, this.f17216y, this.f17217z, this.f17191A, this.f17192B, this.f17203l, this.f17201j, this.f17202k, this.f17197f);
    }

    /* renamed from: a */
    public int m51146a() {
        int i;
        int i2 = this.f17204m;
        if (i2 == -1 || (i = this.f17205n) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public String toString() {
        return "Format(" + this.f17194c + ", " + this.f17198g + ", " + this.f17199h + ", " + this.f17195d + ", " + this.f17191A + ", [" + this.f17204m + ", " + this.f17205n + ", " + this.f17206o + "], [" + this.f17212u + ", " + this.f17213v + "])";
    }

    public int hashCode() {
        if (this.f17193C == 0) {
            String str = this.f17194c;
            int i = 0;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f17198g;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f17199h;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f17196e;
            int hashCode4 = (((((((((((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f17195d) * 31) + this.f17204m) * 31) + this.f17205n) * 31) + this.f17212u) * 31) + this.f17213v) * 31;
            String str5 = this.f17191A;
            int hashCode5 = (((hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.f17192B) * 31;
            DrmInitData drmInitData = this.f17202k;
            int hashCode6 = (hashCode5 + (drmInitData == null ? 0 : drmInitData.hashCode())) * 31;
            Metadata metadata = this.f17197f;
            if (metadata != null) {
                i = metadata.hashCode();
            }
            this.f17193C = hashCode6 + i;
        }
        return this.f17193C;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        return this.f17195d == format.f17195d && this.f17200i == format.f17200i && this.f17204m == format.f17204m && this.f17205n == format.f17205n && this.f17206o == format.f17206o && this.f17207p == format.f17207p && this.f17208q == format.f17208q && this.f17209r == format.f17209r && this.f17212u == format.f17212u && this.f17213v == format.f17213v && this.f17214w == format.f17214w && this.f17215x == format.f17215x && this.f17216y == format.f17216y && this.f17203l == format.f17203l && this.f17217z == format.f17217z && C6812ad.m47778a((Object) this.f17194c, (Object) format.f17194c) && C6812ad.m47778a((Object) this.f17191A, (Object) format.f17191A) && this.f17192B == format.f17192B && C6812ad.m47778a((Object) this.f17198g, (Object) format.f17198g) && C6812ad.m47778a((Object) this.f17199h, (Object) format.f17199h) && C6812ad.m47778a((Object) this.f17196e, (Object) format.f17196e) && C6812ad.m47778a(this.f17202k, format.f17202k) && C6812ad.m47778a(this.f17197f, format.f17197f) && C6812ad.m47778a(this.f17211t, format.f17211t) && Arrays.equals(this.f17210s, format.f17210s) && m51119b(format);
    }

    /* renamed from: b */
    public boolean m51119b(Format format) {
        if (this.f17201j.size() != format.f17201j.size()) {
            return false;
        }
        for (int i = 0; i < this.f17201j.size(); i++) {
            if (!Arrays.equals(this.f17201j.get(i), format.f17201j.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static String m51117c(Format format) {
        if (format == null) {
            return Constants.f8361n;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.f17194c);
        sb.append(", mimeType=");
        sb.append(format.f17199h);
        if (format.f17195d != -1) {
            sb.append(", bitrate=");
            sb.append(format.f17195d);
        }
        if (!(format.f17204m == -1 || format.f17205n == -1)) {
            sb.append(", res=");
            sb.append(format.f17204m);
            sb.append("x");
            sb.append(format.f17205n);
        }
        if (format.f17206o != -1.0f) {
            sb.append(", fps=");
            sb.append(format.f17206o);
        }
        if (format.f17212u != -1) {
            sb.append(", channels=");
            sb.append(format.f17212u);
        }
        if (format.f17213v != -1) {
            sb.append(", sample_rate=");
            sb.append(format.f17213v);
        }
        if (format.f17191A != null) {
            sb.append(", language=");
            sb.append(format.f17191A);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17194c);
        parcel.writeString(this.f17198g);
        parcel.writeString(this.f17199h);
        parcel.writeString(this.f17196e);
        parcel.writeInt(this.f17195d);
        parcel.writeInt(this.f17200i);
        parcel.writeInt(this.f17204m);
        parcel.writeInt(this.f17205n);
        parcel.writeFloat(this.f17206o);
        parcel.writeInt(this.f17207p);
        parcel.writeFloat(this.f17208q);
        C6812ad.m47784a(parcel, this.f17210s != null);
        byte[] bArr = this.f17210s;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f17209r);
        parcel.writeParcelable(this.f17211t, i);
        parcel.writeInt(this.f17212u);
        parcel.writeInt(this.f17213v);
        parcel.writeInt(this.f17214w);
        parcel.writeInt(this.f17215x);
        parcel.writeInt(this.f17216y);
        parcel.writeInt(this.f17217z);
        parcel.writeString(this.f17191A);
        parcel.writeInt(this.f17192B);
        parcel.writeLong(this.f17203l);
        int size = this.f17201j.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.f17201j.get(i2));
        }
        parcel.writeParcelable(this.f17202k, 0);
        parcel.writeParcelable(this.f17197f, 0);
    }
}
