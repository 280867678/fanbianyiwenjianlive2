package e.j.a.a.i0;

import android.support.v4.media.session.MediaSessionCompat;
import com.alibaba.fastjson.asm.Opcodes;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.tencent.smtt.sdk.TbsListener;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import io.agora.rtc.audio.AudioManagerAndroid;
import io.agora.rtc.internal.RtcEngineEvent;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: Ac3Util.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f8957a = {1, 2, 3, 6};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f8958b = {48000, AudioManagerAndroid.DEFAULT_SAMPLING_RATE, 32000};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f8959c = {24000, 22050, 16000};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f8960d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f8961e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, Opcodes.CHECKCAST, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 256, MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP, MediaStoreUtil.MINI_THUMB_HEIGHT, 448, 512, 576, 640};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f8962f = {69, 87, 104, 121, 139, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 243, 278, 348, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, NeuQuant.prime3, 557, 696, 835, 975, RtcEngineEvent.EvtType.EVT_JOIN_PUBILSHER_RESPONSE, 1253, 1393};

    /* compiled from: Ac3Util.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f8963a;

        /* renamed from: b  reason: collision with root package name */
        public final int f8964b;

        /* renamed from: c  reason: collision with root package name */
        public final int f8965c;

        /* renamed from: d  reason: collision with root package name */
        public final int f8966d;

        /* renamed from: e  reason: collision with root package name */
        public final int f8967e;

        public b(String str, int i2, int i3, int i4, int i5, int i6) {
            this.f8963a = str;
            this.f8965c = i3;
            this.f8964b = i4;
            this.f8966d = i5;
            this.f8967e = i6;
        }
    }

    public static int a() {
        return 1536;
    }

    public static Format a(v vVar, String str, String str2, DrmInitData drmInitData) {
        int i2 = f8958b[(vVar.u() & Opcodes.CHECKCAST) >> 6];
        int u = vVar.u();
        int i3 = f8960d[(u & 56) >> 3];
        if ((u & 4) != 0) {
            i3++;
        }
        return Format.a(str, "audio/ac3", (String) null, -1, -1, i3, i2, (List<byte[]>) null, drmInitData, 0, str2);
    }

    public static Format b(v vVar, String str, String str2, DrmInitData drmInitData) {
        vVar.f(2);
        int i2 = f8958b[(vVar.u() & Opcodes.CHECKCAST) >> 6];
        int u = vVar.u();
        int i3 = f8960d[(u & 14) >> 1];
        if ((u & 1) != 0) {
            i3++;
        }
        if (((vVar.u() & 30) >> 1) > 0 && (2 & vVar.u()) != 0) {
            i3 += 2;
        }
        return Format.a(str, (vVar.a() <= 0 || (vVar.u() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc", (String) null, -1, -1, i3, i2, (List<byte[]>) null, drmInitData, 0, str2);
    }

    public static b a(u uVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        int i8;
        int i9;
        int e2 = uVar.e();
        uVar.c(40);
        boolean z = uVar.a(5) == 16;
        uVar.b(e2);
        int i10 = -1;
        if (z) {
            uVar.c(16);
            int a2 = uVar.a(2);
            if (a2 == 0) {
                i10 = 0;
            } else if (a2 == 1) {
                i10 = 1;
            } else if (a2 == 2) {
                i10 = 2;
            }
            uVar.c(3);
            i3 = (uVar.a(11) + 1) * 2;
            int a3 = uVar.a(2);
            if (a3 == 3) {
                i4 = f8959c[uVar.a(2)];
                i8 = 3;
                i7 = 6;
            } else {
                i8 = uVar.a(2);
                i7 = f8957a[i8];
                i4 = f8958b[a3];
            }
            i2 = i7 * 256;
            int a4 = uVar.a(3);
            boolean f2 = uVar.f();
            i5 = f8960d[a4] + (f2 ? 1 : 0);
            uVar.c(10);
            if (uVar.f()) {
                uVar.c(8);
            }
            if (a4 == 0) {
                uVar.c(5);
                if (uVar.f()) {
                    uVar.c(8);
                }
            }
            if (i10 == 1 && uVar.f()) {
                uVar.c(16);
            }
            if (uVar.f()) {
                if (a4 > 2) {
                    uVar.c(2);
                }
                if ((a4 & 1) != 0 && a4 > 2) {
                    uVar.c(6);
                }
                if ((a4 & 4) != 0) {
                    uVar.c(6);
                }
                if (f2 && uVar.f()) {
                    uVar.c(5);
                }
                if (i10 == 0) {
                    if (uVar.f()) {
                        uVar.c(6);
                    }
                    if (a4 == 0 && uVar.f()) {
                        uVar.c(6);
                    }
                    if (uVar.f()) {
                        uVar.c(6);
                    }
                    int a5 = uVar.a(2);
                    if (a5 == 1) {
                        uVar.c(5);
                    } else if (a5 == 2) {
                        uVar.c(12);
                    } else if (a5 == 3) {
                        int a6 = uVar.a(5);
                        if (uVar.f()) {
                            uVar.c(5);
                            if (uVar.f()) {
                                uVar.c(4);
                            }
                            if (uVar.f()) {
                                uVar.c(4);
                            }
                            if (uVar.f()) {
                                uVar.c(4);
                            }
                            if (uVar.f()) {
                                uVar.c(4);
                            }
                            if (uVar.f()) {
                                uVar.c(4);
                            }
                            if (uVar.f()) {
                                uVar.c(4);
                            }
                            if (uVar.f()) {
                                uVar.c(4);
                            }
                            if (uVar.f()) {
                                if (uVar.f()) {
                                    uVar.c(4);
                                }
                                if (uVar.f()) {
                                    uVar.c(4);
                                }
                            }
                        }
                        if (uVar.f()) {
                            uVar.c(5);
                            if (uVar.f()) {
                                uVar.c(7);
                                if (uVar.f()) {
                                    uVar.c(8);
                                }
                            }
                        }
                        uVar.c((a6 + 2) * 8);
                        uVar.c();
                    }
                    if (a4 < 2) {
                        if (uVar.f()) {
                            uVar.c(14);
                        }
                        if (a4 == 0 && uVar.f()) {
                            uVar.c(14);
                        }
                    }
                    if (uVar.f()) {
                        if (i8 == 0) {
                            uVar.c(5);
                        } else {
                            for (int i11 = 0; i11 < i7; i11++) {
                                if (uVar.f()) {
                                    uVar.c(5);
                                }
                            }
                        }
                    }
                }
            }
            if (uVar.f()) {
                uVar.c(5);
                if (a4 == 2) {
                    uVar.c(4);
                }
                if (a4 >= 6) {
                    uVar.c(2);
                }
                if (uVar.f()) {
                    uVar.c(8);
                }
                if (a4 == 0 && uVar.f()) {
                    uVar.c(8);
                }
                i9 = 3;
                if (a3 < 3) {
                    uVar.g();
                }
            } else {
                i9 = 3;
            }
            if (i10 == 0 && i8 != i9) {
                uVar.g();
            }
            if (i10 == 2 && (i8 == i9 || uVar.f())) {
                uVar.c(6);
            }
            str = (uVar.f() && uVar.a(6) == 1 && uVar.a(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i6 = i10;
        } else {
            uVar.c(32);
            int a7 = uVar.a(2);
            int a8 = a(a7, uVar.a(6));
            uVar.c(8);
            int a9 = uVar.a(3);
            if (!((a9 & 1) == 0 || a9 == 1)) {
                uVar.c(2);
            }
            if ((a9 & 4) != 0) {
                uVar.c(2);
            }
            if (a9 == 2) {
                uVar.c(2);
            }
            i4 = f8958b[a7];
            i5 = f8960d[a9] + (uVar.f() ? 1 : 0);
            str = "audio/ac3";
            i3 = a8;
            i6 = -1;
            i2 = 1536;
        }
        return new b(str, i6, i5, i4, i3, i2);
    }

    public static int b(ByteBuffer byteBuffer) {
        int i2 = 6;
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            i2 = f8957a[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4];
        }
        return i2 * 256;
    }

    public static int b(byte[] bArr) {
        boolean z = false;
        if (bArr[4] != -8 || bArr[5] != 114 || bArr[6] != 111 || (bArr[7] & 254) != 186) {
            return 0;
        }
        if ((bArr[7] & Constants.UNKNOWN) == 187) {
            z = true;
        }
        return 40 << ((bArr[z ? '\t' : '\b'] >> 4) & 7);
    }

    public static int a(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (!(((bArr[5] & Constants.UNKNOWN) >> 3) == 16)) {
            return a((bArr[4] & 192) >> 6, bArr[4] & 63);
        }
        return (((bArr[3] & Constants.UNKNOWN) | ((bArr[2] & 7) << 8)) + 1) * 2;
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
        return 40 << ((byteBuffer.get((byteBuffer.position() + i2) + ((byteBuffer.get((byteBuffer.position() + i2) + 7) & Constants.UNKNOWN) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int a(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0) {
            return -1;
        }
        int[] iArr = f8958b;
        if (i2 >= iArr.length || i3 < 0) {
            return -1;
        }
        int[] iArr2 = f8962f;
        if (i4 >= iArr2.length) {
            return -1;
        }
        int i5 = iArr[i2];
        if (i5 == 44100) {
            return (iArr2[i4] + (i3 % 2)) * 2;
        }
        int i6 = f8961e[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }
}
