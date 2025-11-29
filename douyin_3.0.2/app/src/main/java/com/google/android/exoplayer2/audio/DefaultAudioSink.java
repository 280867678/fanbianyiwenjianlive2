package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.alipay.sdk.app.OpenAuthTask;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.AudioTrackPositionTracker;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: b */
    public static boolean f13325b = false;

    /* renamed from: c */
    public static boolean f13326c = false;

    /* renamed from: d */
    private static final long f13327d = 250000;

    /* renamed from: e */
    private static final long f13328e = 750000;

    /* renamed from: f */
    private static final long f13329f = 250000;

    /* renamed from: g */
    private static final int f13330g = 4;

    /* renamed from: h */
    private static final int f13331h = -2;

    /* renamed from: i */
    private static final int f13332i = 0;

    /* renamed from: j */
    private static final int f13333j = 1;

    /* renamed from: k */
    private static final int f13334k = 1;
    @SuppressLint({"InlinedApi"})

    /* renamed from: l */
    private static final int f13335l = 1;

    /* renamed from: m */
    private static final String f13336m = "AudioTrack";

    /* renamed from: n */
    private static final int f13337n = 0;

    /* renamed from: o */
    private static final int f13338o = 1;

    /* renamed from: p */
    private static final int f13339p = 2;
    @Nullable

    /* renamed from: A */
    private AudioSink.AbstractC2082a f13340A;
    @Nullable

    /* renamed from: B */
    private AudioTrack f13341B;

    /* renamed from: C */
    private AudioTrack f13342C;

    /* renamed from: D */
    private boolean f13343D;

    /* renamed from: E */
    private boolean f13344E;

    /* renamed from: F */
    private int f13345F;

    /* renamed from: G */
    private int f13346G;

    /* renamed from: H */
    private int f13347H;

    /* renamed from: I */
    private int f13348I;

    /* renamed from: J */
    private AudioAttributes f13349J;

    /* renamed from: K */
    private boolean f13350K;

    /* renamed from: L */
    private boolean f13351L;

    /* renamed from: M */
    private int f13352M;
    @Nullable

    /* renamed from: N */
    private PlaybackParameters f13353N;

    /* renamed from: O */
    private PlaybackParameters f13354O;

    /* renamed from: P */
    private long f13355P;

    /* renamed from: Q */
    private long f13356Q;
    @Nullable

    /* renamed from: R */
    private ByteBuffer f13357R;

    /* renamed from: S */
    private int f13358S;

    /* renamed from: T */
    private int f13359T;

    /* renamed from: U */
    private long f13360U;

    /* renamed from: V */
    private long f13361V;

    /* renamed from: W */
    private int f13362W;

    /* renamed from: X */
    private long f13363X;

    /* renamed from: Y */
    private long f13364Y;

    /* renamed from: Z */
    private int f13365Z;

    /* renamed from: aa */
    private int f13366aa;

    /* renamed from: ab */
    private long f13367ab;

    /* renamed from: ac */
    private float f13368ac;

    /* renamed from: ad */
    private AudioProcessor[] f13369ad;

    /* renamed from: ae */
    private ByteBuffer[] f13370ae;
    @Nullable

    /* renamed from: af */
    private ByteBuffer f13371af;
    @Nullable

    /* renamed from: ag */
    private ByteBuffer f13372ag;

    /* renamed from: ah */
    private byte[] f13373ah;

    /* renamed from: ai */
    private int f13374ai;

    /* renamed from: aj */
    private int f13375aj;

    /* renamed from: ak */
    private boolean f13376ak;

    /* renamed from: al */
    private boolean f13377al;

    /* renamed from: am */
    private int f13378am;

    /* renamed from: an */
    private boolean f13379an;

    /* renamed from: ao */
    private long f13380ao;
    @Nullable

    /* renamed from: q */
    private final AudioCapabilities f13381q;

    /* renamed from: r */
    private final AbstractC2085a f13382r;

    /* renamed from: s */
    private final boolean f13383s;

    /* renamed from: t */
    private final ChannelMappingAudioProcessor f13384t;

    /* renamed from: u */
    private final TrimmingAudioProcessor f13385u;

    /* renamed from: v */
    private final AudioProcessor[] f13386v;

    /* renamed from: w */
    private final AudioProcessor[] f13387w;

    /* renamed from: x */
    private final ConditionVariable f13388x;

    /* renamed from: y */
    private final AudioTrackPositionTracker f13389y;

    /* renamed from: z */
    private final ArrayDeque<C2087c> f13390z;

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$a */
    /* loaded from: classes.dex */
    public interface AbstractC2085a {
        /* renamed from: a */
        long mo23572a(long j);

        /* renamed from: a */
        PlaybackParameters mo23571a(PlaybackParameters uVar);

        /* renamed from: a */
        AudioProcessor[] mo23573a();

        /* renamed from: b */
        long mo23570b();
    }

    /* loaded from: classes.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$b */
    /* loaded from: classes.dex */
    public static class C2086b implements AbstractC2085a {

        /* renamed from: a */
        private final AudioProcessor[] f13395a;

        /* renamed from: b */
        private final SilenceSkippingAudioProcessor f13396b = new SilenceSkippingAudioProcessor();

        /* renamed from: c */
        private final SonicAudioProcessor f13397c = new SonicAudioProcessor();

        public C2086b(AudioProcessor... audioProcessorArr) {
            this.f13395a = (AudioProcessor[]) Arrays.copyOf(audioProcessorArr, audioProcessorArr.length + 2);
            AudioProcessor[] audioProcessorArr2 = this.f13395a;
            audioProcessorArr2[audioProcessorArr.length] = this.f13396b;
            audioProcessorArr2[audioProcessorArr.length + 1] = this.f13397c;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC2085a
        /* renamed from: a */
        public AudioProcessor[] mo23573a() {
            return this.f13395a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC2085a
        /* renamed from: a */
        public PlaybackParameters mo23571a(PlaybackParameters uVar) {
            this.f13396b.m23486a(uVar.f17707d);
            return new PlaybackParameters(this.f13397c.m23433a(uVar.f17705b), this.f13397c.m23430b(uVar.f17706c), uVar.f17707d);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC2085a
        /* renamed from: a */
        public long mo23572a(long j) {
            return this.f13397c.m23431a(j);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC2085a
        /* renamed from: b */
        public long mo23570b() {
            return this.f13396b.m23478j();
        }
    }

    public DefaultAudioSink(@Nullable AudioCapabilities bVar, AudioProcessor[] audioProcessorArr) {
        this(bVar, audioProcessorArr, false);
    }

    public DefaultAudioSink(@Nullable AudioCapabilities bVar, AudioProcessor[] audioProcessorArr, boolean z) {
        this(bVar, new C2086b(audioProcessorArr), z);
    }

    public DefaultAudioSink(@Nullable AudioCapabilities bVar, AbstractC2085a aVar, boolean z) {
        this.f13381q = bVar;
        this.f13382r = (AbstractC2085a) Assertions.m20406a(aVar);
        this.f13383s = z;
        this.f13388x = new ConditionVariable(true);
        this.f13389y = new AudioTrackPositionTracker(new C2088d());
        this.f13384t = new ChannelMappingAudioProcessor();
        this.f13385u = new TrimmingAudioProcessor();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new ResamplingAudioProcessor(), this.f13384t, this.f13385u);
        Collections.addAll(arrayList, aVar.mo23573a());
        this.f13386v = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[arrayList.size()]);
        this.f13387w = new AudioProcessor[]{new FloatResamplingAudioProcessor()};
        this.f13368ac = 1.0f;
        this.f13366aa = 0;
        this.f13349J = AudioAttributes.f13402a;
        this.f13378am = 0;
        this.f13354O = PlaybackParameters.f17704a;
        this.f13375aj = -1;
        this.f13369ad = new AudioProcessor[0];
        this.f13370ae = new ByteBuffer[0];
        this.f13390z = new ArrayDeque<>();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo23614a(AudioSink.AbstractC2082a aVar) {
        this.f13340A = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo23621a(int i) {
        if (C2493ab.m20337c(i)) {
            return i != 4 || C2493ab.f18334a >= 21;
        }
        AudioCapabilities bVar = this.f13381q;
        return bVar != null && bVar.m23560a(i);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public long mo23609a(boolean z) {
        if (!m23579q() || this.f13366aa == 0) {
            return Long.MIN_VALUE;
        }
        return this.f13367ab + m23600c(m23606b(Math.min(this.f13389y.m23529a(z), m23593e(m23577s()))));
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123  */
    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo23620a(int r9, int r10, int r11, int r12, @androidx.annotation.Nullable int[] r13, int r14, int r15) throws com.google.android.exoplayer2.audio.AudioSink.ConfigurationException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.mo23620a(int, int, int, int, int[], int, int):void");
    }

    /* renamed from: k */
    private void m23585k() {
        AudioProcessor[] v;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : m23574v()) {
            if (audioProcessor.mo23429a()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.mo23419h();
            }
        }
        int size = arrayList.size();
        this.f13369ad = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.f13370ae = new ByteBuffer[size];
        m23584l();
    }

    /* renamed from: l */
    private void m23584l() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.f13369ad;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                audioProcessor.mo23419h();
                this.f13370ae[i] = audioProcessor.mo23421f();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: m */
    private void m23583m() throws AudioSink.InitializationException {
        this.f13388x.block();
        this.f13342C = m23576t();
        int audioSessionId = this.f13342C.getAudioSessionId();
        if (f13325b && C2493ab.f18334a < 21) {
            AudioTrack audioTrack = this.f13341B;
            if (!(audioTrack == null || audioSessionId == audioTrack.getAudioSessionId())) {
                m23580p();
            }
            if (this.f13341B == null) {
                this.f13341B = m23597d(audioSessionId);
            }
        }
        if (this.f13378am != audioSessionId) {
            this.f13378am = audioSessionId;
            AudioSink.AbstractC2082a aVar = this.f13340A;
            if (aVar != null) {
                aVar.mo23457a(audioSessionId);
            }
        }
        this.f13354O = this.f13351L ? this.f13382r.mo23571a(this.f13354O) : PlaybackParameters.f17704a;
        m23585k();
        this.f13389y.m23530a(this.f13342C, this.f13348I, this.f13362W, this.f13352M);
        m23581o();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo23623a() {
        this.f13377al = true;
        if (m23579q()) {
            this.f13389y.m23534a();
            this.f13342C.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public void mo23608b() {
        if (this.f13366aa == 1) {
            this.f13366aa = 2;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo23610a(ByteBuffer byteBuffer, long j) throws AudioSink.InitializationException, AudioSink.WriteException {
        ByteBuffer byteBuffer2 = this.f13371af;
        Assertions.m20402a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!m23579q()) {
            m23583m();
            if (this.f13377al) {
                mo23623a();
            }
        }
        if (!this.f13389y.m23532a(m23577s())) {
            return false;
        }
        if (this.f13371af == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.f13343D && this.f13365Z == 0) {
                this.f13365Z = m23619a(this.f13348I, byteBuffer);
                if (this.f13365Z == 0) {
                    return true;
                }
            }
            if (this.f13353N != null) {
                if (!m23582n()) {
                    return false;
                }
                PlaybackParameters uVar = this.f13353N;
                this.f13353N = null;
                this.f13390z.add(new C2087c(this.f13382r.mo23571a(uVar), Math.max(0L, j), m23593e(m23577s())));
                m23585k();
            }
            if (this.f13366aa == 0) {
                this.f13367ab = Math.max(0L, j);
                this.f13366aa = 1;
            } else {
                long d = this.f13367ab + m23596d(m23578r());
                if (this.f13366aa == 1 && Math.abs(d - j) > 200000) {
                    Log.e(f13336m, "Discontinuity detected [expected " + d + ", got " + j + "]");
                    this.f13366aa = 2;
                }
                if (this.f13366aa == 2) {
                    this.f13367ab += j - d;
                    this.f13366aa = 1;
                    AudioSink.AbstractC2082a aVar = this.f13340A;
                    if (aVar != null) {
                        aVar.mo23458a();
                    }
                }
            }
            if (this.f13343D) {
                this.f13360U += byteBuffer.remaining();
            } else {
                this.f13361V += this.f13365Z;
            }
            this.f13371af = byteBuffer;
        }
        if (this.f13350K) {
            m23618a(j);
        } else {
            m23603b(this.f13371af, j);
        }
        if (!this.f13371af.hasRemaining()) {
            this.f13371af = null;
            return true;
        } else if (!this.f13389y.m23525c(m23577s())) {
            return false;
        } else {
            Log.w(f13336m, "Resetting stalled audio track");
            mo23587i();
            return true;
        }
    }

    /* renamed from: a */
    private void m23618a(long j) throws AudioSink.WriteException {
        ByteBuffer byteBuffer;
        int length = this.f13369ad.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f13370ae[i - 1];
            } else {
                byteBuffer = this.f13371af;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f13323a;
                }
            }
            if (i == length) {
                m23603b(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.f13369ad[i];
                audioProcessor.mo23426a(byteBuffer);
                ByteBuffer f = audioProcessor.mo23421f();
                this.f13370ae[i] = f;
                if (f.hasRemaining()) {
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

    /* renamed from: b */
    private void m23603b(ByteBuffer byteBuffer, long j) throws AudioSink.WriteException {
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f13372ag;
            boolean z = true;
            int i = 0;
            if (byteBuffer2 != null) {
                Assertions.m20402a(byteBuffer2 == byteBuffer);
            } else {
                this.f13372ag = byteBuffer;
                if (C2493ab.f18334a < 21) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = this.f13373ah;
                    if (bArr == null || bArr.length < remaining) {
                        this.f13373ah = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.f13373ah, 0, remaining);
                    byteBuffer.position(position);
                    this.f13374ai = 0;
                }
            }
            int remaining2 = byteBuffer.remaining();
            if (C2493ab.f18334a < 21) {
                int b = this.f13389y.m23527b(this.f13363X);
                if (b > 0) {
                    i = this.f13342C.write(this.f13373ah, this.f13374ai, Math.min(remaining2, b));
                    if (i > 0) {
                        this.f13374ai += i;
                        byteBuffer.position(byteBuffer.position() + i);
                    }
                }
            } else if (this.f13379an) {
                if (j == C2061C.f13111b) {
                    z = false;
                }
                Assertions.m20400b(z);
                i = m23615a(this.f13342C, byteBuffer, remaining2, j);
            } else {
                i = m23616a(this.f13342C, byteBuffer, remaining2);
            }
            this.f13380ao = SystemClock.elapsedRealtime();
            if (i >= 0) {
                if (this.f13343D) {
                    this.f13363X += i;
                }
                if (i == remaining2) {
                    if (!this.f13343D) {
                        this.f13364Y += this.f13365Z;
                    }
                    this.f13372ag = null;
                    return;
                }
                return;
            }
            throw new AudioSink.WriteException(i);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: c */
    public void mo23602c() throws AudioSink.WriteException {
        if (!this.f13376ak && m23579q() && m23582n()) {
            this.f13389y.m23523d(m23577s());
            this.f13342C.stop();
            this.f13358S = 0;
            this.f13376ak = true;
        }
    }

    /* renamed from: n */
    private boolean m23582n() throws AudioSink.WriteException {
        boolean z;
        if (this.f13375aj == -1) {
            this.f13375aj = this.f13350K ? 0 : this.f13369ad.length;
            z = true;
        } else {
            z = false;
        }
        while (true) {
            int i = this.f13375aj;
            AudioProcessor[] audioProcessorArr = this.f13369ad;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                if (z) {
                    audioProcessor.mo23422e();
                }
                m23618a(C2061C.f13111b);
                if (!audioProcessor.mo23420g()) {
                    return false;
                }
                this.f13375aj++;
                z = true;
            } else {
                ByteBuffer byteBuffer = this.f13372ag;
                if (byteBuffer != null) {
                    m23603b(byteBuffer, C2061C.f13111b);
                    if (this.f13372ag != null) {
                        return false;
                    }
                }
                this.f13375aj = -1;
                return true;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: d */
    public boolean mo23598d() {
        return !m23579q() || (this.f13376ak && !mo23594e());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: e */
    public boolean mo23594e() {
        return m23579q() && this.f13389y.m23521e(m23577s());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public PlaybackParameters mo23611a(PlaybackParameters uVar) {
        if (!m23579q() || this.f13351L) {
            PlaybackParameters uVar2 = this.f13353N;
            if (uVar2 == null) {
                uVar2 = !this.f13390z.isEmpty() ? this.f13390z.getLast().f13398a : this.f13354O;
            }
            if (!uVar.equals(uVar2)) {
                if (m23579q()) {
                    this.f13353N = uVar;
                } else {
                    this.f13354O = this.f13382r.mo23571a(uVar);
                }
            }
            return this.f13354O;
        }
        this.f13354O = PlaybackParameters.f17704a;
        return this.f13354O;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: f */
    public PlaybackParameters mo23591f() {
        return this.f13354O;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo23612a(AudioAttributes aVar) {
        if (!this.f13349J.equals(aVar)) {
            this.f13349J = aVar;
            if (!this.f13379an) {
                mo23587i();
                this.f13378am = 0;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public void mo23607b(int i) {
        if (this.f13378am != i) {
            this.f13378am = i;
            mo23587i();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: c */
    public void mo23601c(int i) {
        Assertions.m20400b(C2493ab.f18334a >= 21);
        if (!this.f13379an || this.f13378am != i) {
            this.f13379an = true;
            this.f13378am = i;
            mo23587i();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: g */
    public void mo23589g() {
        if (this.f13379an) {
            this.f13379an = false;
            this.f13378am = 0;
            mo23587i();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo23622a(float f) {
        if (this.f13368ac != f) {
            this.f13368ac = f;
            m23581o();
        }
    }

    /* renamed from: o */
    private void m23581o() {
        if (m23579q()) {
            if (C2493ab.f18334a >= 21) {
                m23617a(this.f13342C, this.f13368ac);
            } else {
                m23605b(this.f13342C, this.f13368ac);
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: h */
    public void mo23588h() {
        this.f13377al = false;
        if (m23579q() && this.f13389y.m23526c()) {
            this.f13342C.pause();
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.exoplayer2.audio.DefaultAudioSink$1] */
    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: i */
    public void mo23587i() {
        if (m23579q()) {
            this.f13360U = 0L;
            this.f13361V = 0L;
            this.f13363X = 0L;
            this.f13364Y = 0L;
            this.f13365Z = 0;
            PlaybackParameters uVar = this.f13353N;
            if (uVar != null) {
                this.f13354O = uVar;
                this.f13353N = null;
            } else if (!this.f13390z.isEmpty()) {
                this.f13354O = this.f13390z.getLast().f13398a;
            }
            this.f13390z.clear();
            this.f13355P = 0L;
            this.f13356Q = 0L;
            this.f13371af = null;
            this.f13372ag = null;
            m23584l();
            this.f13376ak = false;
            this.f13375aj = -1;
            this.f13357R = null;
            this.f13358S = 0;
            this.f13366aa = 0;
            if (this.f13389y.m23528b()) {
                this.f13342C.pause();
            }
            final AudioTrack audioTrack = this.f13342C;
            this.f13342C = null;
            this.f13389y.m23524d();
            this.f13388x.close();
            new Thread() { // from class: com.google.android.exoplayer2.audio.DefaultAudioSink.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                    } finally {
                        DefaultAudioSink.this.f13388x.open();
                    }
                }
            }.start();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: j */
    public void mo23586j() {
        mo23587i();
        m23580p();
        for (AudioProcessor audioProcessor : this.f13386v) {
            audioProcessor.mo23418i();
        }
        for (AudioProcessor audioProcessor2 : this.f13387w) {
            audioProcessor2.mo23418i();
        }
        this.f13378am = 0;
        this.f13377al = false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.exoplayer2.audio.DefaultAudioSink$2] */
    /* renamed from: p */
    private void m23580p() {
        final AudioTrack audioTrack = this.f13341B;
        if (audioTrack != null) {
            this.f13341B = null;
            new Thread() { // from class: com.google.android.exoplayer2.audio.DefaultAudioSink.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    audioTrack.release();
                }
            }.start();
        }
    }

    /* renamed from: b */
    private long m23606b(long j) {
        C2087c cVar = null;
        while (!this.f13390z.isEmpty() && j >= this.f13390z.getFirst().f13400c) {
            cVar = this.f13390z.remove();
        }
        if (cVar != null) {
            this.f13354O = cVar.f13398a;
            this.f13356Q = cVar.f13400c;
            this.f13355P = cVar.f13399b - this.f13367ab;
        }
        if (this.f13354O.f17705b == 1.0f) {
            return (j + this.f13355P) - this.f13356Q;
        }
        if (this.f13390z.isEmpty()) {
            return this.f13355P + this.f13382r.mo23572a(j - this.f13356Q);
        }
        return this.f13355P + C2493ab.m20388a(j - this.f13356Q, this.f13354O.f17705b);
    }

    /* renamed from: c */
    private long m23600c(long j) {
        return j + m23593e(this.f13382r.mo23570b());
    }

    /* renamed from: q */
    private boolean m23579q() {
        return this.f13342C != null;
    }

    /* renamed from: d */
    private long m23596d(long j) {
        return (j * 1000000) / this.f13345F;
    }

    /* renamed from: e */
    private long m23593e(long j) {
        return (j * 1000000) / this.f13346G;
    }

    /* renamed from: f */
    private long m23590f(long j) {
        return (j * this.f13346G) / 1000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public long m23578r() {
        return this.f13343D ? this.f13360U / this.f13359T : this.f13361V;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public long m23577s() {
        return this.f13343D ? this.f13363X / this.f13362W : this.f13364Y;
    }

    /* renamed from: t */
    private AudioTrack m23576t() throws AudioSink.InitializationException {
        AudioTrack audioTrack;
        if (C2493ab.f18334a >= 21) {
            audioTrack = m23575u();
        } else {
            int g = C2493ab.m20324g(this.f13349J.f13405d);
            int i = this.f13378am;
            if (i == 0) {
                audioTrack = new AudioTrack(g, this.f13346G, this.f13347H, this.f13348I, this.f13352M, 1);
            } else {
                audioTrack = new AudioTrack(g, this.f13346G, this.f13347H, this.f13348I, this.f13352M, 1, i);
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
        throw new AudioSink.InitializationException(state, this.f13346G, this.f13347H, this.f13352M);
    }

    @TargetApi(21)
    /* renamed from: u */
    private AudioTrack m23575u() {
        AudioAttributes audioAttributes;
        if (this.f13379an) {
            audioAttributes = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            audioAttributes = this.f13349J.m23566a();
        }
        AudioFormat build = new AudioFormat.Builder().setChannelMask(this.f13347H).setEncoding(this.f13348I).setSampleRate(this.f13346G).build();
        int i = this.f13378am;
        return new AudioTrack(audioAttributes, build, this.f13352M, 1, i != 0 ? i : 0);
    }

    /* renamed from: d */
    private AudioTrack m23597d(int i) {
        return new AudioTrack(3, OpenAuthTask.f9631d, 4, 2, 2, 0, i);
    }

    /* renamed from: v */
    private AudioProcessor[] m23574v() {
        return this.f13344E ? this.f13387w : this.f13386v;
    }

    /* renamed from: a */
    private static int m23619a(int i, ByteBuffer byteBuffer) {
        if (i == 7 || i == 8) {
            return DtsUtil.m23508a(byteBuffer);
        }
        if (i == 5) {
            return Ac3Util.m23633a();
        }
        if (i == 6) {
            return Ac3Util.m23629a(byteBuffer);
        }
        if (i == 14) {
            int b = Ac3Util.m23625b(byteBuffer);
            if (b == -1) {
                return 0;
            }
            return Ac3Util.m23628a(byteBuffer, b) * 16;
        }
        throw new IllegalStateException("Unexpected audio encoding: " + i);
    }

    @TargetApi(21)
    /* renamed from: a */
    private static int m23616a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @TargetApi(21)
    /* renamed from: a */
    private int m23615a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (this.f13357R == null) {
            this.f13357R = ByteBuffer.allocate(16);
            this.f13357R.order(ByteOrder.BIG_ENDIAN);
            this.f13357R.putInt(1431633921);
        }
        if (this.f13358S == 0) {
            this.f13357R.putInt(4, i);
            this.f13357R.putLong(8, j * 1000);
            this.f13357R.position(0);
            this.f13358S = i;
        }
        int remaining = this.f13357R.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.f13357R, remaining, 1);
            if (write < 0) {
                this.f13358S = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int a = m23616a(audioTrack, byteBuffer, i);
        if (a < 0) {
            this.f13358S = 0;
            return a;
        }
        this.f13358S -= a;
        return a;
    }

    @TargetApi(21)
    /* renamed from: a */
    private static void m23617a(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    /* renamed from: b */
    private static void m23605b(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$c */
    /* loaded from: classes.dex */
    public static final class C2087c {

        /* renamed from: a */
        private final PlaybackParameters f13398a;

        /* renamed from: b */
        private final long f13399b;

        /* renamed from: c */
        private final long f13400c;

        private C2087c(PlaybackParameters uVar, long j, long j2) {
            this.f13398a = uVar;
            this.f13399b = j;
            this.f13400c = j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$d */
    /* loaded from: classes.dex */
    private final class C2088d implements AudioTrackPositionTracker.AbstractC2102a {
        private C2088d() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.AbstractC2102a
        /* renamed from: a */
        public void mo23512a(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m23578r() + ", " + DefaultAudioSink.this.m23577s();
            if (!DefaultAudioSink.f13326c) {
                Log.w(DefaultAudioSink.f13336m, str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.AbstractC2102a
        /* renamed from: b */
        public void mo23511b(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m23578r() + ", " + DefaultAudioSink.this.m23577s();
            if (!DefaultAudioSink.f13326c) {
                Log.w(DefaultAudioSink.f13336m, str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.AbstractC2102a
        /* renamed from: a */
        public void mo23513a(long j) {
            Log.w(DefaultAudioSink.f13336m, "Ignoring impossibly large audio latency: " + j);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.AbstractC2102a
        /* renamed from: a */
        public void mo23514a(int i, long j) {
            if (DefaultAudioSink.this.f13340A != null) {
                DefaultAudioSink.this.f13340A.mo23456a(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f13380ao);
            }
        }
    }
}
