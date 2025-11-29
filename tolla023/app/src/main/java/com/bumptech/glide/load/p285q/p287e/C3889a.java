package com.bumptech.glide.load.p285q.p287e;

import com.bumptech.glide.load.data.AbstractC3578e;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.q.e.a */
/* loaded from: classes.dex */
public class C3889a implements AbstractC3578e<ByteBuffer> {

    /* renamed from: a */
    private final ByteBuffer f14807a;

    /* renamed from: com.bumptech.glide.load.q.e.a$a */
    /* loaded from: classes.dex */
    public static class C3890a implements AbstractC3578e.AbstractC3579a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.AbstractC3578e.AbstractC3579a
        /* renamed from: a */
        public Class<ByteBuffer> mo14330a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3578e.AbstractC3579a
        /* renamed from: c */
        public AbstractC3578e<ByteBuffer> mo14329b(ByteBuffer byteBuffer) {
            return new C3889a(byteBuffer);
        }
    }

    public C3889a(ByteBuffer byteBuffer) {
        this.f14807a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3578e
    /* renamed from: b */
    public void mo14332b() {
    }

    @Override // com.bumptech.glide.load.data.AbstractC3578e
    /* renamed from: c */
    public ByteBuffer mo14333a() {
        this.f14807a.position(0);
        return this.f14807a;
    }
}
