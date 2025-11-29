package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.C2493ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.i */
/* loaded from: classes.dex */
final class FloatResamplingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    private static final int f13509b = Float.floatToIntBits(Float.NaN);

    /* renamed from: c */
    private static final double f13510c = 4.656612875245797E-10d;

    /* renamed from: d */
    private int f13511d = -1;

    /* renamed from: e */
    private int f13512e = -1;

    /* renamed from: f */
    private int f13513f = 0;

    /* renamed from: g */
    private ByteBuffer f13514g = f13323a;

    /* renamed from: h */
    private ByteBuffer f13515h = f13323a;

    /* renamed from: i */
    private boolean f13516i;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo23424c() {
        return 4;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23427a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (!C2493ab.m20332d(i3)) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f13511d == i && this.f13512e == i2 && this.f13513f == i3) {
            return false;
        } else {
            this.f13511d = i;
            this.f13512e = i2;
            this.f13513f = i3;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23429a() {
        return C2493ab.m20332d(this.f13513f);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo23425b() {
        return this.f13512e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo23423d() {
        return this.f13511d;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo23426a(ByteBuffer byteBuffer) {
        boolean z = this.f13513f == 1073741824;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (!z) {
            i = (i / 3) * 4;
        }
        if (this.f13514g.capacity() < i) {
            this.f13514g = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f13514g.clear();
        }
        if (z) {
            while (position < limit) {
                m23502a((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), this.f13514g);
                position += 4;
            }
        } else {
            while (position < limit) {
                m23502a(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), this.f13514g);
                position += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.f13514g.flip();
        this.f13515h = this.f13514g;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo23422e() {
        this.f13516i = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo23421f() {
        ByteBuffer byteBuffer = this.f13515h;
        this.f13515h = f13323a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo23420g() {
        return this.f13516i && this.f13515h == f13323a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo23419h() {
        this.f13515h = f13323a;
        this.f13516i = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo23418i() {
        mo23419h();
        this.f13511d = -1;
        this.f13512e = -1;
        this.f13513f = 0;
        this.f13514g = f13323a;
    }

    /* renamed from: a */
    private static void m23502a(int i, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i * f13510c));
        if (floatToIntBits == f13509b) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }
}
