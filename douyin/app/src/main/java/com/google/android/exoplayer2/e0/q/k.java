package com.google.android.exoplayer2.e0.q;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ts.p;
import com.google.android.exoplayer2.util.q;
import java.util.Arrays;

/* compiled from: VorbisUtil.java */
/* loaded from: classes.dex */
final class k {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4678a = "VorbisUtil";

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f4679a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4680b;

        /* renamed from: c  reason: collision with root package name */
        public final long[] f4681c;

        /* renamed from: d  reason: collision with root package name */
        public final int f4682d;
        public final boolean e;

        public a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f4679a = i;
            this.f4680b = i2;
            this.f4681c = jArr;
            this.f4682d = i3;
            this.e = z;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f4683a;

        /* renamed from: b  reason: collision with root package name */
        public final String[] f4684b;

        /* renamed from: c  reason: collision with root package name */
        public final int f4685c;

        public b(String str, String[] strArr, int i) {
            this.f4683a = str;
            this.f4684b = strArr;
            this.f4685c = i;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f4686a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4687b;

        /* renamed from: c  reason: collision with root package name */
        public final int f4688c;

        /* renamed from: d  reason: collision with root package name */
        public final int f4689d;

        public c(boolean z, int i, int i2, int i3) {
            this.f4686a = z;
            this.f4687b = i;
            this.f4688c = i2;
            this.f4689d = i3;
        }
    }

    /* compiled from: VorbisUtil.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final long f4690a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4691b;

        /* renamed from: c  reason: collision with root package name */
        public final long f4692c;

        /* renamed from: d  reason: collision with root package name */
        public final int f4693d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final byte[] j;

        public d(long j, int i, long j2, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.f4690a = j;
            this.f4691b = i;
            this.f4692c = j2;
            this.f4693d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = i6;
            this.i = z;
            this.j = bArr;
        }

