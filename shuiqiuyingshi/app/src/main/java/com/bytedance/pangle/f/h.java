package com.bytedance.pangle.f;

import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
final class h implements k {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f939a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(ByteBuffer byteBuffer) {
        this.f939a = byteBuffer.slice();
    }

    @Override // com.bytedance.pangle.f.k
    public final long a() {
        return this.f939a.capacity();
    }

    @Override // com.bytedance.pangle.f.k
    public final void a(j jVar, long j, int i) {
        ByteBuffer slice;
        synchronized (this.f939a) {
            this.f939a.position(0);
            int i2 = (int) j;
            this.f939a.limit(i + i2);
            this.f939a.position(i2);
            slice = this.f939a.slice();
        }
        jVar.a(slice);
    }
}
