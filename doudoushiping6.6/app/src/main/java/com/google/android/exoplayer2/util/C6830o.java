package com.google.android.exoplayer2.util;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.util.o */
/* loaded from: classes4.dex */
public final class C6830o {

    /* renamed from: b */
    public static final int f22602b = 255;

    /* renamed from: d */
    private static final String f22604d = "NalUnitUtil";

    /* renamed from: e */
    private static final int f22605e = 6;

    /* renamed from: f */
    private static final int f22606f = 7;

    /* renamed from: g */
    private static final int f22607g = 39;

    /* renamed from: a */
    public static final byte[] f22601a = {0, 0, 0, 1};

    /* renamed from: c */
    public static final float[] f22603c = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: h */
    private static final Object f22608h = new Object();

    /* renamed from: i */
    private static int[] f22609i = new int[10];

    /* renamed from: com.google.android.exoplayer2.util.o$b */
    /* loaded from: classes4.dex */
    public static final class C6832b {

        /* renamed from: a */
        public final int f22613a;

        /* renamed from: b */
        public final int f22614b;

        /* renamed from: c */
        public final int f22615c;

        /* renamed from: d */
        public final float f22616d;

        /* renamed from: e */
        public final boolean f22617e;

        /* renamed from: f */
        public final boolean f22618f;

        /* renamed from: g */
        public final int f22619g;

        /* renamed from: h */
        public final int f22620h;

        /* renamed from: i */
        public final int f22621i;

        /* renamed from: j */
        public final boolean f22622j;

        public C6832b(int i, int i2, int i3, float f, boolean z, boolean z2, int i4, int i5, int i6, boolean z3) {
            this.f22613a = i;
            this.f22614b = i2;
            this.f22615c = i3;
            this.f22616d = f;
            this.f22617e = z;
            this.f22618f = z2;
            this.f22619g = i4;
            this.f22620h = i5;
            this.f22621i = i6;
            this.f22622j = z3;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.o$a */
    /* loaded from: classes4.dex */
    public static final class C6831a {

        /* renamed from: a */
        public final int f22610a;

        /* renamed from: b */
        public final int f22611b;

        /* renamed from: c */
        public final boolean f22612c;

        public C6831a(int i, int i2, boolean z) {
            this.f22610a = i;
            this.f22611b = i2;
            this.f22612c = z;
        }
    }

    /* renamed from: a */
    public static int m47639a(byte[] bArr, int i) {
        int i2;
        synchronized (f22608h) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    i3 = m47632c(bArr, i3, i);
                    if (i3 < i) {
                        if (f22609i.length <= i4) {
                            f22609i = Arrays.copyOf(f22609i, f22609i.length * 2);
                        }
                        i4++;
                        f22609i[i4] = i3;
                        i3 += 3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = f22609i[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i10 + 1;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    /* renamed from: a */
    public static void m47640a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < position) {
                int i4 = byteBuffer.get(i) & 255;
                if (i2 == 3) {
                    if (i4 == 1 && (byteBuffer.get(i3) & 31) == 7) {
                        ByteBuffer duplicate = byteBuffer.duplicate();
                        duplicate.position(i - 3);
                        duplicate.limit(position);
                        byteBuffer.position(0);
                        byteBuffer.put(duplicate);
                        return;
                    }
                } else if (i4 == 0) {
                    i2++;
                }
                if (i4 != 0) {
                    i2 = 0;
                }
                i = i3;
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }

    /* renamed from: a */
    public static boolean m47641a(String str, byte b) {
        if (!"video/avc".equals(str) || (b & 31) != 6) {
            return C6828n.f22580i.equals(str) && ((b & 126) >> 1) == 39;
        }
        return true;
    }

    /* renamed from: b */
    public static int m47635b(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    /* renamed from: c */
    public static int m47633c(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0144  */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean, int] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.util.C6830o.C6832b m47638a(byte[] r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C6830o.m47638a(byte[], int, int):com.google.android.exoplayer2.util.o$b");
    }

    /* renamed from: b */
    public static C6831a m47634b(byte[] bArr, int i, int i2) {
        C6837s sVar = new C6837s(bArr, i, i2);
        sVar.m47568a(8);
        int d = sVar.m47562d();
        int d2 = sVar.m47562d();
        sVar.m47569a();
        return new C6831a(d, d2, sVar.m47566b());
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0097, code lost:
        r8 = true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m47637a(byte[] r7, int r8, int r9, boolean[] r10) {
        /*
            Method dump skipped, instructions count: 188
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C6830o.m47637a(byte[], int, int, boolean[]):int");
    }

    /* renamed from: a */
    public static void m47636a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: c */
    private static int m47632c(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    private static void m47642a(C6837s sVar, int i) {
        int i2 = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 != 0) {
                i2 = ((sVar.m47560e() + i3) + 256) % 256;
            }
            if (i2 != 0) {
                i3 = i2;
            }
        }
    }

    private C6830o() {
    }
}
