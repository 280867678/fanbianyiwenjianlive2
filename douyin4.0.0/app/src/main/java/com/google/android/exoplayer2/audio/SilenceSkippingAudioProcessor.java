package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.l */
/* loaded from: classes.dex */
public final class SilenceSkippingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    private static final long f15564b = 150000;

    /* renamed from: c */
    private static final long f15565c = 20000;

    /* renamed from: d */
    private static final short f15566d = 1024;

    /* renamed from: e */
    private static final byte f15567e = 4;

    /* renamed from: f */
    private static final int f15568f = 0;

    /* renamed from: g */
    private static final int f15569g = 1;

    /* renamed from: h */
    private static final int f15570h = 2;

    /* renamed from: k */
    private int f15573k;

    /* renamed from: l */
    private boolean f15574l;

    /* renamed from: o */
    private boolean f15577o;

    /* renamed from: r */
    private int f15580r;

    /* renamed from: s */
    private int f15581s;

    /* renamed from: t */
    private int f15582t;

    /* renamed from: u */
    private boolean f15583u;

    /* renamed from: v */
    private long f15584v;

    /* renamed from: m */
    private ByteBuffer f15575m = f15349a;

    /* renamed from: n */
    private ByteBuffer f15576n = f15349a;

    /* renamed from: i */
    private int f15571i = -1;

    /* renamed from: j */
    private int f15572j = -1;

    /* renamed from: p */
    private byte[] f15578p = new byte[0];

    /* renamed from: q */
    private byte[] f15579q = new byte[0];

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo26009c() {
        return 2;
    }

    /* renamed from: a */
    public void m26071a(boolean z) {
        this.f15574l = z;
        mo26004h();
    }

    /* renamed from: j */
    public long m26063j() {
        return this.f15584v;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26012a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f15572j == i && this.f15571i == i2) {
            return false;
        } else {
            this.f15572j = i;
            this.f15571i = i2;
            this.f15573k = i2 * 2;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26014a() {
        return this.f15572j != -1 && this.f15574l;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo26010b() {
        return this.f15571i;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo26008d() {
        return this.f15572j;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo26011a(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !this.f15576n.hasRemaining()) {
            switch (this.f15580r) {
                case 0:
                    m26069b(byteBuffer);
                    break;
                case 1:
                    m26068c(byteBuffer);
                    break;
                case 2:
                    m26067d(byteBuffer);
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo26007e() {
        this.f15577o = true;
        int i = this.f15581s;
        if (i > 0) {
            m26070a(this.f15578p, i);
        }
        if (!this.f15583u) {
            this.f15584v += this.f15582t / this.f15573k;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo26006f() {
        ByteBuffer byteBuffer = this.f15576n;
        this.f15576n = f15349a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo26005g() {
        return this.f15577o && this.f15576n == f15349a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo26004h() {
        if (mo26014a()) {
            int a = m26073a(f15564b) * this.f15573k;
            if (this.f15578p.length != a) {
                this.f15578p = new byte[a];
            }
            this.f15582t = m26073a(f15565c) * this.f15573k;
            int length = this.f15579q.length;
            int i = this.f15582t;
            if (length != i) {
                this.f15579q = new byte[i];
            }
        }
        this.f15580r = 0;
        this.f15576n = f15349a;
        this.f15577o = false;
        this.f15584v = 0L;
        this.f15581s = 0;
        this.f15583u = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo26003i() {
        this.f15574l = false;
        mo26004h();
        this.f15575m = f15349a;
        this.f15571i = -1;
        this.f15572j = -1;
        this.f15582t = 0;
        this.f15578p = new byte[0];
        this.f15579q = new byte[0];
    }

    /* renamed from: b */
    private void m26069b(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f15578p.length));
        int g = m26064g(byteBuffer);
        if (g == byteBuffer.position()) {
            this.f15580r = 1;
        } else {
            byteBuffer.limit(g);
            m26066e(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: c */
    private void m26068c(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int f = m26065f(byteBuffer);
        int position = f - byteBuffer.position();
        byte[] bArr = this.f15578p;
        int length = bArr.length;
        int i = this.f15581s;
        int i2 = length - i;
        if (f >= limit || position >= i2) {
            int min = Math.min(position, i2);
            byteBuffer.limit(byteBuffer.position() + min);
            byteBuffer.get(this.f15578p, this.f15581s, min);
            this.f15581s += min;
            int i3 = this.f15581s;
            byte[] bArr2 = this.f15578p;
            if (i3 == bArr2.length) {
                if (this.f15583u) {
                    m26070a(bArr2, this.f15582t);
                    this.f15584v += (this.f15581s - (this.f15582t * 2)) / this.f15573k;
                } else {
                    this.f15584v += (i3 - this.f15582t) / this.f15573k;
                }
                m26072a(byteBuffer, this.f15578p, this.f15581s);
                this.f15581s = 0;
                this.f15580r = 2;
            }
            byteBuffer.limit(limit);
            return;
        }
        m26070a(bArr, i);
        this.f15581s = 0;
        this.f15580r = 0;
    }

    /* renamed from: d */
    private void m26067d(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int f = m26065f(byteBuffer);
        byteBuffer.limit(f);
        this.f15584v += byteBuffer.remaining() / this.f15573k;
        m26072a(byteBuffer, this.f15579q, this.f15582t);
        if (f < limit) {
            m26070a(this.f15579q, this.f15582t);
            this.f15580r = 0;
            byteBuffer.limit(limit);
        }
    }

    /* renamed from: a */
    private void m26070a(byte[] bArr, int i) {
        m26074a(i);
        this.f15575m.put(bArr, 0, i);
        this.f15575m.flip();
        this.f15576n = this.f15575m;
    }

    /* renamed from: e */
    private void m26066e(ByteBuffer byteBuffer) {
        m26074a(byteBuffer.remaining());
        this.f15575m.put(byteBuffer);
        this.f15575m.flip();
        this.f15576n = this.f15575m;
    }

    /* renamed from: a */
    private void m26074a(int i) {
        if (this.f15575m.capacity() < i) {
            this.f15575m = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f15575m.clear();
        }
        if (i > 0) {
            this.f15583u = true;
        }
    }

    /* renamed from: a */
    private void m26072a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.f15582t);
        int i2 = this.f15582t - min;
        System.arraycopy(bArr, i - i2, this.f15579q, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f15579q, i2, min);
    }

    /* renamed from: a */
    private int m26073a(long j) {
        return (int) ((j * this.f15572j) / 1000000);
    }

    /* renamed from: f */
    private int m26065f(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position() + 1; position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.get(position)) > 4) {
                int i = this.f15573k;
                return i * (position / i);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: g */
    private int m26064g(ByteBuffer byteBuffer) {
        for (int limit = byteBuffer.limit() - 1; limit >= byteBuffer.position(); limit -= 2) {
            if (Math.abs((int) byteBuffer.get(limit)) > 4) {
                int i = this.f15573k;
                return ((limit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }
}
