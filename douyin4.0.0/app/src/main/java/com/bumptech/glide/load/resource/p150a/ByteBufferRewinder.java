package com.bumptech.glide.load.resource.p150a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.p142a.DataRewinder;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.resource.a.a */
/* loaded from: classes.dex */
public class ByteBufferRewinder implements DataRewinder<ByteBuffer> {

    /* renamed from: a */
    private final ByteBuffer f13833a;

    @Override // com.bumptech.glide.load.p142a.DataRewinder
    /* renamed from: b */
    public void mo27917b() {
    }

    public ByteBufferRewinder(ByteBuffer byteBuffer) {
        this.f13833a = byteBuffer;
    }

    @NonNull
    /* renamed from: c */
    public ByteBuffer mo27918a() {
        this.f13833a.position(0);
        return this.f13833a;
    }

    /* compiled from: ByteBufferRewinder.java */
    /* renamed from: com.bumptech.glide.load.resource.a.a$a */
    /* loaded from: classes.dex */
    public static class C2203a implements DataRewinder.AbstractC2045a<ByteBuffer> {
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DataRewinder<ByteBuffer> mo27914a(ByteBuffer byteBuffer) {
            return new ByteBufferRewinder(byteBuffer);
        }

        @Override // com.bumptech.glide.load.p142a.DataRewinder.AbstractC2045a
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo27915a() {
            return ByteBuffer.class;
        }
    }
}
