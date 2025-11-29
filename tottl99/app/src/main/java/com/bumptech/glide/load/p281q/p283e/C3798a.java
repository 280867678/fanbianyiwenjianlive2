package com.bumptech.glide.load.p281q.p283e;

import com.bumptech.glide.load.data.AbstractC3487e;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.q.e.a */
/* loaded from: classes.dex */
public class C3798a implements AbstractC3487e<ByteBuffer> {

    /* renamed from: a */
    private final ByteBuffer f14628a;

    /* renamed from: com.bumptech.glide.load.q.e.a$a */
    /* loaded from: classes.dex */
    public static class C3799a implements AbstractC3487e.AbstractC3488a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.AbstractC3487e.AbstractC3488a
        /* renamed from: a */
        public Class<ByteBuffer> mo12946a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3487e.AbstractC3488a
        /* renamed from: c */
        public AbstractC3487e<ByteBuffer> mo12947b(ByteBuffer byteBuffer) {
            return new C3798a(byteBuffer);
        }
    }

    public C3798a(ByteBuffer byteBuffer) {
        this.f14628a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3487e
    /* renamed from: b */
    public void mo12943b() {
    }

    @Override // com.bumptech.glide.load.data.AbstractC3487e
    /* renamed from: c */
    public ByteBuffer mo12942a() {
        this.f14628a.position(0);
        return this.f14628a;
    }
}
