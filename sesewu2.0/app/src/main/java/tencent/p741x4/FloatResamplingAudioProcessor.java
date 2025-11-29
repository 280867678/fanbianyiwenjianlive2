package tencent.p741x4;

import java.nio.ByteBuffer;
import tencent.p741x4.AudioProcessor;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.x4.b0 */
/* loaded from: classes.dex */
public final class FloatResamplingAudioProcessor extends BaseAudioProcessor {

    /* renamed from: i */
    public static final int f24914i = Float.floatToIntBits(Float.NaN);

    /* renamed from: l */
    public static void m1460l(int i, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i * 4.656612875245797E-10d));
        if (floatToIntBits == f24914i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: e */
    public void mo1410e(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int i2 = this.f25102b.f25053c;
        if (i2 == 536870912) {
            byteBuffer2 = m1411k((i / 3) * 4);
            while (position < limit) {
                m1460l(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), byteBuffer2);
                position += 3;
            }
        } else if (i2 == 805306368) {
            byteBuffer2 = m1411k(i);
            while (position < limit) {
                m1460l((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), byteBuffer2);
                position += 4;
            }
        } else {
            throw new IllegalStateException();
        }
        byteBuffer.position(byteBuffer.limit());
        byteBuffer2.flip();
    }

    @Override // tencent.p741x4.BaseAudioProcessor
    /* renamed from: g */
    public AudioProcessor.C6705a mo1409g(AudioProcessor.C6705a aVar) {
        int i = aVar.f25053c;
        if (!C6958m0.m646G(i)) {
            throw new AudioProcessor.C6706b(aVar);
        } else if (i != 4) {
            return new AudioProcessor.C6705a(aVar.f25051a, aVar.f25052b, 4);
        } else {
            return AudioProcessor.C6705a.f25050e;
        }
    }
}
