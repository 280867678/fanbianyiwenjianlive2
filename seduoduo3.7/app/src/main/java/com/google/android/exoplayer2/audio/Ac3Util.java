package com.google.android.exoplayer2.audio;

import android.support.p004v4.media.session.MediaSessionCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class Ac3Util {

    /* renamed from: a */
    public static final int[] f14523a = {1, 2, 3, 6};

    /* renamed from: b */
    public static final int[] f14524b = {48000, 44100, 32000};

    /* renamed from: c */
    public static final int[] f14525c = {24000, 22050, 16000};

    /* renamed from: d */
    public static final int[] f14526d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e */
    public static final int[] f14527e = {32, 40, 48, 56, 64, 80, 96, 112, 128, TbsListener.ErrorCode.STARTDOWNLOAD_1, 192, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 256, MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP, 384, 448, 512, 576, 640};

    /* renamed from: f */
    public static final int[] f14528f = {69, 87, 104, 121, 139, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 243, 278, 348, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, NeuQuant.prime3, 557, 696, 835, 975, 1114, 1253, 1393};

    /* loaded from: classes.dex */
    public static final class SyncFrameInfo {
        @Nullable

        /* renamed from: a */
        public final String f14529a;

        /* renamed from: b */
        public final int f14530b;

        /* renamed from: c */
        public final int f14531c;

        /* renamed from: d */
        public final int f14532d;

        /* renamed from: e */
        public final int f14533e;

        /* renamed from: f */
        public final int f14534f;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface StreamType {
        }

        public SyncFrameInfo(@Nullable String str, int i, int i2, int i3, int i4, int i5) {
            this.f14529a = str;
            this.f14530b = i;
            this.f14532d = i2;
            this.f14531c = i3;
            this.f14533e = i4;
            this.f14534f = i5;
        }
    }

    /* renamed from: a */
    public static Format m29902a(ParsableByteArray parsableByteArray, String str, String str2, @Nullable DrmInitData drmInitData) {
        int i = f14524b[(parsableByteArray.m25481w() & 192) >> 6];
        int w = parsableByteArray.m25481w();
        int i2 = f14526d[(w & 56) >> 3];
        if ((w & 4) != 0) {
            i2++;
        }
        return new Format.Builder().m30513c(str).m30504f("audio/ac3").m30515c(i2).m30491m(i).m30526a(drmInitData).m30507e(str2).m30531a();
    }

    /* renamed from: b */
    public static Format m29898b(ParsableByteArray parsableByteArray, String str, String str2, @Nullable DrmInitData drmInitData) {
        parsableByteArray.m25497g(2);
        int i = f14524b[(parsableByteArray.m25481w() & 192) >> 6];
        int w = parsableByteArray.m25481w();
        int i2 = f14526d[(w & 14) >> 1];
        if ((w & 1) != 0) {
            i2++;
        }
        if (((parsableByteArray.m25481w() & 30) >> 1) > 0 && (2 & parsableByteArray.m25481w()) != 0) {
            i2 += 2;
        }
        return new Format.Builder().m30513c(str).m30504f((parsableByteArray.m25516a() <= 0 || (parsableByteArray.m25481w() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").m30515c(i2).m30491m(i).m30526a(drmInitData).m30507e(str2).m30531a();
    }

    /* renamed from: a */
    public static SyncFrameInfo m29903a(ParsableBitArray parsableBitArray) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int e = parsableBitArray.m25524e();
        parsableBitArray.m25525d(40);
        boolean z = parsableBitArray.m25538a(5) > 10;
        parsableBitArray.m25527c(e);
        int i12 = -1;
        if (z) {
            parsableBitArray.m25525d(16);
            int a = parsableBitArray.m25538a(2);
            if (a == 0) {
                i12 = 0;
            } else if (a == 1) {
                i12 = 1;
            } else if (a == 2) {
                i12 = 2;
            }
            parsableBitArray.m25525d(3);
            i2 = (parsableBitArray.m25538a(11) + 1) * 2;
            int a2 = parsableBitArray.m25538a(2);
            if (a2 == 3) {
                i6 = f14525c[parsableBitArray.m25538a(2)];
                i8 = 3;
                i7 = 6;
            } else {
                i8 = parsableBitArray.m25538a(2);
                i7 = f14523a[i8];
                i6 = f14524b[a2];
            }
            i = i7 * 256;
            int a3 = parsableBitArray.m25538a(3);
            boolean f = parsableBitArray.m25522f();
            i4 = f14526d[a3] + (f ? 1 : 0);
            parsableBitArray.m25525d(10);
            if (parsableBitArray.m25522f()) {
                parsableBitArray.m25525d(8);
            }
            if (a3 == 0) {
                parsableBitArray.m25525d(5);
                if (parsableBitArray.m25522f()) {
                    parsableBitArray.m25525d(8);
                }
            }
            if (i12 == 1 && parsableBitArray.m25522f()) {
                parsableBitArray.m25525d(16);
            }
            if (parsableBitArray.m25522f()) {
                if (a3 > 2) {
                    parsableBitArray.m25525d(2);
                }
                if ((a3 & 1) == 0 || a3 <= 2) {
                    i10 = 6;
                } else {
                    i10 = 6;
                    parsableBitArray.m25525d(6);
                }
                if ((a3 & 4) != 0) {
                    parsableBitArray.m25525d(i10);
                }
                if (f && parsableBitArray.m25522f()) {
                    parsableBitArray.m25525d(5);
                }
                if (i12 == 0) {
                    if (parsableBitArray.m25522f()) {
                        i11 = 6;
                        parsableBitArray.m25525d(6);
                    } else {
                        i11 = 6;
                    }
                    if (a3 == 0 && parsableBitArray.m25522f()) {
                        parsableBitArray.m25525d(i11);
                    }
                    if (parsableBitArray.m25522f()) {
                        parsableBitArray.m25525d(i11);
                    }
                    int a4 = parsableBitArray.m25538a(2);
                    if (a4 == 1) {
                        parsableBitArray.m25525d(5);
                    } else if (a4 == 2) {
                        parsableBitArray.m25525d(12);
                    } else if (a4 == 3) {
                        int a5 = parsableBitArray.m25538a(5);
                        if (parsableBitArray.m25522f()) {
                            parsableBitArray.m25525d(5);
                            if (parsableBitArray.m25522f()) {
                                parsableBitArray.m25525d(4);
                            }
                            if (parsableBitArray.m25522f()) {
                                parsableBitArray.m25525d(4);
                            }
                            if (parsableBitArray.m25522f()) {
                                parsableBitArray.m25525d(4);
                            }
                            if (parsableBitArray.m25522f()) {
                                parsableBitArray.m25525d(4);
                            }
                            if (parsableBitArray.m25522f()) {
                                parsableBitArray.m25525d(4);
                            }
                            if (parsableBitArray.m25522f()) {
                                parsableBitArray.m25525d(4);
                            }
                            if (parsableBitArray.m25522f()) {
                                parsableBitArray.m25525d(4);
                            }
                            if (parsableBitArray.m25522f()) {
                                if (parsableBitArray.m25522f()) {
                                    parsableBitArray.m25525d(4);
                                }
                                if (parsableBitArray.m25522f()) {
                                    parsableBitArray.m25525d(4);
                                }
                            }
                        }
                        if (parsableBitArray.m25522f()) {
                            parsableBitArray.m25525d(5);
                            if (parsableBitArray.m25522f()) {
                                parsableBitArray.m25525d(7);
                                if (parsableBitArray.m25522f()) {
                                    parsableBitArray.m25525d(8);
                                }
                            }
                        }
                        parsableBitArray.m25525d((a5 + 2) * 8);
                        parsableBitArray.m25528c();
                    }
                    if (a3 < 2) {
                        if (parsableBitArray.m25522f()) {
                            parsableBitArray.m25525d(14);
                        }
                        if (a3 == 0 && parsableBitArray.m25522f()) {
                            parsableBitArray.m25525d(14);
                        }
                    }
                    if (parsableBitArray.m25522f()) {
                        if (i8 == 0) {
                            parsableBitArray.m25525d(5);
                        } else {
                            for (int i13 = 0; i13 < i7; i13++) {
                                if (parsableBitArray.m25522f()) {
                                    parsableBitArray.m25525d(5);
                                }
                            }
                        }
                    }
                }
            }
            if (parsableBitArray.m25522f()) {
                parsableBitArray.m25525d(5);
                if (a3 == 2) {
                    parsableBitArray.m25525d(4);
                }
                if (a3 >= 6) {
                    parsableBitArray.m25525d(2);
                }
                if (parsableBitArray.m25522f()) {
                    parsableBitArray.m25525d(8);
                }
                if (a3 == 0 && parsableBitArray.m25522f()) {
                    parsableBitArray.m25525d(8);
                }
                if (a2 < 3) {
                    parsableBitArray.m25521g();
                }
            }
            if (i12 == 0 && i8 != 3) {
                parsableBitArray.m25521g();
            }
            if (i12 != 2 || (i8 != 3 && !parsableBitArray.m25522f())) {
                i9 = 6;
            } else {
                i9 = 6;
                parsableBitArray.m25525d(6);
            }
            str = (parsableBitArray.m25522f() && parsableBitArray.m25538a(i9) == 1 && parsableBitArray.m25538a(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i5 = i12;
            i3 = i6;
        } else {
            parsableBitArray.m25525d(32);
            int a6 = parsableBitArray.m25538a(2);
            String str2 = a6 == 3 ? null : "audio/ac3";
            int a7 = m29904a(a6, parsableBitArray.m25538a(6));
            parsableBitArray.m25525d(8);
            int a8 = parsableBitArray.m25538a(3);
            if (!((a8 & 1) == 0 || a8 == 1)) {
                parsableBitArray.m25525d(2);
            }
            if ((a8 & 4) != 0) {
                parsableBitArray.m25525d(2);
            }
            if (a8 == 2) {
                parsableBitArray.m25525d(2);
            }
            int[] iArr = f14524b;
            int i14 = a6 < iArr.length ? iArr[a6] : -1;
            i4 = f14526d[a8] + (parsableBitArray.m25522f() ? 1 : 0);
            str = str2;
            i2 = a7;
            i3 = i14;
            i5 = -1;
            i = 1536;
        }
        return new SyncFrameInfo(str, i5, i4, i3, i2, i);
    }

    /* renamed from: b */
    public static int m29897b(ByteBuffer byteBuffer) {
        int i = 3;
        if (!(((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10)) {
            return 1536;
        }
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            i = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
        }
        return f14523a[i] * 256;
    }

    /* renamed from: b */
    public static int m29896b(byte[] bArr) {
        boolean z = false;
        if (bArr[4] != -8 || bArr[5] != 114 || bArr[6] != 111 || (bArr[7] & 254) != 186) {
            return 0;
        }
        if ((bArr[7] & 255) == 187) {
            z = true;
        }
        return 40 << ((bArr[z ? '\t' : '\b'] >> 4) & 7);
    }

    /* renamed from: a */
    public static int m29899a(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (!(((bArr[5] & 248) >> 3) > 10)) {
            return m29904a((bArr[4] & 192) >> 6, bArr[4] & 63);
        }
        return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
    }

    /* renamed from: a */
    public static int m29901a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i = position; i <= limit; i++) {
            if ((Util.m25326a(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - position;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static int m29900a(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: a */
    public static int m29904a(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = f14524b;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f14528f;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = f14527e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }
}
