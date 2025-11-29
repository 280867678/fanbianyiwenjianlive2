package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.C2855ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.i */
/* loaded from: classes.dex */
final class FloatResamplingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    private static final int f15535b = Float.floatToIntBits(Float.NaN);

    /* renamed from: c */
    private static final double f15536c = 4.656612875245797E-10d;

    /* renamed from: d */
    private int f15537d = -1;

    /* renamed from: e */
    private int f15538e = -1;

    /* renamed from: f */
    private int f15539f = 0;

    /* renamed from: g */
    private ByteBuffer f15540g = f15349a;

    /* renamed from: h */
    private ByteBuffer f15541h = f15349a;

    /* renamed from: i */
    private boolean f15542i;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo26009c() {
        return 4;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26012a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (!C2855ab.m22917d(i3)) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f15537d == i && this.f15538e == i2 && this.f15539f == i3) {
            return false;
        } else {
            this.f15537d = i;
            this.f15538e = i2;
            this.f15539f = i3;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26014a() {
        return C2855ab.m22917d(this.f15539f);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo26010b() {
        return this.f15538e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo26008d() {
        return this.f15537d;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo26011a(ByteBuffer byteBuffer) {
        boolean z = this.f15539f == 1073741824;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (!z) {
            i = (i / 3) * 4;
        }
        if (this.f15540g.capacity() < i) {
            this.f15540g = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f15540g.clear();
        }
        if (z) {
            while (position < limit) {
                m26087a((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), this.f15540g);
                position += 4;
            }
        } else {
            while (position < limit) {
                m26087a(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), this.f15540g);
                position += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.f15540g.flip();
        this.f15541h = this.f15540g;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo26007e() {
        this.f15542i = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo26006f() {
        ByteBuffer byteBuffer = this.f15541h;
        this.f15541h = f15349a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo26005g() {
        return this.f15542i && this.f15541h == f15349a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo26004h() {
        this.f15541h = f15349a;
        this.f15542i = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo26003i() {
        mo26004h();
        this.f15537d = -1;
        this.f15538e = -1;
        this.f15539f = 0;
        this.f15540g = f15349a;
    }

    /* renamed from: a */
    private static void m26087a(int i, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i * f15536c));
        if (floatToIntBits == f15535b) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }
}
