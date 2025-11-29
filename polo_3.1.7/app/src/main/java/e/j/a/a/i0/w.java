package e.j.a.a.i0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* compiled from: SonicAudioProcessor.java */
/* loaded from: classes.dex */
public final class w implements AudioProcessor {
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public v f9061h;
    public long l;
    public long m;
    public boolean n;

    /* renamed from: d  reason: collision with root package name */
    public float f9057d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    public float f9058e = 1.0f;

    /* renamed from: b  reason: collision with root package name */
    public int f9055b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f9056c = -1;

    /* renamed from: f  reason: collision with root package name */
    public int f9059f = -1;

    /* renamed from: i  reason: collision with root package name */
    public ByteBuffer f9062i = AudioProcessor.f2381a;
    public ShortBuffer j = this.f9062i.asShortBuffer();
    public ByteBuffer k = AudioProcessor.f2381a;

    /* renamed from: g  reason: collision with root package name */
    public int f9060g = -1;

    public float a(float f2) {
        float a2 = i0.a(f2, 0.1f, 8.0f);
        if (this.f9058e != a2) {
            this.f9058e = a2;
            this.f9061h = null;
        }
        flush();
        return a2;
    }

    public float b(float f2) {
        float a2 = i0.a(f2, 0.1f, 8.0f);
        if (this.f9057d != a2) {
            this.f9057d = a2;
            this.f9061h = null;
        }
        flush();
        return a2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int c() {
        return this.f9055b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int d() {
        return this.f9059f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int e() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void f() {
        e.b(this.f9061h != null);
        this.f9061h.d();
        this.n = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            v vVar = this.f9061h;
            if (vVar == null) {
                this.f9061h = new v(this.f9056c, this.f9055b, this.f9057d, this.f9058e, this.f9059f);
            } else {
                vVar.a();
            }
        }
        this.k = AudioProcessor.f2381a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f9056c != -1 && (Math.abs(this.f9057d - 1.0f) >= 0.01f || Math.abs(this.f9058e - 1.0f) >= 0.01f || this.f9059f != this.f9056c);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.f9057d = 1.0f;
        this.f9058e = 1.0f;
        this.f9055b = -1;
        this.f9056c = -1;
        this.f9059f = -1;
        this.f9062i = AudioProcessor.f2381a;
        this.j = this.f9062i.asShortBuffer();
        this.k = AudioProcessor.f2381a;
        this.f9060g = -1;
        this.f9061h = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    public long a(long j) {
        long j2 = this.m;
        if (j2 >= 1024) {
            int i2 = this.f9059f;
            int i3 = this.f9056c;
            if (i2 == i3) {
                return i0.c(j, this.l, j2);
            }
            return i0.c(j, this.l * i2, j2 * i3);
        }
        double d2 = this.f9057d;
        double d3 = j;
        Double.isNaN(d2);
        Double.isNaN(d3);
        return (long) (d2 * d3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.k;
        this.k = AudioProcessor.f2381a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a(int i2, int i3, int i4) throws AudioProcessor.UnhandledFormatException {
        if (i4 == 2) {
            int i5 = this.f9060g;
            if (i5 == -1) {
                i5 = i2;
            }
            if (this.f9056c == i2 && this.f9055b == i3 && this.f9059f == i5) {
                return false;
            }
            this.f9056c = i2;
            this.f9055b = i3;
            this.f9059f = i5;
            this.f9061h = null;
            return true;
        }
        throw new AudioProcessor.UnhandledFormatException(i2, i3, i4);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer byteBuffer) {
        e.b(this.f9061h != null);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.l += remaining;
            this.f9061h.b(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
        int b2 = this.f9061h.b() * this.f9055b * 2;
        if (b2 > 0) {
            if (this.f9062i.capacity() < b2) {
                this.f9062i = ByteBuffer.allocateDirect(b2).order(ByteOrder.nativeOrder());
                this.j = this.f9062i.asShortBuffer();
            } else {
                this.f9062i.clear();
                this.j.clear();
            }
            this.f9061h.a(this.j);
            this.m += b2;
            this.f9062i.limit(b2);
            this.k = this.f9062i;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a() {
        v vVar;
        return this.n && ((vVar = this.f9061h) == null || vVar.b() == 0);
    }
}
