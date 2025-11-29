package com.github.penfeizhou.animation.p319io;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.github.penfeizhou.animation.io.b */
/* loaded from: classes.dex */
public class C4229b implements AbstractC4232e {

    /* renamed from: a */
    protected ByteBuffer f15890a;

    public C4229b() {
        mo6898d(10240);
    }

    /* renamed from: a */
    public int mo15022a() {
        return this.f15890a.position();
    }

    /* renamed from: b */
    public void mo15023b(byte b) {
        this.f15890a.put(b);
    }

    /* renamed from: c */
    public void mo15024c(byte[] bArr) {
        this.f15890a.put(bArr);
    }

    @Override // com.github.penfeizhou.animation.p319io.AbstractC4232e
    public void close() {
    }

    /* renamed from: d */
    public void mo6898d(int i) {
        ByteBuffer byteBuffer = this.f15890a;
        if (byteBuffer == null || i > byteBuffer.capacity()) {
            ByteBuffer allocate = ByteBuffer.allocate(i);
            this.f15890a = allocate;
            allocate.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.f15890a.clear();
    }

    /* renamed from: e */
    public void mo15025e(int i) {
        this.f15890a.position(i + mo15022a());
    }

    /* renamed from: f */
    public byte[] mo15026f() {
        return this.f15890a.array();
    }
}
