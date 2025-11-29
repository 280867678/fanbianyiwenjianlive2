package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6835q;
import com.google.android.exoplayer2.util.C6836r;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import com.tencent.ugc.TXRecordCommon;
import com.tomatolive.library.utils.ConstantUtils;
import io.agora.rtc.internal.RtcEngineEvent;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.audio.a */
/* loaded from: classes4.dex */
public final class C5970a {

    /* renamed from: a */
    public static final int f17391a = 16;

    /* renamed from: b */
    public static final int f17392b = 10;

    /* renamed from: c */
    private static final int f17393c = 256;

    /* renamed from: d */
    private static final int f17394d = 1536;

    /* renamed from: e */
    private static final int[] f17395e = {1, 2, 3, 6};

    /* renamed from: f */
    private static final int[] f17396f = {TXRecordCommon.AUDIO_SAMPLERATE_48000, TXRecordCommon.AUDIO_SAMPLERATE_44100, TXRecordCommon.AUDIO_SAMPLERATE_32000};

    /* renamed from: g */
    private static final int[] f17397g = {24000, 22050, TXRecordCommon.AUDIO_SAMPLERATE_16000};

    /* renamed from: h */
    private static final int[] f17398h = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: i */
    private static final int[] f17399i = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: j */
    private static final int[] f17400j = {69, 87, 104, 121, Opcodes.DOUBLE_TO_LONG, 174, 208, 243, ConstantUtils.PK_TYPE_INVITE, 348, 417, 487, 557, 696, 835, 975, RtcEngineEvent.EvtType.EVT_JOIN_PUBILSHER_RESPONSE, 1253, 1393};

    /* renamed from: a */
    public static int m50942a() {
        return f17394d;
    }

    /* renamed from: com.google.android.exoplayer2.audio.a$a */
    /* loaded from: classes4.dex */
    public static final class C5972a {

        /* renamed from: a */
        public static final int f17401a = -1;

        /* renamed from: b */
        public static final int f17402b = 0;

        /* renamed from: c */
        public static final int f17403c = 1;

        /* renamed from: d */
        public static final int f17404d = 2;

        /* renamed from: e */
        public final String f17405e;

        /* renamed from: f */
        public final int f17406f;

        /* renamed from: g */
        public final int f17407g;

        /* renamed from: h */
        public final int f17408h;

        /* renamed from: i */
        public final int f17409i;

        /* renamed from: j */
        public final int f17410j;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.google.android.exoplayer2.audio.a$a$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC5973a {
        }

        private C5972a(String str, int i, int i2, int i3, int i4, int i5) {
            this.f17405e = str;
            this.f17406f = i;
            this.f17408h = i2;
            this.f17407g = i3;
            this.f17409i = i4;
            this.f17410j = i5;
        }
    }

    /* renamed from: a */
    public static Format m50939a(C6836r rVar, String str, String str2, DrmInitData drmInitData) {
        int i = f17396f[(rVar.m47588h() & 192) >> 6];
        int h = rVar.m47588h();
        int i2 = f17398h[(h & 56) >> 3];
        if ((h & 4) != 0) {
            i2++;
        }
        return Format.m51130a(str, C6828n.f22597z, null, -1, -1, i2, i, null, drmInitData, 0, str2);
    }

    /* renamed from: b */
    public static Format m50935b(C6836r rVar, String str, String str2, DrmInitData drmInitData) {
        rVar.m47594d(2);
        int i = f17396f[(rVar.m47588h() & 192) >> 6];
        int h = rVar.m47588h();
        int i2 = f17398h[(h & 14) >> 1];
        if ((h & 1) != 0) {
            i2++;
        }
        if (((rVar.m47588h() & 30) >> 1) > 0 && (2 & rVar.m47588h()) != 0) {
            i2 += 2;
        }
        return Format.m51130a(str, (rVar.m47599b() <= 0 || (rVar.m47588h() & 1) == 0) ? C6828n.f22534A : C6828n.f22535B, null, -1, -1, i2, i, null, drmInitData, 0, str2);
    }

