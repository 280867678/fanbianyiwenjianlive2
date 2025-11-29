package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class OpusUtil {
    /* renamed from: a */
    public static List<byte[]> m29667a(byte[] bArr) {
        long b = m29666b(m29664c(bArr));
        long b2 = m29666b(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m29668a(b));
        arrayList.add(m29668a(b2));
        return arrayList;
    }

    /* renamed from: b */
    public static int m29665b(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* renamed from: c */
    public static int m29664c(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* renamed from: b */
    public static long m29666b(long j) {
        return (j * 1000000000) / 48000;
    }

    /* renamed from: a */
    public static byte[] m29668a(long j) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array();
    }
}
