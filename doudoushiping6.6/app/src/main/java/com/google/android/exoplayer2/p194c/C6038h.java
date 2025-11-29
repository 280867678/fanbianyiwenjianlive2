package com.google.android.exoplayer2.p194c;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.c.h */
/* loaded from: classes4.dex */
public class C6038h extends AbstractC6035f {

    /* renamed from: c */
    public ByteBuffer f17844c;

    /* renamed from: d */
    private final AbstractC6036g<?, C6038h, ?> f17845d;

    public C6038h(AbstractC6036g<?, C6038h, ?> gVar) {
        this.f17845d = gVar;
    }

    /* renamed from: a */
    public ByteBuffer m50747a(long j, int i) {
        this.f17828a = j;
        ByteBuffer byteBuffer = this.f17844c;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f17844c = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        }
        this.f17844c.position(0);
        this.f17844c.limit(i);
        return this.f17844c;
    }

    @Override // com.google.android.exoplayer2.p194c.AbstractC6027a
    /* renamed from: a */
    public void mo48456a() {
        super.mo48456a();
        ByteBuffer byteBuffer = this.f17844c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // com.google.android.exoplayer2.p194c.AbstractC6035f
    /* renamed from: e */
    public void mo48450e() {
        this.f17845d.mo48636a((AbstractC6036g<?, C6038h, ?>) this);
    }
}
