package com;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: ۢۖۢۢۢۢۢۖۢۢۖۖۢۢۢۖۖۖۖۢۢۢۢۢۖۢۖۖۖۢ */
/* renamed from: com.K */
/* loaded from: classes6.dex */
public final class C2023K implements AbstractC2022J {

    /* renamed from: a */
    public final ByteBuffer f4014a;

    public C2023K(ByteBuffer byteBuffer) {
        this.f4014a = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    @Override // com.AbstractC2022J
    /* renamed from: a */
    public int mo68446a(byte[] bArr, int i) {
        int min = Math.min(i, this.f4014a.remaining());
        if (min == 0) {
            return -1;
        }
        this.f4014a.get(bArr, 0, min);
        return min;
    }

    @Override // com.AbstractC2022J
    /* renamed from: a */
    public short mo68447a() {
        if (this.f4014a.remaining() >= 1) {
            return (short) (this.f4014a.get() & 255);
        }
        throw new C2025M();
    }

    @Override // com.AbstractC2022J
    /* renamed from: b */
    public int mo68445b() {
        return (mo68447a() << 8) | mo68447a();
    }

    @Override // com.AbstractC2022J
    public long skip(long j) {
        int min = (int) Math.min(this.f4014a.remaining(), j);
        ByteBuffer byteBuffer = this.f4014a;
        byteBuffer.position(byteBuffer.position() + min);
        return min;
    }
}
