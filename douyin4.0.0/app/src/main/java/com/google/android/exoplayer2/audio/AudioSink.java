package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackParameters;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface AudioSink {

    /* renamed from: a */
    public static final long f15350a = Long.MIN_VALUE;

    /* renamed from: com.google.android.exoplayer2.audio.AudioSink$a */
    /* loaded from: classes.dex */
    public interface AbstractC2444a {
        /* renamed from: a */
        void mo26043a();

        /* renamed from: a */
        void mo26042a(int i);

        /* renamed from: a */
        void mo26041a(int i, long j, long j2);
    }

    /* renamed from: a */
    long mo26194a(boolean z);

    /* renamed from: a */
    PlaybackParameters mo26196a(PlaybackParameters uVar);

    /* renamed from: a */
    void mo26208a();

    /* renamed from: a */
    void mo26207a(float f);

    /* renamed from: a */
    void mo26205a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6) throws ConfigurationException;

    /* renamed from: a */
    void mo26199a(AbstractC2444a aVar);

    /* renamed from: a */
    void mo26197a(AudioAttributes aVar);

    /* renamed from: a */
    boolean mo26206a(int i);

    /* renamed from: a */
    boolean mo26195a(ByteBuffer byteBuffer, long j) throws InitializationException, WriteException;

    /* renamed from: b */
    void mo26193b();

    /* renamed from: b */
    void mo26192b(int i);

    /* renamed from: c */
    void mo26187c() throws WriteException;

    /* renamed from: c */
    void mo26186c(int i);

    /* renamed from: d */
    boolean mo26183d();

    /* renamed from: e */
    boolean mo26179e();

    /* renamed from: f */
    PlaybackParameters mo26176f();

    /* renamed from: g */
    void mo26174g();

    /* renamed from: h */
    void mo26173h();

    /* renamed from: i */
    void mo26172i();

    /* renamed from: j */
    void mo26171j();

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
