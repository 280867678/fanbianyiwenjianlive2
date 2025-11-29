package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.tencent.smtt.sdk.TbsListener;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class Ac4Util {

    /* renamed from: a */
    public static final int[] f14535a = {2002, GSYVideoView.CHANGE_DELAY_TIME, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, TbsListener.ErrorCode.INFO_CODE_BASE, TbsListener.ErrorCode.INFO_CODE_BASE, 2048};

    /* loaded from: classes.dex */
    public static final class SyncFrameInfo {

        /* renamed from: a */
        public final int f14536a;

        /* renamed from: b */
        public final int f14537b;

        /* renamed from: c */
        public final int f14538c;

        /* renamed from: d */
        public final int f14539d;

        /* renamed from: e */
        public final int f14540e;

        public SyncFrameInfo(int i, int i2, int i3, int i4, int i5) {
            this.f14536a = i;
            this.f14538c = i2;
            this.f14537b = i3;
            this.f14539d = i4;
            this.f14540e = i5;
        }
    }

    /* renamed from: a */
    public static Format m29892a(ParsableByteArray parsableByteArray, String str, String str2, @Nullable DrmInitData drmInitData) {
        parsableByteArray.m25497g(1);
        return new Format.Builder().m30513c(str).m30504f("audio/ac4").m30515c(2).m30491m(((parsableByteArray.m25481w() & 32) >> 5) == 1 ? 48000 : 44100).m30526a(drmInitData).m30507e(str2).m30531a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
        if (r10 != 11) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008b, code lost:
        if (r10 != 11) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0090, code lost:
        if (r10 != 8) goto L42;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.audio.Ac4Util.SyncFrameInfo m29894a(com.google.android.exoplayer2.util.ParsableBitArray r10) {
        /*
            r0 = 16
            int r1 = r10.m25538a(r0)
            int r0 = r10.m25538a(r0)
            r2 = 4
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r0 != r3) goto L18
            r0 = 24
            int r0 = r10.m25538a(r0)
            r3 = 7
            goto L19
        L18:
            r3 = 4
        L19:
            int r0 = r0 + r3
            r3 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r3) goto L21
            int r0 = r0 + 2
        L21:
            r7 = r0
            r0 = 2
            int r1 = r10.m25538a(r0)
            r3 = 3
            if (r1 != r3) goto L2f
            int r4 = m29893a(r10, r0)
            int r1 = r1 + r4
        L2f:
            r4 = r1
            r1 = 10
            int r1 = r10.m25538a(r1)
            boolean r5 = r10.m25522f()
            if (r5 == 0) goto L45
            int r5 = r10.m25538a(r3)
            if (r5 <= 0) goto L45
            r10.m25525d(r0)
        L45:
            boolean r5 = r10.m25522f()
            r6 = 48000(0xbb80, float:6.7262E-41)
            r8 = 44100(0xac44, float:6.1797E-41)
            if (r5 == 0) goto L55
            r9 = 48000(0xbb80, float:6.7262E-41)
            goto L58
        L55:
            r9 = 44100(0xac44, float:6.1797E-41)
        L58:
            int r10 = r10.m25538a(r2)
            r5 = 0
            if (r9 != r8) goto L69
            r8 = 13
            if (r10 != r8) goto L69
            int[] r0 = com.google.android.exoplayer2.audio.Ac4Util.f14535a
            r10 = r0[r10]
            r8 = r10
            goto L99
        L69:
            if (r9 != r6) goto L98
            int[] r6 = com.google.android.exoplayer2.audio.Ac4Util.f14535a
            int r8 = r6.length
            if (r10 >= r8) goto L98
            r5 = r6[r10]
            int r1 = r1 % 5
            r6 = 8
            r8 = 1
            if (r1 == r8) goto L8e
            r8 = 11
            if (r1 == r0) goto L89
            if (r1 == r3) goto L8e
            if (r1 == r2) goto L82
            goto L93
        L82:
            if (r10 == r3) goto L95
            if (r10 == r6) goto L95
            if (r10 != r8) goto L93
            goto L95
        L89:
            if (r10 == r6) goto L95
            if (r10 != r8) goto L93
            goto L95
        L8e:
            if (r10 == r3) goto L95
            if (r10 != r6) goto L93
            goto L95
        L93:
            r8 = r5
            goto L99
        L95:
            int r5 = r5 + 1
            goto L93
        L98:
            r8 = 0
        L99:
            com.google.android.exoplayer2.audio.Ac4Util$SyncFrameInfo r10 = new com.google.android.exoplayer2.audio.Ac4Util$SyncFrameInfo
            r5 = 2
            r0 = 0
            r3 = r10
            r6 = r9
            r9 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.Ac4Util.m29894a(com.google.android.exoplayer2.util.ParsableBitArray):com.google.android.exoplayer2.audio.Ac4Util$SyncFrameInfo");
    }

    /* renamed from: a */
    public static int m29890a(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i3 == 65535) {
            i3 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }

    /* renamed from: a */
    public static int m29891a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        return m29894a(new ParsableBitArray(bArr)).f14540e;
    }

    /* renamed from: a */
    public static void m29895a(int i, ParsableByteArray parsableByteArray) {
        parsableByteArray.m25503d(7);
        byte[] c = parsableByteArray.m25506c();
        c[0] = -84;
        c[1] = 64;
        c[2] = -1;
        c[3] = -1;
        c[4] = (byte) ((i >> 16) & 255);
        c[5] = (byte) ((i >> 8) & 255);
        c[6] = (byte) (i & 255);
    }

    /* renamed from: a */
    public static int m29893a(ParsableBitArray parsableBitArray, int i) {
        int i2 = 0;
        while (true) {
            int a = i2 + parsableBitArray.m25538a(i);
            if (!parsableBitArray.m25522f()) {
                return a;
            }
            i2 = (a + 1) << i;
        }
    }
}
