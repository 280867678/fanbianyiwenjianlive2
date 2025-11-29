package com.bumptech.glide.load.resource.p143a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.p135a.DataRewinder;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.resource.a.a */
/* loaded from: classes.dex */
public class ByteBufferRewinder implements DataRewinder<ByteBuffer> {

    /* renamed from: a */
    private final ByteBuffer f12089a;

    @Override // com.bumptech.glide.load.p135a.DataRewinder
    /* renamed from: b */
    public void mo24784b() {
    }

    public ByteBufferRewinder(ByteBuffer byteBuffer) {
        this.f12089a = byteBuffer;
    }

    @NonNull
    /* renamed from: c */
    public ByteBuffer mo24785a() {
        this.f12089a.position(0);
        return this.f12089a;
    }

    /* compiled from: ByteBufferRewinder.java */
    /* renamed from: com.bumptech.glide.load.resource.a.a$a */
    /* loaded from: classes.dex */
    public static class C1918a implements DataRewinder.AbstractC1761a<ByteBuffer> {
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DataRewinder<ByteBuffer> mo24781a(ByteBuffer byteBuffer) {
            return new ByteBufferRewinder(byteBuffer);
        }

        @Override // com.bumptech.glide.load.p135a.DataRewinder.AbstractC1761a
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo24782a() {
            return ByteBuffer.class;
        }
    }
}
