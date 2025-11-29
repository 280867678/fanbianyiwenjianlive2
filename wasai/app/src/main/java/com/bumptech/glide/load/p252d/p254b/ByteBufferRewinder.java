package com.bumptech.glide.load.p252d.p254b;

import com.bumptech.glide.load.p243a.DataRewinder;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.d.b.a */
/* loaded from: classes.dex */
public class ByteBufferRewinder implements DataRewinder<ByteBuffer> {

    /* renamed from: a */
    private final ByteBuffer f14274a;

    @Override // com.bumptech.glide.load.p243a.DataRewinder
    /* renamed from: b */
    public void mo10587b() {
    }

    public ByteBufferRewinder(ByteBuffer byteBuffer) {
        this.f14274a = byteBuffer;
    }

    /* renamed from: c */
    public ByteBuffer mo10588a() {
        this.f14274a.position(0);
        return this.f14274a;
    }

    /* compiled from: ByteBufferRewinder.java */
    /* renamed from: com.bumptech.glide.load.d.b.a$a */
    /* loaded from: classes.dex */
    public static class C2891a implements DataRewinder.AbstractC2740a<ByteBuffer> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DataRewinder<ByteBuffer> mo10584a(ByteBuffer byteBuffer) {
            return new ByteBufferRewinder(byteBuffer);
        }

        @Override // com.bumptech.glide.load.p243a.DataRewinder.AbstractC2740a
        /* renamed from: a */
        public Class<ByteBuffer> mo10585a() {
            return ByteBuffer.class;
        }
    }
}
