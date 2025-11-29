package com.google.android.exoplayer2.audio;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6849v;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public interface AudioSink {

    /* renamed from: a */
    public static final long f17313a = Long.MIN_VALUE;

    /* renamed from: com.google.android.exoplayer2.audio.AudioSink$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5963a {
        /* renamed from: a */
        void mo50824a();

        /* renamed from: a */
        void mo50823a(int i);

        /* renamed from: a */
        void mo50822a(int i, long j, long j2);
    }

    /* renamed from: a */
    long mo50985a(boolean z);

    /* renamed from: a */
    C6849v mo50987a(C6849v vVar);

    /* renamed from: a */
    void mo50999a();

    /* renamed from: a */
    void mo50998a(float f);

    /* renamed from: a */
    void mo50996a(int i, int i2, int i3, int i4, @AbstractC0209ag int[] iArr, int i5, int i6) throws ConfigurationException;

    /* renamed from: a */
    void mo50990a(AbstractC5963a aVar);

    /* renamed from: a */
    void mo50988a(C5974b bVar);

    /* renamed from: a */
    boolean mo50997a(int i);

    /* renamed from: a */
    boolean mo50986a(ByteBuffer byteBuffer, long j) throws InitializationException, WriteException;

    /* renamed from: b */
    void mo50984b();

    /* renamed from: b */
    void mo50983b(int i);

    /* renamed from: c */
    void mo50978c() throws WriteException;

    /* renamed from: c */
    void mo50977c(int i);

    /* renamed from: d */
    boolean mo50974d();

    /* renamed from: e */
    boolean mo50970e();

    /* renamed from: f */
    C6849v mo50967f();

    /* renamed from: g */
    void mo50965g();

    /* renamed from: h */
    void mo50964h();

    /* renamed from: i */
    void mo50963i();

    /* renamed from: j */
    void mo50962j();

    /* loaded from: classes4.dex */
    public static final class ConfigurationException extends Exception {
        public ConfigurationException(Throwable th) {
            super(th);
        }

        public ConfigurationException(String str) {
            super(str);
        }
    }

    /* loaded from: classes4.dex */
    public static final class InitializationException extends Exception {
        public final int audioTrackState;

        public InitializationException(int i, int i2, int i3, int i4) {
            super("AudioTrack init failed: " + i + ", Config(" + i2 + ", " + i3 + ", " + i4 + ")");
            this.audioTrackState = i;
        }
    }

    /* loaded from: classes4.dex */
    public static final class WriteException extends Exception {
        public final int errorCode;

        public WriteException(int i) {
            super("AudioTrack write failed: " + i);
            this.errorCode = i;
        }
    }
}
