package com.bumptech.glide.load.p280q.p282e;

import com.bumptech.glide.load.data.AbstractC3505e;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.q.e.a */
/* loaded from: classes.dex */
public class C3816a implements AbstractC3505e<ByteBuffer> {

    /* renamed from: a */
    private final ByteBuffer f14634a;

    /* renamed from: com.bumptech.glide.load.q.e.a$a */
    /* loaded from: classes.dex */
    public static class C3817a implements AbstractC3505e.AbstractC3506a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.AbstractC3505e.AbstractC3506a
        /* renamed from: a */
        public Class<ByteBuffer> mo13419a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3505e.AbstractC3506a
        /* renamed from: c */
        public AbstractC3505e<ByteBuffer> mo13418b(ByteBuffer byteBuffer) {
            return new C3816a(byteBuffer);
        }
    }

    public C3816a(ByteBuffer byteBuffer) {
        this.f14634a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3505e
    /* renamed from: b */
    public void mo13421b() {
    }

    @Override // com.bumptech.glide.load.data.AbstractC3505e
    /* renamed from: c */
    public ByteBuffer mo13422a() {
        this.f14634a.position(0);
        return this.f14634a;
    }
}
