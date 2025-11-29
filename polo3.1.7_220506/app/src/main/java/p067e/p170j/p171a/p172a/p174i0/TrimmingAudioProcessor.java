package p067e.p170j.p171a.p172a.p174i0;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.i0.x */
/* loaded from: classes.dex */
public final class TrimmingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    public boolean f13628b;

    /* renamed from: c */
    public int f13629c;

    /* renamed from: d */
    public int f13630d;

    /* renamed from: g */
    public int f13633g;

    /* renamed from: h */
    public boolean f13634h;

    /* renamed from: i */
    public int f13635i;

    /* renamed from: j */
    public ByteBuffer f13636j;

    /* renamed from: k */
    public ByteBuffer f13637k;

    /* renamed from: m */
    public int f13639m;

    /* renamed from: n */
    public boolean f13640n;

    /* renamed from: o */
    public long f13641o;

    /* renamed from: e */
    public int f13631e = -1;

    /* renamed from: f */
    public int f13632f = -1;

    /* renamed from: l */
    public byte[] f13638l = C4643i0.f16428f;

    public TrimmingAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.f3269a;
        this.f13636j = byteBuffer;
        this.f13637k = byteBuffer;
    }

    /* renamed from: a */
    public void m8535a(int i, int i2) {
        this.f13629c = i;
        this.f13630d = i2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public ByteBuffer mo8532b() {
        ByteBuffer byteBuffer = this.f13637k;
        if (this.f13640n && this.f13639m > 0 && byteBuffer == AudioProcessor.f3269a) {
            int capacity = this.f13636j.capacity();
            int i = this.f13639m;
            if (capacity < i) {
                this.f13636j = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
            } else {
                this.f13636j.clear();
            }
            this.f13636j.put(this.f13638l, 0, this.f13639m);
            this.f13639m = 0;
            this.f13636j.flip();
            byteBuffer = this.f13636j;
        }
        this.f13637k = AudioProcessor.f3269a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo8531c() {
        return this.f13631e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo8530d() {
        return this.f13632f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public int mo8529e() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public void mo8528f() {
        this.f13640n = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.f13637k = AudioProcessor.f3269a;
        this.f13640n = false;
        if (this.f13634h) {
            this.f13635i = 0;
        }
        this.f13639m = 0;
    }

    /* renamed from: g */
    public long m8527g() {
        return this.f13641o;
    }

    /* renamed from: h */
    public void m8526h() {
        this.f13641o = 0L;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f13628b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.f13636j = AudioProcessor.f3269a;
        this.f13631e = -1;
        this.f13632f = -1;
        this.f13638l = C4643i0.f16428f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8534a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        int i4;
        if (i3 == 2) {
            if (this.f13639m > 0) {
                this.f13641o += i4 / this.f13633g;
            }
            this.f13631e = i2;
            this.f13632f = i;
            this.f13633g = C4643i0.m6244b(2, i2);
            int i5 = this.f13630d;
            int i6 = this.f13633g;
            this.f13638l = new byte[i5 * i6];
            this.f13639m = 0;
            int i7 = this.f13629c;
            this.f13635i = i6 * i7;
            boolean z = this.f13628b;
            this.f13628b = (i7 == 0 && i5 == 0) ? false : true;
            this.f13634h = false;
            return z != this.f13628b;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo8533a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i != 0) {
            this.f13634h = true;
            int min = Math.min(i, this.f13635i);
            this.f13641o += min / this.f13633g;
            this.f13635i -= min;
            byteBuffer.position(position + min);
            if (this.f13635i <= 0) {
                int i2 = i - min;
                int length = (this.f13639m + i2) - this.f13638l.length;
                if (this.f13636j.capacity() < length) {
                    this.f13636j = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
                } else {
                    this.f13636j.clear();
                }
                int a = C4643i0.m6283a(length, 0, this.f13639m);
                this.f13636j.put(this.f13638l, 0, a);
                int a2 = C4643i0.m6283a(length - a, 0, i2);
                byteBuffer.limit(byteBuffer.position() + a2);
                this.f13636j.put(byteBuffer);
                byteBuffer.limit(limit);
                int i3 = i2 - a2;
                this.f13639m -= a;
                byte[] bArr = this.f13638l;
                System.arraycopy(bArr, a, bArr, 0, this.f13639m);
                byteBuffer.get(this.f13638l, this.f13639m, i3);
                this.f13639m += i3;
                this.f13636j.flip();
                this.f13637k = this.f13636j;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8536a() {
        return this.f13640n && this.f13639m == 0 && this.f13637k == AudioProcessor.f3269a;
    }
}
