package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class DataSpec {

    /* renamed from: a */
    public final Uri f19106a;

    /* renamed from: b */
    public final long f19107b;

    /* renamed from: c */
    public final int f19108c;
    @Nullable

    /* renamed from: d */
    public final byte[] f19109d;

    /* renamed from: e */
    public final Map<String, String> f19110e;
    @Deprecated

    /* renamed from: f */
    public final long f19111f;

    /* renamed from: g */
    public final long f19112g;

    /* renamed from: h */
    public final long f19113h;
    @Nullable

    /* renamed from: i */
    public final String f19114i;

    /* renamed from: j */
    public final int f19115j;
    @Nullable

    /* renamed from: k */
    public final Object f19116k;

    /* loaded from: classes.dex */
    public static final class Builder {
        @Nullable

        /* renamed from: a */
        public Uri f19117a;

        /* renamed from: b */
        public long f19118b;

        /* renamed from: c */
        public int f19119c;
        @Nullable

        /* renamed from: d */
        public byte[] f19120d;

        /* renamed from: e */
        public Map<String, String> f19121e;

        /* renamed from: f */
        public long f19122f;

        /* renamed from: g */
        public long f19123g;
        @Nullable

        /* renamed from: h */
        public String f19124h;

        /* renamed from: i */
        public int f19125i;
        @Nullable

        /* renamed from: j */
        public Object f19126j;

        /* renamed from: a */
        public Builder m26005a(Uri uri) {
            this.f19117a = uri;
            return this;
        }

        /* renamed from: b */
        public Builder m25999b(String str) {
            this.f19117a = Uri.parse(str);
            return this;
        }

        /* renamed from: c */
        public Builder m25998c(long j) {
            this.f19118b = j;
            return this;
        }

        public Builder() {
            this.f19119c = 1;
            this.f19121e = Collections.emptyMap();
            this.f19123g = -1L;
        }

        /* renamed from: a */
        public Builder m26002a(@Nullable byte[] bArr) {
            this.f19120d = bArr;
            return this;
        }

        /* renamed from: b */
        public Builder m26001b(int i) {
            this.f19119c = i;
            return this;
        }

        /* renamed from: a */
        public Builder m26003a(Map<String, String> map) {
            this.f19121e = map;
            return this;
        }

        /* renamed from: b */
        public Builder m26000b(long j) {
            this.f19122f = j;
            return this;
        }

        /* renamed from: a */
        public Builder m26006a(long j) {
            this.f19123g = j;
            return this;
        }

        /* renamed from: a */
        public Builder m26004a(@Nullable String str) {
            this.f19124h = str;
            return this;
        }

        public Builder(DataSpec dataSpec) {
            this.f19117a = dataSpec.f19106a;
            this.f19118b = dataSpec.f19107b;
            this.f19119c = dataSpec.f19108c;
            this.f19120d = dataSpec.f19109d;
            this.f19121e = dataSpec.f19110e;
            this.f19122f = dataSpec.f19112g;
            this.f19123g = dataSpec.f19113h;
            this.f19124h = dataSpec.f19114i;
            this.f19125i = dataSpec.f19115j;
            this.f19126j = dataSpec.f19116k;
        }

        /* renamed from: a */
        public Builder m26007a(int i) {
            this.f19125i = i;
            return this;
        }

        /* renamed from: a */
        public DataSpec m26008a() {
            Assertions.m25711b(this.f19117a, "The uri must be set.");
            return new DataSpec(this.f19117a, this.f19118b, this.f19119c, this.f19120d, this.f19121e, this.f19122f, this.f19123g, this.f19124h, this.f19125i, this.f19126j);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface HttpMethod {
    }

    /* renamed from: a */
    public static String m26013a(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public boolean m26009b(int i) {
        return (this.f19115j & i) == i;
    }

    public String toString() {
        String b = m26010b();
        String valueOf = String.valueOf(this.f19106a);
        long j = this.f19112g;
        long j2 = this.f19113h;
        String str = this.f19114i;
        int i = this.f19115j;
        StringBuilder sb = new StringBuilder(String.valueOf(b).length() + 70 + String.valueOf(valueOf).length() + String.valueOf(str).length());
        sb.append("DataSpec[");
        sb.append(b);
        sb.append(" ");
        sb.append(valueOf);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append(", ");
        sb.append(str);
        sb.append(", ");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }

    public DataSpec(Uri uri) {
        this(uri, 0L, -1L);
    }

    /* renamed from: a */
    public Builder m26014a() {
        return new Builder();
    }

    /* renamed from: b */
    public final String m26010b() {
        return m26013a(this.f19108c);
    }

    public DataSpec(Uri uri, long j, long j2) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j, j2, null, 0, null);
    }

    /* renamed from: a */
    public DataSpec m26012a(long j) {
        long j2 = this.f19113h;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return m26011a(j, j3);
    }

    /* renamed from: a */
    public DataSpec m26011a(long j, long j2) {
        if (j == 0 && this.f19113h == j2) {
            return this;
        }
        return new DataSpec(this.f19106a, this.f19107b, this.f19108c, this.f19109d, this.f19110e, this.f19112g + j, j2, this.f19114i, this.f19115j, this.f19116k);
    }

    public DataSpec(Uri uri, long j, int i, @Nullable byte[] bArr, Map<String, String> map, long j2, long j3, @Nullable String str, int i2, @Nullable Object obj) {
        byte[] bArr2 = bArr;
        long j4 = j + j2;
        boolean z = true;
        Assertions.m25714a(j4 >= 0);
        Assertions.m25714a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        Assertions.m25714a(z);
        this.f19106a = uri;
        this.f19107b = j;
        this.f19108c = i;
        this.f19109d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f19110e = Collections.unmodifiableMap(new HashMap(map));
        this.f19112g = j2;
        this.f19111f = j4;
        this.f19113h = j3;
        this.f19114i = str;
        this.f19115j = i2;
        this.f19116k = obj;
    }
}
