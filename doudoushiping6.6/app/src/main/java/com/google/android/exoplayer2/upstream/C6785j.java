package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6808a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.upstream.j */
/* loaded from: classes4.dex */
public final class C6785j {

    /* renamed from: a */
    public static final int f22349a = 1;

    /* renamed from: b */
    public static final int f22350b = 2;

    /* renamed from: c */
    public final Uri f22351c;
    @AbstractC0209ag

    /* renamed from: d */
    public final byte[] f22352d;

    /* renamed from: e */
    public final long f22353e;

    /* renamed from: f */
    public final long f22354f;

    /* renamed from: g */
    public final long f22355g;
    @AbstractC0209ag

    /* renamed from: h */
    public final String f22356h;

    /* renamed from: i */
    public final int f22357i;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.upstream.j$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6786a {
    }

    public C6785j(Uri uri) {
        this(uri, 0);
    }

    public C6785j(Uri uri, int i) {
        this(uri, 0L, -1L, null, i);
    }

    public C6785j(Uri uri, long j, long j2, @AbstractC0209ag String str) {
        this(uri, j, j, j2, str, 0);
    }

    public C6785j(Uri uri, long j, long j2, @AbstractC0209ag String str, int i) {
        this(uri, j, j, j2, str, i);
    }

    public C6785j(Uri uri, long j, long j2, long j3, @AbstractC0209ag String str, int i) {
        this(uri, null, j, j2, j3, str, i);
    }

    public C6785j(Uri uri, @AbstractC0209ag byte[] bArr, long j, long j2, long j3, @AbstractC0209ag String str, int i) {
        boolean z = true;
        C6808a.m47824a(j >= 0);
        C6808a.m47824a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        C6808a.m47824a(z);
        this.f22351c = uri;
        this.f22352d = bArr;
        this.f22353e = j;
        this.f22354f = j2;
        this.f22355g = j3;
        this.f22356h = str;
        this.f22357i = i;
    }

    /* renamed from: a */
    public boolean m47905a(int i) {
        return (this.f22357i & i) == i;
    }

    public String toString() {
        return "DataSpec[" + this.f22351c + ", " + Arrays.toString(this.f22352d) + ", " + this.f22353e + ", " + this.f22354f + ", " + this.f22355g + ", " + this.f22356h + ", " + this.f22357i + "]";
    }

    /* renamed from: a */
    public C6785j m47904a(long j) {
        long j2 = this.f22355g;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return m47903a(j, j3);
    }

    /* renamed from: a */
    public C6785j m47903a(long j, long j2) {
        if (j == 0 && this.f22355g == j2) {
            return this;
        }
        return new C6785j(this.f22351c, this.f22352d, this.f22353e + j, this.f22354f + j, j2, this.f22356h, this.f22357i);
    }

    /* renamed from: a */
    public C6785j m47902a(Uri uri) {
        return new C6785j(uri, this.f22352d, this.f22353e, this.f22354f, this.f22355g, this.f22356h, this.f22357i);
    }
}
