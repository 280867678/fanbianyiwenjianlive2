package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public final class SonicAudioProcessor implements AudioProcessor {

    /* renamed from: d */
    public AudioProcessor.AudioFormat f14796d;

    /* renamed from: e */
    public AudioProcessor.AudioFormat f14797e;

    /* renamed from: f */
    public AudioProcessor.AudioFormat f14798f;

    /* renamed from: g */
    public AudioProcessor.AudioFormat f14799g;

    /* renamed from: h */
    public boolean f14800h;
    @Nullable

    /* renamed from: i */
    public Sonic f14801i;

    /* renamed from: m */
    public long f14805m;

    /* renamed from: n */
    public long f14806n;

    /* renamed from: o */
    public boolean f14807o;

    /* renamed from: b */
    public float f14794b = 1.0f;

    /* renamed from: c */
    public float f14795c = 1.0f;

    /* renamed from: j */
    public ByteBuffer f14802j = AudioProcessor.f14561a;

    /* renamed from: k */
    public ShortBuffer f14803k = this.f14802j.asShortBuffer();

    /* renamed from: l */
    public ByteBuffer f14804l = AudioProcessor.f14561a;

    /* renamed from: a */
    public int f14793a = -1;

    public SonicAudioProcessor() {
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f14562a;
        this.f14796d = audioFormat;
        this.f14797e = audioFormat;
        this.f14798f = audioFormat;
        this.f14799g = audioFormat;
    }

    /* renamed from: a */
    public void m29629a(float f) {
        if (this.f14795c != f) {
            this.f14795c = f;
            this.f14800h = true;
        }
    }

    /* renamed from: b */
    public void m29625b(float f) {
        if (this.f14794b != f) {
            this.f14794b = f;
            this.f14800h = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public boolean mo29612c() {
        Sonic sonic;
        return this.f14807o && ((sonic = this.f14801i) == null || sonic.m29641b() == 0);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            this.f14798f = this.f14796d;
            this.f14799g = this.f14797e;
            if (this.f14800h) {
                AudioProcessor.AudioFormat audioFormat = this.f14798f;
                this.f14801i = new Sonic(audioFormat.f14563b, audioFormat.f14564c, this.f14794b, this.f14795c, this.f14799g.f14563b);
            } else {
                Sonic sonic = this.f14801i;
                if (sonic != null) {
                    sonic.m29652a();
                }
            }
        }
        this.f14804l = AudioProcessor.f14561a;
        this.f14805m = 0L;
        this.f14806n = 0L;
        this.f14807o = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f14797e.f14563b != -1 && (Math.abs(this.f14794b - 1.0f) >= 1.0E-4f || Math.abs(this.f14795c - 1.0f) >= 1.0E-4f || this.f14797e.f14563b != this.f14796d.f14563b);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.f14794b = 1.0f;
        this.f14795c = 1.0f;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f14562a;
        this.f14796d = audioFormat;
        this.f14797e = audioFormat;
        this.f14798f = audioFormat;
        this.f14799g = audioFormat;
        this.f14802j = AudioProcessor.f14561a;
        this.f14803k = this.f14802j.asShortBuffer();
        this.f14804l = AudioProcessor.f14561a;
        this.f14793a = -1;
        this.f14800h = false;
        this.f14801i = null;
        this.f14805m = 0L;
        this.f14806n = 0L;
        this.f14807o = false;
    }

    /* renamed from: a */
    public long m29628a(long j) {
        if (this.f14806n < 1024) {
            return (long) (this.f14794b * j);
        }
        long j2 = this.f14805m;
        Sonic sonic = this.f14801i;
        Assertions.m25717a(sonic);
        long c = j2 - sonic.m29635c();
        int i = this.f14799g.f14563b;
        int i2 = this.f14798f.f14563b;
        if (i == i2) {
            return Util.m25282c(j, c, this.f14806n);
        }
        return Util.m25282c(j, c * i, this.f14806n * i2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public void mo29626b() {
        Sonic sonic = this.f14801i;
        if (sonic != null) {
            sonic.m29630e();
        }
        this.f14807o = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public AudioProcessor.AudioFormat mo29627a(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f14565d == 2) {
            int i = this.f14793a;
            if (i == -1) {
                i = audioFormat.f14563b;
            }
            this.f14796d = audioFormat;
            this.f14797e = new AudioProcessor.AudioFormat(i, audioFormat.f14564c, 2);
            this.f14800h = true;
            return this.f14797e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo29614a(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            Sonic sonic = this.f14801i;
            Assertions.m25717a(sonic);
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f14805m += remaining;
            sonic.m29639b(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public ByteBuffer mo29616a() {
        int b;
        Sonic sonic = this.f14801i;
        if (sonic != null && (b = sonic.m29641b()) > 0) {
            if (this.f14802j.capacity() < b) {
                this.f14802j = ByteBuffer.allocateDirect(b).order(ByteOrder.nativeOrder());
                this.f14803k = this.f14802j.asShortBuffer();
            } else {
                this.f14802j.clear();
                this.f14803k.clear();
            }
            sonic.m29646a(this.f14803k);
            this.f14806n += b;
            this.f14802j.limit(b);
            this.f14804l = this.f14802j;
        }
        ByteBuffer byteBuffer = this.f14804l;
        this.f14804l = AudioProcessor.f14561a;
        return byteBuffer;
    }
}
