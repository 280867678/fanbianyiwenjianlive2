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
    public static final int f20026a = 1;

    /* renamed from: b */
    public static final int f20027b = 2;

    /* renamed from: c */
    public final Uri f20028c;
    @Nullable

    /* renamed from: d */
    public final byte[] f20029d;

    /* renamed from: e */
    public final long f20030e;

    /* renamed from: f */
    public final long f20031f;

    /* renamed from: g */
    public final long f20032g;
    @Nullable

    /* renamed from: h */
    public final String f20033h;

    /* renamed from: i */
    public final int f20034i;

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
        Assertions.m22987a(j >= 0);
        Assertions.m22987a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        Assertions.m22987a(z);
        this.f20028c = uri;
        this.f20029d = bArr;
        this.f20030e = j;
        this.f20031f = j2;
        this.f20032g = j3;
        this.f20033h = str;
        this.f20034i = i;
    }

    /* renamed from: a */
    public boolean m23248a(int i) {
        return (this.f20034i & i) == i;
    }

    public String toString() {
        return "DataSpec[" + this.f20028c + ", " + Arrays.toString(this.f20029d) + ", " + this.f20030e + ", " + this.f20031f + ", " + this.f20032g + ", " + this.f20033h + ", " + this.f20034i + "]";
    }

    /* renamed from: a */
    public DataSpec m23247a(long j) {
        long j2 = this.f20032g;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return m23246a(j, j3);
    }

    /* renamed from: a */
    public DataSpec m23246a(long j, long j2) {
        if (j == 0 && this.f20032g == j2) {
            return this;
        }
        return new DataSpec(this.f20028c, this.f20029d, this.f20030e + j, this.f20031f + j, j2, this.f20033h, this.f20034i);
    }

    /* renamed from: a */
    public DataSpec m23245a(Uri uri) {
        return new DataSpec(uri, this.f20029d, this.f20030e, this.f20031f, this.f20032g, this.f20033h, this.f20034i);
    }
}
