package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackParameters;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface AudioSink {

    /* renamed from: a */
    public static final long f13324a = Long.MIN_VALUE;

    /* renamed from: com.google.android.exoplayer2.audio.AudioSink$a */
    /* loaded from: classes.dex */
    public interface AbstractC2082a {
        /* renamed from: a */
        void mo23458a();

        /* renamed from: a */
        void mo23457a(int i);

        /* renamed from: a */
        void mo23456a(int i, long j, long j2);
    }

    /* renamed from: a */
    long mo23609a(boolean z);

    /* renamed from: a */
    PlaybackParameters mo23611a(PlaybackParameters uVar);

    /* renamed from: a */
    void mo23623a();

    /* renamed from: a */
    void mo23622a(float f);

    /* renamed from: a */
    void mo23620a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6) throws ConfigurationException;

    /* renamed from: a */
    void mo23614a(AbstractC2082a aVar);

    /* renamed from: a */
    void mo23612a(AudioAttributes aVar);

    /* renamed from: a */
    boolean mo23621a(int i);

    /* renamed from: a */
    boolean mo23610a(ByteBuffer byteBuffer, long j) throws InitializationException, WriteException;

    /* renamed from: b */
    void mo23608b();

    /* renamed from: b */
    void mo23607b(int i);

    /* renamed from: c */
    void mo23602c() throws WriteException;

    /* renamed from: c */
    void mo23601c(int i);

    /* renamed from: d */
    boolean mo23598d();

    /* renamed from: e */
    boolean mo23594e();

    /* renamed from: f */
    PlaybackParameters mo23591f();

    /* renamed from: g */
    void mo23589g();

    /* renamed from: h */
    void mo23588h();

    /* renamed from: i */
    void mo23587i();

    /* renamed from: j */
    void mo23586j();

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
}
