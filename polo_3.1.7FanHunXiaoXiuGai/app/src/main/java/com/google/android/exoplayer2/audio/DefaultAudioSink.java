package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p067e.p170j.p171a.p172a.PlaybackParameters;
import p067e.p170j.p171a.p172a.p174i0.Ac3Util;
import p067e.p170j.p171a.p172a.p174i0.AudioAttributes;
import p067e.p170j.p171a.p172a.p174i0.AudioCapabilities;
import p067e.p170j.p171a.p172a.p174i0.AudioTrackPositionTracker;
import p067e.p170j.p171a.p172a.p174i0.AuxEffectInfo;
import p067e.p170j.p171a.p172a.p174i0.ChannelMappingAudioProcessor;
import p067e.p170j.p171a.p172a.p174i0.DtsUtil;
import p067e.p170j.p171a.p172a.p174i0.FloatResamplingAudioProcessor;
import p067e.p170j.p171a.p172a.p174i0.ResamplingAudioProcessor;
import p067e.p170j.p171a.p172a.p174i0.SilenceSkippingAudioProcessor;
import p067e.p170j.p171a.p172a.p174i0.SonicAudioProcessor;
import p067e.p170j.p171a.p172a.p174i0.TrimmingAudioProcessor;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: a0 */
    public static boolean f3270a0 = false;

    /* renamed from: b0 */
    public static boolean f3271b0 = false;

    /* renamed from: A */
    public long f3272A;
    @Nullable

    /* renamed from: B */
    public ByteBuffer f3273B;

    /* renamed from: C */
    public int f3274C;

    /* renamed from: D */
    public int f3275D;

    /* renamed from: E */
    public long f3276E;

    /* renamed from: F */
    public long f3277F;

    /* renamed from: G */
    public int f3278G;

    /* renamed from: H */
    public long f3279H;

    /* renamed from: I */
    public long f3280I;

    /* renamed from: J */
    public int f3281J;

    /* renamed from: K */
    public int f3282K;

    /* renamed from: L */
    public long f3283L;

    /* renamed from: M */
    public float f3284M;

    /* renamed from: N */
    public AudioProcessor[] f3285N;

    /* renamed from: O */
    public ByteBuffer[] f3286O;
    @Nullable

    /* renamed from: P */
    public ByteBuffer f3287P;
    @Nullable

    /* renamed from: Q */
    public ByteBuffer f3288Q;

    /* renamed from: R */
    public byte[] f3289R;

    /* renamed from: S */
    public int f3290S;

    /* renamed from: T */
    public int f3291T;

    /* renamed from: U */
    public boolean f3292U;

    /* renamed from: V */
    public boolean f3293V;

    /* renamed from: W */
    public int f3294W;

    /* renamed from: X */
    public AuxEffectInfo f3295X;

    /* renamed from: Y */
    public boolean f3296Y;

    /* renamed from: Z */
    public long f3297Z;
    @Nullable

    /* renamed from: a */
    public final AudioCapabilities f3298a;

    /* renamed from: b */
    public final AbstractC1437c f3299b;

    /* renamed from: c */
    public final boolean f3300c;

    /* renamed from: d */
    public final ChannelMappingAudioProcessor f3301d;

    /* renamed from: e */
    public final TrimmingAudioProcessor f3302e;

    /* renamed from: f */
    public final AudioProcessor[] f3303f;

    /* renamed from: g */
    public final AudioProcessor[] f3304g;

    /* renamed from: h */
    public final ConditionVariable f3305h;

    /* renamed from: i */
    public final AudioTrackPositionTracker f3306i;

    /* renamed from: j */
    public final ArrayDeque<C1439e> f3307j;
    @Nullable

    /* renamed from: k */
    public AudioSink.AbstractC1434a f3308k;
    @Nullable

    /* renamed from: l */
    public AudioTrack f3309l;

    /* renamed from: m */
    public AudioTrack f3310m;

    /* renamed from: n */
    public boolean f3311n;

    /* renamed from: o */
    public boolean f3312o;

    /* renamed from: p */
    public int f3313p;

    /* renamed from: q */
    public int f3314q;

    /* renamed from: r */
    public int f3315r;

    /* renamed from: s */
    public int f3316s;

    /* renamed from: t */
    public AudioAttributes f3317t;

    /* renamed from: u */
    public boolean f3318u;

    /* renamed from: v */
    public boolean f3319v;

    /* renamed from: w */
    public int f3320w;
    @Nullable

    /* renamed from: x */
    public PlaybackParameters f3321x;

    /* renamed from: y */
    public PlaybackParameters f3322y;

    /* renamed from: z */
    public long f3323z;

    /* loaded from: classes.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public /* synthetic */ InvalidAudioTrackTimestampException(String str, C1435a aVar) {
            this(str);
        }

        public InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$a */
    /* loaded from: classes.dex */
    public class C1435a extends Thread {

        /* renamed from: b */
        public final /* synthetic */ AudioTrack f3324b;

        public C1435a(AudioTrack audioTrack) {
            this.f3324b = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f3324b.flush();
                this.f3324b.release();
            } finally {
                DefaultAudioSink.this.f3305h.open();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$b */
    /* loaded from: classes.dex */
    public class C1436b extends Thread {

        /* renamed from: b */
        public final /* synthetic */ AudioTrack f3326b;

        public C1436b(DefaultAudioSink defaultAudioSink, AudioTrack audioTrack) {
            this.f3326b = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f3326b.release();
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$c */
    /* loaded from: classes.dex */
    public interface AbstractC1437c {
        /* renamed from: a */
        long mo19198a();

        /* renamed from: a */
        long mo19197a(long j);

        /* renamed from: a */
        PlaybackParameters mo19196a(PlaybackParameters uVar);

        /* renamed from: b */
        AudioProcessor[] mo19195b();
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$e */
    /* loaded from: classes.dex */
    public static final class C1439e {

        /* renamed from: a */
        public final PlaybackParameters f3330a;

        /* renamed from: b */
        public final long f3331b;

        /* renamed from: c */
        public final long f3332c;

        public /* synthetic */ C1439e(PlaybackParameters uVar, long j, long j2, C1435a aVar) {
            this(uVar, j, j2);
        }

        public C1439e(PlaybackParameters uVar, long j, long j2) {
            this.f3330a = uVar;
            this.f3331b = j;
            this.f3332c = j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$f */
    /* loaded from: classes.dex */
    public final class C1440f implements AudioTrackPositionTracker.AbstractC4375a {
        public C1440f() {
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioTrackPositionTracker.AbstractC4375a
        /* renamed from: a */
        public void mo8601a(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m19206l() + ", " + DefaultAudioSink.this.m19205m();
            if (!DefaultAudioSink.f3271b0) {
                C4646o.m6182d("AudioTrack", str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str, null);
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioTrackPositionTracker.AbstractC4375a
        /* renamed from: b */
        public void mo8600b(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m19206l() + ", " + DefaultAudioSink.this.m19205m();
            if (!DefaultAudioSink.f3271b0) {
                C4646o.m6182d("AudioTrack", str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str, null);
        }

        public /* synthetic */ C1440f(DefaultAudioSink defaultAudioSink, C1435a aVar) {
            this();
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioTrackPositionTracker.AbstractC4375a
        /* renamed from: a */
        public void mo8602a(long j) {
            C4646o.m6182d("AudioTrack", "Ignoring impossibly large audio latency: " + j);
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioTrackPositionTracker.AbstractC4375a
        /* renamed from: a */
        public void mo8603a(int i, long j) {
            if (DefaultAudioSink.this.f3308k != null) {
                DefaultAudioSink.this.f3308k.mo8574a(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f3297Z);
            }
        }
    }

    public DefaultAudioSink(@Nullable AudioCapabilities iVar, AudioProcessor[] audioProcessorArr) {
        this(iVar, audioProcessorArr, false);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: f */
    public void mo19213f() {
        if (this.f3282K == 1) {
            this.f3282K = 2;
        }
    }

    @TargetApi(21)
    /* renamed from: g */
    public final AudioTrack m19211g() {
        android.media.AudioAttributes audioAttributes;
        if (this.f3296Y) {
            audioAttributes = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            audioAttributes = this.f3317t.m8676a();
        }
        AudioFormat build = new AudioFormat.Builder().setChannelMask(this.f3315r).setEncoding(this.f3316s).setSampleRate(this.f3314q).build();
        int i = this.f3294W;
        return new AudioTrack(audioAttributes, build, this.f3320w, 1, i != 0 ? i : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0032 -> B:9:0x0012). Please submit an issue!!! */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m19210h() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
        /*
            r9 = this;
            int r0 = r9.f3291T
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L_0x0014
            boolean r0 = r9.f3318u
            if (r0 == 0) goto L_0x000d
            r0 = 0
            goto L_0x0010
        L_0x000d:
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r9.f3285N
            int r0 = r0.length
        L_0x0010:
            r9.f3291T = r0
        L_0x0012:
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            int r4 = r9.f3291T
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.f3285N
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L_0x0038
            r4 = r5[r4]
            if (r0 == 0) goto L_0x0028
            r4.mo8528f()
        L_0x0028:
            r9.m19212f(r7)
            boolean r0 = r4.mo8536a()
            if (r0 != 0) goto L_0x0032
            return r3
        L_0x0032:
            int r0 = r9.f3291T
            int r0 = r0 + r2
            r9.f3291T = r0
            goto L_0x0012
        L_0x0038:
            java.nio.ByteBuffer r0 = r9.f3288Q
            if (r0 == 0) goto L_0x0044
            r9.m19224b(r0, r7)
            java.nio.ByteBuffer r0 = r9.f3288Q
            if (r0 == 0) goto L_0x0044
            return r3
        L_0x0044:
            r9.f3291T = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.m19210h():boolean");
    }

    /* renamed from: i */
    public final void m19209i() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.f3285N;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                audioProcessor.flush();
                this.f3286O[i] = audioProcessor.mo8532b();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: j */
    public final AudioProcessor[] m19208j() {
        return this.f3312o ? this.f3304g : this.f3303f;
    }

    /* renamed from: k */
    public final int m19207k() {
        if (this.f3311n) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f3314q, this.f3315r, this.f3316s);
            Assertions.m6341b(minBufferSize != -2);
            return C4643i0.m6283a(minBufferSize * 4, ((int) m19221c(250000L)) * this.f3278G, (int) Math.max(minBufferSize, m19221c(750000L) * this.f3278G));
        }
        int c = m19222c(this.f3316s);
        if (this.f3316s == 5) {
            c *= 2;
        }
        return (int) ((c * 250000) / 1000000);
    }

    /* renamed from: l */
    public final long m19206l() {
        return this.f3311n ? this.f3276E / this.f3275D : this.f3277F;
    }

    /* renamed from: m */
    public final long m19205m() {
        return this.f3311n ? this.f3279H / this.f3278G : this.f3280I;
    }

    /* renamed from: n */
    public final void m19204n() throws AudioSink.InitializationException {
        this.f3305h.block();
        this.f3310m = m19203o();
        int audioSessionId = this.f3310m.getAudioSessionId();
        if (f3270a0 && C4643i0.f16423a < 21) {
            AudioTrack audioTrack = this.f3309l;
            if (!(audioTrack == null || audioSessionId == audioTrack.getAudioSessionId())) {
                m19201q();
            }
            if (this.f3309l == null) {
                this.f3309l = m19228b(audioSessionId);
            }
        }
        if (this.f3294W != audioSessionId) {
            this.f3294W = audioSessionId;
            AudioSink.AbstractC1434a aVar = this.f3308k;
            if (aVar != null) {
                aVar.onAudioSessionId(audioSessionId);
            }
        }
        this.f3322y = this.f3319v ? this.f3299b.mo19196a(this.f3322y) : PlaybackParameters.f16112e;
        m19199s();
        this.f3306i.m8619a(this.f3310m, this.f3316s, this.f3278G, this.f3320w);
        m19200r();
        int i = this.f3295X.f13534a;
        if (i != 0) {
            this.f3310m.attachAuxEffect(i);
            this.f3310m.setAuxEffectSendLevel(this.f3295X.f13535b);
        }
    }

    /* renamed from: o */
    public final AudioTrack m19203o() throws AudioSink.InitializationException {
        AudioTrack audioTrack;
        if (C4643i0.f16423a >= 21) {
            audioTrack = m19211g();
        } else {
            int d = C4643i0.m6230d(this.f3317t.f13478c);
            int i = this.f3294W;
            if (i == 0) {
                audioTrack = new AudioTrack(d, this.f3314q, this.f3315r, this.f3316s, this.f3320w, 1);
            } else {
                audioTrack = new AudioTrack(d, this.f3314q, this.f3315r, this.f3316s, this.f3320w, 1, i);
            }
        }
        int state = audioTrack.getState();
        if (state == 1) {
            return audioTrack;
        }
        try {
            audioTrack.release();
        } catch (Exception unused) {
        }
        throw new AudioSink.InitializationException(state, this.f3314q, this.f3315r, this.f3320w);
    }

    /* renamed from: p */
    public final boolean m19202p() {
        return this.f3310m != null;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.f3293V = false;
        if (m19202p() && this.f3306i.m8609f()) {
            this.f3310m.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.f3293V = true;
        if (m19202p()) {
            this.f3306i.m8604i();
            this.f3310m.play();
        }
    }

    /* renamed from: q */
    public final void m19201q() {
        AudioTrack audioTrack = this.f3309l;
        if (audioTrack != null) {
            this.f3309l = null;
            new C1436b(this, audioTrack).start();
        }
    }

    /* renamed from: r */
    public final void m19200r() {
        if (m19202p()) {
            if (C4643i0.f16423a >= 21) {
                m19239a(this.f3310m, this.f3284M);
            } else {
                m19226b(this.f3310m, this.f3284M);
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void release() {
        reset();
        m19201q();
        for (AudioProcessor audioProcessor : this.f3303f) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.f3304g) {
            audioProcessor2.reset();
        }
        this.f3294W = 0;
        this.f3293V = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        if (m19202p()) {
            this.f3276E = 0L;
            this.f3277F = 0L;
            this.f3279H = 0L;
            this.f3280I = 0L;
            this.f3281J = 0;
            PlaybackParameters uVar = this.f3321x;
            if (uVar != null) {
                this.f3322y = uVar;
                this.f3321x = null;
            } else if (!this.f3307j.isEmpty()) {
                this.f3322y = this.f3307j.getLast().f3330a;
            }
            this.f3307j.clear();
            this.f3323z = 0L;
            this.f3272A = 0L;
            this.f3302e.m8526h();
            this.f3287P = null;
            this.f3288Q = null;
            m19209i();
            this.f3292U = false;
            this.f3291T = -1;
            this.f3273B = null;
            this.f3274C = 0;
            this.f3282K = 0;
            if (this.f3306i.m8613d()) {
                this.f3310m.pause();
            }
            AudioTrack audioTrack = this.f3310m;
            this.f3310m = null;
            this.f3306i.m8607g();
            this.f3305h.close();
            new C1435a(audioTrack).start();
        }
    }

    /* renamed from: s */
    public final void m19199s() {
        AudioProcessor[] j;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : m19208j()) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.f3285N = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.f3286O = new ByteBuffer[size];
        m19209i();
    }

    public DefaultAudioSink(@Nullable AudioCapabilities iVar, AudioProcessor[] audioProcessorArr, boolean z) {
        this(iVar, new C1438d(audioProcessorArr), z);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo19236a(AudioSink.AbstractC1434a aVar) {
        this.f3308k = aVar;
    }

    /* renamed from: b */
    public final void m19224b(ByteBuffer byteBuffer, long j) throws AudioSink.WriteException {
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f3288Q;
            boolean z = true;
            int i = 0;
            if (byteBuffer2 != null) {
                Assertions.m6343a(byteBuffer2 == byteBuffer);
            } else {
                this.f3288Q = byteBuffer;
                if (C4643i0.f16423a < 21) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = this.f3289R;
                    if (bArr == null || bArr.length < remaining) {
                        this.f3289R = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.f3289R, 0, remaining);
                    byteBuffer.position(position);
                    this.f3290S = 0;
                }
            }
            int remaining2 = byteBuffer.remaining();
            if (C4643i0.f16423a < 21) {
                int b = this.f3306i.m8616b(this.f3279H);
                if (b > 0) {
                    i = this.f3310m.write(this.f3289R, this.f3290S, Math.min(remaining2, b));
                    if (i > 0) {
                        this.f3290S += i;
                        byteBuffer.position(byteBuffer.position() + i);
                    }
                }
            } else if (this.f3296Y) {
                if (j == -9223372036854775807L) {
                    z = false;
                }
                Assertions.m6341b(z);
                i = m19237a(this.f3310m, byteBuffer, remaining2, j);
            } else {
                i = m19238a(this.f3310m, byteBuffer, remaining2);
            }
            this.f3297Z = SystemClock.elapsedRealtime();
            if (i >= 0) {
                if (this.f3311n) {
                    this.f3279H += i;
                }
                if (i == remaining2) {
                    if (!this.f3311n) {
                        this.f3280I += this.f3281J;
                    }
                    this.f3288Q = null;
                    return;
                }
                return;
            }
            throw new AudioSink.WriteException(i);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: c */
    public void mo19223c() throws AudioSink.WriteException {
        if (!this.f3292U && m19202p() && m19210h()) {
            this.f3306i.m8614c(m19205m());
            this.f3310m.stop();
            this.f3274C = 0;
            this.f3292U = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: d */
    public boolean mo19219d() {
        return m19202p() && this.f3306i.m8612d(m19205m());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: e */
    public void mo19216e() {
        if (this.f3296Y) {
            this.f3296Y = false;
            this.f3294W = 0;
            reset();
        }
    }

    public DefaultAudioSink(@Nullable AudioCapabilities iVar, AbstractC1437c cVar, boolean z) {
        this.f3298a = iVar;
        Assertions.m6345a(cVar);
        this.f3299b = cVar;
        this.f3300c = z;
        this.f3305h = new ConditionVariable(true);
        this.f3306i = new AudioTrackPositionTracker(new C1440f(this, null));
        this.f3301d = new ChannelMappingAudioProcessor();
        this.f3302e = new TrimmingAudioProcessor();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new ResamplingAudioProcessor(), this.f3301d, this.f3302e);
        Collections.addAll(arrayList, cVar.mo19195b());
        this.f3303f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[arrayList.size()]);
        this.f3304g = new AudioProcessor[]{new FloatResamplingAudioProcessor()};
        this.f3284M = 1.0f;
        this.f3282K = 0;
        this.f3317t = p067e.p170j.p171a.p172a.p174i0.AudioAttributes.f13475e;
        this.f3294W = 0;
        this.f3295X = new AuxEffectInfo(0, 0.0f);
        this.f3322y = PlaybackParameters.f16112e;
        this.f3291T = -1;
        this.f3285N = new AudioProcessor[0];
        this.f3286O = new ByteBuffer[0];
        this.f3307j = new ArrayDeque<>();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo19244a(int i, int i2) {
        if (C4643i0.m6225f(i2)) {
            return i2 != 4 || C4643i0.f16423a >= 21;
        }
        AudioCapabilities iVar = this.f3298a;
        return iVar != null && iVar.m8673a(i2) && (i == -1 || i <= this.f3298a.m8674a());
    }

    /* renamed from: d */
    public final long m19218d(long j) {
        return (j * 1000000) / this.f3314q;
    }

    /* renamed from: f */
    public final void m19212f(long j) throws AudioSink.WriteException {
        ByteBuffer byteBuffer;
        int length = this.f3285N.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f3286O[i - 1];
            } else {
                byteBuffer = this.f3287P;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f3269a;
                }
            }
            if (i == length) {
                m19224b(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.f3285N[i];
                audioProcessor.mo8533a(byteBuffer);
                ByteBuffer b = audioProcessor.mo8532b();
                this.f3286O[i] = b;
                if (b.hasRemaining()) {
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

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$d */
    /* loaded from: classes.dex */
    public static class C1438d implements AbstractC1437c {

        /* renamed from: a */
        public final AudioProcessor[] f3327a;

        /* renamed from: b */
        public final SilenceSkippingAudioProcessor f3328b = new SilenceSkippingAudioProcessor();

        /* renamed from: c */
        public final SonicAudioProcessor f3329c = new SonicAudioProcessor();

        public C1438d(AudioProcessor... audioProcessorArr) {
            this.f3327a = (AudioProcessor[]) Arrays.copyOf(audioProcessorArr, audioProcessorArr.length + 2);
            AudioProcessor[] audioProcessorArr2 = this.f3327a;
            audioProcessorArr2[audioProcessorArr.length] = this.f3328b;
            audioProcessorArr2[audioProcessorArr.length + 1] = this.f3329c;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC1437c
        /* renamed from: a */
        public PlaybackParameters mo19196a(PlaybackParameters uVar) {
            this.f3328b.m8570a(uVar.f16115c);
            return new PlaybackParameters(this.f3329c.m8537b(uVar.f16113a), this.f3329c.m8539a(uVar.f16114b), uVar.f16115c);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC1437c
        /* renamed from: b */
        public AudioProcessor[] mo19195b() {
            return this.f3327a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC1437c
        /* renamed from: a */
        public long mo19197a(long j) {
            return this.f3329c.m8538a(j);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC1437c
        /* renamed from: a */
        public long mo19198a() {
            return this.f3328b.m8563g();
        }
    }

    /* renamed from: e */
    public final long m19215e(long j) {
        return (j * 1000000) / this.f3313p;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public long mo19230a(boolean z) {
        if (!m19202p() || this.f3282K == 0) {
            return Long.MIN_VALUE;
        }
        return this.f3283L + m19240a(m19227b(Math.min(this.f3306i.m8618a(z), m19218d(m19205m()))));
    }

    /* renamed from: c */
    public final long m19221c(long j) {
        return (j * this.f3314q) / 1000000;
    }

    /* renamed from: c */
    public static int m19222c(int i) {
        if (i == 5) {
            return 80000;
        }
        if (i == 6) {
            return 768000;
        }
        if (i == 7) {
            return 192000;
        }
        if (i == 8) {
            return 2250000;
        }
        if (i == 14) {
            return 3062500;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo19243a(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6) throws AudioSink.ConfigurationException {
        int i7;
        int i8;
        boolean z;
        AudioProcessor[] j;
        this.f3313p = i3;
        this.f3311n = C4643i0.m6225f(i);
        boolean z2 = true;
        this.f3312o = this.f3300c && mo19244a(i2, AntiCollisionHashMap.MAXIMUM_CAPACITY) && C4643i0.m6227e(i);
        if (this.f3311n) {
            this.f3275D = C4643i0.m6244b(i, i2);
        }
        boolean z3 = this.f3311n && i != 4;
        if (!z3 || this.f3312o) {
            z2 = false;
        }
        this.f3319v = z2;
        if (C4643i0.f16423a < 21 && i2 == 8 && iArr == null) {
            iArr = new int[6];
            for (int i9 = 0; i9 < iArr.length; i9++) {
                iArr[i9] = i9;
            }
        }
        if (z3) {
            this.f3302e.m8535a(i5, i6);
            this.f3301d.m8599a(iArr);
            i7 = i3;
            i8 = i;
            z = false;
            for (AudioProcessor audioProcessor : m19208j()) {
                try {
                    z |= audioProcessor.mo8534a(i7, i2, i8);
                    if (audioProcessor.isActive()) {
                        i2 = audioProcessor.mo8531c();
                        i7 = audioProcessor.mo8530d();
                        i8 = audioProcessor.mo8529e();
                    }
                } catch (AudioProcessor.UnhandledFormatException e) {
                    throw new AudioSink.ConfigurationException(e);
                }
            }
        } else {
            i7 = i3;
            i8 = i;
            z = false;
        }
        int a = m19241a(i2, this.f3311n);
        if (a == 0) {
            throw new AudioSink.ConfigurationException("Unsupported channel count: " + i2);
        } else if (z || !m19202p() || this.f3316s != i8 || this.f3314q != i7 || this.f3315r != a) {
            reset();
            this.f3318u = z3;
            this.f3314q = i7;
            this.f3315r = a;
            this.f3316s = i8;
            this.f3278G = this.f3311n ? C4643i0.m6244b(this.f3316s, i2) : -1;
            if (i4 == 0) {
                i4 = m19207k();
            }
            this.f3320w = i4;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public PlaybackParameters mo19229b() {
        return this.f3322y;
    }

    /* renamed from: b */
    public final long m19227b(long j) {
        long j2;
        long a;
        C1439e eVar = null;
        while (!this.f3307j.isEmpty() && j >= this.f3307j.getFirst().f3332c) {
            eVar = this.f3307j.remove();
        }
        if (eVar != null) {
            this.f3322y = eVar.f3330a;
            this.f3272A = eVar.f3332c;
            this.f3323z = eVar.f3331b - this.f3283L;
        }
        if (this.f3322y.f16113a == 1.0f) {
            return (j + this.f3323z) - this.f3272A;
        }
        if (this.f3307j.isEmpty()) {
            j2 = this.f3323z;
            a = this.f3299b.mo19197a(j - this.f3272A);
        } else {
            j2 = this.f3323z;
            a = C4643i0.m6282a(j - this.f3272A, this.f3322y.f16113a);
        }
        return j2 + a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo19231a(ByteBuffer byteBuffer, long j) throws AudioSink.InitializationException, AudioSink.WriteException {
        ByteBuffer byteBuffer2 = this.f3287P;
        Assertions.m6343a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!m19202p()) {
            m19204n();
            if (this.f3293V) {
                play();
            }
        }
        if (!this.f3306i.m8608f(m19205m())) {
            return false;
        }
        if (this.f3287P == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.f3311n && this.f3281J == 0) {
                this.f3281J = m19242a(this.f3316s, byteBuffer);
                if (this.f3281J == 0) {
                    return true;
                }
            }
            if (this.f3321x != null) {
                if (!m19210h()) {
                    return false;
                }
                PlaybackParameters uVar = this.f3321x;
                this.f3321x = null;
                this.f3307j.add(new C1439e(this.f3299b.mo19196a(uVar), Math.max(0L, j), m19218d(m19205m()), null));
                m19199s();
            }
            if (this.f3282K == 0) {
                this.f3283L = Math.max(0L, j);
                this.f3282K = 1;
            } else {
                long e = this.f3283L + m19215e(m19206l() - this.f3302e.m8527g());
                if (this.f3282K == 1 && Math.abs(e - j) > 200000) {
                    C4646o.m6185b("AudioTrack", "Discontinuity detected [expected " + e + ", got " + j + "]");
                    this.f3282K = 2;
                }
                if (this.f3282K == 2) {
                    long j2 = j - e;
                    this.f3283L += j2;
                    this.f3282K = 1;
                    AudioSink.AbstractC1434a aVar = this.f3308k;
                    if (!(aVar == null || j2 == 0)) {
                        aVar.mo8575a();
                    }
                }
            }
            if (this.f3311n) {
                this.f3276E += byteBuffer.remaining();
            } else {
                this.f3277F += this.f3281J;
            }
            this.f3287P = byteBuffer;
        }
        if (this.f3318u) {
            m19212f(j);
        } else {
            m19224b(this.f3287P, j);
        }
        if (!this.f3287P.hasRemaining()) {
            this.f3287P = null;
            return true;
        } else if (!this.f3306i.m8610e(m19205m())) {
            return false;
        } else {
            C4646o.m6182d("AudioTrack", "Resetting stalled audio track");
            reset();
            return true;
        }
    }

    /* renamed from: b */
    public final AudioTrack m19228b(int i) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i);
    }

    /* renamed from: b */
    public static void m19226b(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo19247a() {
        return !m19202p() || (this.f3292U && !mo19219d());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public PlaybackParameters mo19232a(PlaybackParameters uVar) {
        if (!m19202p() || this.f3319v) {
            PlaybackParameters uVar2 = this.f3321x;
            if (uVar2 == null) {
                uVar2 = !this.f3307j.isEmpty() ? this.f3307j.getLast().f3330a : this.f3322y;
            }
            if (!uVar.equals(uVar2)) {
                if (m19202p()) {
                    this.f3321x = uVar;
                } else {
                    this.f3322y = this.f3299b.mo19196a(uVar);
                }
            }
            return this.f3322y;
        }
        this.f3322y = PlaybackParameters.f16112e;
        return this.f3322y;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo19234a(p067e.p170j.p171a.p172a.p174i0.AudioAttributes hVar) {
        if (!this.f3317t.equals(hVar)) {
            this.f3317t = hVar;
            if (!this.f3296Y) {
                reset();
                this.f3294W = 0;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo19233a(AuxEffectInfo oVar) {
        if (!this.f3295X.equals(oVar)) {
            int i = oVar.f13534a;
            float f = oVar.f13535b;
            AudioTrack audioTrack = this.f3310m;
            if (audioTrack != null) {
                if (this.f3295X.f13534a != i) {
                    audioTrack.attachAuxEffect(i);
                }
                if (i != 0) {
                    this.f3310m.setAuxEffectSendLevel(f);
                }
            }
            this.f3295X = oVar;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo19245a(int i) {
        Assertions.m6341b(C4643i0.f16423a >= 21);
        if (!this.f3296Y || this.f3294W != i) {
            this.f3296Y = true;
            this.f3294W = i;
            reset();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo19246a(float f) {
        if (this.f3284M != f) {
            this.f3284M = f;
            m19200r();
        }
    }

    /* renamed from: a */
    public final long m19240a(long j) {
        return j + m19218d(this.f3299b.mo19198a());
    }

    /* renamed from: a */
    public static int m19241a(int i, boolean z) {
        if (C4643i0.f16423a <= 28 && !z) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (C4643i0.f16423a <= 26 && "fugu".equals(C4643i0.f16424b) && !z && i == 1) {
            i = 2;
        }
        return C4643i0.m6285a(i);
    }

    /* renamed from: a */
    public static int m19242a(int i, ByteBuffer byteBuffer) {
        if (i == 7 || i == 8) {
            return DtsUtil.m8597a(byteBuffer);
        }
        if (i == 5) {
            return Ac3Util.m8686a();
        }
        if (i == 6) {
            return Ac3Util.m8678b(byteBuffer);
        }
        if (i == 14) {
            int a = Ac3Util.m8682a(byteBuffer);
            if (a == -1) {
                return 0;
            }
            return Ac3Util.m8681a(byteBuffer, a) * 16;
        }
        throw new IllegalStateException("Unexpected audio encoding: " + i);
    }

    @TargetApi(21)
    /* renamed from: a */
    public static int m19238a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @TargetApi(21)
    /* renamed from: a */
    public final int m19237a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (this.f3273B == null) {
            this.f3273B = ByteBuffer.allocate(16);
            this.f3273B.order(ByteOrder.BIG_ENDIAN);
            this.f3273B.putInt(1431633921);
        }
        if (this.f3274C == 0) {
            this.f3273B.putInt(4, i);
            this.f3273B.putLong(8, j * 1000);
            this.f3273B.position(0);
            this.f3274C = i;
        }
        int remaining = this.f3273B.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.f3273B, remaining, 1);
            if (write < 0) {
                this.f3274C = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int a = m19238a(audioTrack, byteBuffer, i);
        if (a < 0) {
            this.f3274C = 0;
            return a;
        }
        this.f3274C -= a;
        return a;
    }

    @TargetApi(21)
    /* renamed from: a */
    public static void m19239a(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }
}
