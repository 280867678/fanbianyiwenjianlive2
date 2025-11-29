package p067e.p170j.p171a.p172a.p174i0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.i0.w */
/* loaded from: classes.dex */
public final class SonicAudioProcessor implements AudioProcessor {
    @Nullable

    /* renamed from: h */
    public Sonic f13621h;

    /* renamed from: l */
    public long f13625l;

    /* renamed from: m */
    public long f13626m;

    /* renamed from: n */
    public boolean f13627n;

    /* renamed from: d */
    public float f13617d = 1.0f;

    /* renamed from: e */
    public float f13618e = 1.0f;

    /* renamed from: b */
    public int f13615b = -1;

    /* renamed from: c */
    public int f13616c = -1;

    /* renamed from: f */
    public int f13619f = -1;

    /* renamed from: i */
    public ByteBuffer f13622i = AudioProcessor.f3269a;

    /* renamed from: j */
    public ShortBuffer f13623j = this.f13622i.asShortBuffer();

    /* renamed from: k */
    public ByteBuffer f13624k = AudioProcessor.f3269a;

    /* renamed from: g */
    public int f13620g = -1;

    /* renamed from: a */
    public float m8539a(float f) {
        float a = C4643i0.m6286a(f, 0.1f, 8.0f);
        if (this.f13618e != a) {
            this.f13618e = a;
            this.f13621h = null;
        }
        flush();
        return a;
    }

    /* renamed from: b */
    public float m8537b(float f) {
        float a = C4643i0.m6286a(f, 0.1f, 8.0f);
        if (this.f13617d != a) {
            this.f13617d = a;
            this.f13621h = null;
        }
        flush();
        return a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo8531c() {
        return this.f13615b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo8530d() {
        return this.f13619f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public int mo8529e() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public void mo8528f() {
        Assertions.m6341b(this.f13621h != null);
        this.f13621h.m8541d();
        this.f13627n = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            Sonic vVar = this.f13621h;
            if (vVar == null) {
                this.f13621h = new Sonic(this.f13616c, this.f13615b, this.f13617d, this.f13618e, this.f13619f);
            } else {
                vVar.m8561a();
            }
        }
        this.f13624k = AudioProcessor.f3269a;
        this.f13625l = 0L;
        this.f13626m = 0L;
        this.f13627n = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f13616c != -1 && (Math.abs(this.f13617d - 1.0f) >= 0.01f || Math.abs(this.f13618e - 1.0f) >= 0.01f || this.f13619f != this.f13616c);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.f13617d = 1.0f;
        this.f13618e = 1.0f;
        this.f13615b = -1;
        this.f13616c = -1;
        this.f13619f = -1;
        this.f13622i = AudioProcessor.f3269a;
        this.f13623j = this.f13622i.asShortBuffer();
        this.f13624k = AudioProcessor.f3269a;
        this.f13620g = -1;
        this.f13621h = null;
        this.f13625l = 0L;
        this.f13626m = 0L;
        this.f13627n = false;
    }

    /* renamed from: a */
    public long m8538a(long j) {
        long j2 = this.f13626m;
        if (j2 >= 1024) {
            int i = this.f13619f;
            int i2 = this.f13616c;
            if (i == i2) {
                return C4643i0.m6232c(j, this.f13625l, j2);
            }
            return C4643i0.m6232c(j, this.f13625l * i, j2 * i2);
        }
        double d = this.f13617d;
        double d2 = j;
        Double.isNaN(d);
        Double.isNaN(d2);
        return (long) (d * d2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public ByteBuffer mo8532b() {
        ByteBuffer byteBuffer = this.f13624k;
        this.f13624k = AudioProcessor.f3269a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8534a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            int i4 = this.f13620g;
            if (i4 == -1) {
                i4 = i;
            }
            if (this.f13616c == i && this.f13615b == i2 && this.f13619f == i4) {
                return false;
            }
            this.f13616c = i;
            this.f13615b = i2;
            this.f13619f = i4;
            this.f13621h = null;
            return true;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo8533a(ByteBuffer byteBuffer) {
        Assertions.m6341b(this.f13621h != null);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f13625l += remaining;
            this.f13621h.m8548b(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
        int b = this.f13621h.m8550b() * this.f13615b * 2;
        if (b > 0) {
            if (this.f13622i.capacity() < b) {
                this.f13622i = ByteBuffer.allocateDirect(b).order(ByteOrder.nativeOrder());
                this.f13623j = this.f13622i.asShortBuffer();
            } else {
                this.f13622i.clear();
                this.f13623j.clear();
            }
            this.f13621h.m8555a(this.f13623j);
            this.f13626m += b;
            this.f13622i.limit(b);
            this.f13624k = this.f13622i;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8536a() {
        Sonic vVar;
        return this.f13627n && ((vVar = this.f13621h) == null || vVar.m8550b() == 0);
    }
}
