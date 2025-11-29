package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.audio.AudioSink;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class ForwardingAudioSink implements AudioSink {

    /* renamed from: a */
    public final AudioSink f14732a;

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29710a(AudioSink.Listener listener) {
        this.f14732a.mo29710a(listener);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public int mo29705b(Format format) {
        return this.f14732a.mo29705b(format);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: c */
    public boolean mo29703c() {
        return this.f14732a.mo29703c();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: d */
    public void mo29702d() {
        this.f14732a.mo29702d();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: e */
    public void mo29701e() {
        this.f14732a.mo29701e();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: f */
    public void mo29700f() throws AudioSink.WriteException {
        this.f14732a.mo29700f();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
        this.f14732a.flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: g */
    public void mo29699g() {
        this.f14732a.mo29699g();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: h */
    public void mo29698h() {
        this.f14732a.mo29698h();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.f14732a.pause();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.f14732a.play();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        this.f14732a.reset();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo29714a(Format format) {
        return this.f14732a.mo29714a(format);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public boolean mo29706b() {
        return this.f14732a.mo29706b();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public long mo29707a(boolean z) {
        return this.f14732a.mo29707a(z);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public void mo29704b(boolean z) {
        this.f14732a.mo29704b(z);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29713a(Format format, int i, @Nullable int[] iArr) throws AudioSink.ConfigurationException {
        this.f14732a.mo29713a(format, i, iArr);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo29708a(ByteBuffer byteBuffer, long j, int i) throws AudioSink.InitializationException, AudioSink.WriteException {
        return this.f14732a.mo29708a(byteBuffer, j, i);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29712a(PlaybackParameters playbackParameters) {
        this.f14732a.mo29712a(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public PlaybackParameters mo29717a() {
        return this.f14732a.mo29717a();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29711a(AudioAttributes audioAttributes) {
        this.f14732a.mo29711a(audioAttributes);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29715a(int i) {
        this.f14732a.mo29715a(i);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29709a(AuxEffectInfo auxEffectInfo) {
        this.f14732a.mo29709a(auxEffectInfo);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29716a(float f) {
        this.f14732a.mo29716a(f);
    }
}
