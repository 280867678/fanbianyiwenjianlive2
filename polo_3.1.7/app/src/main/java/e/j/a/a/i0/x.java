package e.j.a.a.i0;

import com.google.android.exoplayer2.audio.AudioProcessor;
import e.j.a.a.w0.i0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: TrimmingAudioProcessor.java */
/* loaded from: classes.dex */
public final class x implements AudioProcessor {

    /* renamed from: b  reason: collision with root package name */
    public boolean f9063b;

    /* renamed from: c  reason: collision with root package name */
    public int f9064c;

    /* renamed from: d  reason: collision with root package name */
    public int f9065d;

    /* renamed from: g  reason: collision with root package name */
    public int f9068g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f9069h;

    /* renamed from: i  reason: collision with root package name */
    public int f9070i;
    public ByteBuffer j;
    public ByteBuffer k;
    public int m;
    public boolean n;
    public long o;

    /* renamed from: e  reason: collision with root package name */
    public int f9066e = -1;

    /* renamed from: f  reason: collision with root package name */
    public int f9067f = -1;
    public byte[] l = i0.f10865f;

    public x() {
        ByteBuffer byteBuffer = AudioProcessor.f2381a;
        this.j = byteBuffer;
        this.k = byteBuffer;
    }

    public void a(int i2, int i3) {
        this.f9064c = i2;
        this.f9065d = i3;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.k;
        if (this.n && this.m > 0 && byteBuffer == AudioProcessor.f2381a) {
            int capacity = this.j.capacity();
            int i2 = this.m;
            if (capacity < i2) {
                this.j = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
            } else {
                this.j.clear();
            }
            this.j.put(this.l, 0, this.m);
            this.m = 0;
            this.j.flip();
            byteBuffer = this.j;
        }
        this.k = AudioProcessor.f2381a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int c() {
        return this.f9066e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int d() {
        return this.f9067f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int e() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void f() {
        this.n = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.k = AudioProcessor.f2381a;
        this.n = false;
        if (this.f9069h) {
            this.f9070i = 0;
        }
        this.m = 0;
    }

    public long g() {
        return this.o;
    }

    public void h() {
        this.o = 0L;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f9063b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.j = AudioProcessor.f2381a;
        this.f9066e = -1;
        this.f9067f = -1;
        this.l = i0.f10865f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a(int i2, int i3, int i4) throws AudioProcessor.UnhandledFormatException {
        int i5;
        if (i4 == 2) {
            if (this.m > 0) {
                this.o += i5 / this.f9068g;
            }
            this.f9066e = i3;
            this.f9067f = i2;
            this.f9068g = i0.b(2, i3);
            int i6 = this.f9065d;
            int i7 = this.f9068g;
            this.l = new byte[i6 * i7];
            this.m = 0;
            int i8 = this.f9064c;
            this.f9070i = i7 * i8;
            boolean z = this.f9063b;
            this.f9063b = (i8 == 0 && i6 == 0) ? false : true;
            this.f9069h = false;
            return z != this.f9063b;
        }
        throw new AudioProcessor.UnhandledFormatException(i2, i3, i4);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        if (i2 != 0) {
            this.f9069h = true;
            int min = Math.min(i2, this.f9070i);
            this.o += min / this.f9068g;
            this.f9070i -= min;
            byteBuffer.position(position + min);
            if (this.f9070i <= 0) {
                int i3 = i2 - min;
                int length = (this.m + i3) - this.l.length;
                if (this.j.capacity() < length) {
                    this.j = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                int a2 = i0.a(length, 0, this.m);
                this.j.put(this.l, 0, a2);
                int a3 = i0.a(length - a2, 0, i3);
                byteBuffer.limit(byteBuffer.position() + a3);
                this.j.put(byteBuffer);
                byteBuffer.limit(limit);
                int i4 = i3 - a3;
                this.m -= a2;
                byte[] bArr = this.l;
                System.arraycopy(bArr, a2, bArr, 0, this.m);
                byteBuffer.get(this.l, this.m, i4);
                this.m += i4;
                this.j.flip();
                this.k = this.j;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a() {
        return this.n && this.m == 0 && this.k == AudioProcessor.f2381a;
    }
}
