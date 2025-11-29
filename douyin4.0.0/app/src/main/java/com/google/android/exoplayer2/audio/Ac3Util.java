package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class Ac3Util {

    /* renamed from: a */
    public static final int f15329a = 16;

    /* renamed from: b */
    public static final int f15330b = 10;

    /* renamed from: c */
    private static final int f15331c = 256;

    /* renamed from: d */
    private static final int f15332d = 1536;

    /* renamed from: e */
    private static final int[] f15333e = {1, 2, 3, 6};

    /* renamed from: f */
    private static final int[] f15334f = {48000, 44100, 32000};

    /* renamed from: g */
    private static final int[] f15335g = {24000, 22050, 16000};

    /* renamed from: h */
    private static final int[] f15336h = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: i */
    private static final int[] f15337i = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.f17126f, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: j */
    private static final int[] f15338j = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: a */
    public static int m26218a() {
        return f15332d;
    }

    /* loaded from: classes.dex */
    public static final class SyncFrameInfo {

        /* renamed from: a */
        public static final int f15339a = -1;

        /* renamed from: b */
        public static final int f15340b = 0;

        /* renamed from: c */
        public static final int f15341c = 1;

        /* renamed from: d */
        public static final int f15342d = 2;

        /* renamed from: e */
        public final String f15343e;

        /* renamed from: f */
        public final int f15344f;

        /* renamed from: g */
        public final int f15345g;

        /* renamed from: h */
        public final int f15346h;

        /* renamed from: i */
        public final int f15347i;

        /* renamed from: j */
        public final int f15348j;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface StreamType {
        }

        private SyncFrameInfo(String str, int i, int i2, int i3, int i4, int i5) {
            this.f15343e = str;
            this.f15344f = i;
            this.f15346h = i2;
            this.f15345g = i3;
            this.f15347i = i4;
            this.f15348j = i5;
        }
    }

    /* renamed from: a */
    public static Format m26215a(ParsableByteArray qVar, String str, String str2, DrmInitData drmInitData) {
        int i = f15334f[(qVar.m22767h() & PsExtractor.f17126f) >> 6];
        int h = qVar.m22767h();
        int i2 = f15336h[(h & 56) >> 3];
        return Format.m26365a(str, MimeTypes.f20478z, null, -1, -1, (h & 4) != 0 ? i2 + 1 : i2, i, null, drmInitData, 0, str2);
    }

    /* renamed from: b */
    public static Format m26211b(ParsableByteArray qVar, String str, String str2, DrmInitData drmInitData) {
        qVar.m22773d(2);
        int i = f15334f[(qVar.m22767h() & PsExtractor.f17126f) >> 6];
        int h = qVar.m22767h();
        int i2 = f15336h[(h & 14) >> 1];
        if ((h & 1) != 0) {
            i2++;
        }
        int i3 = (((qVar.m22767h() & 30) >> 1) <= 0 || (2 & qVar.m22767h()) == 0) ? i2 : i2 + 2;
        String str3 = MimeTypes.f20415A;
        if (qVar.m22778b() > 0 && (qVar.m22767h() & 1) != 0) {
            str3 = MimeTypes.f20416B;
        }
        return Format.m26365a(str, str3, null, -1, -1, i3, i, null, drmInitData, 0, str2);
    }

    /* renamed from: a */
    public static SyncFrameInfo m26216a(ParsableBitArray pVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        int b = pVar.m22801b();
        pVar.m22800b(40);
        boolean z = pVar.m22797c(5) == 16;
        pVar.m22807a(b);
        int i9 = -1;
        if (z) {
            pVar.m22800b(16);
            switch (pVar.m22797c(2)) {
                case 0:
                    i9 = 0;
                    break;
                case 1:
                    i9 = 1;
                    break;
                case 2:
                    i9 = 2;
                    break;
            }
            pVar.m22800b(3);
            i2 = (pVar.m22797c(11) + 1) * 2;
            int c = pVar.m22797c(2);
            if (c == 3) {
                i3 = f15335g[pVar.m22797c(2)];
                i7 = 3;
                i6 = 6;
            } else {
                i7 = pVar.m22797c(2);
                i6 = f15333e[i7];
                i3 = f15334f[c];
            }
            i = i6 * 256;
            int c2 = pVar.m22797c(3);
            boolean e = pVar.m22794e();
            i4 = f15336h[c2] + (e ? 1 : 0);
            pVar.m22800b(10);
            if (pVar.m22794e()) {
                pVar.m22800b(8);
            }
            if (c2 == 0) {
                pVar.m22800b(5);
                if (pVar.m22794e()) {
                    pVar.m22800b(8);
                }
            }
            if (i9 == 1 && pVar.m22794e()) {
                pVar.m22800b(16);
            }
            if (pVar.m22794e()) {
                if (c2 > 2) {
                    pVar.m22800b(2);
                }
                if ((c2 & 1) != 0 && c2 > 2) {
                    pVar.m22800b(6);
                }
                if ((c2 & 4) != 0) {
                    pVar.m22800b(6);
                }
                if (e && pVar.m22794e()) {
                    pVar.m22800b(5);
                }
                if (i9 == 0) {
                    if (pVar.m22794e()) {
                        pVar.m22800b(6);
                    }
                    if (c2 == 0 && pVar.m22794e()) {
                        pVar.m22800b(6);
                    }
                    if (pVar.m22794e()) {
                        pVar.m22800b(6);
                    }
                    int c3 = pVar.m22797c(2);
                    if (c3 == 1) {
                        pVar.m22800b(5);
                    } else if (c3 == 2) {
                        pVar.m22800b(12);
                    } else if (c3 == 3) {
                        int c4 = pVar.m22797c(5);
                        if (pVar.m22794e()) {
                            pVar.m22800b(5);
                            if (pVar.m22794e()) {
                                pVar.m22800b(4);
                            }
                            if (pVar.m22794e()) {
                                pVar.m22800b(4);
                            }
                            if (pVar.m22794e()) {
                                pVar.m22800b(4);
                            }
                            if (pVar.m22794e()) {
                                pVar.m22800b(4);
                            }
                            if (pVar.m22794e()) {
                                pVar.m22800b(4);
                            }
                            if (pVar.m22794e()) {
                                pVar.m22800b(4);
                            }
                            if (pVar.m22794e()) {
                                pVar.m22800b(4);
                            }
                            if (pVar.m22794e()) {
                                if (pVar.m22794e()) {
                                    pVar.m22800b(4);
                                }
                                if (pVar.m22794e()) {
                                    pVar.m22800b(4);
                                }
                            }
                        }
                        if (pVar.m22794e()) {
                            pVar.m22800b(5);
                            if (pVar.m22794e()) {
                                pVar.m22800b(7);
                                if (pVar.m22794e()) {
                                    pVar.m22800b(8);
                                }
                            }
                        }
                        pVar.m22800b((c4 + 2) * 8);
                        pVar.m22793f();
                    }
                    if (c2 < 2) {
                        if (pVar.m22794e()) {
                            pVar.m22800b(14);
                        }
                        if (c2 == 0 && pVar.m22794e()) {
                            pVar.m22800b(14);
                        }
                    }
                    if (pVar.m22794e()) {
                        if (i7 == 0) {
                            pVar.m22800b(5);
                        } else {
                            for (int i10 = 0; i10 < i6; i10++) {
                                if (pVar.m22794e()) {
                                    pVar.m22800b(5);
                                }
                            }
                        }
                    }
                }
            }
            if (pVar.m22794e()) {
                pVar.m22800b(5);
                if (c2 == 2) {
                    pVar.m22800b(4);
                }
                if (c2 >= 6) {
                    pVar.m22800b(2);
                }
                if (pVar.m22794e()) {
                    pVar.m22800b(8);
                }
                if (c2 != 0 || !pVar.m22794e()) {
                    i8 = 3;
                } else {
                    pVar.m22800b(8);
                    i8 = 3;
                }
                if (c < i8) {
                    pVar.m22796d();
                }
            } else {
                i8 = 3;
            }
            if (i9 == 0 && i7 != i8) {
                pVar.m22796d();
            }
            if (i9 == 2 && (i7 == i8 || pVar.m22794e())) {
                pVar.m22800b(6);
            }
            str = MimeTypes.f20415A;
            if (pVar.m22794e() && pVar.m22797c(6) == 1 && pVar.m22797c(8) == 1) {
                str = MimeTypes.f20416B;
            }
            i5 = i9;
        } else {
            str = MimeTypes.f20478z;
            pVar.m22800b(32);
            int c5 = pVar.m22797c(2);
            int a = m26217a(c5, pVar.m22797c(6));
            pVar.m22800b(8);
            int c6 = pVar.m22797c(3);
            if (!((c6 & 1) == 0 || c6 == 1)) {
                pVar.m22800b(2);
            }
            if ((c6 & 4) != 0) {
                pVar.m22800b(2);
            }
            if (c6 == 2) {
                pVar.m22800b(2);
            }
            i3 = f15334f[c5];
            i4 = f15336h[c6] + (pVar.m22794e() ? 1 : 0);
            i2 = a;
            i5 = -1;
            i = f15332d;
        }
        return new SyncFrameInfo(str, i5, i4, i3, i2, i);
    }

    /* renamed from: a */
    public static int m26212a(byte[] bArr) {
        if (bArr.length < 5) {
            return -1;
        }
        return m26217a((bArr[4] & 192) >> 6, bArr[4] & 63);
    }

    /* renamed from: a */
    public static int m26214a(ByteBuffer byteBuffer) {
        int i = 6;
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            i = f15333e[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4];
        }
        return i * 256;
    }

    /* renamed from: b */
    public static int m26210b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i = position; i <= limit; i++) {
            if ((byteBuffer.getInt(i + 4) & (-16777217)) == -1167101192) {
                return i - position;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public static int m26209b(byte[] bArr) {
        boolean z = false;
        if (bArr[4] != -8 || bArr[5] != 114 || bArr[6] != 111 || (bArr[7] & FileDownloadStatus.f27587j) != 186) {
            return 0;
        }
        if ((bArr[7] & 255) == 187) {
            z = true;
        }
        return 40 << ((bArr[z ? '\t' : '\b'] >> 4) & 7);
    }

    /* renamed from: a */
    public static int m26213a(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: a */
    private static int m26217a(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = f15334f;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f15338j;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = f15337i[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    private Ac3Util() {
    }
}
