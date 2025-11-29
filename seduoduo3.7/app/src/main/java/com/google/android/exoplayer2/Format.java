package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.drm.UnsupportedMediaCrypto;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.common.base.Joiner;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = new Parcelable.Creator<Format>() { // from class: com.google.android.exoplayer2.Format.1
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
    };

    /* renamed from: A */
    public final int f13915A;

    /* renamed from: B */
    public final int f13916B;

    /* renamed from: C */
    public final int f13917C;

    /* renamed from: D */
    public final int f13918D;
    @Nullable

    /* renamed from: E */
    public final Class<? extends ExoMediaCrypto> f13919E;

    /* renamed from: F */
    public int f13920F;
    @Nullable

    /* renamed from: a */
    public final String f13921a;
    @Nullable

    /* renamed from: b */
    public final String f13922b;
    @Nullable

    /* renamed from: c */
    public final String f13923c;

    /* renamed from: d */
    public final int f13924d;

    /* renamed from: e */
    public final int f13925e;

    /* renamed from: f */
    public final int f13926f;

    /* renamed from: g */
    public final int f13927g;

    /* renamed from: h */
    public final int f13928h;
    @Nullable

    /* renamed from: i */
    public final String f13929i;
    @Nullable

    /* renamed from: j */
    public final Metadata f13930j;
    @Nullable

    /* renamed from: k */
    public final String f13931k;
    @Nullable

    /* renamed from: l */
    public final String f13932l;

    /* renamed from: m */
    public final int f13933m;

    /* renamed from: n */
    public final List<byte[]> f13934n;
    @Nullable

    /* renamed from: o */
    public final DrmInitData f13935o;

    /* renamed from: p */
    public final long f13936p;

    /* renamed from: q */
    public final int f13937q;

    /* renamed from: r */
    public final int f13938r;

    /* renamed from: s */
    public final float f13939s;

    /* renamed from: t */
    public final int f13940t;

    /* renamed from: u */
    public final float f13941u;
    @Nullable

    /* renamed from: v */
    public final byte[] f13942v;

    /* renamed from: w */
    public final int f13943w;
    @Nullable

    /* renamed from: x */
    public final ColorInfo f13944x;

    /* renamed from: y */
    public final int f13945y;

    /* renamed from: z */
    public final int f13946z;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: A */
        public int f13947A;

        /* renamed from: B */
        public int f13948B;

        /* renamed from: C */
        public int f13949C;
        @Nullable

        /* renamed from: D */
        public Class<? extends ExoMediaCrypto> f13950D;
        @Nullable

        /* renamed from: a */
        public String f13951a;
        @Nullable

        /* renamed from: b */
        public String f13952b;
        @Nullable

        /* renamed from: c */
        public String f13953c;

        /* renamed from: d */
        public int f13954d;

        /* renamed from: e */
        public int f13955e;

        /* renamed from: f */
        public int f13956f;

        /* renamed from: g */
        public int f13957g;
        @Nullable

        /* renamed from: h */
        public String f13958h;
        @Nullable

        /* renamed from: i */
        public Metadata f13959i;
        @Nullable

        /* renamed from: j */
        public String f13960j;
        @Nullable

        /* renamed from: k */
        public String f13961k;

        /* renamed from: l */
        public int f13962l;
        @Nullable

        /* renamed from: m */
        public List<byte[]> f13963m;
        @Nullable

        /* renamed from: n */
        public DrmInitData f13964n;

        /* renamed from: o */
        public long f13965o;

        /* renamed from: p */
        public int f13966p;

        /* renamed from: q */
        public int f13967q;

        /* renamed from: r */
        public float f13968r;

        /* renamed from: s */
        public int f13969s;

        /* renamed from: t */
        public float f13970t;
        @Nullable

        /* renamed from: u */
        public byte[] f13971u;

        /* renamed from: v */
        public int f13972v;
        @Nullable

        /* renamed from: w */
        public ColorInfo f13973w;

        /* renamed from: x */
        public int f13974x;

        /* renamed from: y */
        public int f13975y;

        /* renamed from: z */
        public int f13976z;

        public Builder() {
            this.f13956f = -1;
            this.f13957g = -1;
            this.f13962l = -1;
            this.f13965o = Long.MAX_VALUE;
            this.f13966p = -1;
            this.f13967q = -1;
            this.f13968r = -1.0f;
            this.f13970t = 1.0f;
            this.f13972v = -1;
            this.f13974x = -1;
            this.f13975y = -1;
            this.f13976z = -1;
            this.f13949C = -1;
        }

        /* renamed from: a */
        public Builder m30522a(@Nullable String str) {
            this.f13958h = str;
            return this;
        }

        /* renamed from: b */
        public Builder m30518b(int i) {
            this.f13956f = i;
            return this;
        }

        /* renamed from: c */
        public Builder m30513c(@Nullable String str) {
            this.f13951a = str;
            return this;
        }

        /* renamed from: d */
        public Builder m30510d(@Nullable String str) {
            this.f13952b = str;
            return this;
        }

        /* renamed from: e */
        public Builder m30507e(@Nullable String str) {
            this.f13953c = str;
            return this;
        }

        /* renamed from: f */
        public Builder m30504f(@Nullable String str) {
            this.f13961k = str;
            return this;
        }

        /* renamed from: g */
        public Builder m30503g(int i) {
            this.f13951a = Integer.toString(i);
            return this;
        }

        /* renamed from: h */
        public Builder m30501h(int i) {
            this.f13962l = i;
            return this;
        }

        /* renamed from: i */
        public Builder m30499i(int i) {
            this.f13976z = i;
            return this;
        }

        /* renamed from: j */
        public Builder m30497j(int i) {
            this.f13957g = i;
            return this;
        }

        /* renamed from: k */
        public Builder m30495k(int i) {
            this.f13955e = i;
            return this;
        }

        /* renamed from: l */
        public Builder m30493l(int i) {
            this.f13969s = i;
            return this;
        }

        /* renamed from: m */
        public Builder m30491m(int i) {
            this.f13975y = i;
            return this;
        }

        /* renamed from: n */
        public Builder m30489n(int i) {
            this.f13954d = i;
            return this;
        }

        /* renamed from: o */
        public Builder m30487o(int i) {
            this.f13972v = i;
            return this;
        }

        /* renamed from: p */
        public Builder m30485p(int i) {
            this.f13966p = i;
            return this;
        }

        /* renamed from: a */
        public Builder m30525a(@Nullable Metadata metadata) {
            this.f13959i = metadata;
            return this;
        }

        /* renamed from: b */
        public Builder m30516b(@Nullable String str) {
            this.f13960j = str;
            return this;
        }

        /* renamed from: c */
        public Builder m30515c(int i) {
            this.f13974x = i;
            return this;
        }

        /* renamed from: d */
        public Builder m30512d(int i) {
            this.f13947A = i;
            return this;
        }

        /* renamed from: e */
        public Builder m30509e(int i) {
            this.f13948B = i;
            return this;
        }

        /* renamed from: f */
        public Builder m30506f(int i) {
            this.f13967q = i;
            return this;
        }

        /* renamed from: a */
        public Builder m30521a(@Nullable List<byte[]> list) {
            this.f13963m = list;
            return this;
        }

        /* renamed from: b */
        public Builder m30519b(float f) {
            this.f13970t = f;
            return this;
        }

        /* renamed from: a */
        public Builder m30526a(@Nullable DrmInitData drmInitData) {
            this.f13964n = drmInitData;
            return this;
        }

        /* renamed from: a */
        public Builder m30528a(long j) {
            this.f13965o = j;
            return this;
        }

        /* renamed from: a */
        public Builder m30530a(float f) {
            this.f13968r = f;
            return this;
        }

        /* renamed from: a */
        public Builder m30520a(@Nullable byte[] bArr) {
            this.f13971u = bArr;
            return this;
        }

        /* renamed from: a */
        public Builder m30524a(@Nullable ColorInfo colorInfo) {
            this.f13973w = colorInfo;
            return this;
        }

        /* renamed from: a */
        public Builder m30529a(int i) {
            this.f13949C = i;
            return this;
        }

        /* renamed from: a */
        public Builder m30523a(@Nullable Class<? extends ExoMediaCrypto> cls) {
            this.f13950D = cls;
            return this;
        }

        /* renamed from: a */
        public Format m30531a() {
            return new Format(this);
        }

        public Builder(Format format) {
            this.f13951a = format.f13921a;
            this.f13952b = format.f13922b;
            this.f13953c = format.f13923c;
            this.f13954d = format.f13924d;
            this.f13955e = format.f13925e;
            this.f13956f = format.f13926f;
            this.f13957g = format.f13927g;
            this.f13958h = format.f13929i;
            this.f13959i = format.f13930j;
            this.f13960j = format.f13931k;
            this.f13961k = format.f13932l;
            this.f13962l = format.f13933m;
            this.f13963m = format.f13934n;
            this.f13964n = format.f13935o;
            this.f13965o = format.f13936p;
            this.f13966p = format.f13937q;
            this.f13967q = format.f13938r;
            this.f13968r = format.f13939s;
            this.f13969s = format.f13940t;
            this.f13970t = format.f13941u;
            this.f13971u = format.f13942v;
            this.f13972v = format.f13943w;
            this.f13973w = format.f13944x;
            this.f13974x = format.f13945y;
            this.f13975y = format.f13946z;
            this.f13976z = format.f13915A;
            this.f13947A = format.f13916B;
            this.f13948B = format.f13917C;
            this.f13949C = format.f13918D;
            this.f13950D = format.f13919E;
        }
    }

    /* renamed from: a */
    public Builder m30541a() {
        return new Builder();
    }

    /* renamed from: b */
    public int m30538b() {
        int i;
        int i2 = this.f13937q;
        if (i2 == -1 || (i = this.f13938r) == -1) {
            return -1;
        }
        return i2 * i;
    }

    /* renamed from: c */
    public Format m30536c(Format format) {
        Metadata metadata;
        String str;
        if (this == format) {
            return this;
        }
        int g = MimeTypes.m25571g(this.f13932l);
        String str2 = format.f13921a;
        String str3 = format.f13922b;
        if (str3 == null) {
            str3 = this.f13922b;
        }
        String str4 = this.f13923c;
        if ((g == 3 || g == 1) && (str = format.f13923c) != null) {
            str4 = str;
        }
        int i = this.f13926f;
        if (i == -1) {
            i = format.f13926f;
        }
        int i2 = this.f13927g;
        if (i2 == -1) {
            i2 = format.f13927g;
        }
        String str5 = this.f13929i;
        if (str5 == null) {
            String b = Util.m25295b(format.f13929i, g);
            if (Util.m25263j(b).length == 1) {
                str5 = b;
            }
        }
        Metadata metadata2 = this.f13930j;
        if (metadata2 == null) {
            metadata = format.f13930j;
        } else {
            metadata = metadata2.m28502a(format.f13930j);
        }
        float f = this.f13939s;
        if (f == -1.0f && g == 2) {
            f = format.f13939s;
        }
        int i3 = this.f13924d | format.f13924d;
        return m30541a().m30513c(str2).m30510d(str3).m30507e(str4).m30489n(i3).m30495k(this.f13925e | format.f13925e).m30518b(i).m30497j(i2).m30522a(str5).m30525a(metadata).m30526a(DrmInitData.m29490a(format.f13935o, this.f13935o)).m30530a(f).m30531a();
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
        int i2 = this.f13920F;
        return (i2 == 0 || (i = format.f13920F) == 0 || i2 == i) && this.f13924d == format.f13924d && this.f13925e == format.f13925e && this.f13926f == format.f13926f && this.f13927g == format.f13927g && this.f13933m == format.f13933m && this.f13936p == format.f13936p && this.f13937q == format.f13937q && this.f13938r == format.f13938r && this.f13940t == format.f13940t && this.f13943w == format.f13943w && this.f13945y == format.f13945y && this.f13946z == format.f13946z && this.f13915A == format.f13915A && this.f13916B == format.f13916B && this.f13917C == format.f13917C && this.f13918D == format.f13918D && Float.compare(this.f13939s, format.f13939s) == 0 && Float.compare(this.f13941u, format.f13941u) == 0 && Util.m25334a(this.f13919E, format.f13919E) && Util.m25334a((Object) this.f13921a, (Object) format.f13921a) && Util.m25334a((Object) this.f13922b, (Object) format.f13922b) && Util.m25334a((Object) this.f13929i, (Object) format.f13929i) && Util.m25334a((Object) this.f13931k, (Object) format.f13931k) && Util.m25334a((Object) this.f13932l, (Object) format.f13932l) && Util.m25334a((Object) this.f13923c, (Object) format.f13923c) && Arrays.equals(this.f13942v, format.f13942v) && Util.m25334a(this.f13930j, format.f13930j) && Util.m25334a(this.f13944x, format.f13944x) && Util.m25334a(this.f13935o, format.f13935o) && m30540a(format);
    }

    public int hashCode() {
        if (this.f13920F == 0) {
            String str = this.f13921a;
            int i = 0;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f13922b;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f13923c;
            int hashCode3 = (((((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f13924d) * 31) + this.f13925e) * 31) + this.f13926f) * 31) + this.f13927g) * 31;
            String str4 = this.f13929i;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.f13930j;
            int hashCode5 = (hashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.f13931k;
            int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f13932l;
            int hashCode7 = (((((((((((((((((((((((((((((hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.f13933m) * 31) + ((int) this.f13936p)) * 31) + this.f13937q) * 31) + this.f13938r) * 31) + Float.floatToIntBits(this.f13939s)) * 31) + this.f13940t) * 31) + Float.floatToIntBits(this.f13941u)) * 31) + this.f13943w) * 31) + this.f13945y) * 31) + this.f13946z) * 31) + this.f13915A) * 31) + this.f13916B) * 31) + this.f13917C) * 31) + this.f13918D) * 31;
            Class<? extends ExoMediaCrypto> cls = this.f13919E;
            if (cls != null) {
                i = cls.hashCode();
            }
            this.f13920F = hashCode7 + i;
        }
        return this.f13920F;
    }

    public String toString() {
        String str = this.f13921a;
        String str2 = this.f13922b;
        String str3 = this.f13931k;
        String str4 = this.f13932l;
        String str5 = this.f13929i;
        int i = this.f13928h;
        String str6 = this.f13923c;
        int i2 = this.f13937q;
        int i3 = this.f13938r;
        float f = this.f13939s;
        int i4 = this.f13945y;
        int i5 = this.f13946z;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 104 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length());
        sb.append("Format(");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str4);
        sb.append(", ");
        sb.append(str5);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(str6);
        sb.append(", [");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(f);
        sb.append("], [");
        sb.append(i4);
        sb.append(", ");
        sb.append(i5);
        sb.append("])");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f13921a);
        parcel.writeString(this.f13922b);
        parcel.writeString(this.f13923c);
        parcel.writeInt(this.f13924d);
        parcel.writeInt(this.f13925e);
        parcel.writeInt(this.f13926f);
        parcel.writeInt(this.f13927g);
        parcel.writeString(this.f13929i);
        boolean z = false;
        parcel.writeParcelable(this.f13930j, 0);
        parcel.writeString(this.f13931k);
        parcel.writeString(this.f13932l);
        parcel.writeInt(this.f13933m);
        int size = this.f13934n.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.f13934n.get(i2));
        }
        parcel.writeParcelable(this.f13935o, 0);
        parcel.writeLong(this.f13936p);
        parcel.writeInt(this.f13937q);
        parcel.writeInt(this.f13938r);
        parcel.writeFloat(this.f13939s);
        parcel.writeInt(this.f13940t);
        parcel.writeFloat(this.f13941u);
        if (this.f13942v != null) {
            z = true;
        }
        Util.m25344a(parcel, z);
        byte[] bArr = this.f13942v;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f13943w);
        parcel.writeParcelable(this.f13944x, i);
        parcel.writeInt(this.f13945y);
        parcel.writeInt(this.f13946z);
        parcel.writeInt(this.f13915A);
        parcel.writeInt(this.f13916B);
        parcel.writeInt(this.f13917C);
        parcel.writeInt(this.f13918D);
    }

    public Format(Builder builder) {
        this.f13921a = builder.f13951a;
        this.f13922b = builder.f13952b;
        this.f13923c = Util.m25266g(builder.f13953c);
        this.f13924d = builder.f13954d;
        this.f13925e = builder.f13955e;
        this.f13926f = builder.f13956f;
        this.f13927g = builder.f13957g;
        int i = this.f13927g;
        this.f13928h = i == -1 ? this.f13926f : i;
        this.f13929i = builder.f13958h;
        this.f13930j = builder.f13959i;
        this.f13931k = builder.f13960j;
        this.f13932l = builder.f13961k;
        this.f13933m = builder.f13962l;
        this.f13934n = builder.f13963m == null ? Collections.emptyList() : builder.f13963m;
        this.f13935o = builder.f13964n;
        this.f13936p = builder.f13965o;
        this.f13937q = builder.f13966p;
        this.f13938r = builder.f13967q;
        this.f13939s = builder.f13968r;
        int i2 = 0;
        this.f13940t = builder.f13969s == -1 ? 0 : builder.f13969s;
        this.f13941u = builder.f13970t == -1.0f ? 1.0f : builder.f13970t;
        this.f13942v = builder.f13971u;
        this.f13943w = builder.f13972v;
        this.f13944x = builder.f13973w;
        this.f13945y = builder.f13974x;
        this.f13946z = builder.f13975y;
        this.f13915A = builder.f13976z;
        this.f13916B = builder.f13947A == -1 ? 0 : builder.f13947A;
        this.f13917C = builder.f13948B != -1 ? builder.f13948B : i2;
        this.f13918D = builder.f13949C;
        if (builder.f13950D != null || this.f13935o == null) {
            this.f13919E = builder.f13950D;
        } else {
            this.f13919E = UnsupportedMediaCrypto.class;
        }
    }

    /* renamed from: b */
    public static String m30537b(@Nullable Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.f13921a);
        sb.append(", mimeType=");
        sb.append(format.f13932l);
        if (format.f13928h != -1) {
            sb.append(", bitrate=");
            sb.append(format.f13928h);
        }
        if (format.f13929i != null) {
            sb.append(", codecs=");
            sb.append(format.f13929i);
        }
        if (format.f13935o != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (true) {
                DrmInitData drmInitData = format.f13935o;
                if (i >= drmInitData.f14959d) {
                    break;
                }
                UUID uuid = drmInitData.m29493a(i).f14961b;
                if (uuid.equals(C2980C.f13729b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(C2980C.f13730c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(C2980C.f13732e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(C2980C.f13731d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(C2980C.f13728a)) {
                    linkedHashSet.add("universal");
                } else {
                    String valueOf = String.valueOf(uuid);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 10);
                    sb2.append("unknown (");
                    sb2.append(valueOf);
                    sb2.append(")");
                    linkedHashSet.add(sb2.toString());
                }
                i++;
            }
            sb.append(", drm=[");
            sb.append(Joiner.m19078a(',').m19076a((Iterable<?>) linkedHashSet));
            sb.append(']');
        }
        if (!(format.f13937q == -1 || format.f13938r == -1)) {
            sb.append(", res=");
            sb.append(format.f13937q);
            sb.append("x");
            sb.append(format.f13938r);
        }
        if (format.f13939s != -1.0f) {
            sb.append(", fps=");
            sb.append(format.f13939s);
        }
        if (format.f13945y != -1) {
            sb.append(", channels=");
            sb.append(format.f13945y);
        }
        if (format.f13946z != -1) {
            sb.append(", sample_rate=");
            sb.append(format.f13946z);
        }
        if (format.f13923c != null) {
            sb.append(", language=");
            sb.append(format.f13923c);
        }
        if (format.f13922b != null) {
            sb.append(", label=");
            sb.append(format.f13922b);
        }
        if ((format.f13925e & SKWinNTUtils.MEM_DECOMMIT) != 0) {
            sb.append(", trick-play-track");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public Format m30539a(@Nullable Class<? extends ExoMediaCrypto> cls) {
        return m30541a().m30523a(cls).m30531a();
    }

    /* renamed from: a */
    public boolean m30540a(Format format) {
        if (this.f13934n.size() != format.f13934n.size()) {
            return false;
        }
        for (int i = 0; i < this.f13934n.size(); i++) {
            if (!Arrays.equals(this.f13934n.get(i), format.f13934n.get(i))) {
                return false;
            }
        }
        return true;
    }

    public Format(Parcel parcel) {
        this.f13921a = parcel.readString();
        this.f13922b = parcel.readString();
        this.f13923c = parcel.readString();
        this.f13924d = parcel.readInt();
        this.f13925e = parcel.readInt();
        this.f13926f = parcel.readInt();
        this.f13927g = parcel.readInt();
        int i = this.f13927g;
        this.f13928h = i == -1 ? this.f13926f : i;
        this.f13929i = parcel.readString();
        this.f13930j = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
        this.f13931k = parcel.readString();
        this.f13932l = parcel.readString();
        this.f13933m = parcel.readInt();
        int readInt = parcel.readInt();
        this.f13934n = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            List<byte[]> list = this.f13934n;
            byte[] createByteArray = parcel.createByteArray();
            Assertions.m25717a(createByteArray);
            list.add(createByteArray);
        }
        this.f13935o = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.f13936p = parcel.readLong();
        this.f13937q = parcel.readInt();
        this.f13938r = parcel.readInt();
        this.f13939s = parcel.readFloat();
        this.f13940t = parcel.readInt();
        this.f13941u = parcel.readFloat();
        Class cls = null;
        this.f13942v = Util.m25345a(parcel) ? parcel.createByteArray() : null;
        this.f13943w = parcel.readInt();
        this.f13944x = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.f13945y = parcel.readInt();
        this.f13946z = parcel.readInt();
        this.f13915A = parcel.readInt();
        this.f13916B = parcel.readInt();
        this.f13917C = parcel.readInt();
        this.f13918D = parcel.readInt();
        this.f13919E = this.f13935o != null ? UnsupportedMediaCrypto.class : cls;
    }
}
