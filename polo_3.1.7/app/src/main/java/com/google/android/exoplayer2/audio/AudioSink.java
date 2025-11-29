package com.google.android.exoplayer2.audio;

import android.support.annotation.Nullable;
import e.j.a.a.i0.h;
import e.j.a.a.i0.o;
import e.j.a.a.u;
import java.nio.ByteBuffer;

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

        public InitializationException(int i2, int i3, int i4, int i5) {
            super("AudioTrack init failed: " + i2 + ", Config(" + i3 + ", " + i4 + ", " + i5 + ")");
            this.audioTrackState = i2;
        }
    }

    /* loaded from: classes.dex */
    public static final class WriteException extends Exception {
        public final int errorCode;

        public WriteException(int i2) {
            super("AudioTrack write failed: " + i2);
            this.errorCode = i2;
        }
    }

    /* loaded from: classes.dex */
    public interface a {
        void a();

        void a(int i2, long j, long j2);

        void onAudioSessionId(int i2);
    }

    long a(boolean z);

    u a(u uVar);

    void a(float f2);

    void a(int i2);

    void a(int i2, int i3, int i4, int i5, @Nullable int[] iArr, int i6, int i7) throws ConfigurationException;

    void a(a aVar);

    void a(h hVar);

    void a(o oVar);

    boolean a();

    boolean a(int i2, int i3);

    boolean a(ByteBuffer byteBuffer, long j) throws InitializationException, WriteException;

    u b();

    void c() throws WriteException;

    boolean d();

    void e();

    void f();

    void pause();

    void play();

    void release();

    void reset();
}
