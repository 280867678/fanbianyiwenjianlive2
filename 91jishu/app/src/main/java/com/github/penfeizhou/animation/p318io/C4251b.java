package com.github.penfeizhou.animation.p318io;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.github.penfeizhou.animation.io.b */
/* loaded from: classes.dex */
public class C4251b implements AbstractC4254e {

    /* renamed from: a */
    protected ByteBuffer f15903a;

    public C4251b() {
        mo12263d(10240);
    }

    /* renamed from: a */
    public int m12266a() {
        return this.f15903a.position();
    }

    /* renamed from: b */
    public void m12265b(byte b) {
        this.f15903a.put(b);
    }

    /* renamed from: c */
    public void m12264c(byte[] bArr) {
        this.f15903a.put(bArr);
    }

    @Override // com.github.penfeizhou.animation.p318io.AbstractC4254e
    public void close() {
    }

    /* renamed from: d */
    public void mo12263d(int i) {
        ByteBuffer byteBuffer = this.f15903a;
        if (byteBuffer == null || i > byteBuffer.capacity()) {
            ByteBuffer allocate = ByteBuffer.allocate(i);
            this.f15903a = allocate;
            allocate.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.f15903a.clear();
    }

    /* renamed from: e */
    public void m12262e(int i) {
        this.f15903a.position(i + m12266a());
    }

    /* renamed from: f */
    public byte[] m12261f() {
        return this.f15903a.array();
    }
}
