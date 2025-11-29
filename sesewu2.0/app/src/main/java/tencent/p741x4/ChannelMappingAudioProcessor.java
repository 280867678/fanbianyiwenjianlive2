package tencent.p741x4;

import java.nio.ByteBuffer;
import java.util.Objects;
import tencent.p741x4.AudioProcessor;

/* renamed from: tencent.x4.y */
/* loaded from: classes.dex */
public final class ChannelMappingAudioProcessor extends BaseAudioProcessor {

    /* renamed from: i */
    public int[] f25109i;

    /* renamed from: j */
    public int[] f25110j;

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: e */
    public void mo1410e(ByteBuffer byteBuffer) {
        int[] iArr = this.f25110j;
        Objects.requireNonNull(iArr);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer k = m1411k(((limit - position) / this.f25102b.f25054d) * this.f25103c.f25054d);
        while (position < limit) {
            for (int i : iArr) {
                k.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.f25102b.f25054d;
        }
        byteBuffer.position(limit);
        k.flip();
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: g */
    public AudioProcessor.C6705a mo1409g(AudioProcessor.C6705a aVar) {
        int[] iArr = this.f25109i;
        if (iArr == null) {
            return AudioProcessor.C6705a.f25050e;
        }
        if (aVar.f25053c == 2) {
            boolean z = aVar.f25052b != iArr.length;
            int i = 0;
            while (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 < aVar.f25052b) {
                    z |= i2 != i;
                    i++;
                } else {
                    throw new AudioProcessor.C6706b(aVar);
                }
            }
            if (z) {
                return new AudioProcessor.C6705a(aVar.f25051a, iArr.length, 2);
            }
            return AudioProcessor.C6705a.f25050e;
        }
        throw new AudioProcessor.C6706b(aVar);
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: h */
    public void mo1408h() {
        this.f25110j = this.f25109i;
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: j */
    public void mo1407j() {
        this.f25110j = null;
        this.f25109i = null;
    }
}
