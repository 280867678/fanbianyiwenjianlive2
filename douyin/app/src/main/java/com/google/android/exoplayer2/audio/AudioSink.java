package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.s;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface AudioSink {

    /* renamed from: a  reason: collision with root package name */
    public static final long f4461a = Long.MIN_VALUE;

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

    /* loaded from: classes.dex */
    public interface a {
        void a();

        void a(int i);

        void a(int i, long j, long j2);
    }

    long a(boolean z);

    s a(s sVar);

    void a();

    void a(float f);

    void a(int i);

    void a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6) throws ConfigurationException;

    void a(a aVar);

    void a(com.google.android.exoplayer2.audio.a aVar);

    boolean a(ByteBuffer byteBuffer, long j) throws InitializationException, WriteException;

    void b(int i);

    boolean b();

    s c();

    boolean c(int i);

    void d() throws WriteException;

    boolean e();

    void f();

    void g();

    void pause();

    void play();

    void release();
}
