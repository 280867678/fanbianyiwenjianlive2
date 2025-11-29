package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.AudioTrackPositionTracker;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.lody.virtual.p369os.VUserHandle;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: a */
    public static boolean f14653a;

    /* renamed from: A */
    public long f14654A;

    /* renamed from: B */
    public long f14655B;

    /* renamed from: C */
    public long f14656C;

    /* renamed from: D */
    public long f14657D;

    /* renamed from: E */
    public int f14658E;

    /* renamed from: F */
    public boolean f14659F;

    /* renamed from: G */
    public boolean f14660G;

    /* renamed from: H */
    public long f14661H;

    /* renamed from: I */
    public float f14662I;

    /* renamed from: J */
    public AudioProcessor[] f14663J;

    /* renamed from: K */
    public ByteBuffer[] f14664K;
    @Nullable

    /* renamed from: L */
    public ByteBuffer f14665L;

    /* renamed from: M */
    public int f14666M;
    @Nullable

    /* renamed from: N */
    public ByteBuffer f14667N;

    /* renamed from: O */
    public byte[] f14668O;

    /* renamed from: P */
    public int f14669P;

    /* renamed from: Q */
    public int f14670Q;

    /* renamed from: R */
    public boolean f14671R;

    /* renamed from: S */
    public boolean f14672S;

    /* renamed from: T */
    public boolean f14673T;

    /* renamed from: U */
    public boolean f14674U;

    /* renamed from: V */
    public int f14675V;

    /* renamed from: W */
    public AuxEffectInfo f14676W;

    /* renamed from: X */
    public boolean f14677X;

    /* renamed from: Y */
    public long f14678Y;

    /* renamed from: Z */
    public boolean f14679Z;

    /* renamed from: aa */
    public boolean f14680aa;
    @Nullable

    /* renamed from: b */
    public final AudioCapabilities f14681b;

    /* renamed from: c */
    public final AudioProcessorChain f14682c;

    /* renamed from: d */
    public final boolean f14683d;

    /* renamed from: e */
    public final ChannelMappingAudioProcessor f14684e;

    /* renamed from: f */
    public final TrimmingAudioProcessor f14685f;

    /* renamed from: g */
    public final AudioProcessor[] f14686g;

    /* renamed from: h */
    public final AudioProcessor[] f14687h;

    /* renamed from: i */
    public final ConditionVariable f14688i;

    /* renamed from: j */
    public final AudioTrackPositionTracker f14689j;

    /* renamed from: k */
    public final ArrayDeque<MediaPositionParameters> f14690k;

    /* renamed from: l */
    public final boolean f14691l;

    /* renamed from: m */
    public final int f14692m;

    /* renamed from: n */
    public StreamEventCallbackV29 f14693n;

    /* renamed from: o */
    public final PendingExceptionHolder<AudioSink.InitializationException> f14694o;

    /* renamed from: p */
    public final PendingExceptionHolder<AudioSink.WriteException> f14695p;
    @Nullable

    /* renamed from: q */
    public AudioSink.Listener f14696q;
    @Nullable

    /* renamed from: r */
    public Configuration f14697r;

    /* renamed from: s */
    public Configuration f14698s;
    @Nullable

    /* renamed from: t */
    public AudioTrack f14699t;

    /* renamed from: u */
    public AudioAttributes f14700u;
    @Nullable

    /* renamed from: v */
    public MediaPositionParameters f14701v;

    /* renamed from: w */
    public MediaPositionParameters f14702w;

    /* renamed from: x */
    public PlaybackParameters f14703x;
    @Nullable

    /* renamed from: y */
    public ByteBuffer f14704y;

    /* renamed from: z */
    public int f14705z;

    /* loaded from: classes.dex */
    public interface AudioProcessorChain {
        /* renamed from: a */
        long mo29738a(long j);

        /* renamed from: a */
        PlaybackParameters mo29737a(PlaybackParameters playbackParameters);

        /* renamed from: a */
        boolean mo29736a(boolean z);

        /* renamed from: a */
        AudioProcessor[] mo29739a();

        /* renamed from: b */
        long mo29735b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Configuration {

        /* renamed from: a */
        public final Format f14707a;

        /* renamed from: b */
        public final int f14708b;

        /* renamed from: c */
        public final int f14709c;

        /* renamed from: d */
        public final int f14710d;

        /* renamed from: e */
        public final int f14711e;

        /* renamed from: f */
        public final int f14712f;

        /* renamed from: g */
        public final int f14713g;

        /* renamed from: h */
        public final int f14714h;

        /* renamed from: i */
        public final AudioProcessor[] f14715i;

        public Configuration(Format format, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, AudioProcessor[] audioProcessorArr) {
            this.f14707a = format;
            this.f14708b = i;
            this.f14709c = i2;
            this.f14710d = i3;
            this.f14711e = i4;
            this.f14712f = i5;
            this.f14713g = i6;
            this.f14715i = audioProcessorArr;
            this.f14714h = m29752a(i7, z);
        }

        /* renamed from: a */
        public boolean m29748a(Configuration configuration) {
            return configuration.f14709c == this.f14709c && configuration.f14713g == this.f14713g && configuration.f14711e == this.f14711e && configuration.f14712f == this.f14712f && configuration.f14710d == this.f14710d;
        }

        /* renamed from: b */
        public long m29745b(long j) {
            return (j * 1000000) / this.f14711e;
        }

        /* renamed from: c */
        public final AudioTrack m29742c(boolean z, AudioAttributes audioAttributes, int i) {
            return new AudioTrack(m29749a(audioAttributes, z), DefaultAudioSink.m29789b(this.f14711e, this.f14712f, this.f14713g), this.f14714h, 1, i);
        }

        /* renamed from: d */
        public long m29741d(long j) {
            return (j * 1000000) / this.f14707a.f13946z;
        }

        /* renamed from: a */
        public long m29751a(long j) {
            return (j * this.f14711e) / 1000000;
        }

        /* renamed from: b */
        public final AudioTrack m29744b(boolean z, AudioAttributes audioAttributes, int i) {
            int i2 = Util.f19577a;
            if (i2 >= 29) {
                return m29740d(z, audioAttributes, i);
            }
            if (i2 >= 21) {
                return m29742c(z, audioAttributes, i);
            }
            return m29750a(audioAttributes, i);
        }

        /* renamed from: d */
        public final AudioTrack m29740d(boolean z, AudioAttributes audioAttributes, int i) {
            AudioFormat b = DefaultAudioSink.m29789b(this.f14711e, this.f14712f, this.f14713g);
            AudioAttributes a = m29749a(audioAttributes, z);
            boolean z2 = true;
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(a).setAudioFormat(b).setTransferMode(1).setBufferSizeInBytes(this.f14714h).setSessionId(i);
            if (this.f14709c != 1) {
                z2 = false;
            }
            return sessionId.setOffloadedPlayback(z2).build();
        }

        /* renamed from: a */
        public AudioTrack m29747a(boolean z, AudioAttributes audioAttributes, int i) throws AudioSink.InitializationException {
            try {
                AudioTrack b = m29744b(z, audioAttributes, i);
                int state = b.getState();
                if (state == 1) {
                    return b;
                }
                try {
                    b.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f14711e, this.f14712f, this.f14714h, this.f14707a, m29746b(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                throw new AudioSink.InitializationException(0, this.f14711e, this.f14712f, this.f14714h, this.f14707a, m29746b(), e);
            }
        }

        /* renamed from: c */
        public final int m29743c(long j) {
            int d = DefaultAudioSink.m29779d(this.f14713g);
            if (this.f14713g == 5) {
                d *= 2;
            }
            return (int) ((j * d) / 1000000);
        }

        /* renamed from: b */
        public boolean m29746b() {
            return this.f14709c == 1;
        }

        /* renamed from: a */
        public final AudioTrack m29750a(AudioAttributes audioAttributes, int i) {
            int c = Util.m25284c(audioAttributes.f14545e);
            if (i == 0) {
                return new AudioTrack(c, this.f14711e, this.f14712f, this.f14713g, this.f14714h, 1);
            }
            return new AudioTrack(c, this.f14711e, this.f14712f, this.f14713g, this.f14714h, 1, i);
        }

        /* renamed from: a */
        public final int m29752a(int i, boolean z) {
            if (i != 0) {
                return i;
            }
            int i2 = this.f14709c;
            if (i2 == 0) {
                return m29753a(z ? 8.0f : 1.0f);
            } else if (i2 == 1) {
                return m29743c(50000000L);
            } else {
                if (i2 == 2) {
                    return m29743c(250000L);
                }
                throw new IllegalStateException();
            }
        }

        /* renamed from: a */
        public final int m29753a(float f) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f14711e, this.f14712f, this.f14713g);
            Assertions.m25710b(minBufferSize != -2);
            int a = Util.m25361a(minBufferSize * 4, ((int) m29751a(250000L)) * this.f14710d, Math.max(minBufferSize, ((int) m29751a(750000L)) * this.f14710d));
            return f != 1.0f ? Math.round(a * f) : a;
        }

        /* renamed from: a */
        public static AudioAttributes m29749a(AudioAttributes audioAttributes, boolean z) {
            if (z) {
                return m29754a();
            }
            return audioAttributes.m29889a();
        }

        /* renamed from: a */
        public static AudioAttributes m29754a() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }
    }

    /* loaded from: classes.dex */
    public static class DefaultAudioProcessorChain implements AudioProcessorChain {

        /* renamed from: a */
        public final AudioProcessor[] f14716a;

        /* renamed from: b */
        public final SilenceSkippingAudioProcessor f14717b;

        /* renamed from: c */
        public final SonicAudioProcessor f14718c;

        public DefaultAudioProcessorChain(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new SilenceSkippingAudioProcessor(), new SonicAudioProcessor());
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain
        /* renamed from: a */
        public AudioProcessor[] mo29739a() {
            return this.f14716a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain
        /* renamed from: b */
        public long mo29735b() {
            return this.f14717b.m29653h();
        }

        public DefaultAudioProcessorChain(AudioProcessor[] audioProcessorArr, SilenceSkippingAudioProcessor silenceSkippingAudioProcessor, SonicAudioProcessor sonicAudioProcessor) {
            this.f14716a = new AudioProcessor[audioProcessorArr.length + 2];
            System.arraycopy(audioProcessorArr, 0, this.f14716a, 0, audioProcessorArr.length);
            this.f14717b = silenceSkippingAudioProcessor;
            this.f14718c = sonicAudioProcessor;
            AudioProcessor[] audioProcessorArr2 = this.f14716a;
            audioProcessorArr2[audioProcessorArr.length] = silenceSkippingAudioProcessor;
            audioProcessorArr2[audioProcessorArr.length + 1] = sonicAudioProcessor;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain
        /* renamed from: a */
        public PlaybackParameters mo29737a(PlaybackParameters playbackParameters) {
            this.f14718c.m29625b(playbackParameters.f14191c);
            this.f14718c.m29629a(playbackParameters.f14192d);
            return playbackParameters;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain
        /* renamed from: a */
        public boolean mo29736a(boolean z) {
            this.f14717b.m29661a(z);
            return z;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioProcessorChain
        /* renamed from: a */
        public long mo29738a(long j) {
            return this.f14718c.m29628a(j);
        }
    }

    /* loaded from: classes.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MediaPositionParameters {

        /* renamed from: a */
        public final PlaybackParameters f14719a;

        /* renamed from: b */
        public final boolean f14720b;

        /* renamed from: c */
        public final long f14721c;

        /* renamed from: d */
        public final long f14722d;

        public MediaPositionParameters(PlaybackParameters playbackParameters, boolean z, long j, long j2) {
            this.f14719a = playbackParameters;
            this.f14720b = z;
            this.f14721c = j;
            this.f14722d = j2;
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface OffloadMode {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class StreamEventCallbackV29 {

        /* renamed from: a */
        public final Handler f14726a = new Handler();

        /* renamed from: b */
        public final AudioTrack.StreamEventCallback f14727b;

        public StreamEventCallbackV29() {
            this.f14727b = new AudioTrack.StreamEventCallback() { // from class: com.google.android.exoplayer2.audio.DefaultAudioSink.StreamEventCallbackV29.1
                @Override // android.media.AudioTrack.StreamEventCallback
                public void onDataRequest(AudioTrack audioTrack, int i) {
                    Assertions.m25710b(audioTrack == DefaultAudioSink.this.f14699t);
                    if (DefaultAudioSink.this.f14696q != null && DefaultAudioSink.this.f14673T) {
                        DefaultAudioSink.this.f14696q.mo29684b();
                    }
                }

                @Override // android.media.AudioTrack.StreamEventCallback
                public void onTearDown(@NonNull AudioTrack audioTrack) {
                    Assertions.m25710b(audioTrack == DefaultAudioSink.this.f14699t);
                    if (DefaultAudioSink.this.f14696q != null && DefaultAudioSink.this.f14673T) {
                        DefaultAudioSink.this.f14696q.mo29684b();
                    }
                }
            };
        }

        /* renamed from: a */
        public void m29727a(AudioTrack audioTrack) {
            final Handler handler = this.f14726a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new Executor() { // from class: c.b.a.a.b.l
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, this.f14727b);
        }

        /* renamed from: b */
        public void m29726b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f14727b);
            this.f14726a.removeCallbacksAndMessages(null);
        }
    }

    public DefaultAudioSink(@Nullable AudioCapabilities audioCapabilities, AudioProcessor[] audioProcessorArr) {
        this(audioCapabilities, audioProcessorArr, false);
    }

    /* renamed from: s */
    public static boolean m29761s() {
        return Util.f19577a >= 30 && Util.f19580d.startsWith("Pixel");
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
        if (m29762r()) {
            m29758v();
            if (this.f14689j.m29834d()) {
                this.f14699t.pause();
            }
            if (m29799a(this.f14699t)) {
                StreamEventCallbackV29 streamEventCallbackV29 = this.f14693n;
                Assertions.m25717a(streamEventCallbackV29);
                streamEventCallbackV29.m29726b(this.f14699t);
            }
            final AudioTrack audioTrack = this.f14699t;
            this.f14699t = null;
            if (Util.f19577a < 21 && !this.f14674U) {
                this.f14675V = 0;
            }
            Configuration configuration = this.f14697r;
            if (configuration != null) {
                this.f14698s = configuration;
                this.f14697r = null;
            }
            this.f14689j.m29828g();
            this.f14688i.close();
            new Thread("ExoPlayer:AudioTrackReleaseThread") { // from class: com.google.android.exoplayer2.audio.DefaultAudioSink.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                    } finally {
                        DefaultAudioSink.this.f14688i.open();
                    }
                }
            }.start();
        }
        this.f14695p.m29734a();
        this.f14694o.m29734a();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: h */
    public void mo29698h() {
        Assertions.m25710b(Util.f19577a >= 21);
        Assertions.m25710b(this.f14674U);
        if (!this.f14677X) {
            this.f14677X = true;
            flush();
        }
    }

    /* renamed from: i */
    public final AudioTrack m29771i() throws AudioSink.InitializationException {
        try {
            Configuration configuration = this.f14698s;
            Assertions.m25717a(configuration);
            return configuration.m29747a(this.f14677X, this.f14700u, this.f14675V);
        } catch (AudioSink.InitializationException e) {
            m29760t();
            AudioSink.Listener listener = this.f14696q;
            if (listener != null) {
                listener.mo29685a(e);
            }
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please submit an issue!!! */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m29770j() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
        /*
            r9 = this;
            int r0 = r9.f14670Q
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lb
            r9.f14670Q = r3
        L9:
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r4 = r9.f14670Q
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.f14663J
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.mo29626b()
        L1f:
            r9.m29778d(r7)
            boolean r0 = r4.mo29612c()
            if (r0 != 0) goto L29
            return r3
        L29:
            int r0 = r9.f14670Q
            int r0 = r0 + r2
            r9.f14670Q = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.f14667N
            if (r0 == 0) goto L3b
            r9.m29791a(r0, r7)
            java.nio.ByteBuffer r0 = r9.f14667N
            if (r0 == 0) goto L3b
            return r3
        L3b:
            r9.f14670Q = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.m29770j():boolean");
    }

    /* renamed from: k */
    public final void m29769k() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.f14663J;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                audioProcessor.flush();
                this.f14664K[i] = audioProcessor.mo29616a();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: l */
    public final PlaybackParameters m29768l() {
        return m29767m().f14719a;
    }

    /* renamed from: m */
    public final MediaPositionParameters m29767m() {
        MediaPositionParameters mediaPositionParameters = this.f14701v;
        if (mediaPositionParameters != null) {
            return mediaPositionParameters;
        }
        if (!this.f14690k.isEmpty()) {
            return this.f14690k.getLast();
        }
        return this.f14702w;
    }

    /* renamed from: n */
    public boolean m29766n() {
        return m29767m().f14720b;
    }

    /* renamed from: o */
    public final long m29765o() {
        Configuration configuration = this.f14698s;
        if (configuration.f14709c == 0) {
            return this.f14654A / configuration.f14708b;
        }
        return this.f14655B;
    }

    /* renamed from: p */
    public final long m29764p() {
        Configuration configuration = this.f14698s;
        if (configuration.f14709c == 0) {
            return this.f14656C / configuration.f14710d;
        }
        return this.f14657D;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.f14673T = false;
        if (m29762r() && this.f14689j.m29830f()) {
            this.f14699t.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.f14673T = true;
        if (m29762r()) {
            this.f14689j.m29824i();
            this.f14699t.play();
        }
    }

    /* renamed from: q */
    public final void m29763q() throws AudioSink.InitializationException {
        this.f14688i.block();
        this.f14699t = m29771i();
        if (m29799a(this.f14699t)) {
            m29787b(this.f14699t);
            AudioTrack audioTrack = this.f14699t;
            Format format = this.f14698s.f14707a;
            audioTrack.setOffloadDelayPadding(format.f13916B, format.f13917C);
        }
        this.f14675V = this.f14699t.getAudioSessionId();
        AudioTrackPositionTracker audioTrackPositionTracker = this.f14689j;
        AudioTrack audioTrack2 = this.f14699t;
        boolean z = this.f14698s.f14709c == 2;
        Configuration configuration = this.f14698s;
        audioTrackPositionTracker.m29840a(audioTrack2, z, configuration.f14713g, configuration.f14710d, configuration.f14714h);
        m29757w();
        int i = this.f14676W.f14621a;
        if (i != 0) {
            this.f14699t.attachAuxEffect(i);
            this.f14699t.setAuxEffectSendLevel(this.f14676W.f14622b);
        }
        this.f14660G = true;
    }

    /* renamed from: r */
    public final boolean m29762r() {
        return this.f14699t != null;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        flush();
        for (AudioProcessor audioProcessor : this.f14686g) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.f14687h) {
            audioProcessor2.reset();
        }
        this.f14673T = false;
        this.f14679Z = false;
    }

    /* renamed from: t */
    public final void m29760t() {
        if (this.f14698s.m29746b()) {
            this.f14679Z = true;
        }
    }

    /* renamed from: u */
    public final void m29759u() {
        if (!this.f14672S) {
            this.f14672S = true;
            this.f14689j.m29833d(m29764p());
            this.f14699t.stop();
            this.f14705z = 0;
        }
    }

    /* renamed from: v */
    public final void m29758v() {
        this.f14654A = 0L;
        this.f14655B = 0L;
        this.f14656C = 0L;
        this.f14657D = 0L;
        this.f14680aa = false;
        this.f14658E = 0;
        this.f14702w = new MediaPositionParameters(m29768l(), m29766n(), 0L, 0L);
        this.f14661H = 0L;
        this.f14701v = null;
        this.f14690k.clear();
        this.f14665L = null;
        this.f14666M = 0;
        this.f14667N = null;
        this.f14672S = false;
        this.f14671R = false;
        this.f14670Q = -1;
        this.f14704y = null;
        this.f14705z = 0;
        this.f14685f.m29607i();
        m29769k();
    }

    /* renamed from: w */
    public final void m29757w() {
        if (m29762r()) {
            if (Util.f19577a >= 21) {
                m29798a(this.f14699t, this.f14662I);
            } else {
                m29786b(this.f14699t, this.f14662I);
            }
        }
    }

    /* renamed from: x */
    public final void m29756x() {
        AudioProcessor[] audioProcessorArr = this.f14698s.f14715i;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : audioProcessorArr) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.f14663J = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.f14664K = new ByteBuffer[size];
        m29769k();
    }

    /* renamed from: y */
    public final boolean m29755y() {
        return !this.f14677X && "audio/raw".equals(this.f14698s.f14707a.f13932l) && !m29774f(this.f14698s.f14707a.f13915A);
    }

    public DefaultAudioSink(@Nullable AudioCapabilities audioCapabilities, AudioProcessor[] audioProcessorArr, boolean z) {
        this(audioCapabilities, new DefaultAudioProcessorChain(audioProcessorArr), z, false, 0);
    }

    /* renamed from: e */
    public static boolean m29776e(int i) {
        return (Util.f19577a >= 24 && i == -6) || i == -32;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: c */
    public boolean mo29703c() {
        return !m29762r() || (this.f14671R && !mo29706b());
    }

    /* renamed from: d */
    public final void m29778d(long j) throws AudioSink.WriteException {
        ByteBuffer byteBuffer;
        int length = this.f14663J.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f14664K[i - 1];
            } else {
                byteBuffer = this.f14665L;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f14561a;
                }
            }
            if (i == length) {
                m29791a(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.f14663J[i];
                if (i > this.f14670Q) {
                    audioProcessor.mo29614a(byteBuffer);
                }
                ByteBuffer a = audioProcessor.mo29616a();
                this.f14664K[i] = a;
                if (a.hasRemaining()) {
                    i++;
                }
            }
            if (!byteBuffer.hasRemaining()) {
                i--;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: f */
    public void mo29700f() throws AudioSink.WriteException {
        if (!this.f14671R && m29762r() && m29770j()) {
            m29759u();
            this.f14671R = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: g */
    public void mo29699g() {
        this.f14659F = true;
    }

    public DefaultAudioSink(@Nullable AudioCapabilities audioCapabilities, AudioProcessorChain audioProcessorChain, boolean z, boolean z2, int i) {
        this.f14681b = audioCapabilities;
        Assertions.m25717a(audioProcessorChain);
        this.f14682c = audioProcessorChain;
        this.f14683d = Util.f19577a >= 21 && z;
        this.f14691l = Util.f19577a >= 23 && z2;
        this.f14692m = Util.f19577a < 29 ? 0 : i;
        this.f14688i = new ConditionVariable(true);
        this.f14689j = new AudioTrackPositionTracker(new PositionTrackerListener());
        this.f14684e = new ChannelMappingAudioProcessor();
        this.f14685f = new TrimmingAudioProcessor();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new ResamplingAudioProcessor(), this.f14684e, this.f14685f);
        Collections.addAll(arrayList, audioProcessorChain.mo29739a());
        this.f14686g = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.f14687h = new AudioProcessor[]{new FloatResamplingAudioProcessor()};
        this.f14662I = 1.0f;
        this.f14700u = AudioAttributes.f14541a;
        this.f14675V = 0;
        this.f14676W = new AuxEffectInfo(0, 0.0f);
        this.f14702w = new MediaPositionParameters(PlaybackParameters.f14189a, false, 0L, 0L);
        this.f14703x = PlaybackParameters.f14189a;
        this.f14670Q = -1;
        this.f14663J = new AudioProcessor[0];
        this.f14664K = new ByteBuffer[0];
        this.f14690k = new ArrayDeque<>();
        this.f14694o = new PendingExceptionHolder<>(100L);
        this.f14695p = new PendingExceptionHolder<>(100L);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29710a(AudioSink.Listener listener) {
        this.f14696q = listener;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public int mo29705b(Format format) {
        if (!"audio/raw".equals(format.f13932l)) {
            return ((this.f14679Z || !m29795a(format, this.f14700u)) && !m29785b(format, this.f14681b)) ? 0 : 2;
        }
        if (!Util.m25272e(format.f13915A)) {
            int i = format.f13915A;
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid PCM encoding: ");
            sb.append(i);
            Log.m25592d("DefaultAudioSink", sb.toString());
            return 0;
        }
        int i2 = format.f13915A;
        return (i2 == 2 || (this.f14683d && i2 == 4)) ? 2 : 1;
    }

    /* renamed from: c */
    public final long m29781c(long j) {
        return j + this.f14698s.m29745b(this.f14682c.mo29735b());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: e */
    public void mo29701e() {
        if (Util.f19577a < 25) {
            flush();
            return;
        }
        this.f14695p.m29734a();
        this.f14694o.m29734a();
        if (m29762r()) {
            m29758v();
            if (this.f14689j.m29834d()) {
                this.f14699t.pause();
            }
            this.f14699t.flush();
            this.f14689j.m29828g();
            AudioTrackPositionTracker audioTrackPositionTracker = this.f14689j;
            AudioTrack audioTrack = this.f14699t;
            boolean z = this.f14698s.f14709c == 2;
            Configuration configuration = this.f14698s;
            audioTrackPositionTracker.m29840a(audioTrack, z, configuration.f14713g, configuration.f14710d, configuration.f14714h);
            this.f14660G = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo29714a(Format format) {
        return mo29705b(format) != 0;
    }

    /* renamed from: c */
    public static int m29782c(int i) {
        if (Util.f19577a <= 28) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (Util.f19577a <= 26 && "fugu".equals(Util.f19578b) && i == 1) {
            i = 2;
        }
        return Util.m25363a(i);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public long mo29707a(boolean z) {
        if (!m29762r() || this.f14660G) {
            return Long.MIN_VALUE;
        }
        return m29781c(m29788b(Math.min(this.f14689j.m29839a(z), this.f14698s.m29745b(m29764p()))));
    }

    /* renamed from: f */
    public final boolean m29774f(int i) {
        return this.f14683d && Util.m25276d(i);
    }

    /* loaded from: classes.dex */
    private final class PositionTrackerListener implements AudioTrackPositionTracker.Listener {
        public PositionTrackerListener() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        /* renamed from: a */
        public void mo29730a(long j, long j2, long j3, long j4) {
            long o = DefaultAudioSink.this.m29765o();
            long p = DefaultAudioSink.this.m29764p();
            StringBuilder sb = new StringBuilder(182);
            sb.append("Spurious audio timestamp (frame position mismatch): ");
            sb.append(j);
            sb.append(", ");
            sb.append(j2);
            sb.append(", ");
            sb.append(j3);
            sb.append(", ");
            sb.append(j4);
            sb.append(", ");
            sb.append(o);
            sb.append(", ");
            sb.append(p);
            String sb2 = sb.toString();
            if (!DefaultAudioSink.f14653a) {
                Log.m25592d("DefaultAudioSink", sb2);
                return;
            }
            throw new InvalidAudioTrackTimestampException(sb2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        /* renamed from: b */
        public void mo29728b(long j, long j2, long j3, long j4) {
            long o = DefaultAudioSink.this.m29765o();
            long p = DefaultAudioSink.this.m29764p();
            StringBuilder sb = new StringBuilder(180);
            sb.append("Spurious audio timestamp (system clock mismatch): ");
            sb.append(j);
            sb.append(", ");
            sb.append(j2);
            sb.append(", ");
            sb.append(j3);
            sb.append(", ");
            sb.append(j4);
            sb.append(", ");
            sb.append(o);
            sb.append(", ");
            sb.append(p);
            String sb2 = sb.toString();
            if (!DefaultAudioSink.f14653a) {
                Log.m25592d("DefaultAudioSink", sb2);
                return;
            }
            throw new InvalidAudioTrackTimestampException(sb2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        /* renamed from: a */
        public void mo29731a(long j) {
            if (DefaultAudioSink.this.f14696q != null) {
                DefaultAudioSink.this.f14696q.mo29686a(j);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        /* renamed from: b */
        public void mo29729b(long j) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Ignoring impossibly large audio latency: ");
            sb.append(j);
            Log.m25592d("DefaultAudioSink", sb.toString());
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.Listener
        /* renamed from: a */
        public void mo29732a(int i, long j) {
            if (DefaultAudioSink.this.f14696q != null) {
                DefaultAudioSink.this.f14696q.mo29687a(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f14678Y);
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29713a(Format format, int i, @Nullable int[] iArr) throws AudioSink.ConfigurationException {
        AudioProcessor[] audioProcessorArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        AudioProcessor[] audioProcessorArr2;
        int[] iArr2;
        if ("audio/raw".equals(format.f13932l)) {
            Assertions.m25714a(Util.m25272e(format.f13915A));
            i7 = Util.m25306b(format.f13915A, format.f13945y);
            if (m29774f(format.f13915A)) {
                audioProcessorArr2 = this.f14687h;
            } else {
                audioProcessorArr2 = this.f14686g;
            }
            this.f14685f.m29615a(format.f13916B, format.f13917C);
            if (Util.f19577a < 21 && format.f13945y == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i8 = 0; i8 < iArr2.length; i8++) {
                    iArr2[i8] = i8;
                }
            } else {
                iArr2 = iArr;
            }
            this.f14684e.m29821a(iArr2);
            AudioProcessor.AudioFormat audioFormat = new AudioProcessor.AudioFormat(format.f13946z, format.f13945y, format.f13915A);
            for (AudioProcessor audioProcessor : audioProcessorArr2) {
                try {
                    AudioProcessor.AudioFormat a = audioProcessor.mo29627a(audioFormat);
                    if (audioProcessor.isActive()) {
                        audioFormat = a;
                    }
                } catch (AudioProcessor.UnhandledAudioFormatException e) {
                    throw new AudioSink.ConfigurationException(e, format);
                }
            }
            int i9 = audioFormat.f14565d;
            int i10 = audioFormat.f14563b;
            i3 = Util.m25363a(audioFormat.f14564c);
            i5 = Util.m25306b(i9, audioFormat.f14564c);
            audioProcessorArr = audioProcessorArr2;
            i2 = i9;
            i6 = 0;
            i4 = i10;
        } else {
            AudioProcessor[] audioProcessorArr3 = new AudioProcessor[0];
            int i11 = format.f13946z;
            if (m29795a(format, this.f14700u)) {
                String str = format.f13932l;
                Assertions.m25717a(str);
                int d = MimeTypes.m25574d(str, format.f13929i);
                i3 = Util.m25363a(format.f13945y);
                audioProcessorArr = audioProcessorArr3;
                i2 = d;
                i7 = -1;
                i5 = -1;
                i4 = i11;
                i6 = 1;
            } else {
                Pair<Integer, Integer> a2 = m29794a(format, this.f14681b);
                if (a2 != null) {
                    i2 = ((Integer) a2.first).intValue();
                    i3 = ((Integer) a2.second).intValue();
                    audioProcessorArr = audioProcessorArr3;
                    i7 = -1;
                    i5 = -1;
                    i4 = i11;
                    i6 = 2;
                } else {
                    String valueOf = String.valueOf(format);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
                    sb.append("Unable to configure passthrough for: ");
                    sb.append(valueOf);
                    throw new AudioSink.ConfigurationException(sb.toString(), format);
                }
            }
        }
        if (i2 == 0) {
            String valueOf2 = String.valueOf(format);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 48);
            sb2.append("Invalid output encoding (mode=");
            sb2.append(i6);
            sb2.append(") for: ");
            sb2.append(valueOf2);
            throw new AudioSink.ConfigurationException(sb2.toString(), format);
        } else if (i3 != 0) {
            this.f14679Z = false;
            Configuration configuration = new Configuration(format, i7, i6, i5, i4, i3, i2, i, this.f14691l, audioProcessorArr);
            if (m29762r()) {
                this.f14697r = configuration;
            } else {
                this.f14698s = configuration;
            }
        } else {
            String valueOf3 = String.valueOf(format);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 54);
            sb3.append("Invalid output channel config (mode=");
            sb3.append(i6);
            sb3.append(") for: ");
            sb3.append(valueOf3);
            throw new AudioSink.ConfigurationException(sb3.toString(), format);
        }
    }

    /* renamed from: b */
    public final void m29787b(AudioTrack audioTrack) {
        if (this.f14693n == null) {
            this.f14693n = new StreamEventCallbackV29();
        }
        this.f14693n.m29727a(audioTrack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PendingExceptionHolder<T extends Exception> {

        /* renamed from: a */
        public final long f14723a;
        @Nullable

        /* renamed from: b */
        public T f14724b;

        /* renamed from: c */
        public long f14725c;

        public PendingExceptionHolder(long j) {
            this.f14723a = j;
        }

        /* renamed from: a */
        public void m29733a(T t) throws Exception {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f14724b == null) {
                this.f14724b = t;
                this.f14725c = this.f14723a + elapsedRealtime;
            }
            if (elapsedRealtime >= this.f14725c) {
                T t2 = this.f14724b;
                if (t2 != t) {
                    t2.addSuppressed(t);
                }
                T t3 = this.f14724b;
                m29734a();
                throw t3;
            }
        }

        /* renamed from: a */
        public void m29734a() {
            this.f14724b = null;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public boolean mo29706b() {
        return m29762r() && this.f14689j.m29831e(m29764p());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: d */
    public void mo29702d() {
        if (this.f14677X) {
            this.f14677X = false;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public void mo29704b(boolean z) {
        m29793a(m29768l(), z);
    }

    /* renamed from: d */
    public static int m29779d(int i) {
        switch (i) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return VUserHandle.PER_USER_RANGE;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
        }
    }

    /* renamed from: b */
    public final void m29784b(PlaybackParameters playbackParameters) {
        if (m29762r()) {
            try {
                this.f14699t.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(playbackParameters.f14191c).setPitch(playbackParameters.f14192d).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                Log.m25595b("DefaultAudioSink", "Failed to set playback params", e);
            }
            playbackParameters = new PlaybackParameters(this.f14699t.getPlaybackParams().getSpeed(), this.f14699t.getPlaybackParams().getPitch());
            this.f14689j.m29844a(playbackParameters.f14191c);
        }
        this.f14703x = playbackParameters;
    }

    /* renamed from: b */
    public final long m29788b(long j) {
        while (!this.f14690k.isEmpty() && j >= this.f14690k.getFirst().f14722d) {
            this.f14702w = this.f14690k.remove();
        }
        MediaPositionParameters mediaPositionParameters = this.f14702w;
        long j2 = j - mediaPositionParameters.f14722d;
        if (mediaPositionParameters.f14719a.equals(PlaybackParameters.f14189a)) {
            return this.f14702w.f14721c + j2;
        }
        if (this.f14690k.isEmpty()) {
            return this.f14702w.f14721c + this.f14682c.mo29738a(j2);
        }
        MediaPositionParameters first = this.f14690k.getFirst();
        return first.f14721c - Util.m25359a(first.f14722d - j, this.f14702w.f14719a.f14191c);
    }

    /* renamed from: b */
    public static boolean m29785b(Format format, @Nullable AudioCapabilities audioCapabilities) {
        return m29794a(format, audioCapabilities) != null;
    }

    /* renamed from: b */
    public static void m29786b(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* renamed from: b */
    public static AudioFormat m29789b(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo29708a(ByteBuffer byteBuffer, long j, int i) throws AudioSink.InitializationException, AudioSink.WriteException {
        ByteBuffer byteBuffer2 = this.f14665L;
        Assertions.m25714a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f14697r != null) {
            if (!m29770j()) {
                return false;
            }
            if (!this.f14697r.m29748a(this.f14698s)) {
                m29759u();
                if (mo29706b()) {
                    return false;
                }
                flush();
            } else {
                this.f14698s = this.f14697r;
                this.f14697r = null;
                if (m29799a(this.f14699t)) {
                    this.f14699t.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f14699t;
                    Format format = this.f14698s.f14707a;
                    audioTrack.setOffloadDelayPadding(format.f13916B, format.f13917C);
                    this.f14680aa = true;
                }
            }
            m29800a(j);
        }
        if (!m29762r()) {
            try {
                m29763q();
            } catch (AudioSink.InitializationException e) {
                if (!e.f14571b) {
                    this.f14694o.m29733a(e);
                    return false;
                }
                throw e;
            }
        }
        this.f14694o.m29734a();
        if (this.f14660G) {
            this.f14661H = Math.max(0L, j);
            this.f14659F = false;
            this.f14660G = false;
            if (this.f14691l && Util.f19577a >= 23) {
                m29784b(this.f14703x);
            }
            m29800a(j);
            if (this.f14673T) {
                play();
            }
        }
        if (!this.f14689j.m29827g(m29764p())) {
            return false;
        }
        if (this.f14665L == null) {
            Assertions.m25714a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            Configuration configuration = this.f14698s;
            if (configuration.f14709c != 0 && this.f14658E == 0) {
                this.f14658E = m29801a(configuration.f14713g, byteBuffer);
                if (this.f14658E == 0) {
                    return true;
                }
            }
            if (this.f14701v != null) {
                if (!m29770j()) {
                    return false;
                }
                m29800a(j);
                this.f14701v = null;
            }
            long d = this.f14661H + this.f14698s.m29741d(m29765o() - this.f14685f.m29608h());
            if (!this.f14659F && Math.abs(d - j) > 200000) {
                this.f14696q.mo29685a(new AudioSink.UnexpectedDiscontinuityException(j, d));
                this.f14659F = true;
            }
            if (this.f14659F) {
                if (!m29770j()) {
                    return false;
                }
                long j2 = j - d;
                this.f14661H += j2;
                this.f14659F = false;
                m29800a(j);
                AudioSink.Listener listener = this.f14696q;
                if (!(listener == null || j2 == 0)) {
                    listener.mo29688a();
                }
            }
            if (this.f14698s.f14709c == 0) {
                this.f14654A += byteBuffer.remaining();
            } else {
                this.f14655B += this.f14658E * i;
            }
            this.f14665L = byteBuffer;
            this.f14666M = i;
        }
        m29778d(j);
        if (!this.f14665L.hasRemaining()) {
            this.f14665L = null;
            this.f14666M = 0;
            return true;
        } else if (!this.f14689j.m29829f(m29764p())) {
            return false;
        } else {
            Log.m25592d("DefaultAudioSink", "Resetting stalled audio track");
            flush();
            return true;
        }
    }

    /* renamed from: a */
    public final void m29791a(ByteBuffer byteBuffer, long j) throws AudioSink.WriteException {
        int i;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f14667N;
            boolean z = true;
            if (byteBuffer2 != null) {
                Assertions.m25714a(byteBuffer2 == byteBuffer);
            } else {
                this.f14667N = byteBuffer;
                if (Util.f19577a < 21) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = this.f14668O;
                    if (bArr == null || bArr.length < remaining) {
                        this.f14668O = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.f14668O, 0, remaining);
                    byteBuffer.position(position);
                    this.f14669P = 0;
                }
            }
            int remaining2 = byteBuffer.remaining();
            if (Util.f19577a < 21) {
                int b = this.f14689j.m29837b(this.f14656C);
                if (b > 0) {
                    i = this.f14699t.write(this.f14668O, this.f14669P, Math.min(remaining2, b));
                    if (i > 0) {
                        this.f14669P += i;
                        byteBuffer.position(byteBuffer.position() + i);
                    }
                } else {
                    i = 0;
                }
            } else if (this.f14677X) {
                Assertions.m25710b(j != -9223372036854775807L);
                i = m29796a(this.f14699t, byteBuffer, remaining2, j);
            } else {
                i = m29797a(this.f14699t, byteBuffer, remaining2);
            }
            this.f14678Y = SystemClock.elapsedRealtime();
            if (i < 0) {
                boolean e = m29776e(i);
                if (e) {
                    m29760t();
                }
                AudioSink.WriteException writeException = new AudioSink.WriteException(i, this.f14698s.f14707a, e);
                AudioSink.Listener listener = this.f14696q;
                if (listener != null) {
                    listener.mo29685a(writeException);
                }
                if (!writeException.f14576b) {
                    this.f14695p.m29733a(writeException);
                    return;
                }
                throw writeException;
            }
            this.f14695p.m29734a();
            if (m29799a(this.f14699t)) {
                if (this.f14657D > 0) {
                    this.f14680aa = false;
                }
                if (this.f14673T && this.f14696q != null && i < remaining2 && !this.f14680aa) {
                    this.f14696q.mo29683b(this.f14689j.m29835c(this.f14657D));
                }
            }
            if (this.f14698s.f14709c == 0) {
                this.f14656C += i;
            }
            if (i == remaining2) {
                if (this.f14698s.f14709c != 0) {
                    if (byteBuffer != this.f14665L) {
                        z = false;
                    }
                    Assertions.m25710b(z);
                    this.f14657D += this.f14658E * this.f14666M;
                }
                this.f14667N = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29712a(PlaybackParameters playbackParameters) {
        PlaybackParameters playbackParameters2 = new PlaybackParameters(Util.m25364a(playbackParameters.f14191c, 0.1f, 8.0f), Util.m25364a(playbackParameters.f14192d, 0.1f, 8.0f));
        if (!this.f14691l || Util.f19577a < 23) {
            m29793a(playbackParameters2, m29766n());
        } else {
            m29784b(playbackParameters2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public PlaybackParameters mo29717a() {
        if (this.f14691l) {
            return this.f14703x;
        }
        return m29768l();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29711a(AudioAttributes audioAttributes) {
        if (!this.f14700u.equals(audioAttributes)) {
            this.f14700u = audioAttributes;
            if (!this.f14677X) {
                flush();
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29715a(int i) {
        if (this.f14675V != i) {
            this.f14675V = i;
            this.f14674U = i != 0;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29709a(AuxEffectInfo auxEffectInfo) {
        if (!this.f14676W.equals(auxEffectInfo)) {
            int i = auxEffectInfo.f14621a;
            float f = auxEffectInfo.f14622b;
            AudioTrack audioTrack = this.f14699t;
            if (audioTrack != null) {
                if (this.f14676W.f14621a != i) {
                    audioTrack.attachAuxEffect(i);
                }
                if (i != 0) {
                    this.f14699t.setAuxEffectSendLevel(f);
                }
            }
            this.f14676W = auxEffectInfo;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo29716a(float f) {
        if (this.f14662I != f) {
            this.f14662I = f;
            m29757w();
        }
    }

    /* renamed from: a */
    public final void m29793a(PlaybackParameters playbackParameters, boolean z) {
        MediaPositionParameters m = m29767m();
        if (!playbackParameters.equals(m.f14719a) || z != m.f14720b) {
            MediaPositionParameters mediaPositionParameters = new MediaPositionParameters(playbackParameters, z, -9223372036854775807L, -9223372036854775807L);
            if (m29762r()) {
                this.f14701v = mediaPositionParameters;
            } else {
                this.f14702w = mediaPositionParameters;
            }
        }
    }

    /* renamed from: a */
    public final void m29800a(long j) {
        PlaybackParameters playbackParameters;
        if (m29755y()) {
            playbackParameters = this.f14682c.mo29737a(m29768l());
        } else {
            playbackParameters = PlaybackParameters.f14189a;
        }
        PlaybackParameters playbackParameters2 = playbackParameters;
        boolean a = m29755y() ? this.f14682c.mo29736a(m29766n()) : false;
        this.f14690k.add(new MediaPositionParameters(playbackParameters2, a, Math.max(0L, j), this.f14698s.m29745b(m29764p())));
        m29756x();
        AudioSink.Listener listener = this.f14696q;
        if (listener != null) {
            listener.onSkipSilenceEnabledChanged(a);
        }
    }

    @Nullable
    /* renamed from: a */
    public static Pair<Integer, Integer> m29794a(Format format, @Nullable AudioCapabilities audioCapabilities) {
        if (audioCapabilities == null) {
            return null;
        }
        String str = format.f13932l;
        Assertions.m25717a(str);
        int d = MimeTypes.m25574d(str, format.f13929i);
        int i = 6;
        if (!(d == 5 || d == 6 || d == 18 || d == 17 || d == 7 || d == 8 || d == 14)) {
            return null;
        }
        if (d == 18 && !audioCapabilities.m29886a(18)) {
            d = 6;
        } else if (d == 8 && !audioCapabilities.m29886a(8)) {
            d = 7;
        }
        if (!audioCapabilities.m29886a(d)) {
            return null;
        }
        if (d != 18) {
            i = format.f13945y;
            if (i > audioCapabilities.m29882c()) {
                return null;
            }
        } else if (Util.f19577a >= 29 && (i = m29803a(18, format.f13946z)) == 0) {
            Log.m25592d("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
            return null;
        }
        int c = m29782c(i);
        if (c == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(d), Integer.valueOf(c));
    }

    /* renamed from: a */
    public static int m29803a(int i, int i2) {
        AudioAttributes build = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i3 = 8; i3 > 0; i3--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(Util.m25363a(i3)).build(), build)) {
                return i3;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public final boolean m29795a(Format format, AudioAttributes audioAttributes) {
        int a;
        if (Util.f19577a < 29 || this.f14692m == 0) {
            return false;
        }
        String str = format.f13932l;
        Assertions.m25717a(str);
        int d = MimeTypes.m25574d(str, format.f13929i);
        if (d == 0 || (a = Util.m25363a(format.f13945y)) == 0 || !AudioManager.isOffloadedPlaybackSupported(m29789b(format.f13946z, a, d), audioAttributes.m29889a())) {
            return false;
        }
        return !(format.f13916B != 0 || format.f13917C != 0) || !(this.f14692m == 1) || m29761s();
    }

    /* renamed from: a */
    public static boolean m29799a(AudioTrack audioTrack) {
        return Util.f19577a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* renamed from: a */
    public static int m29801a(int i, ByteBuffer byteBuffer) {
        switch (i) {
            case 5:
            case 6:
            case 18:
                return Ac3Util.m29897b(byteBuffer);
            case 7:
            case 8:
                return DtsUtil.m29724a(byteBuffer);
            case 9:
                int d = MpegAudioUtil.m29673d(Util.m25326a(byteBuffer, byteBuffer.position()));
                if (d != -1) {
                    return d;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 13:
            default:
                StringBuilder sb = new StringBuilder(38);
                sb.append("Unexpected audio encoding: ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
            case 14:
                int a = Ac3Util.m29901a(byteBuffer);
                if (a == -1) {
                    return 0;
                }
                return Ac3Util.m29900a(byteBuffer, a) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return Ac4Util.m29891a(byteBuffer);
        }
    }

    /* renamed from: a */
    public static int m29797a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    /* renamed from: a */
    public final int m29796a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (Util.f19577a >= 26) {
            return audioTrack.write(byteBuffer, i, 1, j * 1000);
        }
        if (this.f14704y == null) {
            this.f14704y = ByteBuffer.allocate(16);
            this.f14704y.order(ByteOrder.BIG_ENDIAN);
            this.f14704y.putInt(1431633921);
        }
        if (this.f14705z == 0) {
            this.f14704y.putInt(4, i);
            this.f14704y.putLong(8, j * 1000);
            this.f14704y.position(0);
            this.f14705z = i;
        }
        int remaining = this.f14704y.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.f14704y, remaining, 1);
            if (write < 0) {
                this.f14705z = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int a = m29797a(audioTrack, byteBuffer, i);
        if (a < 0) {
            this.f14705z = 0;
            return a;
        }
        this.f14705z -= a;
        return a;
    }

    /* renamed from: a */
    public static void m29798a(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }
}
