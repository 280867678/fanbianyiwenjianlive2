package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.C6812ad;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.j */
/* loaded from: classes4.dex */
final class C5996j implements AudioProcessor {

    /* renamed from: b */
    private static final int f17518b = Float.floatToIntBits(Float.NaN);

    /* renamed from: c */
    private static final double f17519c = 4.656612875245797E-10d;

    /* renamed from: d */
    private int f17520d = -1;

    /* renamed from: e */
    private int f17521e = -1;

    /* renamed from: f */
    private int f17522f = 0;

    /* renamed from: g */
    private ByteBuffer f17523g = f17312a;

    /* renamed from: h */
    private ByteBuffer f17524h = f17312a;

    /* renamed from: i */
    private boolean f17525i;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo50790c() {
        return 4;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50793a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (!C6812ad.m47740d(i3)) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f17520d == i && this.f17521e == i2 && this.f17522f == i3) {
            return false;
        } else {
            this.f17520d = i;
            this.f17521e = i2;
            this.f17522f = i3;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50795a() {
        return C6812ad.m47740d(this.f17522f);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo50791b() {
        return this.f17521e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo50789d() {
        return this.f17520d;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo50792a(ByteBuffer byteBuffer) {
        boolean z = this.f17522f == 1073741824;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (!z) {
            i = (i / 3) * 4;
        }
        if (this.f17523g.capacity() < i) {
            this.f17523g = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f17523g.clear();
        }
        if (z) {
            while (position < limit) {
                m50868a((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), this.f17523g);
                position += 4;
            }
        } else {
            while (position < limit) {
                m50868a(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), this.f17523g);
                position += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.f17523g.flip();
        this.f17524h = this.f17523g;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo50788e() {
        this.f17525i = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo50787f() {
        ByteBuffer byteBuffer = this.f17524h;
        this.f17524h = f17312a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo50786g() {
        return this.f17525i && this.f17524h == f17312a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo50785h() {
        this.f17524h = f17312a;
        this.f17525i = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo50784i() {
        mo50785h();
        this.f17520d = -1;
        this.f17521e = -1;
        this.f17522f = 0;
        this.f17523g = f17312a;
    }

    /* renamed from: a */
    private static void m50868a(int i, ByteBuffer byteBuffer) {
        double d = i;
        Double.isNaN(d);
        int floatToIntBits = Float.floatToIntBits((float) (d * f17519c));
        if (floatToIntBits == f17518b) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }
}
