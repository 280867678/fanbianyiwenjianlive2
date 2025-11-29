package e.j.a.a.i0;

import com.google.android.exoplayer2.audio.AudioProcessor;
import e.j.a.a.w0.i0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: SilenceSkippingAudioProcessor.java */
/* loaded from: classes.dex */
public final class u implements AudioProcessor {

    /* renamed from: b  reason: collision with root package name */
    public int f9038b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f9039c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f9040d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9041e;

    /* renamed from: f  reason: collision with root package name */
    public ByteBuffer f9042f;

    /* renamed from: g  reason: collision with root package name */
    public ByteBuffer f9043g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f9044h;

    /* renamed from: i  reason: collision with root package name */
    public byte[] f9045i;
    public byte[] j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public long o;

    public u() {
        ByteBuffer byteBuffer = AudioProcessor.f2381a;
        this.f9042f = byteBuffer;
        this.f9043g = byteBuffer;
        byte[] bArr = i0.f10865f;
        this.f9045i = bArr;
        this.j = bArr;
    }

    public void a(boolean z) {
        this.f9041e = z;
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.f9043g;
        this.f9043g = AudioProcessor.f2381a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int c() {
        return this.f9038b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int d() {
        return this.f9039c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int e() {
        return 2;
    }

    public final void e(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int c2 = c(byteBuffer);
        int position = c2 - byteBuffer.position();
        byte[] bArr = this.f9045i;
        int length = bArr.length;
        int i2 = this.l;
        int i3 = length - i2;
        if (c2 >= limit || position >= i3) {
            int min = Math.min(position, i3);
            byteBuffer.limit(byteBuffer.position() + min);
            byteBuffer.get(this.f9045i, this.l, min);
            this.l += min;
            int i4 = this.l;
            byte[] bArr2 = this.f9045i;
            if (i4 == bArr2.length) {
                if (this.n) {
                    a(bArr2, this.m);
                    this.o += (this.l - (this.m * 2)) / this.f9040d;
                } else {
                    this.o += (i4 - this.m) / this.f9040d;
                }
                a(byteBuffer, this.f9045i, this.l);
                this.l = 0;
                this.k = 2;
            }
            byteBuffer.limit(limit);
            return;
        }
        a(bArr, i2);
        this.l = 0;
        this.k = 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void f() {
        this.f9044h = true;
        int i2 = this.l;
        if (i2 > 0) {
            a(this.f9045i, i2);
        }
        if (!this.n) {
            this.o += this.m / this.f9040d;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            int a2 = a(150000L) * this.f9040d;
            if (this.f9045i.length != a2) {
                this.f9045i = new byte[a2];
            }
            this.m = a(20000L) * this.f9040d;
            int length = this.j.length;
            int i2 = this.m;
            if (length != i2) {
                this.j = new byte[i2];
            }
        }
        this.k = 0;
        this.f9043g = AudioProcessor.f2381a;
        this.f9044h = false;
        this.o = 0L;
        this.l = 0;
        this.n = false;
    }

    public long g() {
        return this.o;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f9039c != -1 && this.f9041e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.f9041e = false;
        flush();
        this.f9042f = AudioProcessor.f2381a;
        this.f9038b = -1;
        this.f9039c = -1;
        this.m = 0;
        byte[] bArr = i0.f10865f;
        this.f9045i = bArr;
        this.j = bArr;
    }

    public final int c(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position() + 1; position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.get(position)) > 4) {
                int i2 = this.f9040d;
                return i2 * (position / i2);
            }
        }
        return byteBuffer.limit();
    }

    public final void d(ByteBuffer byteBuffer) {
        a(byteBuffer.remaining());
        this.f9042f.put(byteBuffer);
        this.f9042f.flip();
        this.f9043g = this.f9042f;
    }

    public final void g(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int c2 = c(byteBuffer);
        byteBuffer.limit(c2);
        this.o += byteBuffer.remaining() / this.f9040d;
        a(byteBuffer, this.j, this.m);
        if (c2 < limit) {
            a(this.j, this.m);
            this.k = 0;
            byteBuffer.limit(limit);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a(int i2, int i3, int i4) throws AudioProcessor.UnhandledFormatException {
        if (i4 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i2, i3, i4);
        } else if (this.f9039c == i2 && this.f9038b == i3) {
            return false;
        } else {
            this.f9039c = i2;
            this.f9038b = i3;
            this.f9040d = i3 * 2;
            return true;
        }
    }

    public final int b(ByteBuffer byteBuffer) {
        for (int limit = byteBuffer.limit() - 1; limit >= byteBuffer.position(); limit -= 2) {
            if (Math.abs((int) byteBuffer.get(limit)) > 4) {
                int i2 = this.f9040d;
                return ((limit / i2) * i2) + i2;
            }
        }
        return byteBuffer.position();
    }

    public final void f(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f9045i.length));
        int b2 = b(byteBuffer);
        if (b2 == byteBuffer.position()) {
            this.k = 1;
        } else {
            byteBuffer.limit(b2);
            d(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !this.f9043g.hasRemaining()) {
            int i2 = this.k;
            if (i2 == 0) {
                f(byteBuffer);
            } else if (i2 == 1) {
                e(byteBuffer);
            } else if (i2 == 2) {
                g(byteBuffer);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a() {
        return this.f9044h && this.f9043g == AudioProcessor.f2381a;
    }

    public final void a(byte[] bArr, int i2) {
        a(i2);
        this.f9042f.put(bArr, 0, i2);
        this.f9042f.flip();
        this.f9043g = this.f9042f;
    }

    public final void a(int i2) {
        if (this.f9042f.capacity() < i2) {
            this.f9042f = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        } else {
            this.f9042f.clear();
        }
        if (i2 > 0) {
            this.n = true;
        }
    }

    public final void a(ByteBuffer byteBuffer, byte[] bArr, int i2) {
        int min = Math.min(byteBuffer.remaining(), this.m);
        int i3 = this.m - min;
        System.arraycopy(bArr, i2 - i3, this.j, 0, i3);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.j, i3, min);
    }

    public final int a(long j) {
        return (int) ((j * this.f9039c) / 1000000);
    }
}