    /* renamed from: a */
    public static C5972a m50940a(C6835q qVar) {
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
        int b = qVar.m47622b();
        qVar.m47621b(40);
        boolean z = qVar.m47618c(5) == 16;
        qVar.m47628a(b);
        int i10 = -1;
        if (z) {
            qVar.m47621b(16);
            int c = qVar.m47618c(2);
            if (c == 0) {
                i10 = 0;
            } else if (c == 1) {
                i10 = 1;
            } else if (c == 2) {
                i10 = 2;
            }
            qVar.m47621b(3);
            i2 = (qVar.m47618c(11) + 1) * 2;
            int c2 = qVar.m47618c(2);
            if (c2 == 3) {
                i6 = f17397g[qVar.m47618c(2)];
                i8 = 3;
                i7 = 6;
            } else {
                i8 = qVar.m47618c(2);
                i7 = f17395e[i8];
                i6 = f17396f[c2];
            }
            i = i7 * 256;
            int c3 = qVar.m47618c(3);
            boolean e = qVar.m47615e();
            i4 = f17398h[c3] + (e ? 1 : 0);
            qVar.m47621b(10);
            if (qVar.m47615e()) {
                qVar.m47621b(8);
            }
            if (c3 == 0) {
                qVar.m47621b(5);
                if (qVar.m47615e()) {
                    qVar.m47621b(8);
                }
            }
            if (i10 == 1 && qVar.m47615e()) {
                qVar.m47621b(16);
            }
            if (qVar.m47615e()) {
                if (c3 > 2) {
                    qVar.m47621b(2);
                }
                if ((c3 & 1) != 0 && c3 > 2) {
                    qVar.m47621b(6);
                }
                if ((c3 & 4) != 0) {
                    qVar.m47621b(6);
                }
                if (e && qVar.m47615e()) {
                    qVar.m47621b(5);
                }
                if (i10 == 0) {
                    if (qVar.m47615e()) {
                        qVar.m47621b(6);
                    }
                    if (c3 == 0 && qVar.m47615e()) {
                        qVar.m47621b(6);
                    }
                    if (qVar.m47615e()) {
                        qVar.m47621b(6);
                    }
                    int c4 = qVar.m47618c(2);
                    if (c4 == 1) {
                        qVar.m47621b(5);
                    } else if (c4 == 2) {
                        qVar.m47621b(12);
                    } else if (c4 == 3) {
                        int c5 = qVar.m47618c(5);
                        if (qVar.m47615e()) {
                            qVar.m47621b(5);
                            if (qVar.m47615e()) {
                                qVar.m47621b(4);
                            }
                            if (qVar.m47615e()) {
                                qVar.m47621b(4);
                            }
                            if (qVar.m47615e()) {
                                qVar.m47621b(4);
                            }
                            if (qVar.m47615e()) {
                                qVar.m47621b(4);
                            }
                            if (qVar.m47615e()) {
                                qVar.m47621b(4);
                            }
                            if (qVar.m47615e()) {
                                qVar.m47621b(4);
                            }
                            if (qVar.m47615e()) {
                                qVar.m47621b(4);
                            }
                            if (qVar.m47615e()) {
                                if (qVar.m47615e()) {
                                    qVar.m47621b(4);
                                }
                                if (qVar.m47615e()) {
                                    qVar.m47621b(4);
                                }
                            }
                        }
                        if (qVar.m47615e()) {
                            qVar.m47621b(5);
                            if (qVar.m47615e()) {
                                qVar.m47621b(7);
                                if (qVar.m47615e()) {
                                    qVar.m47621b(8);
                                }
                            }
                        }
                        qVar.m47621b((c5 + 2) * 8);
                        qVar.m47614f();
                    }
                    if (c3 < 2) {
                        if (qVar.m47615e()) {
                            qVar.m47621b(14);
                        }
                        if (c3 == 0 && qVar.m47615e()) {
                            qVar.m47621b(14);
                        }
                    }
                    if (qVar.m47615e()) {
                        if (i8 == 0) {
                            qVar.m47621b(5);
                        } else {
                            for (int i11 = 0; i11 < i7; i11++) {
                                if (qVar.m47615e()) {
                                    qVar.m47621b(5);
                                }
                            }
                        }
                    }
                }
            }
            if (qVar.m47615e()) {
                qVar.m47621b(5);
                if (c3 == 2) {
                    qVar.m47621b(4);
                }
                if (c3 >= 6) {
                    qVar.m47621b(2);
                }
                if (qVar.m47615e()) {
                    qVar.m47621b(8);
                }
                if (c3 == 0 && qVar.m47615e()) {
                    qVar.m47621b(8);
                }
                i9 = 3;
                if (c2 < 3) {
                    qVar.m47617d();
                }
            } else {
                i9 = 3;
            }
            if (i10 == 0 && i8 != i9) {
                qVar.m47617d();
            }
            if (i10 == 2 && (i8 == i9 || qVar.m47615e())) {
                qVar.m47621b(6);
            }
            str = (qVar.m47615e() && qVar.m47618c(6) == 1 && qVar.m47618c(8) == 1) ? C6828n.f22535B : C6828n.f22534A;
            i5 = i10;
            i3 = i6;
        } else {
            qVar.m47621b(32);
            int c6 = qVar.m47618c(2);
            int a = m50941a(c6, qVar.m47618c(6));
            qVar.m47621b(8);
            int c7 = qVar.m47618c(3);
            if (!((c7 & 1) == 0 || c7 == 1)) {
                qVar.m47621b(2);
            }
            if ((c7 & 4) != 0) {
                qVar.m47621b(2);
            }
            if (c7 == 2) {
                qVar.m47621b(2);
            }
            i3 = f17396f[c6];
            i4 = f17398h[c7] + (qVar.m47615e() ? 1 : 0);
            str = C6828n.f22597z;
            i2 = a;
            i5 = -1;
            i = f17394d;
        }
        return new C5972a(str, i5, i4, i3, i2, i);
    }

    /* renamed from: a */
    public static int m50936a(byte[] bArr) {
        if (bArr.length < 5) {
            return -1;
        }
        return m50941a((bArr[4] & 192) >> 6, bArr[4] & 63);
    }

    /* renamed from: a */
    public static int m50938a(ByteBuffer byteBuffer) {
        int i = 6;
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            i = f17395e[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4];
        }
        return i * 256;
    }

    /* renamed from: b */
    public static int m50934b(ByteBuffer byteBuffer) {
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
    public static int m50933b(byte[] bArr) {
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
    public static int m50937a(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: a */
    private static int m50941a(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = f17396f;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f17400j;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = f17399i[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    private C5970a() {
    }
}
