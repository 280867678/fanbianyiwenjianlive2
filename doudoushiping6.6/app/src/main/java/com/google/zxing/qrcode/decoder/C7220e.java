package com.google.zxing.qrcode.decoder;

import com.tencent.liteav.avprotocol.TXCAVProtocol;
import com.tencent.rtmp.TXLiveConstants;

/* renamed from: com.google.zxing.qrcode.decoder.e */
/* loaded from: classes4.dex */
final class C7220e {

    /* renamed from: a */
    private static final int f23814a = 21522;

    /* renamed from: b */
    private static final int[][] f23815b = {new int[]{f23814a, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{TXCAVProtocol.TXE_AVPROTO_EXIT_ROOM_SUCC, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{TXLiveConstants.PLAY_WARNING_VIDEO_DISCONTINUITY, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: c */
    private final ErrorCorrectionLevel f23816c;

    /* renamed from: d */
    private final byte f23817d;

    private C7220e(int i) {
        this.f23816c = ErrorCorrectionLevel.forBits((i >> 3) & 3);
        this.f23817d = (byte) (i & 7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m46044a(int i, int i2) {
        return Integer.bitCount(i ^ i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C7220e m46042b(int i, int i2) {
        C7220e c = m46041c(i, i2);
        return c != null ? c : m46041c(i ^ f23814a, i2 ^ f23814a);
    }

    /* renamed from: c */
    private static C7220e m46041c(int i, int i2) {
        int[][] iArr;
        int a;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        for (int[] iArr2 : f23815b) {
            int i5 = iArr2[0];
            if (i5 == i || i5 == i2) {
                return new C7220e(iArr2[1]);
            }
            int a2 = m46044a(i, i5);
            if (a2 < i3) {
                i4 = iArr2[1];
                i3 = a2;
            }
            if (i != i2 && (a = m46044a(i2, i5)) < i3) {
                i4 = iArr2[1];
                i3 = a;
            }
        }
        if (i3 <= 3) {
            return new C7220e(i4);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ErrorCorrectionLevel m46045a() {
        return this.f23816c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte m46043b() {
        return this.f23817d;
    }

    public int hashCode() {
        return (this.f23816c.ordinal() << 3) | this.f23817d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7220e)) {
            return false;
        }
        C7220e eVar = (C7220e) obj;
        return this.f23816c == eVar.f23816c && this.f23817d == eVar.f23817d;
    }
}
