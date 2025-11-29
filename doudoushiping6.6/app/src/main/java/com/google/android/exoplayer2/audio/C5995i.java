package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6835q;
import com.one.cucumber.utils.C10678bc;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import com.tencent.ugc.TXRecordCommon;
import com.tomatolive.library.utils.ConstantUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.audio.i */
/* loaded from: classes4.dex */
public final class C5995i {

    /* renamed from: a */
    private static final int f17507a = 2147385345;

    /* renamed from: b */
    private static final int f17508b = 536864768;

    /* renamed from: c */
    private static final int f17509c = -25230976;

    /* renamed from: d */
    private static final int f17510d = -14745368;

    /* renamed from: e */
    private static final byte f17511e = Byte.MAX_VALUE;

    /* renamed from: f */
    private static final byte f17512f = 31;

    /* renamed from: g */
    private static final byte f17513g = -2;

    /* renamed from: h */
    private static final byte f17514h = -1;

    /* renamed from: i */
    private static final int[] f17515i = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: j */
    private static final int[] f17516j = {-1, 8000, TXRecordCommon.AUDIO_SAMPLERATE_16000, TXRecordCommon.AUDIO_SAMPLERATE_32000, -1, -1, 11025, 22050, TXRecordCommon.AUDIO_SAMPLERATE_44100, -1, -1, 12000, 24000, TXRecordCommon.AUDIO_SAMPLERATE_48000, -1, -1};

    /* renamed from: k */
    private static final int[] f17517k = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, Opcodes.FILL_ARRAY_DATA_PAYLOAD, 896, 1024, 1152, C10678bc.f36266a, 1536, 1920, 2048, ConstantUtils.BIG_ANIM_GIFT_TYPE, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: a */
    public static boolean m50875a(int i) {
        return i == f17507a || i == f17509c || i == f17508b || i == f17510d;
    }

    /* renamed from: a */
    public static Format m50872a(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        C6835q c = m50870c(bArr);
        c.m47621b(60);
        int i = f17515i[c.m47618c(6)];
        int i2 = f17516j[c.m47618c(4)];
        int c2 = c.m47618c(5);
        int[] iArr = f17517k;
        int i3 = c2 >= iArr.length ? -1 : (iArr[c2] * 1000) / 2;
        c.m47621b(10);
        return Format.m51130a(str, C6828n.f22537D, null, i3, -1, i + (c.m47618c(2) > 0 ? 1 : 0), i2, null, drmInitData, 0, str2);
    }

    /* renamed from: a */
    public static int m50873a(byte[] bArr) {
        int i;
        byte b;
        int i2;
        byte b2;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i = (bArr[4] & 7) << 4;
                b2 = bArr[7];
            } else if (b3 != 31) {
                i = (bArr[4] & 1) << 6;
                b = bArr[5];
            } else {
                i = (bArr[5] & 7) << 4;
                b2 = bArr[6];
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (bArr[5] & 1) << 6;
        b = bArr[4];
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    /* renamed from: a */
    public static int m50874a(ByteBuffer byteBuffer) {
        int i;
        byte b;
        int i2;
        byte b2;
        int position = byteBuffer.position();
        byte b3 = byteBuffer.get(position);
        if (b3 != -2) {
            if (b3 == -1) {
                i = (byteBuffer.get(position + 4) & 7) << 4;
                b2 = byteBuffer.get(position + 7);
            } else if (b3 != 31) {
                i = (byteBuffer.get(position + 4) & 1) << 6;
                b = byteBuffer.get(position + 5);
            } else {
                i = (byteBuffer.get(position + 5) & 7) << 4;
                b2 = byteBuffer.get(position + 6);
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (byteBuffer.get(position + 5) & 1) << 6;
        b = byteBuffer.get(position + 4);
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m50871b(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 7
            r4 = 6
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4f
            r2 = -1
            if (r1 == r2) goto L37
            r2 = 31
            if (r1 == r2) goto L26
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L20:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
            goto L5e
        L26:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
            goto L47
        L37:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
        L47:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = 1
            goto L5e
        L4f:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L20
        L5e:
            if (r0 == 0) goto L64
            int r7 = r7 * 16
            int r7 = r7 / 14
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.C5995i.m50871b(byte[]):int");
    }

    /* renamed from: c */
    private static C6835q m50870c(byte[] bArr) {
        if (bArr[0] == Byte.MAX_VALUE) {
            return new C6835q(bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        if (m50869d(copyOf)) {
            for (int i = 0; i < copyOf.length - 1; i += 2) {
                byte b = copyOf[i];
                int i2 = i + 1;
                copyOf[i] = copyOf[i2];
                copyOf[i2] = b;
            }
        }
        C6835q qVar = new C6835q(copyOf);
        if (copyOf[0] == 31) {
            C6835q qVar2 = new C6835q(copyOf);
            while (qVar2.m47629a() >= 16) {
                qVar2.m47621b(2);
                qVar.m47627a(qVar2.m47618c(14), 14);
            }
        }
        qVar.m47625a(copyOf);
        return qVar;
    }

    /* renamed from: d */
    private static boolean m50869d(byte[] bArr) {
        return bArr[0] == -2 || bArr[0] == -1;
    }

    private C5995i() {
    }
}
