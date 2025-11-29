package p067e.p170j.p171a.p172a.p174i0;

import com.flurry.android.Constants;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.i0.r */
/* loaded from: classes.dex */
public final class FloatResamplingAudioProcessor implements AudioProcessor {

    /* renamed from: h */
    public static final int f13547h = Float.floatToIntBits(Float.NaN);

    /* renamed from: b */
    public int f13548b = -1;

    /* renamed from: c */
    public int f13549c = -1;

    /* renamed from: d */
    public int f13550d = 0;

    /* renamed from: e */
    public ByteBuffer f13551e;

    /* renamed from: f */
    public ByteBuffer f13552f;

    /* renamed from: g */
    public boolean f13553g;

    public FloatResamplingAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.f3269a;
        this.f13551e = byteBuffer;
        this.f13552f = byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8534a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (!C4643i0.m6227e(i3)) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f13548b == i && this.f13549c == i2 && this.f13550d == i3) {
            return false;
        } else {
            this.f13548b = i;
            this.f13549c = i2;
            this.f13550d = i3;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public ByteBuffer mo8532b() {
        ByteBuffer byteBuffer = this.f13552f;
        this.f13552f = AudioProcessor.f3269a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo8531c() {
        return this.f13549c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo8530d() {
        return this.f13548b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public int mo8529e() {
        return 4;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public void mo8528f() {
        this.f13553g = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.f13552f = AudioProcessor.f3269a;
        this.f13553g = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return C4643i0.m6227e(this.f13550d);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.f13548b = -1;
        this.f13549c = -1;
        this.f13550d = 0;
        this.f13551e = AudioProcessor.f3269a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo8533a(ByteBuffer byteBuffer) {
        boolean z = this.f13550d == 1073741824;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (!z) {
            i = (i / 3) * 4;
        }
        if (this.f13551e.capacity() < i) {
            this.f13551e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f13551e.clear();
        }
        if (z) {
            while (position < limit) {
                m8591a((byteBuffer.get(position) & Constants.UNKNOWN) | ((byteBuffer.get(position + 1) & Constants.UNKNOWN) << 8) | ((byteBuffer.get(position + 2) & Constants.UNKNOWN) << 16) | ((byteBuffer.get(position + 3) & Constants.UNKNOWN) << 24), this.f13551e);
                position += 4;
            }
        } else {
            while (position < limit) {
                m8591a(((byteBuffer.get(position) & Constants.UNKNOWN) << 8) | ((byteBuffer.get(position + 1) & Constants.UNKNOWN) << 16) | ((byteBuffer.get(position + 2) & Constants.UNKNOWN) << 24), this.f13551e);
                position += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.f13551e.flip();
        this.f13552f = this.f13551e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8536a() {
        return this.f13553g && this.f13552f == AudioProcessor.f3269a;
    }

    /* renamed from: a */
    public static void m8591a(int i, ByteBuffer byteBuffer) {
        double d = i;
        Double.isNaN(d);
        int floatToIntBits = Float.floatToIntBits((float) (d * 4.656612875245797E-10d));
        if (floatToIntBits == f13547h) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }
}
