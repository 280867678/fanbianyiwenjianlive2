package com.google.android.exoplayer2.decoder;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class DecoderInputBuffer extends Buffer {

    /* renamed from: a */
    public static final int f13665a = 0;

    /* renamed from: b */
    public static final int f13666b = 1;

    /* renamed from: c */
    public static final int f13667c = 2;

    /* renamed from: d */
    public final CryptoInfo f13668d = new CryptoInfo();

    /* renamed from: e */
    public ByteBuffer f13669e;

    /* renamed from: f */
    public long f13670f;

    /* renamed from: g */
    private final int f13671g;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BufferReplacementMode {
    }

    /* renamed from: e */
    public static DecoderInputBuffer m23417e() {
        return new DecoderInputBuffer(0);
    }

    public DecoderInputBuffer(int i) {
        this.f13671g = i;
    }

    /* renamed from: e */
    public void m23416e(int i) throws IllegalStateException {
        ByteBuffer byteBuffer = this.f13669e;
        if (byteBuffer == null) {
            this.f13669e = m23414f(i);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = this.f13669e.position();
        int i2 = i + position;
        if (capacity < i2) {
            ByteBuffer f = m23414f(i2);
            if (position > 0) {
                this.f13669e.position(0);
                this.f13669e.limit(position);
                f.put(this.f13669e);
            }
            this.f13669e = f;
        }
    }

    /* renamed from: f */
    public final boolean m23415f() {
        return this.f13669e == null && this.f13671g == 0;
    }

    /* renamed from: g */
    public final boolean m23413g() {
        return m23406d(1073741824);
    }

    /* renamed from: h */
    public final void m23412h() {
        this.f13669e.flip();
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: a */
    public void mo21176a() {
        super.mo21176a();
        ByteBuffer byteBuffer = this.f13669e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    /* renamed from: f */
    private ByteBuffer m23414f(int i) {
        int i2 = this.f13671g;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f13669e;
        int capacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        throw new IllegalStateException("Buffer too small (" + capacity + " < " + i + ")");
    }
}
