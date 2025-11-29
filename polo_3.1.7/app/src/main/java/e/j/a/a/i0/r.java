package e.j.a.a.i0;

import com.flurry.android.Constants;
import com.google.android.exoplayer2.audio.AudioProcessor;
import e.j.a.a.w0.i0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: FloatResamplingAudioProcessor.java */
/* loaded from: classes.dex */
public final class r implements AudioProcessor {

    /* renamed from: h  reason: collision with root package name */
    public static final int f9024h = Float.floatToIntBits(Float.NaN);

    /* renamed from: b  reason: collision with root package name */
    public int f9025b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f9026c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f9027d = 0;

    /* renamed from: e  reason: collision with root package name */
    public ByteBuffer f9028e;

    /* renamed from: f  reason: collision with root package name */
    public ByteBuffer f9029f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f9030g;

    public r() {
        ByteBuffer byteBuffer = AudioProcessor.f2381a;
        this.f9028e = byteBuffer;
        this.f9029f = byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a(int i2, int i3, int i4) throws AudioProcessor.UnhandledFormatException {
        if (!i0.e(i4)) {
            throw new AudioProcessor.UnhandledFormatException(i2, i3, i4);
        } else if (this.f9025b == i2 && this.f9026c == i3 && this.f9027d == i4) {
            return false;
        } else {
            this.f9025b = i2;
            this.f9026c = i3;
            this.f9027d = i4;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.f9029f;
        this.f9029f = AudioProcessor.f2381a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int c() {
        return this.f9026c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int d() {
        return this.f9025b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int e() {
        return 4;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void f() {
        this.f9030g = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.f9029f = AudioProcessor.f2381a;
        this.f9030g = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return i0.e(this.f9027d);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.f9025b = -1;
        this.f9026c = -1;
        this.f9027d = 0;
        this.f9028e = AudioProcessor.f2381a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer byteBuffer) {
        boolean z = this.f9027d == 1073741824;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        if (!z) {
            i2 = (i2 / 3) * 4;
        }
        if (this.f9028e.capacity() < i2) {
            this.f9028e = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        } else {
            this.f9028e.clear();
        }
        if (z) {
            while (position < limit) {
                a((byteBuffer.get(position) & Constants.UNKNOWN) | ((byteBuffer.get(position + 1) & Constants.UNKNOWN) << 8) | ((byteBuffer.get(position + 2) & Constants.UNKNOWN) << 16) | ((byteBuffer.get(position + 3) & Constants.UNKNOWN) << 24), this.f9028e);
                position += 4;
            }
        } else {
            while (position < limit) {
                a(((byteBuffer.get(position) & Constants.UNKNOWN) << 8) | ((byteBuffer.get(position + 1) & Constants.UNKNOWN) << 16) | ((byteBuffer.get(position + 2) & Constants.UNKNOWN) << 24), this.f9028e);
                position += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.f9028e.flip();
        this.f9029f = this.f9028e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a() {
        return this.f9030g && this.f9029f == AudioProcessor.f2381a;
    }

    public static void a(int i2, ByteBuffer byteBuffer) {
        double d2 = i2;
        Double.isNaN(d2);
        int floatToIntBits = Float.floatToIntBits((float) (d2 * 4.656612875245797E-10d));
        if (floatToIntBits == f9024h) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }
}
