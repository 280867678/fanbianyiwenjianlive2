package com;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: ۢۢۖۖۖۢۖۢۖۢۖۢۢۢۖۢۢۢۢۖۖۢۖۖۖۢۖۖۢۢ */
/* renamed from: com.L */
/* loaded from: classes6.dex */
public final class C2024L {

    /* renamed from: a */
    public final ByteBuffer f4015a;

    public C2024L(byte[] bArr, int i) {
        this.f4015a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
    }

    /* renamed from: a */
    public short m68449a(int i) {
        if (this.f4015a.remaining() - i >= 2) {
            return this.f4015a.getShort(i);
        }
        return (short) -1;
    }

    /* renamed from: b */
    public int m68448b(int i) {
        if (this.f4015a.remaining() - i >= 4) {
            return this.f4015a.getInt(i);
        }
        return -1;
    }
}
