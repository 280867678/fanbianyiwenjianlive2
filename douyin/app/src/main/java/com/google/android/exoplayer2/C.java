package com.google.android.exoplayer2;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import androidx.core.view.a0;
import com.google.android.exoplayer2.util.b0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.UUID;

/* loaded from: classes.dex */
public final class C {
    public static final int A = 8;
    public static final int A0 = -5;
    public static final int A1 = 7;
    public static final int B = 14;
    public static final int B0 = 0;
    public static final int B1 = 2;
    public static final int C;
    public static final int C0 = 1;
    public static final int C1 = 1;
    public static final int D = 4;
    public static final int D0 = 2;
    public static final int D1 = 0;
    public static final int E = 8;
    public static final int E0 = 3;
    public static final int E1 = -1000;
    public static final int F = 3;
    public static final int F0 = 4;
    public static final int G = 5;
    public static final int G0 = 5;
    public static final int H = 2;
    public static final int H0 = 6;
    public static final int I = 1;
    public static final int I0 = 10000;
    public static final int J = 0;
    public static final int J0 = -1;
    public static final int K = Integer.MIN_VALUE;
    public static final int K0 = 0;
    public static final int L = 3;
    public static final int L0 = 1;
    public static final int M = 3;
    public static final int M0 = 2;
    public static final int N = 2;
    public static final int N0 = 3;
    public static final int O = 4;
    public static final int O0 = 4;
    public static final int P = 1;
    public static final int P0 = 5;
    public static final int Q = 0;
    public static final int Q0 = 10000;
    public static final int R = 1;
    public static final int R0 = 0;
    public static final int S = 4;
    public static final int S0 = 1;
    public static final int T = 11;
    public static final int T0 = 2;
    public static final int U = 12;
    public static final int U0 = 3;
    public static final int V = 13;
    public static final int V0 = 4;
    public static final int W = 14;
    public static final int W0 = 10000;
    public static final int X = 1;
    public static final int X0 = 65536;
    public static final int Y = 5;
    public static final int Y0 = 13107200;
    public static final int Z = 9;
    public static final int Z0 = 3538944;

    /* renamed from: a  reason: collision with root package name */
    public static final long f4434a = Long.MIN_VALUE;
    public static final int a0 = 8;
    public static final int a1 = 131072;

    /* renamed from: b  reason: collision with root package name */
    public static final long f4435b = -9223372036854775807L;
    public static final int b0 = 7;
    public static final int b1 = 131072;

    /* renamed from: c  reason: collision with root package name */
    public static final int f4436c = -1;
    public static final int c0 = 10;
    public static final int c1 = 16777216;

    /* renamed from: d  reason: collision with root package name */
    public static final int f4437d = -1;
    public static final int d0 = 6;
    public static final String d1 = "cenc";
    public static final int e = -1;
    public static final int e0 = 0;
    public static final String e1 = "cbc1";
    public static final int f = -1;
    public static final int f0 = 2;
    public static final String f1 = "cens";
    public static final long g = 1000000;
    public static final int g0 = 3;
    public static final String g1 = "cbcs";
    public static final long h = 1000000000;
    public static final int h0 = 1;
    public static final UUID h1;
    public static final String i = "US-ASCII";
    public static final int i0 = 4;
    public static final UUID i1;
    public static final String j = "UTF-8";
    public static final int j0 = 1073741824;
    public static final UUID j1;
    public static final String k = "UTF-16";
    public static final int k0 = Integer.MIN_VALUE;
    public static final UUID k1;
    public static final String l = "serif";
    public static final int l0 = 1;
    public static final UUID l1;
    public static final String m = "sans-serif";
    public static final int m0 = 2;
    public static final int m1 = 1;
    public static final int n = 0;
    public static final int n0 = 1;
    public static final int n1 = 2;
    public static final int o = 1;
    public static final int o0 = 1;
    public static final int o1 = 3;
    public static final int p = 2;
    public static final int p0 = 2;
    public static final int p1 = 4;
    public static final int q = 0;
    public static final int q0 = 4;
    public static final int q1 = 10000;
    public static final int r = 0;
    public static final String r0 = "und";
    public static final int r1 = 0;
    public static final int s = 3;
    public static final int s0 = 0;
    public static final int s1 = 1;
    public static final int t = 2;
    public static final int t0 = 1;
    public static final int t1 = 2;
    public static final int u = Integer.MIN_VALUE;
    public static final int u0 = 2;
    public static final int u1 = 3;
    public static final int v = 1073741824;
    public static final int v0 = 3;
    public static final int v1 = 1;
    public static final int w = 4;
    public static final int w0 = -1;
    public static final int w1 = 2;
    public static final int x = 5;
    public static final int x0 = -2;
    public static final int x1 = 6;
    public static final int y = 6;
    public static final int y0 = -3;
    public static final int y1 = 3;
    public static final int z = 7;
    public static final int z0 = -4;
    public static final int z1 = 6;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AudioContentType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AudioFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AudioUsage {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BufferFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ColorRange {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ColorSpace {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ColorTransfer {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ContentType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface CryptoMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Encoding {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PcmEncoding {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface SelectionFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StereoMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface StreamType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface VideoScalingMode {
    }

    static {
        C = b0.f5637a < 23 ? a0.v : 6396;
        h1 = new UUID(0L, 0L);
        i1 = new UUID(1186680826959645954L, -5988876978535335093L);
        j1 = new UUID(-2129748144642739255L, 8654423357094679310L);
        k1 = new UUID(-1301668207276963122L, -6645017420763422227L);
        l1 = new UUID(-7348484286925749626L, -6083546864340672619L);
    }

    private C() {
    }

    @TargetApi(21)
    public static int a(Context context) {
        return ((AudioManager) context.getSystemService("audio")).generateAudioSessionId();
    }

    public static long a(long j2) {
        return (j2 == f4435b || j2 == Long.MIN_VALUE) ? j2 : j2 * 1000;
    }

    public static long b(long j2) {
        return (j2 == f4435b || j2 == Long.MIN_VALUE) ? j2 : j2 / 1000;
    }
}
