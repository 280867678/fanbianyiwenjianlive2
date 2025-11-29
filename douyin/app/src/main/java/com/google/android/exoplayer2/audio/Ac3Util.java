package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ts.p;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import com.liulishuo.filedownloader.model.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class Ac3Util {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4452a = 16;

    /* renamed from: b  reason: collision with root package name */
    public static final int f4453b = 10;

    /* renamed from: c  reason: collision with root package name */
    private static final int f4454c = 256;

    /* renamed from: d  reason: collision with root package name */
    private static final int f4455d = 1536;
    private static final int[] e = {1, 2, 3, 6};
    private static final int[] f = {48000, 44100, 32000};
    private static final int[] g = {24000, 22050, 16000};
    private static final int[] h = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] i = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, p.u, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] j = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* loaded from: classes.dex */
    public static final class SyncFrameInfo {
        public static final int g = -1;
        public static final int h = 0;
        public static final int i = 1;
        public static final int j = 2;

        /* renamed from: a  reason: collision with root package name */
        public final String f4456a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4457b;

        /* renamed from: c  reason: collision with root package name */
        public final int f4458c;

        /* renamed from: d  reason: collision with root package name */
        public final int f4459d;
        public final int e;
        public final int f;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface StreamType {
        }

        private SyncFrameInfo(String str, int i2, int i3, int i4, int i5, int i6) {
            this.f4456a = str;
            this.f4457b = i2;
            this.f4459d = i3;
            this.f4458c = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    private Ac3Util() {
    }

    public static int a() {
        return f4455d;
    }

    public static Format a(q qVar, String str, String str2, DrmInitData drmInitData) {
        int i2 = f[(qVar.x() & p.u) >> 6];
        int x = qVar.x();
        int i3 = h[(x & 56) >> 3];
        if ((x & 4) != 0) {
            i3++;
        }
        return Format.a(str, n.z, null, -1, -1, i3, i2, null, drmInitData, 0, str2);
    }

    public static Format b(q qVar, String str, String str2, DrmInitData drmInitData) {
        qVar.f(2);
        int i2 = f[(qVar.x() & p.u) >> 6];
        int x = qVar.x();
        int i3 = h[(x & 14) >> 1];
        if ((x & 1) != 0) {
            i3++;
        }
        if (((qVar.x() & 30) >> 1) > 0 && (2 & qVar.x()) != 0) {
            i3 += 2;
        }
        return Format.a(str, (qVar.a() <= 0 || (qVar.x() & 1) == 0) ? n.A : n.B, null, -1, -1, i3, i2, null, drmInitData, 0, str2);
    }

    public static SyncFrameInfo a(com.google.android.exoplayer2.util.p pVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        int i8;
        int i9;
        int d2 = pVar.d();
        pVar.c(40);
        boolean z = pVar.a(5) == 16;
        pVar.b(d2);
        int i10 = -1;
        if (z) {
            pVar.c(16);
            int a2 = pVar.a(2);
            if (a2 == 0) {
                i10 = 0;
            } else if (a2 == 1) {
                i10 = 1;
            } else if (a2 == 2) {
                i10 = 2;
            }
            pVar.c(3);
            i3 = (pVar.a(11) + 1) * 2;
            int a3 = pVar.a(2);
            if (a3 == 3) {
                i4 = g[pVar.a(2)];
                i8 = 3;
                i7 = 6;
            } else {
                i8 = pVar.a(2);
                i7 = e[i8];
                i4 = f[a3];
            }
            i2 = i7 * 256;
            int a4 = pVar.a(3);
            boolean e2 = pVar.e();
            i5 = h[a4] + (e2 ? 1 : 0);
            pVar.c(10);
            if (pVar.e()) {
                pVar.c(8);
            }
            if (a4 == 0) {
                pVar.c(5);
                if (pVar.e()) {
                    pVar.c(8);
                }
            }
            if (i10 == 1 && pVar.e()) {
                pVar.c(16);
            }
            if (pVar.e()) {
                if (a4 > 2) {
                    pVar.c(2);
                }
                if ((a4 & 1) != 0 && a4 > 2) {
                    pVar.c(6);
                }
                if ((a4 & 4) != 0) {
                    pVar.c(6);
                }
                if (e2 && pVar.e()) {
                    pVar.c(5);
                }
                if (i10 == 0) {
                    if (pVar.e()) {
                        pVar.c(6);
                    }
                    if (a4 == 0 && pVar.e()) {
                        pVar.c(6);
                    }
                    if (pVar.e()) {
                        pVar.c(6);
                    }
                    int a5 = pVar.a(2);
                    if (a5 == 1) {
                        pVar.c(5);
                    } else if (a5 == 2) {
                        pVar.c(12);
                    } else if (a5 == 3) {
                        int a6 = pVar.a(5);
                        if (pVar.e()) {
                            pVar.c(5);
                            if (pVar.e()) {
                                pVar.c(4);
                            }
                            if (pVar.e()) {
                                pVar.c(4);
                            }
                            if (pVar.e()) {
                                pVar.c(4);
                            }
                            if (pVar.e()) {
                                pVar.c(4);
                            }
                            if (pVar.e()) {
                                pVar.c(4);
                            }
                            if (pVar.e()) {
                                pVar.c(4);
                            }
                            if (pVar.e()) {
                                pVar.c(4);
                            }
                            if (pVar.e()) {
                                if (pVar.e()) {
                                    pVar.c(4);
                                }
                                if (pVar.e()) {
                                    pVar.c(4);
                                }
                            }
                        }
                        if (pVar.e()) {
                            pVar.c(5);
                            if (pVar.e()) {
                                pVar.c(7);
                                if (pVar.e()) {
                                    pVar.c(8);
                                }
                            }
                        }
                        pVar.c((a6 + 2) * 8);
                        pVar.b();
                    }
                    if (a4 < 2) {
                        if (pVar.e()) {
                            pVar.c(14);
                        }
                        if (a4 == 0 && pVar.e()) {
                            pVar.c(14);
                        }
                    }
                    if (pVar.e()) {
                        if (i8 == 0) {
                            pVar.c(5);
                        } else {
                            for (int i11 = 0; i11 < i7; i11++) {
                                if (pVar.e()) {
                                    pVar.c(5);
                                }
                            }
                        }
                    }
                }
            }
            if (pVar.e()) {
                pVar.c(5);
                if (a4 == 2) {
                    pVar.c(4);
                }
                if (a4 >= 6) {
                    pVar.c(2);
                }
                if (pVar.e()) {
                    pVar.c(8);
                }
                if (a4 == 0 && pVar.e()) {
                    pVar.c(8);
                }
                i9 = 3;
                if (a3 < 3) {
                    pVar.f();
                }
            } else {
                i9 = 3;
            }
            if (i10 == 0 && i8 != i9) {
                pVar.f();
            }
            if (i10 == 2 && (i8 == i9 || pVar.e())) {
                pVar.c(6);
            }
            str = (pVar.e() && pVar.a(6) == 1 && pVar.a(8) == 1) ? n.B : n.A;
            i6 = i10;
        } else {
            pVar.c(32);
            int a7 = pVar.a(2);
            int a8 = a(a7, pVar.a(6));
            pVar.c(8);
            int a9 = pVar.a(3);
            if (!((a9 & 1) == 0 || a9 == 1)) {
                pVar.c(2);
            }
            if ((a9 & 4) != 0) {
                pVar.c(2);
            }
            if (a9 == 2) {
                pVar.c(2);
            }
            i4 = f[a7];
            i5 = h[a9] + (pVar.e() ? 1 : 0);
            str = n.z;
            i3 = a8;
            i6 = -1;
            i2 = f4455d;
        }
        return new SyncFrameInfo(str, i6, i5, i4, i3, i2);
    }

    public static int b(ByteBuffer byteBuffer) {
        int i2 = 6;
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            i2 = e[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4];
        }
        return i2 * 256;
    }

    public static int b(byte[] bArr) {
        boolean z = false;
        if (bArr[4] != -8 || bArr[5] != 114 || bArr[6] != 111 || (bArr[7] & b.j) != 186) {
            return 0;
        }
        if ((bArr[7] & 255) == 187) {
            z = true;
        }
        return 40 << ((bArr[z ? '\t' : '\b'] >> 4) & 7);
    }

    public static int a(byte[] bArr) {
        if (bArr.length < 5) {
            return -1;
        }
        return a((bArr[4] & 192) >> 6, bArr[4] & 63);
    }

    public static int a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i2 = position; i2 <= limit; i2++) {
            if ((byteBuffer.getInt(i2 + 4) & (-16777217)) == -1167101192) {
                return i2 - position;
            }
        }
        return -1;
    }

    public static int a(ByteBuffer byteBuffer, int i2) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i2) + ((byteBuffer.get((byteBuffer.position() + i2) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    private static int a(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0) {
            return -1;
        }
        int[] iArr = f;
        if (i2 >= iArr.length || i3 < 0) {
            return -1;
        }
        int[] iArr2 = j;
        if (i4 >= iArr2.length) {
            return -1;
        }
        int i5 = iArr[i2];
        if (i5 == 44100) {
            return (iArr2[i4] + (i3 % 2)) * 2;
        }
        int i6 = i[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }
}
