package tencent.p741x4;

import java.nio.ByteBuffer;
import tencent.p681v6.C5817h0;
import tencent.p741x4.AudioProcessor;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.x4.f0 */
/* loaded from: classes.dex */
public final class SilenceSkippingAudioProcessor extends BaseAudioProcessor {

    /* renamed from: i */
    public final long f24951i = 150000;

    /* renamed from: j */
    public final long f24952j = 20000;

    /* renamed from: k */
    public final short f24953k = 1024;

    /* renamed from: l */
    public int f24954l;

    /* renamed from: m */
    public boolean f24955m;

    /* renamed from: n */
    public byte[] f24956n;

    /* renamed from: o */
    public byte[] f24957o;

    /* renamed from: p */
    public int f24958p;

    /* renamed from: q */
    public int f24959q;

    /* renamed from: r */
    public int f24960r;

    /* renamed from: s */
    public boolean f24961s;

    /* renamed from: t */
    public long f24962t;

    public SilenceSkippingAudioProcessor() {
        C5817h0.m2460f(true);
        byte[] bArr = C6958m0.f26350f;
        this.f24956n = bArr;
        this.f24957o = bArr;
    }

    @Override // tencent.p741x4.BaseAudioProcessor, tencent.p741x4.AudioProcessor
    /* renamed from: d */
    public boolean mo1414d() {
        return this.f24955m;
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: e */
    public void mo1410e(ByteBuffer byteBuffer) {
        int position;
        while (byteBuffer.hasRemaining() && !this.f25107g.hasRemaining()) {
            int i = this.f24958p;
            if (i == 0) {
                int limit = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f24956n.length));
                int limit2 = byteBuffer.limit();
                while (true) {
                    limit2 -= 2;
                    if (limit2 >= byteBuffer.position()) {
                        if (Math.abs((int) byteBuffer.getShort(limit2)) > this.f24953k) {
                            int i2 = this.f24954l;
                            position = ((limit2 / i2) * i2) + i2;
                            break;
                        }
                    } else {
                        position = byteBuffer.position();
                        break;
                    }
                }
                if (position == byteBuffer.position()) {
                    this.f24958p = 1;
                } else {
                    byteBuffer.limit(position);
                    int remaining = byteBuffer.remaining();
                    m1411k(remaining).put(byteBuffer).flip();
                    if (remaining > 0) {
                        this.f24961s = true;
                    }
                }
                byteBuffer.limit(limit);
            } else if (i == 1) {
                int limit3 = byteBuffer.limit();
                int l = m1447l(byteBuffer);
                int position2 = l - byteBuffer.position();
                byte[] bArr = this.f24956n;
                int length = bArr.length;
                int i3 = this.f24959q;
                int i4 = length - i3;
                if (l >= limit3 || position2 >= i4) {
                    int min = Math.min(position2, i4);
                    byteBuffer.limit(byteBuffer.position() + min);
                    byteBuffer.get(this.f24956n, this.f24959q, min);
                    int i5 = this.f24959q + min;
                    this.f24959q = i5;
                    byte[] bArr2 = this.f24956n;
                    if (i5 == bArr2.length) {
                        if (this.f24961s) {
                            m1446m(bArr2, this.f24960r);
                            this.f24962t += (this.f24959q - (this.f24960r * 2)) / this.f24954l;
                        } else {
                            this.f24962t += (i5 - this.f24960r) / this.f24954l;
                        }
                        m1445n(byteBuffer, this.f24956n, this.f24959q);
                        this.f24959q = 0;
                        this.f24958p = 2;
                    }
                    byteBuffer.limit(limit3);
                } else {
                    m1446m(bArr, i3);
                    this.f24959q = 0;
                    this.f24958p = 0;
                }
            } else if (i == 2) {
                int limit4 = byteBuffer.limit();
                int l2 = m1447l(byteBuffer);
                byteBuffer.limit(l2);
                this.f24962t += byteBuffer.remaining() / this.f24954l;
                m1445n(byteBuffer, this.f24957o, this.f24960r);
                if (l2 < limit4) {
                    m1446m(this.f24957o, this.f24960r);
                    this.f24958p = 0;
                    byteBuffer.limit(limit4);
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: g */
    public AudioProcessor.C6705a mo1409g(AudioProcessor.C6705a aVar) {
        if (aVar.f25053c == 2) {
            return this.f24955m ? aVar : AudioProcessor.C6705a.f25050e;
        }
        throw new AudioProcessor.C6706b(aVar);
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: h */
    public void mo1408h() {
        if (this.f24955m) {
            AudioProcessor.C6705a aVar = this.f25102b;
            int i = aVar.f25054d;
            this.f24954l = i;
            long j = this.f24951i;
            long j2 = aVar.f25051a;
            int i2 = ((int) ((j * j2) / 1000000)) * i;
            if (this.f24956n.length != i2) {
                this.f24956n = new byte[i2];
            }
            int i3 = ((int) ((this.f24952j * j2) / 1000000)) * i;
            this.f24960r = i3;
            if (this.f24957o.length != i3) {
                this.f24957o = new byte[i3];
            }
        }
        this.f24958p = 0;
        this.f24962t = 0L;
        this.f24959q = 0;
        this.f24961s = false;
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: i */
    public void mo1412i() {
        int i = this.f24959q;
        if (i > 0) {
            m1446m(this.f24956n, i);
        }
        if (!this.f24961s) {
            this.f24962t += this.f24960r / this.f24954l;
        }
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: j */
    public void mo1407j() {
        this.f24955m = false;
        this.f24960r = 0;
        byte[] bArr = C6958m0.f26350f;
        this.f24956n = bArr;
        this.f24957o = bArr;
    }

    /* renamed from: l */
    public final int m1447l(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position(); position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.getShort(position)) > this.f24953k) {
                int i = this.f24954l;
                return (position / i) * i;
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: m */
    public final void m1446m(byte[] bArr, int i) {
        m1411k(i).put(bArr, 0, i).flip();
        if (i > 0) {
            this.f24961s = true;
        }
    }

    /* renamed from: n */
    public final void m1445n(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.f24960r);
        int i2 = this.f24960r - min;
        System.arraycopy(bArr, i - i2, this.f24957o, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f24957o, i2, min);
    }
}
