package com.github.penfeizhou.animation.p323io;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.github.penfeizhou.animation.io.b */
/* loaded from: classes.dex */
public class C4324b implements AbstractC4327e {

    /* renamed from: a */
    protected ByteBuffer f16076a;

    public C4324b() {
        mo13173d(10240);
    }

    /* renamed from: a */
    public int m13176a() {
        return this.f16076a.position();
    }

    /* renamed from: b */
    public void m13175b(byte b) {
        this.f16076a.put(b);
    }

    /* renamed from: c */
    public void m13174c(byte[] bArr) {
        this.f16076a.put(bArr);
    }

    @Override // com.github.penfeizhou.animation.p323io.AbstractC4327e
    public void close() {
    }

    /* renamed from: d */
    public void mo13173d(int i) {
        ByteBuffer byteBuffer = this.f16076a;
        if (byteBuffer == null || i > byteBuffer.capacity()) {
            ByteBuffer allocate = ByteBuffer.allocate(i);
            this.f16076a = allocate;
            allocate.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.f16076a.clear();
    }

    /* renamed from: e */
    public void m13172e(int i) {
        this.f16076a.position(i + m13176a());
    }

    /* renamed from: f */
    public byte[] m13171f() {
        return this.f16076a.array();
    }
}
