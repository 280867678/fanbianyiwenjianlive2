package p067e.p170j.p171a.p172a.p174i0;

import com.flurry.android.Constants;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: e.j.a.a.i0.t */
/* loaded from: classes.dex */
public final class ResamplingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    public int f13573b = -1;

    /* renamed from: c */
    public int f13574c = -1;

    /* renamed from: d */
    public int f13575d = 0;

    /* renamed from: e */
    public ByteBuffer f13576e;

    /* renamed from: f */
    public ByteBuffer f13577f;

    /* renamed from: g */
    public boolean f13578g;

    public ResamplingAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.f3269a;
        this.f13576e = byteBuffer;
        this.f13577f = byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8534a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 != 3 && i3 != 2 && i3 != Integer.MIN_VALUE && i3 != 1073741824) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f13573b == i && this.f13574c == i2 && this.f13575d == i3) {
            return false;
        } else {
            this.f13573b = i;
            this.f13574c = i2;
            this.f13575d = i3;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public ByteBuffer mo8532b() {
        ByteBuffer byteBuffer = this.f13577f;
        this.f13577f = AudioProcessor.f3269a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo8531c() {
        return this.f13574c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo8530d() {
        return this.f13573b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public int mo8529e() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public void mo8528f() {
        this.f13578g = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.f13577f = AudioProcessor.f3269a;
        this.f13578g = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        int i = this.f13575d;
        return (i == 0 || i == 2) ? false : true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.f13573b = -1;
        this.f13574c = -1;
        this.f13575d = 0;
        this.f13576e = AudioProcessor.f3269a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081 A[LOOP:2: B:25:0x0081->B:26:0x0083, LOOP_START, PHI: r0 
      PHI: (r0v2 int) = (r0v0 int), (r0v3 int) binds: [B:16:0x0041, B:26:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo8533a(ByteBuffer byteBuffer) {
        int i;
        int i2;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i3 = limit - position;
        int i4 = this.f13575d;
        if (i4 == Integer.MIN_VALUE) {
            i3 /= 3;
        } else if (i4 != 3) {
            if (i4 == 1073741824) {
                i = i3 / 2;
                if (this.f13576e.capacity() >= i) {
                    this.f13576e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
                } else {
                    this.f13576e.clear();
                }
                i2 = this.f13575d;
                if (i2 != Integer.MIN_VALUE) {
                    while (position < limit) {
                        this.f13576e.put(byteBuffer.get(position + 1));
                        this.f13576e.put(byteBuffer.get(position + 2));
                        position += 3;
                    }
                } else if (i2 == 3) {
                    while (position < limit) {
                        this.f13576e.put((byte) 0);
                        this.f13576e.put((byte) ((byteBuffer.get(position) & Constants.UNKNOWN) - 128));
                        position++;
                    }
                } else if (i2 == 1073741824) {
                    while (position < limit) {
                        this.f13576e.put(byteBuffer.get(position + 2));
                        this.f13576e.put(byteBuffer.get(position + 3));
                        position += 4;
                    }
                } else {
                    throw new IllegalStateException();
                }
                byteBuffer.position(byteBuffer.limit());
                this.f13576e.flip();
                this.f13577f = this.f13576e;
            }
            throw new IllegalStateException();
        }
        i = i3 * 2;
        if (this.f13576e.capacity() >= i) {
        }
        i2 = this.f13575d;
        if (i2 != Integer.MIN_VALUE) {
        }
        byteBuffer.position(byteBuffer.limit());
        this.f13576e.flip();
        this.f13577f = this.f13576e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8536a() {
        return this.f13578g && this.f13577f == AudioProcessor.f3269a;
    }
}
