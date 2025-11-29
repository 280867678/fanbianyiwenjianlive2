package p067e.p170j.p171a.p172a.p174i0;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.i0.u */
/* loaded from: classes.dex */
public final class SilenceSkippingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    public int f13579b = -1;

    /* renamed from: c */
    public int f13580c = -1;

    /* renamed from: d */
    public int f13581d;

    /* renamed from: e */
    public boolean f13582e;

    /* renamed from: f */
    public ByteBuffer f13583f;

    /* renamed from: g */
    public ByteBuffer f13584g;

    /* renamed from: h */
    public boolean f13585h;

    /* renamed from: i */
    public byte[] f13586i;

    /* renamed from: j */
    public byte[] f13587j;

    /* renamed from: k */
    public int f13588k;

    /* renamed from: l */
    public int f13589l;

    /* renamed from: m */
    public int f13590m;

    /* renamed from: n */
    public boolean f13591n;

    /* renamed from: o */
    public long f13592o;

    public SilenceSkippingAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.f3269a;
        this.f13583f = byteBuffer;
        this.f13584g = byteBuffer;
        byte[] bArr = C4643i0.f16428f;
        this.f13586i = bArr;
        this.f13587j = bArr;
    }

    /* renamed from: a */
    public void m8570a(boolean z) {
        this.f13582e = z;
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public ByteBuffer mo8532b() {
        ByteBuffer byteBuffer = this.f13584g;
        this.f13584g = AudioProcessor.f3269a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo8531c() {
        return this.f13579b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo8530d() {
        return this.f13580c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public int mo8529e() {
        return 2;
    }

    /* renamed from: e */
    public final void m8565e(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int c = m8567c(byteBuffer);
        int position = c - byteBuffer.position();
        byte[] bArr = this.f13586i;
        int length = bArr.length;
        int i = this.f13589l;
        int i2 = length - i;
        if (c >= limit || position >= i2) {
            int min = Math.min(position, i2);
            byteBuffer.limit(byteBuffer.position() + min);
            byteBuffer.get(this.f13586i, this.f13589l, min);
            this.f13589l += min;
            int i3 = this.f13589l;
            byte[] bArr2 = this.f13586i;
            if (i3 == bArr2.length) {
                if (this.f13591n) {
                    m8569a(bArr2, this.f13590m);
                    this.f13592o += (this.f13589l - (this.f13590m * 2)) / this.f13581d;
                } else {
                    this.f13592o += (i3 - this.f13590m) / this.f13581d;
                }
                m8571a(byteBuffer, this.f13586i, this.f13589l);
                this.f13589l = 0;
                this.f13588k = 2;
            }
            byteBuffer.limit(limit);
            return;
        }
        m8569a(bArr, i);
        this.f13589l = 0;
        this.f13588k = 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public void mo8528f() {
        this.f13585h = true;
        int i = this.f13589l;
        if (i > 0) {
            m8569a(this.f13586i, i);
        }
        if (!this.f13591n) {
            this.f13592o += this.f13590m / this.f13581d;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            int a = m8572a(150000L) * this.f13581d;
            if (this.f13586i.length != a) {
                this.f13586i = new byte[a];
            }
            this.f13590m = m8572a(20000L) * this.f13581d;
            int length = this.f13587j.length;
            int i = this.f13590m;
            if (length != i) {
                this.f13587j = new byte[i];
            }
        }
        this.f13588k = 0;
        this.f13584g = AudioProcessor.f3269a;
        this.f13585h = false;
        this.f13592o = 0L;
        this.f13589l = 0;
        this.f13591n = false;
    }

    /* renamed from: g */
    public long m8563g() {
        return this.f13592o;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f13580c != -1 && this.f13582e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.f13582e = false;
        flush();
        this.f13583f = AudioProcessor.f3269a;
        this.f13579b = -1;
        this.f13580c = -1;
        this.f13590m = 0;
        byte[] bArr = C4643i0.f16428f;
        this.f13586i = bArr;
        this.f13587j = bArr;
    }

    /* renamed from: c */
    public final int m8567c(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position() + 1; position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.get(position)) > 4) {
                int i = this.f13581d;
                return i * (position / i);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: d */
    public final void m8566d(ByteBuffer byteBuffer) {
        m8573a(byteBuffer.remaining());
        this.f13583f.put(byteBuffer);
        this.f13583f.flip();
        this.f13584g = this.f13583f;
    }

    /* renamed from: g */
    public final void m8562g(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int c = m8567c(byteBuffer);
        byteBuffer.limit(c);
        this.f13592o += byteBuffer.remaining() / this.f13581d;
        m8571a(byteBuffer, this.f13587j, this.f13590m);
        if (c < limit) {
            m8569a(this.f13587j, this.f13590m);
            this.f13588k = 0;
            byteBuffer.limit(limit);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8534a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f13580c == i && this.f13579b == i2) {
            return false;
        } else {
            this.f13580c = i;
            this.f13579b = i2;
            this.f13581d = i2 * 2;
            return true;
        }
    }

    /* renamed from: b */
    public final int m8568b(ByteBuffer byteBuffer) {
        for (int limit = byteBuffer.limit() - 1; limit >= byteBuffer.position(); limit -= 2) {
            if (Math.abs((int) byteBuffer.get(limit)) > 4) {
                int i = this.f13581d;
                return ((limit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }

    /* renamed from: f */
    public final void m8564f(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f13586i.length));
        int b = m8568b(byteBuffer);
        if (b == byteBuffer.position()) {
            this.f13588k = 1;
        } else {
            byteBuffer.limit(b);
            m8566d(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo8533a(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !this.f13584g.hasRemaining()) {
            int i = this.f13588k;
            if (i == 0) {
                m8564f(byteBuffer);
            } else if (i == 1) {
                m8565e(byteBuffer);
            } else if (i == 2) {
                m8562g(byteBuffer);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8536a() {
        return this.f13585h && this.f13584g == AudioProcessor.f3269a;
    }

    /* renamed from: a */
    public final void m8569a(byte[] bArr, int i) {
        m8573a(i);
        this.f13583f.put(bArr, 0, i);
        this.f13583f.flip();
        this.f13584g = this.f13583f;
    }

    /* renamed from: a */
    public final void m8573a(int i) {
        if (this.f13583f.capacity() < i) {
            this.f13583f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f13583f.clear();
        }
        if (i > 0) {
            this.f13591n = true;
        }
    }

    /* renamed from: a */
    public final void m8571a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.f13590m);
        int i2 = this.f13590m - min;
        System.arraycopy(bArr, i - i2, this.f13587j, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f13587j, i2, min);
    }

    /* renamed from: a */
    public final int m8572a(long j) {
        return (int) ((j * this.f13580c) / 1000000);
    }
}
