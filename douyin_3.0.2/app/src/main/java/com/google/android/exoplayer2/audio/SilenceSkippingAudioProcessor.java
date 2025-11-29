package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.l */
/* loaded from: classes.dex */
public final class SilenceSkippingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    private static final long f13538b = 150000;

    /* renamed from: c */
    private static final long f13539c = 20000;

    /* renamed from: d */
    private static final short f13540d = 1024;

    /* renamed from: e */
    private static final byte f13541e = 4;

    /* renamed from: f */
    private static final int f13542f = 0;

    /* renamed from: g */
    private static final int f13543g = 1;

    /* renamed from: h */
    private static final int f13544h = 2;

    /* renamed from: k */
    private int f13547k;

    /* renamed from: l */
    private boolean f13548l;

    /* renamed from: o */
    private boolean f13551o;

    /* renamed from: r */
    private int f13554r;

    /* renamed from: s */
    private int f13555s;

    /* renamed from: t */
    private int f13556t;

    /* renamed from: u */
    private boolean f13557u;

    /* renamed from: v */
    private long f13558v;

    /* renamed from: m */
    private ByteBuffer f13549m = f13323a;

    /* renamed from: n */
    private ByteBuffer f13550n = f13323a;

    /* renamed from: i */
    private int f13545i = -1;

    /* renamed from: j */
    private int f13546j = -1;

    /* renamed from: p */
    private byte[] f13552p = new byte[0];

    /* renamed from: q */
    private byte[] f13553q = new byte[0];

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo23424c() {
        return 2;
    }

    /* renamed from: a */
    public void m23486a(boolean z) {
        this.f13548l = z;
        mo23419h();
    }

    /* renamed from: j */
    public long m23478j() {
        return this.f13558v;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23427a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f13546j == i && this.f13545i == i2) {
            return false;
        } else {
            this.f13546j = i;
            this.f13545i = i2;
            this.f13547k = i2 * 2;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23429a() {
        return this.f13546j != -1 && this.f13548l;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo23425b() {
        return this.f13545i;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo23423d() {
        return this.f13546j;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo23426a(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !this.f13550n.hasRemaining()) {
            switch (this.f13554r) {
                case 0:
                    m23484b(byteBuffer);
                    break;
                case 1:
                    m23483c(byteBuffer);
                    break;
                case 2:
                    m23482d(byteBuffer);
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo23422e() {
        this.f13551o = true;
        int i = this.f13555s;
        if (i > 0) {
            m23485a(this.f13552p, i);
        }
        if (!this.f13557u) {
            this.f13558v += this.f13556t / this.f13547k;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo23421f() {
        ByteBuffer byteBuffer = this.f13550n;
        this.f13550n = f13323a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo23420g() {
        return this.f13551o && this.f13550n == f13323a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo23419h() {
        if (mo23429a()) {
            int a = m23488a(f13538b) * this.f13547k;
            if (this.f13552p.length != a) {
                this.f13552p = new byte[a];
            }
            this.f13556t = m23488a(f13539c) * this.f13547k;
            int length = this.f13553q.length;
            int i = this.f13556t;
            if (length != i) {
                this.f13553q = new byte[i];
            }
        }
        this.f13554r = 0;
        this.f13550n = f13323a;
        this.f13551o = false;
        this.f13558v = 0L;
        this.f13555s = 0;
        this.f13557u = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo23418i() {
        this.f13548l = false;
        mo23419h();
        this.f13549m = f13323a;
        this.f13545i = -1;
        this.f13546j = -1;
        this.f13556t = 0;
        this.f13552p = new byte[0];
        this.f13553q = new byte[0];
    }

    /* renamed from: b */
    private void m23484b(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f13552p.length));
        int g = m23479g(byteBuffer);
        if (g == byteBuffer.position()) {
            this.f13554r = 1;
        } else {
            byteBuffer.limit(g);
            m23481e(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: c */
    private void m23483c(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int f = m23480f(byteBuffer);
        int position = f - byteBuffer.position();
        byte[] bArr = this.f13552p;
        int length = bArr.length;
        int i = this.f13555s;
        int i2 = length - i;
        if (f >= limit || position >= i2) {
            int min = Math.min(position, i2);
            byteBuffer.limit(byteBuffer.position() + min);
            byteBuffer.get(this.f13552p, this.f13555s, min);
            this.f13555s += min;
            int i3 = this.f13555s;
            byte[] bArr2 = this.f13552p;
            if (i3 == bArr2.length) {
                if (this.f13557u) {
                    m23485a(bArr2, this.f13556t);
                    this.f13558v += (this.f13555s - (this.f13556t * 2)) / this.f13547k;
                } else {
                    this.f13558v += (i3 - this.f13556t) / this.f13547k;
                }
                m23487a(byteBuffer, this.f13552p, this.f13555s);
                this.f13555s = 0;
                this.f13554r = 2;
            }
            byteBuffer.limit(limit);
            return;
        }
        m23485a(bArr, i);
        this.f13555s = 0;
        this.f13554r = 0;
    }

    /* renamed from: d */
    private void m23482d(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int f = m23480f(byteBuffer);
        byteBuffer.limit(f);
        this.f13558v += byteBuffer.remaining() / this.f13547k;
        m23487a(byteBuffer, this.f13553q, this.f13556t);
        if (f < limit) {
            m23485a(this.f13553q, this.f13556t);
            this.f13554r = 0;
            byteBuffer.limit(limit);
        }
    }

    /* renamed from: a */
    private void m23485a(byte[] bArr, int i) {
        m23489a(i);
        this.f13549m.put(bArr, 0, i);
        this.f13549m.flip();
        this.f13550n = this.f13549m;
    }

    /* renamed from: e */
    private void m23481e(ByteBuffer byteBuffer) {
        m23489a(byteBuffer.remaining());
        this.f13549m.put(byteBuffer);
        this.f13549m.flip();
        this.f13550n = this.f13549m;
    }

    /* renamed from: a */
    private void m23489a(int i) {
        if (this.f13549m.capacity() < i) {
            this.f13549m = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f13549m.clear();
        }
        if (i > 0) {
            this.f13557u = true;
        }
    }

    /* renamed from: a */
    private void m23487a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.f13556t);
        int i2 = this.f13556t - min;
        System.arraycopy(bArr, i - i2, this.f13553q, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f13553q, i2, min);
    }

    /* renamed from: a */
    private int m23488a(long j) {
        return (int) ((j * this.f13546j) / 1000000);
    }

    /* renamed from: f */
    private int m23480f(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position() + 1; position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.get(position)) > 4) {
                int i = this.f13547k;
                return i * (position / i);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: g */
    private int m23479g(ByteBuffer byteBuffer) {
        for (int limit = byteBuffer.limit() - 1; limit >= byteBuffer.position(); limit -= 2) {
            if (Math.abs((int) byteBuffer.get(limit)) > 4) {
                int i = this.f13547k;
                return ((limit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }
}
