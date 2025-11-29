package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface AudioSink {

    /* loaded from: classes.dex */
    public static final class InitializationException extends Exception {

        /* renamed from: a */
        public final int f14570a;

        /* renamed from: b */
        public final boolean f14571b;

        /* renamed from: c */
        public final Format f14572c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public InitializationException(int r4, int r5, int r6, int r7, com.google.android.exoplayer2.Format r8, boolean r9, @androidx.annotation.Nullable java.lang.Exception r10) {
            /*
                r3 = this;
                if (r9 == 0) goto L5
                java.lang.String r0 = " (recoverable)"
                goto L7
            L5:
                java.lang.String r0 = ""
            L7:
                int r1 = r0.length()
                int r1 = r1 + 80
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                java.lang.String r1 = "AudioTrack init failed "
                r2.append(r1)
                r2.append(r4)
                java.lang.String r1 = " "
                r2.append(r1)
                java.lang.String r1 = "Config("
                r2.append(r1)
                r2.append(r5)
                java.lang.String r5 = ", "
                r2.append(r5)
                r2.append(r6)
                r2.append(r5)
                r2.append(r7)
                java.lang.String r5 = ")"
                r2.append(r5)
                r2.append(r0)
                java.lang.String r5 = r2.toString()
                r3.<init>(r5, r10)
                r3.f14570a = r4
                r3.f14571b = r9
                r3.f14572c = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.AudioSink.InitializationException.<init>(int, int, int, int, com.google.android.exoplayer2.Format, boolean, java.lang.Exception):void");
        }
    }

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo29688a();

        /* renamed from: a */
        void mo29687a(int i, long j, long j2);

        /* renamed from: a */
        void mo29686a(long j);

        /* renamed from: a */
        void mo29685a(Exception exc);

        /* renamed from: b */
        void mo29684b();

        /* renamed from: b */
        void mo29683b(long j);

        void onSkipSilenceEnabledChanged(boolean z);
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface SinkFormatSupport {
    }

    /* loaded from: classes.dex */
    public static final class UnexpectedDiscontinuityException extends Exception {

        /* renamed from: a */
        public final long f14573a;

        /* renamed from: b */
        public final long f14574b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public UnexpectedDiscontinuityException(long r3, long r5) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 103(0x67, float:1.44E-43)
                r0.<init>(r1)
                java.lang.String r1 = "Unexpected audio track timestamp discontinuity: expected "
                r0.append(r1)
                r0.append(r5)
                java.lang.String r1 = ", got "
                r0.append(r1)
                r0.append(r3)
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                r2.f14573a = r3
                r2.f14574b = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.AudioSink.UnexpectedDiscontinuityException.<init>(long, long):void");
        }
    }

    /* loaded from: classes.dex */
    public static final class WriteException extends Exception {

        /* renamed from: a */
        public final int f14575a;

        /* renamed from: b */
        public final boolean f14576b;

        /* renamed from: c */
        public final Format f14577c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public WriteException(int r3, com.google.android.exoplayer2.Format r4, boolean r5) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 36
                r0.<init>(r1)
                java.lang.String r1 = "AudioTrack write failed: "
                r0.append(r1)
                r0.append(r3)
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                r2.f14576b = r5
                r2.f14575a = r3
                r2.f14577c = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.AudioSink.WriteException.<init>(int, com.google.android.exoplayer2.Format, boolean):void");
        }
    }

    /* renamed from: a */
    long mo29707a(boolean z);

    /* renamed from: a */
    PlaybackParameters mo29717a();

    /* renamed from: a */
    void mo29716a(float f);

    /* renamed from: a */
    void mo29715a(int i);

    /* renamed from: a */
    void mo29713a(Format format, int i, @Nullable int[] iArr) throws ConfigurationException;

    /* renamed from: a */
    void mo29712a(PlaybackParameters playbackParameters);

    /* renamed from: a */
    void mo29711a(AudioAttributes audioAttributes);

    /* renamed from: a */
    void mo29710a(Listener listener);

    /* renamed from: a */
    void mo29709a(AuxEffectInfo auxEffectInfo);

    /* renamed from: a */
    boolean mo29714a(Format format);

    /* renamed from: a */
    boolean mo29708a(ByteBuffer byteBuffer, long j, int i) throws InitializationException, WriteException;

    /* renamed from: b */
    int mo29705b(Format format);

    /* renamed from: b */
    void mo29704b(boolean z);

    /* renamed from: b */
    boolean mo29706b();

    /* renamed from: c */
    boolean mo29703c();

    /* renamed from: d */
    void mo29702d();

    /* renamed from: e */
    void mo29701e();

    /* renamed from: f */
    void mo29700f() throws WriteException;

    void flush();

    /* renamed from: g */
    void mo29699g();

    /* renamed from: h */
    void mo29698h();

    void pause();

    void play();

    void reset();

    /* loaded from: classes.dex */
    public static final class ConfigurationException extends Exception {

        /* renamed from: a */
        public final Format f14569a;

        public ConfigurationException(Throwable th, Format format) {
            super(th);
            this.f14569a = format;
        }

        public ConfigurationException(String str, Format format) {
            super(str);
            this.f14569a = format;
        }
    }
}
