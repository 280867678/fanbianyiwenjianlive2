package com.google.android.exoplayer2.mediacodec;

import androidx.annotation.IntRange;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class BatchBuffer extends DecoderInputBuffer {

    /* renamed from: i */
    public long f16079i;

    /* renamed from: j */
    public int f16080j;

    /* renamed from: k */
    public int f16081k = 32;

    public BatchBuffer() {
        super(2);
    }

    /* renamed from: a */
    public boolean m28670a(DecoderInputBuffer decoderInputBuffer) {
        Assertions.m25714a(!decoderInputBuffer.m29579i());
        Assertions.m25714a(!decoderInputBuffer.m29597d());
        Assertions.m25714a(!decoderInputBuffer.m29593f());
        if (!m28669b(decoderInputBuffer)) {
            return false;
        }
        int i = this.f16080j;
        this.f16080j = i + 1;
        if (i == 0) {
            this.f14853e = decoderInputBuffer.f14853e;
            if (decoderInputBuffer.m29592g()) {
                m29594e(1);
            }
        }
        if (decoderInputBuffer.m29595e()) {
            m29594e(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f14851c;
        if (byteBuffer != null) {
            m29582g(byteBuffer.remaining());
            this.f14851c.put(byteBuffer);
        }
        this.f16079i = decoderInputBuffer.f14853e;
        return true;
    }

    /* renamed from: b */
    public final boolean m28669b(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!m28664r()) {
            return true;
        }
        if (this.f16080j >= this.f16081k || decoderInputBuffer.m29595e() != m29595e()) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f14851c;
        return byteBuffer2 == null || (byteBuffer = this.f14851c) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    @Override // com.google.android.exoplayer2.decoder.DecoderInputBuffer, com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: c */
    public void mo26949c() {
        super.mo26949c();
        this.f16080j = 0;
    }

    /* renamed from: i */
    public void m28668i(@IntRange(from = 1) int i) {
        Assertions.m25714a(i > 0);
        this.f16081k = i;
    }

    /* renamed from: k */
    public long m28667k() {
        return this.f14853e;
    }

    /* renamed from: p */
    public long m28666p() {
        return this.f16079i;
    }

    /* renamed from: q */
    public int m28665q() {
        return this.f16080j;
    }

    /* renamed from: r */
    public boolean m28664r() {
        return this.f16080j > 0;
    }
}
