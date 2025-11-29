package com.google.android.exoplayer2.audio;

import androidx.annotation.CallSuper;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public abstract class BaseAudioProcessor implements AudioProcessor {

    /* renamed from: a */
    public AudioProcessor.AudioFormat f14623a;

    /* renamed from: b */
    public AudioProcessor.AudioFormat f14624b;

    /* renamed from: c */
    public AudioProcessor.AudioFormat f14625c;

    /* renamed from: d */
    public AudioProcessor.AudioFormat f14626d;

    /* renamed from: e */
    public ByteBuffer f14627e;

    /* renamed from: f */
    public ByteBuffer f14628f;

    /* renamed from: g */
    public boolean f14629g;

    public BaseAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.f14561a;
        this.f14627e = byteBuffer;
        this.f14628f = byteBuffer;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f14562a;
        this.f14625c = audioFormat;
        this.f14626d = audioFormat;
        this.f14623a = audioFormat;
        this.f14624b = audioFormat;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public final AudioProcessor.AudioFormat mo29627a(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        this.f14625c = audioFormat;
        this.f14626d = mo29613b(audioFormat);
        return isActive() ? this.f14626d : AudioProcessor.AudioFormat.f14562a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public final void mo29626b() {
        this.f14629g = true;
        mo29610f();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    @CallSuper
    /* renamed from: c */
    public boolean mo29612c() {
        return this.f14629g && this.f14628f == AudioProcessor.f14561a;
    }

    /* renamed from: d */
    public final boolean m29822d() {
        return this.f14628f.hasRemaining();
    }

    /* renamed from: e */
    public void mo29611e() {
    }

    /* renamed from: f */
    public void mo29610f() {
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void flush() {
        this.f14628f = AudioProcessor.f14561a;
        this.f14629g = false;
        this.f14623a = this.f14625c;
        this.f14624b = this.f14626d;
        mo29611e();
    }

    /* renamed from: g */
    public void mo29609g() {
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f14626d != AudioProcessor.AudioFormat.f14562a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f14627e = AudioProcessor.f14561a;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f14562a;
        this.f14625c = audioFormat;
        this.f14626d = audioFormat;
        this.f14623a = audioFormat;
        this.f14624b = audioFormat;
        mo29609g();
    }

    /* renamed from: b */
    public AudioProcessor.AudioFormat mo29613b(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        return AudioProcessor.AudioFormat.f14562a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    @CallSuper
    /* renamed from: a */
    public ByteBuffer mo29616a() {
        ByteBuffer byteBuffer = this.f14628f;
        this.f14628f = AudioProcessor.f14561a;
        return byteBuffer;
    }

    /* renamed from: a */
    public final ByteBuffer m29823a(int i) {
        if (this.f14627e.capacity() < i) {
            this.f14627e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f14627e.clear();
        }
        ByteBuffer byteBuffer = this.f14627e;
        this.f14628f = byteBuffer;
        return byteBuffer;
    }
}
