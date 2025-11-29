package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class SilenceSkippingAudioProcessor extends BaseAudioProcessor {

    /* renamed from: h */
    public final long f14759h;

    /* renamed from: i */
    public final long f14760i;

    /* renamed from: j */
    public final short f14761j;

    /* renamed from: k */
    public int f14762k;

    /* renamed from: l */
    public boolean f14763l;

    /* renamed from: m */
    public byte[] f14764m;

    /* renamed from: n */
    public byte[] f14765n;

    /* renamed from: o */
    public int f14766o;

    /* renamed from: p */
    public int f14767p;

    /* renamed from: q */
    public int f14768q;

    /* renamed from: r */
    public boolean f14769r;

    /* renamed from: s */
    public long f14770s;

    public SilenceSkippingAudioProcessor() {
        this(150000L, 20000L, (short) 1024);
    }

    /* renamed from: a */
    public void m29661a(boolean z) {
        this.f14763l = z;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: b */
    public AudioProcessor.AudioFormat mo29613b(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f14565d == 2) {
            return this.f14763l ? audioFormat : AudioProcessor.AudioFormat.f14562a;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    /* renamed from: c */
    public final int m29658c(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position(); position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.getShort(position)) > this.f14761j) {
                int i = this.f14762k;
                return i * (position / i);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: d */
    public final void m29657d(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        m29823a(remaining).put(byteBuffer).flip();
        if (remaining > 0) {
            this.f14769r = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: e */
    public void mo29611e() {
        if (this.f14763l) {
            this.f14762k = this.f14623a.f14566e;
            int a = m29663a(this.f14759h) * this.f14762k;
            if (this.f14764m.length != a) {
                this.f14764m = new byte[a];
            }
            this.f14768q = m29663a(this.f14760i) * this.f14762k;
            int length = this.f14765n.length;
            int i = this.f14768q;
            if (length != i) {
                this.f14765n = new byte[i];
            }
        }
        this.f14766o = 0;
        this.f14770s = 0L;
        this.f14767p = 0;
        this.f14769r = false;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: f */
    public void mo29610f() {
        int i = this.f14767p;
        if (i > 0) {
            m29660a(this.f14764m, i);
        }
        if (!this.f14769r) {
            this.f14770s += this.f14768q / this.f14762k;
        }
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: g */
    public void mo29609g() {
        this.f14763l = false;
        this.f14768q = 0;
        byte[] bArr = Util.f19582f;
        this.f14764m = bArr;
        this.f14765n = bArr;
    }

    /* renamed from: h */
    public long m29653h() {
        return this.f14770s;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f14763l;
    }

    public SilenceSkippingAudioProcessor(long j, long j2, short s) {
        Assertions.m25714a(j2 <= j);
        this.f14759h = j;
        this.f14760i = j2;
        this.f14761j = s;
        byte[] bArr = Util.f19582f;
        this.f14764m = bArr;
        this.f14765n = bArr;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo29614a(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m29822d()) {
            int i = this.f14766o;
            if (i == 0) {
                m29655f(byteBuffer);
            } else if (i == 1) {
                m29656e(byteBuffer);
            } else if (i == 2) {
                m29654g(byteBuffer);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: b */
    public final int m29659b(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        while (true) {
            limit -= 2;
            if (limit < byteBuffer.position()) {
                return byteBuffer.position();
            }
            if (Math.abs((int) byteBuffer.getShort(limit)) > this.f14761j) {
                int i = this.f14762k;
                return ((limit / i) * i) + i;
            }
        }
    }

    /* renamed from: f */
    public final void m29655f(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f14764m.length));
        int b = m29659b(byteBuffer);
        if (b == byteBuffer.position()) {
            this.f14766o = 1;
        } else {
            byteBuffer.limit(b);
            m29657d(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: g */
    public final void m29654g(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int c = m29658c(byteBuffer);
        byteBuffer.limit(c);
        this.f14770s += byteBuffer.remaining() / this.f14762k;
        m29662a(byteBuffer, this.f14765n, this.f14768q);
        if (c < limit) {
            m29660a(this.f14765n, this.f14768q);
            this.f14766o = 0;
            byteBuffer.limit(limit);
        }
    }

    /* renamed from: a */
    public final void m29660a(byte[] bArr, int i) {
        m29823a(i).put(bArr, 0, i).flip();
        if (i > 0) {
            this.f14769r = true;
        }
    }

    /* renamed from: a */
    public final void m29662a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.f14768q);
        int i2 = this.f14768q - min;
        System.arraycopy(bArr, i - i2, this.f14765n, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f14765n, i2, min);
    }

    /* renamed from: e */
    public final void m29656e(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int c = m29658c(byteBuffer);
        int position = c - byteBuffer.position();
        byte[] bArr = this.f14764m;
        int length = bArr.length;
        int i = this.f14767p;
        int i2 = length - i;
        if (c >= limit || position >= i2) {
            int min = Math.min(position, i2);
            byteBuffer.limit(byteBuffer.position() + min);
            byteBuffer.get(this.f14764m, this.f14767p, min);
            this.f14767p += min;
            int i3 = this.f14767p;
            byte[] bArr2 = this.f14764m;
            if (i3 == bArr2.length) {
                if (this.f14769r) {
                    m29660a(bArr2, this.f14768q);
                    this.f14770s += (this.f14767p - (this.f14768q * 2)) / this.f14762k;
                } else {
                    this.f14770s += (i3 - this.f14768q) / this.f14762k;
                }
                m29662a(byteBuffer, this.f14764m, this.f14767p);
                this.f14767p = 0;
                this.f14766o = 2;
            }
            byteBuffer.limit(limit);
            return;
        }
        m29660a(bArr, i);
        this.f14767p = 0;
        this.f14766o = 0;
    }

    /* renamed from: a */
    public final int m29663a(long j) {
        return (int) ((j * this.f14623a.f14563b) / 1000000);
    }
}
