package com.google.android.exoplayer2.decoder;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class DecoderInputBuffer extends Buffer {

    /* renamed from: a */
    public static final int f15691a = 0;

    /* renamed from: b */
    public static final int f15692b = 1;

    /* renamed from: c */
    public static final int f15693c = 2;

    /* renamed from: d */
    public final CryptoInfo f15694d = new CryptoInfo();

    /* renamed from: e */
    public ByteBuffer f15695e;

    /* renamed from: f */
    public long f15696f;

    /* renamed from: g */
    private final int f15697g;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BufferReplacementMode {
    }

    /* renamed from: e */
    public static DecoderInputBuffer m26002e() {
        return new DecoderInputBuffer(0);
    }

    public DecoderInputBuffer(int i) {
        this.f15697g = i;
    }

    /* renamed from: e */
    public void m26001e(int i) throws IllegalStateException {
        ByteBuffer byteBuffer = this.f15695e;
        if (byteBuffer == null) {
            this.f15695e = m25999f(i);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = this.f15695e.position();
        int i2 = i + position;
        if (capacity < i2) {
            ByteBuffer f = m25999f(i2);
            if (position > 0) {
                this.f15695e.position(0);
                this.f15695e.limit(position);
                f.put(this.f15695e);
            }
            this.f15695e = f;
        }
    }

    /* renamed from: f */
    public final boolean m26000f() {
        return this.f15695e == null && this.f15697g == 0;
    }

    /* renamed from: g */
    public final boolean m25998g() {
        return m25992d(1073741824);
    }

    /* renamed from: h */
    public final void m25997h() {
        this.f15695e.flip();
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: a */
    public void mo23761a() {
        super.mo23761a();
        ByteBuffer byteBuffer = this.f15695e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    /* renamed from: f */
    private ByteBuffer m25999f(int i) {
        int i2 = this.f15697g;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f15695e;
        int capacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        throw new IllegalStateException("Buffer too small (" + capacity + " < " + i + ")");
    }
}
