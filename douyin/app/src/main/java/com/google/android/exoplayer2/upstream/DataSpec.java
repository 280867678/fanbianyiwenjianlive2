package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DataSpec {
    public static final int h = 1;
    public static final int i = 2;

    /* renamed from: a  reason: collision with root package name */
    public final Uri f5500a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f5501b;

    /* renamed from: c  reason: collision with root package name */
    public final long f5502c;

    /* renamed from: d  reason: collision with root package name */
    public final long f5503d;
    public final long e;
    @Nullable
    public final String f;
    public final int g;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    public DataSpec(Uri uri) {
        this(uri, 0);
    }

    public boolean a(int i2) {
        return (this.g & i2) == i2;
    }

    public String toString() {
        return "DataSpec[" + this.f5500a + ", " + Arrays.toString(this.f5501b) + ", " + this.f5502c + ", " + this.f5503d + ", " + this.e + ", " + this.f + ", " + this.g + "]";
    }

    public DataSpec(Uri uri, int i2) {
        this(uri, 0L, -1L, null, i2);
    }

    public DataSpec a(long j) {
        long j2 = this.e;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return a(j, j3);
    }

    public DataSpec(Uri uri, long j, long j2, @Nullable String str) {
        this(uri, j, j, j2, str, 0);
    }

    public DataSpec a(long j, long j2) {
        if (j == 0 && this.e == j2) {
            return this;
        }
        return new DataSpec(this.f5500a, this.f5501b, this.f5502c + j, this.f5503d + j, j2, this.f, this.g);
    }

    public DataSpec(Uri uri, long j, long j2, @Nullable String str, int i2) {
        this(uri, j, j, j2, str, i2);
    }

    public DataSpec(Uri uri, long j, long j2, long j3, @Nullable String str, int i2) {
        this(uri, null, j, j2, j3, str, i2);
    }

    public DataSpec a(Uri uri) {
        return new DataSpec(uri, this.f5501b, this.f5502c, this.f5503d, this.e, this.f, this.g);
    }

    public DataSpec(Uri uri, @Nullable byte[] bArr, long j, long j2, long j3, @Nullable String str, int i2) {
        boolean z = true;
        a.a(j >= 0);
        a.a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        a.a(z);
        this.f5500a = uri;
        this.f5501b = bArr;
        this.f5502c = j;
        this.f5503d = j2;
        this.e = j3;
        this.f = str;
        this.g = i2;
    }
}
