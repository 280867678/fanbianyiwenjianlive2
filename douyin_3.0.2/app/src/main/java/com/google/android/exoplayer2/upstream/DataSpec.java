package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DataSpec {

    /* renamed from: a */
    public static final int f18000a = 1;

    /* renamed from: b */
    public static final int f18001b = 2;

    /* renamed from: c */
    public final Uri f18002c;
    @Nullable

    /* renamed from: d */
    public final byte[] f18003d;

    /* renamed from: e */
    public final long f18004e;

    /* renamed from: f */
    public final long f18005f;

    /* renamed from: g */
    public final long f18006g;
    @Nullable

    /* renamed from: h */
    public final String f18007h;

    /* renamed from: i */
    public final int f18008i;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    public DataSpec(Uri uri) {
        this(uri, 0);
    }

    public DataSpec(Uri uri, int i) {
        this(uri, 0L, -1L, null, i);
    }

    public DataSpec(Uri uri, long j, long j2, @Nullable String str) {
        this(uri, j, j, j2, str, 0);
    }

    public DataSpec(Uri uri, long j, long j2, @Nullable String str, int i) {
        this(uri, j, j, j2, str, i);
    }

    public DataSpec(Uri uri, long j, long j2, long j3, @Nullable String str, int i) {
        this(uri, null, j, j2, j3, str, i);
    }

    public DataSpec(Uri uri, @Nullable byte[] bArr, long j, long j2, long j3, @Nullable String str, int i) {
        boolean z = true;
        Assertions.m20402a(j >= 0);
        Assertions.m20402a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        Assertions.m20402a(z);
        this.f18002c = uri;
        this.f18003d = bArr;
        this.f18004e = j;
        this.f18005f = j2;
        this.f18006g = j3;
        this.f18007h = str;
        this.f18008i = i;
    }

    /* renamed from: a */
    public boolean m20663a(int i) {
        return (this.f18008i & i) == i;
    }

    public String toString() {
        return "DataSpec[" + this.f18002c + ", " + Arrays.toString(this.f18003d) + ", " + this.f18004e + ", " + this.f18005f + ", " + this.f18006g + ", " + this.f18007h + ", " + this.f18008i + "]";
    }

    /* renamed from: a */
    public DataSpec m20662a(long j) {
        long j2 = this.f18006g;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return m20661a(j, j3);
    }

    /* renamed from: a */
    public DataSpec m20661a(long j, long j2) {
        if (j == 0 && this.f18006g == j2) {
            return this;
        }
        return new DataSpec(this.f18002c, this.f18003d, this.f18004e + j, this.f18005f + j, j2, this.f18007h, this.f18008i);
    }

    /* renamed from: a */
    public DataSpec m20660a(Uri uri) {
        return new DataSpec(uri, this.f18003d, this.f18004e, this.f18005f, this.f18006g, this.f18007h, this.f18008i);
    }
}
