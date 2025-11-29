package com.bumptech.glide.load.l.d;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.j.e;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferRewinder.java */
/* loaded from: classes.dex */
public class a implements e<ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f4026a;

    /* compiled from: ByteBufferRewinder.java */
    /* renamed from: com.bumptech.glide.load.l.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0155a implements e.a<ByteBuffer> {
        @NonNull
        public e<ByteBuffer> a(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }

        @Override // com.bumptech.glide.load.j.e.a
        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f4026a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.j.e
    public void b() {
    }

    @Override // com.bumptech.glide.load.j.e
    @NonNull
    public ByteBuffer a() {
        this.f4026a.position(0);
        return this.f4026a;
    }
}
