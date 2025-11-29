package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.C2855ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.p */
/* loaded from: classes.dex */
final class TrimmingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    private boolean f15658b;

    /* renamed from: c */
    private int f15659c;

    /* renamed from: d */
    private int f15660d;

    /* renamed from: g */
    private int f15663g;

    /* renamed from: k */
    private int f15667k;

    /* renamed from: l */
    private boolean f15668l;

    /* renamed from: h */
    private ByteBuffer f15664h = f15349a;

    /* renamed from: i */
    private ByteBuffer f15665i = f15349a;

    /* renamed from: e */
    private int f15661e = -1;

    /* renamed from: f */
    private int f15662f = -1;

    /* renamed from: j */
    private byte[] f15666j = new byte[0];

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo26009c() {
        return 2;
    }

    /* renamed from: a */
    public void m26013a(int i, int i2) {
        this.f15659c = i;
        this.f15660d = i2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26012a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            this.f15661e = i2;
            this.f15662f = i;
            int i4 = this.f15660d;
            this.f15666j = new byte[i4 * i2 * 2];
            this.f15667k = 0;
            int i5 = this.f15659c;
            this.f15663g = i2 * i5 * 2;
            boolean z = this.f15658b;
            this.f15658b = (i5 == 0 && i4 == 0) ? false : true;
            return z != this.f15658b;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26014a() {
        return this.f15658b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo26010b() {
        return this.f15661e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo26008d() {
        return this.f15662f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo26011a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int min = Math.min(i, this.f15663g);
        this.f15663g -= min;
        byteBuffer.position(position + min);
        if (this.f15663g <= 0) {
            int i2 = i - min;
            int length = (this.f15667k + i2) - this.f15666j.length;
            if (this.f15664h.capacity() < length) {
                this.f15664h = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
            } else {
                this.f15664h.clear();
            }
            int a = C2855ab.m22974a(length, 0, this.f15667k);
            this.f15664h.put(this.f15666j, 0, a);
            int a2 = C2855ab.m22974a(length - a, 0, i2);
            byteBuffer.limit(byteBuffer.position() + a2);
            this.f15664h.put(byteBuffer);
            byteBuffer.limit(limit);
            int i3 = i2 - a2;
            this.f15667k -= a;
            byte[] bArr = this.f15666j;
            System.arraycopy(bArr, a, bArr, 0, this.f15667k);
            byteBuffer.get(this.f15666j, this.f15667k, i3);
            this.f15667k += i3;
            this.f15664h.flip();
            this.f15665i = this.f15664h;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo26007e() {
        this.f15668l = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo26006f() {
        ByteBuffer byteBuffer = this.f15665i;
        this.f15665i = f15349a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo26005g() {
        return this.f15668l && this.f15665i == f15349a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo26004h() {
        this.f15665i = f15349a;
        this.f15668l = false;
        this.f15663g = 0;
        this.f15667k = 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo26003i() {
        mo26004h();
        this.f15664h = f15349a;
        this.f15661e = -1;
        this.f15662f = -1;
        this.f15666j = new byte[0];
    }
}
