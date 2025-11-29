package p067e.p170j.p171a.p172a.p174i0;

import android.support.p001v4.media.session.MediaSessionCompat;
import com.alibaba.fastjson.asm.Opcodes;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.audio.AudioManagerAndroid;
import io.agora.rtc.internal.RtcEngineEvent;
import java.nio.ByteBuffer;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.i0.g */
/* loaded from: classes.dex */
public final class Ac3Util {

    /* renamed from: a */
    public static final int[] f13464a = {1, 2, 3, 6};

    /* renamed from: b */
    public static final int[] f13465b = {48000, AudioManagerAndroid.DEFAULT_SAMPLING_RATE, 32000};

    /* renamed from: c */
    public static final int[] f13466c = {24000, 22050, 16000};

    /* renamed from: d */
    public static final int[] f13467d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e */
    public static final int[] f13468e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, Opcodes.CHECKCAST, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 256, MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP, MediaStoreUtil.MINI_THUMB_HEIGHT, 448, 512, 576, 640};

    /* renamed from: f */
    public static final int[] f13469f = {69, 87, 104, 121, 139, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 243, 278, 348, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, NeuQuant.prime3, 557, 696, 835, 975, RtcEngineEvent.EvtType.EVT_JOIN_PUBILSHER_RESPONSE, 1253, 1393};

    /* compiled from: Ac3Util.java */
    /* renamed from: e.j.a.a.i0.g$b */
    /* loaded from: classes.dex */
    public static final class C4367b {

        /* renamed from: a */
        public final String f13470a;

        /* renamed from: b */
        public final int f13471b;

        /* renamed from: c */
        public final int f13472c;

        /* renamed from: d */
        public final int f13473d;

        /* renamed from: e */
        public final int f13474e;

        public C4367b(String str, int i, int i2, int i3, int i4, int i5) {
            this.f13470a = str;
            this.f13472c = i2;
            this.f13471b = i3;
            this.f13473d = i4;
            this.f13474e = i5;
        }
    }

    /* renamed from: a */
    public static int m8686a() {
        return 1536;
    }

    /* renamed from: a */
    public static Format m8683a(ParsableByteArray vVar, String str, String str2, DrmInitData drmInitData) {
        int i = f13465b[(vVar.m6098u() & Opcodes.CHECKCAST) >> 6];
        int u = vVar.m6098u();
        int i2 = f13467d[(u & 56) >> 3];
        if ((u & 4) != 0) {
            i2++;
        }
        return Format.m19261a(str, "audio/ac3", (String) null, -1, -1, i2, i, (List<byte[]>) null, drmInitData, 0, str2);
    }

    /* renamed from: b */
    public static Format m8679b(ParsableByteArray vVar, String str, String str2, DrmInitData drmInitData) {
        vVar.m6113f(2);
        int i = f13465b[(vVar.m6098u() & Opcodes.CHECKCAST) >> 6];
        int u = vVar.m6098u();
        int i2 = f13467d[(u & 14) >> 1];
        if ((u & 1) != 0) {
            i2++;
        }
        if (((vVar.m6098u() & 30) >> 1) > 0 && (2 & vVar.m6098u()) != 0) {
            i2 += 2;
        }
        return Format.m19261a(str, (vVar.m6129a() <= 0 || (vVar.m6098u() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc", (String) null, -1, -1, i2, i, (List<byte[]>) null, drmInitData, 0, str2);
    }

    /* renamed from: a */
    public static C4367b m8684a(ParsableBitArray uVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        int e = uVar.m6135e();
        uVar.m6138c(40);
        boolean z = uVar.m6148a(5) == 16;
        uVar.m6141b(e);
        int i9 = -1;
        if (z) {
            uVar.m6138c(16);
            int a = uVar.m6148a(2);
            if (a == 0) {
                i9 = 0;
            } else if (a == 1) {
                i9 = 1;
            } else if (a == 2) {
                i9 = 2;
            }
            uVar.m6138c(3);
            i2 = (uVar.m6148a(11) + 1) * 2;
            int a2 = uVar.m6148a(2);
            if (a2 == 3) {
                i3 = f13466c[uVar.m6148a(2)];
                i7 = 3;
                i6 = 6;
            } else {
                i7 = uVar.m6148a(2);
                i6 = f13464a[i7];
                i3 = f13465b[a2];
            }
            i = i6 * 256;
            int a3 = uVar.m6148a(3);
            boolean f = uVar.m6134f();
            i4 = f13467d[a3] + (f ? 1 : 0);
            uVar.m6138c(10);
            if (uVar.m6134f()) {
                uVar.m6138c(8);
            }
            if (a3 == 0) {
                uVar.m6138c(5);
                if (uVar.m6134f()) {
                    uVar.m6138c(8);
                }
            }
            if (i9 == 1 && uVar.m6134f()) {
                uVar.m6138c(16);
            }
            if (uVar.m6134f()) {
                if (a3 > 2) {
                    uVar.m6138c(2);
                }
                if ((a3 & 1) != 0 && a3 > 2) {
                    uVar.m6138c(6);
                }
                if ((a3 & 4) != 0) {
                    uVar.m6138c(6);
                }
                if (f && uVar.m6134f()) {
                    uVar.m6138c(5);
                }
                if (i9 == 0) {
                    if (uVar.m6134f()) {
                        uVar.m6138c(6);
                    }
                    if (a3 == 0 && uVar.m6134f()) {
                        uVar.m6138c(6);
                    }
                    if (uVar.m6134f()) {
                        uVar.m6138c(6);
                    }
                    int a4 = uVar.m6148a(2);
                    if (a4 == 1) {
                        uVar.m6138c(5);
                    } else if (a4 == 2) {
                        uVar.m6138c(12);
                    } else if (a4 == 3) {
                        int a5 = uVar.m6148a(5);
                        if (uVar.m6134f()) {
                            uVar.m6138c(5);
                            if (uVar.m6134f()) {
                                uVar.m6138c(4);
                            }
                            if (uVar.m6134f()) {
                                uVar.m6138c(4);
                            }
                            if (uVar.m6134f()) {
                                uVar.m6138c(4);
                            }
                            if (uVar.m6134f()) {
                                uVar.m6138c(4);
                            }
                            if (uVar.m6134f()) {
                                uVar.m6138c(4);
                            }
                            if (uVar.m6134f()) {
                                uVar.m6138c(4);
                            }
                            if (uVar.m6134f()) {
                                uVar.m6138c(4);
                            }
                            if (uVar.m6134f()) {
                                if (uVar.m6134f()) {
                                    uVar.m6138c(4);
                                }
                                if (uVar.m6134f()) {
                                    uVar.m6138c(4);
                                }
                            }
                        }
                        if (uVar.m6134f()) {
                            uVar.m6138c(5);
                            if (uVar.m6134f()) {
                                uVar.m6138c(7);
                                if (uVar.m6134f()) {
                                    uVar.m6138c(8);
                                }
                            }
                        }
                        uVar.m6138c((a5 + 2) * 8);
                        uVar.m6139c();
                    }
                    if (a3 < 2) {
                        if (uVar.m6134f()) {
                            uVar.m6138c(14);
                        }
                        if (a3 == 0 && uVar.m6134f()) {
                            uVar.m6138c(14);
                        }
                    }
                    if (uVar.m6134f()) {
                        if (i7 == 0) {
                            uVar.m6138c(5);
                        } else {
                            for (int i10 = 0; i10 < i6; i10++) {
                                if (uVar.m6134f()) {
                                    uVar.m6138c(5);
                                }
                            }
                        }
                    }
                }
            }
            if (uVar.m6134f()) {
                uVar.m6138c(5);
                if (a3 == 2) {
                    uVar.m6138c(4);
                }
                if (a3 >= 6) {
                    uVar.m6138c(2);
                }
                if (uVar.m6134f()) {
                    uVar.m6138c(8);
                }
                if (a3 == 0 && uVar.m6134f()) {
                    uVar.m6138c(8);
                }
                i8 = 3;
                if (a2 < 3) {
                    uVar.m6133g();
                }
            } else {
                i8 = 3;
            }
            if (i9 == 0 && i7 != i8) {
                uVar.m6133g();
            }
            if (i9 == 2 && (i7 == i8 || uVar.m6134f())) {
                uVar.m6138c(6);
            }
            str = (uVar.m6134f() && uVar.m6148a(6) == 1 && uVar.m6148a(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i5 = i9;
        } else {
            uVar.m6138c(32);
            int a6 = uVar.m6148a(2);
            int a7 = m8685a(a6, uVar.m6148a(6));
            uVar.m6138c(8);
            int a8 = uVar.m6148a(3);
            if (!((a8 & 1) == 0 || a8 == 1)) {
                uVar.m6138c(2);
            }
            if ((a8 & 4) != 0) {
                uVar.m6138c(2);
            }
            if (a8 == 2) {
                uVar.m6138c(2);
            }
            i3 = f13465b[a6];
            i4 = f13467d[a8] + (uVar.m6134f() ? 1 : 0);
            str = "audio/ac3";
            i2 = a7;
            i5 = -1;
            i = 1536;
        }
        return new C4367b(str, i5, i4, i3, i2, i);
    }

    /* renamed from: b */
    public static int m8678b(ByteBuffer byteBuffer) {
        int i = 6;
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            i = f13464a[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4];
        }
        return i * 256;
    }

    /* renamed from: b */
    public static int m8677b(byte[] bArr) {
        boolean z = false;
        if (bArr[4] != -8 || bArr[5] != 114 || bArr[6] != 111 || (bArr[7] & 254) != 186) {
            return 0;
        }
        if ((bArr[7] & Constants.UNKNOWN) == 187) {
            z = true;
        }
        return 40 << ((bArr[z ? '\t' : '\b'] >> 4) & 7);
    }

    /* renamed from: a */
    public static int m8680a(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (!(((bArr[5] & Constants.UNKNOWN) >> 3) == 16)) {
            return m8685a((bArr[4] & 192) >> 6, bArr[4] & 63);
        }
        return (((bArr[3] & Constants.UNKNOWN) | ((bArr[2] & 7) << 8)) + 1) * 2;
    }

    /* renamed from: a */
    public static int m8682a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i = position; i <= limit; i++) {
            if ((byteBuffer.getInt(i + 4) & (-16777217)) == -1167101192) {
                return i - position;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static int m8681a(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & Constants.UNKNOWN) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: a */
    public static int m8685a(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = f13465b;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f13469f;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = f13468e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }
}
