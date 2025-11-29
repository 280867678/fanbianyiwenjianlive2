package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.m */
/* loaded from: classes4.dex */
public final class C6001m implements AudioProcessor {

    /* renamed from: b */
    private static final long f17547b = 150000;

    /* renamed from: c */
    private static final long f17548c = 20000;

    /* renamed from: d */
    private static final short f17549d = 1024;

    /* renamed from: e */
    private static final byte f17550e = 4;

    /* renamed from: f */
    private static final int f17551f = 0;

    /* renamed from: g */
    private static final int f17552g = 1;

    /* renamed from: h */
    private static final int f17553h = 2;

    /* renamed from: k */
    private int f17556k;

    /* renamed from: l */
    private boolean f17557l;

    /* renamed from: o */
    private boolean f17560o;

    /* renamed from: r */
    private int f17563r;

    /* renamed from: s */
    private int f17564s;

    /* renamed from: t */
    private int f17565t;

    /* renamed from: u */
    private boolean f17566u;

    /* renamed from: v */
    private long f17567v;

    /* renamed from: m */
    private ByteBuffer f17558m = f17312a;

    /* renamed from: n */
    private ByteBuffer f17559n = f17312a;

    /* renamed from: i */
    private int f17554i = -1;

    /* renamed from: j */
    private int f17555j = -1;

    /* renamed from: p */
    private byte[] f17561p = new byte[0];

    /* renamed from: q */
    private byte[] f17562q = new byte[0];

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo50790c() {
        return 2;
    }

    /* renamed from: a */
    public void m50852a(boolean z) {
        this.f17557l = z;
        mo50785h();
    }

    /* renamed from: j */
    public long m50844j() {
        return this.f17567v;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50793a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f17555j == i && this.f17554i == i2) {
            return false;
        } else {
            this.f17555j = i;
            this.f17554i = i2;
            this.f17556k = i2 * 2;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50795a() {
        return this.f17555j != -1 && this.f17557l;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo50791b() {
        return this.f17554i;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo50789d() {
        return this.f17555j;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo50792a(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !this.f17559n.hasRemaining()) {
            int i = this.f17563r;
            if (i == 0) {
                m50850b(byteBuffer);
            } else if (i == 1) {
                m50849c(byteBuffer);
            } else if (i == 2) {
                m50848d(byteBuffer);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo50788e() {
        this.f17560o = true;
        int i = this.f17564s;
        if (i > 0) {
            m50851a(this.f17561p, i);
        }
        if (!this.f17566u) {
            this.f17567v += this.f17565t / this.f17556k;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo50787f() {
        ByteBuffer byteBuffer = this.f17559n;
        this.f17559n = f17312a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo50786g() {
        return this.f17560o && this.f17559n == f17312a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo50785h() {
        if (mo50795a()) {
            int a = m50854a(f17547b) * this.f17556k;
            if (this.f17561p.length != a) {
                this.f17561p = new byte[a];
            }
            this.f17565t = m50854a(f17548c) * this.f17556k;
            int length = this.f17562q.length;
            int i = this.f17565t;
            if (length != i) {
                this.f17562q = new byte[i];
            }
        }
        this.f17563r = 0;
        this.f17559n = f17312a;
        this.f17560o = false;
        this.f17567v = 0L;
        this.f17564s = 0;
        this.f17566u = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo50784i() {
        this.f17557l = false;
        mo50785h();
        this.f17558m = f17312a;
        this.f17554i = -1;
        this.f17555j = -1;
        this.f17565t = 0;
        this.f17561p = new byte[0];
        this.f17562q = new byte[0];
    }

    /* renamed from: b */
    private void m50850b(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f17561p.length));
        int g = m50845g(byteBuffer);
        if (g == byteBuffer.position()) {
            this.f17563r = 1;
        } else {
            byteBuffer.limit(g);
            m50847e(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: c */
    private void m50849c(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int f = m50846f(byteBuffer);
        int position = f - byteBuffer.position();
        byte[] bArr = this.f17561p;
        int length = bArr.length;
        int i = this.f17564s;
        int i2 = length - i;
        if (f >= limit || position >= i2) {
            int min = Math.min(position, i2);
            byteBuffer.limit(byteBuffer.position() + min);
            byteBuffer.get(this.f17561p, this.f17564s, min);
            this.f17564s += min;
            int i3 = this.f17564s;
            byte[] bArr2 = this.f17561p;
            if (i3 == bArr2.length) {
                if (this.f17566u) {
                    m50851a(bArr2, this.f17565t);
                    this.f17567v += (this.f17564s - (this.f17565t * 2)) / this.f17556k;
                } else {
                    this.f17567v += (i3 - this.f17565t) / this.f17556k;
                }
                m50853a(byteBuffer, this.f17561p, this.f17564s);
                this.f17564s = 0;
                this.f17563r = 2;
            }
            byteBuffer.limit(limit);
            return;
        }
        m50851a(bArr, i);
        this.f17564s = 0;
        this.f17563r = 0;
    }

    /* renamed from: d */
    private void m50848d(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int f = m50846f(byteBuffer);
        byteBuffer.limit(f);
        this.f17567v += byteBuffer.remaining() / this.f17556k;
        m50853a(byteBuffer, this.f17562q, this.f17565t);
        if (f < limit) {
            m50851a(this.f17562q, this.f17565t);
            this.f17563r = 0;
            byteBuffer.limit(limit);
        }
    }

    /* renamed from: a */
    private void m50851a(byte[] bArr, int i) {
        m50855a(i);
        this.f17558m.put(bArr, 0, i);
        this.f17558m.flip();
        this.f17559n = this.f17558m;
    }

    /* renamed from: e */
    private void m50847e(ByteBuffer byteBuffer) {
        m50855a(byteBuffer.remaining());
        this.f17558m.put(byteBuffer);
        this.f17558m.flip();
        this.f17559n = this.f17558m;
    }

    /* renamed from: a */
    private void m50855a(int i) {
        if (this.f17558m.capacity() < i) {
            this.f17558m = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f17558m.clear();
        }
        if (i > 0) {
            this.f17566u = true;
        }
    }

    /* renamed from: a */
    private void m50853a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.f17565t);
        int i2 = this.f17565t - min;
        System.arraycopy(bArr, i - i2, this.f17562q, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f17562q, i2, min);
    }

    /* renamed from: a */
    private int m50854a(long j) {
        return (int) ((j * this.f17555j) / 1000000);
    }

    /* renamed from: f */
    private int m50846f(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position() + 1; position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.get(position)) > 4) {
                int i = this.f17556k;
                return i * (position / i);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: g */
    private int m50845g(ByteBuffer byteBuffer) {
        for (int limit = byteBuffer.limit() - 1; limit >= byteBuffer.position(); limit -= 2) {
            if (Math.abs((int) byteBuffer.get(limit)) > 4) {
                int i = this.f17556k;
                return ((limit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }
}
