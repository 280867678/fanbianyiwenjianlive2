package tencent.p741x4;

import java.nio.ByteBuffer;
import tencent.p741x4.AudioProcessor;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.x4.i0 */
/* loaded from: classes.dex */
public final class TrimmingAudioProcessor extends BaseAudioProcessor {

    /* renamed from: i */
    public int f25008i;

    /* renamed from: j */
    public int f25009j;

    /* renamed from: k */
    public boolean f25010k;

    /* renamed from: l */
    public int f25011l;

    /* renamed from: m */
    public byte[] f25012m = C6958m0.f26350f;

    /* renamed from: n */
    public int f25013n;

    /* renamed from: o */
    public long f25014o;

    @Override // tencent.p741x4.BaseAudioProcessor, tencent.p741x4.AudioProcessor
    /* renamed from: a */
    public boolean mo1417a() {
        return super.mo1417a() && this.f25013n == 0;
    }

    @Override // tencent.p741x4.BaseAudioProcessor, tencent.p741x4.AudioProcessor
    /* renamed from: b */
    public ByteBuffer mo1416b() {
        int i;
        if (super.mo1417a() && (i = this.f25013n) > 0) {
            m1411k(i).put(this.f25012m, 0, this.f25013n).flip();
            this.f25013n = 0;
        }
        return super.mo1416b();
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: e */
    public void mo1410e(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i != 0) {
            int min = Math.min(i, this.f25011l);
            this.f25014o += min / this.f25102b.f25054d;
            this.f25011l -= min;
            byteBuffer.position(position + min);
            if (this.f25011l <= 0) {
                int i2 = i - min;
                int length = (this.f25013n + i2) - this.f25012m.length;
                ByteBuffer k = m1411k(length);
                int i3 = C6958m0.m620i(length, 0, this.f25013n);
                k.put(this.f25012m, 0, i3);
                int i4 = C6958m0.m620i(length - i3, 0, i2);
                byteBuffer.limit(byteBuffer.position() + i4);
                k.put(byteBuffer);
                byteBuffer.limit(limit);
                int i5 = i2 - i4;
                int i6 = this.f25013n - i3;
                this.f25013n = i6;
                byte[] bArr = this.f25012m;
                System.arraycopy(bArr, i3, bArr, 0, i6);
                byteBuffer.get(this.f25012m, this.f25013n, i5);
                this.f25013n += i5;
                k.flip();
            }
        }
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: g */
    public AudioProcessor.C6705a mo1409g(AudioProcessor.C6705a aVar) {
        if (aVar.f25053c == 2) {
            this.f25010k = true;
            return (this.f25008i == 0 && this.f25009j == 0) ? AudioProcessor.C6705a.f25050e : aVar;
        }
        throw new AudioProcessor.C6706b(aVar);
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: h */
    public void mo1408h() {
        if (this.f25010k) {
            this.f25010k = false;
            int i = this.f25009j;
            int i2 = this.f25102b.f25054d;
            this.f25012m = new byte[i * i2];
            this.f25011l = this.f25008i * i2;
        }
        this.f25013n = 0;
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: i */
    public void mo1412i() {
        int i;
        if (this.f25010k) {
            if (this.f25013n > 0) {
                this.f25014o += i / this.f25102b.f25054d;
            }
            this.f25013n = 0;
        }
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: j */
    public void mo1407j() {
        this.f25012m = C6958m0.f26350f;
    }
}