        public int a() {
            int i = this.e;
            return i == 0 ? (this.f + this.f4693d) / 2 : i;
        }
    }

    private k() {
    }

    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static b a(q qVar) throws ParserException {
        a(3, qVar, false);
        String b2 = qVar.b((int) qVar.p());
        int length = 11 + b2.length();
        long p = qVar.p();
        String[] strArr = new String[(int) p];
        int i = length + 4;
        for (int i2 = 0; i2 < p; i2++) {
            strArr[i2] = qVar.b((int) qVar.p());
            i = i + 4 + strArr[i2].length();
        }
        if ((qVar.x() & 1) != 0) {
            return new b(b2, strArr, i + 1);
        }
        throw new ParserException("framing bit expected to be set");
    }

    public static d b(q qVar) throws ParserException {
        a(1, qVar, false);
        long p = qVar.p();
        int x = qVar.x();
        long p2 = qVar.p();
        int l = qVar.l();
        int l2 = qVar.l();
        int l3 = qVar.l();
        int x2 = qVar.x();
        return new d(p, x, p2, l, l2, l3, (int) Math.pow(2.0d, x2 & 15), (int) Math.pow(2.0d, (x2 & p.x) >> 4), (qVar.x() & 1) > 0, Arrays.copyOf(qVar.f5683a, qVar.d()));
    }

    private static c[] c(i iVar) {
        int a2 = iVar.a(6) + 1;
        c[] cVarArr = new c[a2];
        for (int i = 0; i < a2; i++) {
            cVarArr[i] = new c(iVar.c(), iVar.a(16), iVar.a(16), iVar.a(8));
        }
        return cVarArr;
    }

    private static void d(i iVar) throws ParserException {
        int a2 = iVar.a(6) + 1;
        for (int i = 0; i < a2; i++) {
            if (iVar.a(16) <= 2) {
                iVar.c(24);
                iVar.c(24);
                iVar.c(24);
                int a3 = iVar.a(6) + 1;
                iVar.c(8);
                int[] iArr = new int[a3];
                for (int i2 = 0; i2 < a3; i2++) {
                    iArr[i2] = ((iVar.c() ? iVar.a(5) : 0) * 8) + iVar.a(3);
                }
                for (int i3 = 0; i3 < a3; i3++) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        if ((iArr[i3] & (1 << i4)) != 0) {
                            iVar.c(8);
                        }
                    }
                }
            } else {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
        }
    }

    public static boolean a(int i, q qVar, boolean z) throws ParserException {
        if (qVar.a() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException("too short header: " + qVar.a());
        } else if (qVar.x() != i) {
            if (z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(i));
        } else if (qVar.x() == 118 && qVar.x() == 111 && qVar.x() == 114 && qVar.x() == 98 && qVar.x() == 105 && qVar.x() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }

    private static void b(i iVar) throws ParserException {
        int a2 = iVar.a(6) + 1;
        for (int i = 0; i < a2; i++) {
            int a3 = iVar.a(16);
            if (a3 == 0) {
                iVar.c(8);
                iVar.c(16);
                iVar.c(16);
                iVar.c(6);
                iVar.c(8);
                int a4 = iVar.a(4) + 1;
                for (int i2 = 0; i2 < a4; i2++) {
                    iVar.c(8);
                }
            } else if (a3 == 1) {
                int a5 = iVar.a(5);
                int[] iArr = new int[a5];
                int i3 = -1;
                for (int i4 = 0; i4 < a5; i4++) {
                    iArr[i4] = iVar.a(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int[] iArr2 = new int[i3 + 1];
                for (int i5 = 0; i5 < iArr2.length; i5++) {
                    iArr2[i5] = iVar.a(3) + 1;
                    int a6 = iVar.a(2);
                    if (a6 > 0) {
                        iVar.c(8);
                    }
                    for (int i6 = 0; i6 < (1 << a6); i6++) {
                        iVar.c(8);
                    }
                }
                iVar.c(2);
                int a7 = iVar.a(4);
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < a5; i9++) {
                    i7 += iArr2[iArr[i9]];
                    while (i8 < i7) {
                        iVar.c(a7);
                        i8++;
                    }
                }
            } else {
                throw new ParserException("floor type greater than 1 not decodable: " + a3);
            }
        }
    }

    public static c[] a(q qVar, int i) throws ParserException {
        a(5, qVar, false);
        int x = qVar.x() + 1;
        i iVar = new i(qVar.f5683a);
        iVar.c(qVar.c() * 8);
        for (int i2 = 0; i2 < x; i2++) {
            a(iVar);
        }
        int a2 = iVar.a(6) + 1;
        for (int i3 = 0; i3 < a2; i3++) {
            if (iVar.a(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        b(iVar);
        d(iVar);
        a(i, iVar);
        c[] c2 = c(iVar);
        if (iVar.c()) {
            return c2;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    private static void a(int i, i iVar) throws ParserException {
        int a2 = iVar.a(6) + 1;
        for (int i2 = 0; i2 < a2; i2++) {
            int a3 = iVar.a(16);
            if (a3 != 0) {
                Log.e(f4678a, "mapping type other than 0 not supported: " + a3);
            } else {
                int a4 = iVar.c() ? iVar.a(4) + 1 : 1;
                if (iVar.c()) {
                    int a5 = iVar.a(8) + 1;
                    for (int i3 = 0; i3 < a5; i3++) {
                        int i4 = i - 1;
                        iVar.c(a(i4));
                        iVar.c(a(i4));
                    }
                }
                if (iVar.a(2) == 0) {
                    if (a4 > 1) {
                        for (int i5 = 0; i5 < i; i5++) {
                            iVar.c(4);
                        }
                    }
                    for (int i6 = 0; i6 < a4; i6++) {
                        iVar.c(8);
                        iVar.c(8);
                        iVar.c(8);
                    }
                } else {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
            }
        }
    }

    private static a a(i iVar) throws ParserException {
        if (iVar.a(24) == 5653314) {
            int a2 = iVar.a(16);
            int a3 = iVar.a(24);
            long[] jArr = new long[a3];
            boolean c2 = iVar.c();
            long j = 0;
            if (!c2) {
                boolean c3 = iVar.c();
                for (int i = 0; i < jArr.length; i++) {
                    if (!c3) {
                        jArr[i] = iVar.a(5) + 1;
                    } else if (iVar.c()) {
                        jArr[i] = iVar.a(5) + 1;
                    } else {
                        jArr[i] = 0;
                    }
                }
            } else {
                int a4 = iVar.a(5) + 1;
                int i2 = 0;
                while (i2 < jArr.length) {
                    int a5 = iVar.a(a(a3 - i2));
                    int i3 = i2;
                    for (int i4 = 0; i4 < a5 && i3 < jArr.length; i4++) {
                        jArr[i3] = a4;
                        i3++;
                    }
                    a4++;
                    i2 = i3;
                }
            }
            int a6 = iVar.a(4);
            if (a6 <= 2) {
                if (a6 == 1 || a6 == 2) {
                    iVar.c(32);
                    iVar.c(32);
                    int a7 = iVar.a(4) + 1;
                    iVar.c(1);
                    if (a6 != 1) {
                        j = a3 * a2;
                    } else if (a2 != 0) {
                        j = a(a3, a2);
                    }
                    iVar.c((int) (j * a7));
                }
                return new a(a2, a3, jArr, a6, c2);
            }
            throw new ParserException("lookup type greater than 2 not decodable: " + a6);
        }
        throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + iVar.b());
    }

    private static long a(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }
}
