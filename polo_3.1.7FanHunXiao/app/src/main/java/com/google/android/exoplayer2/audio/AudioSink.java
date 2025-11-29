package com.google.android.exoplayer2.audio;

import android.support.annotation.Nullable;
import java.nio.ByteBuffer;
import p067e.p170j.p171a.p172a.PlaybackParameters;
import p067e.p170j.p171a.p172a.p174i0.AudioAttributes;
import p067e.p170j.p171a.p172a.p174i0.AuxEffectInfo;

/* loaded from: classes.dex */
public interface AudioSink {

    /* loaded from: classes.dex */
    public static final class ConfigurationException extends Exception {
        public ConfigurationException(Throwable th) {
            super(th);
        }

        public ConfigurationException(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static final class InitializationException extends Exception {
        public final int audioTrackState;

        public InitializationException(int i, int i2, int i3, int i4) {
            super("AudioTrack init failed: " + i + ", Config(" + i2 + ", " + i3 + ", " + i4 + ")");
            this.audioTrackState = i;
        }
    }

    /* loaded from: classes.dex */
    public static final class WriteException extends Exception {
        public final int errorCode;

        public WriteException(int i) {
            super("AudioTrack write failed: " + i);
            this.errorCode = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.AudioSink$a */
    /* loaded from: classes.dex */
    public interface AbstractC1434a {
        /* renamed from: a */
        void mo8575a();

        /* renamed from: a */
        void mo8574a(int i, long j, long j2);

        void onAudioSessionId(int i);
    }

    /* renamed from: a */
    long mo19230a(boolean z);

    /* renamed from: a */
    PlaybackParameters mo19232a(PlaybackParameters uVar);

    /* renamed from: a */
    void mo19246a(float f);

    /* renamed from: a */
    void mo19245a(int i);

    /* renamed from: a */
    void mo19243a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6) throws ConfigurationException;

    /* renamed from: a */
    void mo19236a(AbstractC1434a aVar);

    /* renamed from: a */
    void mo19234a(AudioAttributes hVar);

    /* renamed from: a */
    void mo19233a(AuxEffectInfo oVar);

    /* renamed from: a */
    boolean mo19247a();

    /* renamed from: a */
    boolean mo19244a(int i, int i2);

    /* renamed from: a */
    boolean mo19231a(ByteBuffer byteBuffer, long j) throws InitializationException, WriteException;

    /* renamed from: b */
    PlaybackParameters mo19229b();

    /* renamed from: c */
    void mo19223c() throws WriteException;

    /* renamed from: d */
    boolean mo19219d();

    /* renamed from: e */
    void mo19216e();

    /* renamed from: f */
    void mo19213f();

    void pause();

    void play();

    void release();

    void reset();
}
