package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class TrimmingAudioProcessor extends BaseAudioProcessor {

    /* renamed from: h */
    public int f14818h;

    /* renamed from: i */
    public int f14819i;

    /* renamed from: j */
    public boolean f14820j;

    /* renamed from: k */
    public int f14821k;

    /* renamed from: l */
    public byte[] f14822l = Util.f19582f;

    /* renamed from: m */
    public int f14823m;

    /* renamed from: n */
    public long f14824n;

    /* renamed from: a */
    public void m29615a(int i, int i2) {
        this.f14818h = i;
        this.f14819i = i2;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: b */
    public AudioProcessor.AudioFormat mo29613b(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f14565d == 2) {
            this.f14820j = true;
            return (this.f14818h == 0 && this.f14819i == 0) ? AudioProcessor.AudioFormat.f14562a : audioFormat;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public boolean mo29612c() {
        return super.mo29612c() && this.f14823m == 0;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: e */
    public void mo29611e() {
        if (this.f14820j) {
            this.f14820j = false;
            int i = this.f14819i;
            int i2 = this.f14623a.f14566e;
            this.f14822l = new byte[i * i2];
            this.f14821k = this.f14818h * i2;
        }
        this.f14823m = 0;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: f */
    public void mo29610f() {
        int i;
        if (this.f14820j) {
            if (this.f14823m > 0) {
                this.f14824n += i / this.f14623a.f14566e;
            }
            this.f14823m = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: g */
    public void mo29609g() {
        this.f14822l = Util.f19582f;
    }

    /* renamed from: h */
    public long m29608h() {
        return this.f14824n;
    }

    /* renamed from: i */
    public void m29607i() {
        this.f14824n = 0L;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo29614a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i != 0) {
            int min = Math.min(i, this.f14821k);
            this.f14824n += min / this.f14623a.f14566e;
            this.f14821k -= min;
            byteBuffer.position(position + min);
            if (this.f14821k <= 0) {
                int i2 = i - min;
                int length = (this.f14823m + i2) - this.f14822l.length;
                ByteBuffer a = m29823a(length);
                int a2 = Util.m25361a(length, 0, this.f14823m);
                a.put(this.f14822l, 0, a2);
                int a3 = Util.m25361a(length - a2, 0, i2);
                byteBuffer.limit(byteBuffer.position() + a3);
                a.put(byteBuffer);
                byteBuffer.limit(limit);
                int i3 = i2 - a3;
                this.f14823m -= a2;
                byte[] bArr = this.f14822l;
                System.arraycopy(bArr, a2, bArr, 0, this.f14823m);
                byteBuffer.get(this.f14822l, this.f14823m, i3);
                this.f14823m += i3;
                a.flip();
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor, com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public ByteBuffer mo29616a() {
        int i;
        if (super.mo29612c() && (i = this.f14823m) > 0) {
            m29823a(i).put(this.f14822l, 0, this.f14823m).flip();
            this.f14823m = 0;
        }
        return super.mo29616a();
    }
}
