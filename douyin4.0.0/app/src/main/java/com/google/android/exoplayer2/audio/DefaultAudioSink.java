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
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.AudioTrackPositionTracker;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: b */
    public static boolean f15351b = false;

    /* renamed from: c */
    public static boolean f15352c = false;

    /* renamed from: d */
    private static final long f15353d = 250000;

    /* renamed from: e */
    private static final long f15354e = 750000;

    /* renamed from: f */
    private static final long f15355f = 250000;

    /* renamed from: g */
    private static final int f15356g = 4;

    /* renamed from: h */
    private static final int f15357h = -2;

    /* renamed from: i */
    private static final int f15358i = 0;

    /* renamed from: j */
    private static final int f15359j = 1;

    /* renamed from: k */
    private static final int f15360k = 1;
    @SuppressLint({"InlinedApi"})

    /* renamed from: l */
    private static final int f15361l = 1;

    /* renamed from: m */
    private static final String f15362m = "AudioTrack";

    /* renamed from: n */
    private static final int f15363n = 0;

    /* renamed from: o */
    private static final int f15364o = 1;

    /* renamed from: p */
    private static final int f15365p = 2;
    @Nullable

    /* renamed from: A */
    private AudioSink.AbstractC2444a f15366A;
    @Nullable

    /* renamed from: B */
    private AudioTrack f15367B;

    /* renamed from: C */
    private AudioTrack f15368C;

    /* renamed from: D */
    private boolean f15369D;

    /* renamed from: E */
    private boolean f15370E;

    /* renamed from: F */
    private int f15371F;

    /* renamed from: G */
    private int f15372G;

    /* renamed from: H */
    private int f15373H;

    /* renamed from: I */
    private int f15374I;

    /* renamed from: J */
    private AudioAttributes f15375J;

    /* renamed from: K */
    private boolean f15376K;

    /* renamed from: L */
    private boolean f15377L;

    /* renamed from: M */
    private int f15378M;
    @Nullable

    /* renamed from: N */
    private PlaybackParameters f15379N;

    /* renamed from: O */
    private PlaybackParameters f15380O;

    /* renamed from: P */
    private long f15381P;

    /* renamed from: Q */
    private long f15382Q;
    @Nullable

    /* renamed from: R */
    private ByteBuffer f15383R;

    /* renamed from: S */
    private int f15384S;

    /* renamed from: T */
    private int f15385T;

    /* renamed from: U */
    private long f15386U;

    /* renamed from: V */
    private long f15387V;

    /* renamed from: W */
    private int f15388W;

    /* renamed from: X */
    private long f15389X;

    /* renamed from: Y */
    private long f15390Y;

    /* renamed from: Z */
    private int f15391Z;

    /* renamed from: aa */
    private int f15392aa;

    /* renamed from: ab */
    private long f15393ab;

    /* renamed from: ac */
    private float f15394ac;

    /* renamed from: ad */
    private AudioProcessor[] f15395ad;

    /* renamed from: ae */
    private ByteBuffer[] f15396ae;
    @Nullable

    /* renamed from: af */
    private ByteBuffer f15397af;
    @Nullable

    /* renamed from: ag */
    private ByteBuffer f15398ag;

    /* renamed from: ah */
    private byte[] f15399ah;

    /* renamed from: ai */
    private int f15400ai;

    /* renamed from: aj */
    private int f15401aj;

    /* renamed from: ak */
    private boolean f15402ak;

    /* renamed from: al */
    private boolean f15403al;

    /* renamed from: am */
    private int f15404am;

    /* renamed from: an */
    private boolean f15405an;

    /* renamed from: ao */
    private long f15406ao;
    @Nullable

    /* renamed from: q */
    private final AudioCapabilities f15407q;

    /* renamed from: r */
    private final AbstractC2447a f15408r;

    /* renamed from: s */
    private final boolean f15409s;

    /* renamed from: t */
    private final ChannelMappingAudioProcessor f15410t;

    /* renamed from: u */
    private final TrimmingAudioProcessor f15411u;

    /* renamed from: v */
    private final AudioProcessor[] f15412v;

    /* renamed from: w */
    private final AudioProcessor[] f15413w;

    /* renamed from: x */
    private final ConditionVariable f15414x;

    /* renamed from: y */
    private final AudioTrackPositionTracker f15415y;

    /* renamed from: z */
    private final ArrayDeque<C2449c> f15416z;

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$a */
    /* loaded from: classes.dex */
    public interface AbstractC2447a {
        /* renamed from: a */
        long mo26157a(long j);

        /* renamed from: a */
        PlaybackParameters mo26156a(PlaybackParameters uVar);

        /* renamed from: a */
        AudioProcessor[] mo26158a();

        /* renamed from: b */
        long mo26155b();
    }

    /* loaded from: classes.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$b */
    /* loaded from: classes.dex */
    public static class C2448b implements AbstractC2447a {

        /* renamed from: a */
        private final AudioProcessor[] f15421a;

        /* renamed from: b */
        private final SilenceSkippingAudioProcessor f15422b = new SilenceSkippingAudioProcessor();

        /* renamed from: c */
        private final SonicAudioProcessor f15423c = new SonicAudioProcessor();

        public C2448b(AudioProcessor... audioProcessorArr) {
            this.f15421a = (AudioProcessor[]) Arrays.copyOf(audioProcessorArr, audioProcessorArr.length + 2);
            AudioProcessor[] audioProcessorArr2 = this.f15421a;
            audioProcessorArr2[audioProcessorArr.length] = this.f15422b;
            audioProcessorArr2[audioProcessorArr.length + 1] = this.f15423c;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC2447a
        /* renamed from: a */
        public AudioProcessor[] mo26158a() {
            return this.f15421a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC2447a
        /* renamed from: a */
        public PlaybackParameters mo26156a(PlaybackParameters uVar) {
            this.f15422b.m26071a(uVar.f19733d);
            return new PlaybackParameters(this.f15423c.m26018a(uVar.f19731b), this.f15423c.m26015b(uVar.f19732c), uVar.f19733d);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC2447a
        /* renamed from: a */
        public long mo26157a(long j) {
            return this.f15423c.m26016a(j);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC2447a
        /* renamed from: b */
        public long mo26155b() {
            return this.f15422b.m26063j();
        }
    }

    public DefaultAudioSink(@Nullable AudioCapabilities bVar, AudioProcessor[] audioProcessorArr) {
        this(bVar, audioProcessorArr, false);
    }

    public DefaultAudioSink(@Nullable AudioCapabilities bVar, AudioProcessor[] audioProcessorArr, boolean z) {
        this(bVar, new C2448b(audioProcessorArr), z);
    }

    public DefaultAudioSink(@Nullable AudioCapabilities bVar, AbstractC2447a aVar, boolean z) {
        this.f15407q = bVar;
        this.f15408r = (AbstractC2447a) Assertions.m22991a(aVar);
        this.f15409s = z;
        this.f15414x = new ConditionVariable(true);
        this.f15415y = new AudioTrackPositionTracker(new C2450d());
        this.f15410t = new ChannelMappingAudioProcessor();
        this.f15411u = new TrimmingAudioProcessor();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new ResamplingAudioProcessor(), this.f15410t, this.f15411u);
        Collections.addAll(arrayList, aVar.mo26158a());
        this.f15412v = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[arrayList.size()]);
        this.f15413w = new AudioProcessor[]{new FloatResamplingAudioProcessor()};
        this.f15394ac = 1.0f;
        this.f15392aa = 0;
        this.f15375J = AudioAttributes.f15428a;
        this.f15404am = 0;
        this.f15380O = PlaybackParameters.f19730a;
        this.f15401aj = -1;
        this.f15395ad = new AudioProcessor[0];
        this.f15396ae = new ByteBuffer[0];
        this.f15416z = new ArrayDeque<>();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo26199a(AudioSink.AbstractC2444a aVar) {
        this.f15366A = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo26206a(int i) {
        if (C2855ab.m22922c(i)) {
            return i != 4 || C2855ab.f20360a >= 21;
        }
        AudioCapabilities bVar = this.f15407q;
        return bVar != null && bVar.m26145a(i);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public long mo26194a(boolean z) {
        if (!m26164q() || this.f15392aa == 0) {
            return Long.MIN_VALUE;
        }
        return this.f15393ab + m26185c(m26191b(Math.min(this.f15415y.m26114a(z), m26178e(m26162s()))));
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
    public void mo26205a(int r9, int r10, int r11, int r12, @androidx.annotation.Nullable int[] r13, int r14, int r15) throws com.google.android.exoplayer2.audio.AudioSink.ConfigurationException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.mo26205a(int, int, int, int, int[], int, int):void");
    }

    /* renamed from: k */
    private void m26170k() {
        AudioProcessor[] v;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : m26159v()) {
            if (audioProcessor.mo26014a()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.mo26004h();
            }
        }
        int size = arrayList.size();
        this.f15395ad = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.f15396ae = new ByteBuffer[size];
        m26169l();
    }

    /* renamed from: l */
    private void m26169l() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.f15395ad;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                audioProcessor.mo26004h();
                this.f15396ae[i] = audioProcessor.mo26006f();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: m */
    private void m26168m() throws AudioSink.InitializationException {
        this.f15414x.block();
        this.f15368C = m26161t();
        int audioSessionId = this.f15368C.getAudioSessionId();
        if (f15351b && C2855ab.f20360a < 21) {
            AudioTrack audioTrack = this.f15367B;
            if (!(audioTrack == null || audioSessionId == audioTrack.getAudioSessionId())) {
                m26165p();
            }
            if (this.f15367B == null) {
                this.f15367B = m26182d(audioSessionId);
            }
        }
        if (this.f15404am != audioSessionId) {
            this.f15404am = audioSessionId;
            AudioSink.AbstractC2444a aVar = this.f15366A;
            if (aVar != null) {
                aVar.mo26042a(audioSessionId);
            }
        }
        this.f15380O = this.f15377L ? this.f15408r.mo26156a(this.f15380O) : PlaybackParameters.f19730a;
        m26170k();
        this.f15415y.m26115a(this.f15368C, this.f15374I, this.f15388W, this.f15378M);
        m26166o();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo26208a() {
        this.f15403al = true;
        if (m26164q()) {
            this.f15415y.m26119a();
            this.f15368C.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public void mo26193b() {
        if (this.f15392aa == 1) {
            this.f15392aa = 2;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo26195a(ByteBuffer byteBuffer, long j) throws AudioSink.InitializationException, AudioSink.WriteException {
        ByteBuffer byteBuffer2 = this.f15397af;
        Assertions.m22987a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!m26164q()) {
            m26168m();
            if (this.f15403al) {
                mo26208a();
            }
        }
        if (!this.f15415y.m26117a(m26162s())) {
            return false;
        }
        if (this.f15397af == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.f15369D && this.f15391Z == 0) {
                this.f15391Z = m26204a(this.f15374I, byteBuffer);
                if (this.f15391Z == 0) {
                    return true;
                }
            }
            if (this.f15379N != null) {
                if (!m26167n()) {
                    return false;
                }
                PlaybackParameters uVar = this.f15379N;
                this.f15379N = null;
                this.f15416z.add(new C2449c(this.f15408r.mo26156a(uVar), Math.max(0L, j), m26178e(m26162s())));
                m26170k();
            }
            if (this.f15392aa == 0) {
                this.f15393ab = Math.max(0L, j);
                this.f15392aa = 1;
            } else {
                long d = this.f15393ab + m26181d(m26163r());
                if (this.f15392aa == 1 && Math.abs(d - j) > 200000) {
                    Log.e(f15362m, "Discontinuity detected [expected " + d + ", got " + j + "]");
                    this.f15392aa = 2;
                }
                if (this.f15392aa == 2) {
                    this.f15393ab += j - d;
                    this.f15392aa = 1;
                    AudioSink.AbstractC2444a aVar = this.f15366A;
                    if (aVar != null) {
                        aVar.mo26043a();
                    }
                }
            }
            if (this.f15369D) {
                this.f15386U += byteBuffer.remaining();
            } else {
                this.f15387V += this.f15391Z;
            }
            this.f15397af = byteBuffer;
        }
        if (this.f15376K) {
            m26203a(j);
        } else {
            m26188b(this.f15397af, j);
        }
        if (!this.f15397af.hasRemaining()) {
            this.f15397af = null;
            return true;
        } else if (!this.f15415y.m26110c(m26162s())) {
            return false;
        } else {
            Log.w(f15362m, "Resetting stalled audio track");
            mo26172i();
            return true;
        }
    }

    /* renamed from: a */
    private void m26203a(long j) throws AudioSink.WriteException {
        ByteBuffer byteBuffer;
        int length = this.f15395ad.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f15396ae[i - 1];
            } else {
                byteBuffer = this.f15397af;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f15349a;
                }
            }
            if (i == length) {
                m26188b(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.f15395ad[i];
                audioProcessor.mo26011a(byteBuffer);
                ByteBuffer f = audioProcessor.mo26006f();
                this.f15396ae[i] = f;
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
    private void m26188b(ByteBuffer byteBuffer, long j) throws AudioSink.WriteException {
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f15398ag;
            boolean z = true;
            int i = 0;
            if (byteBuffer2 != null) {
                Assertions.m22987a(byteBuffer2 == byteBuffer);
            } else {
                this.f15398ag = byteBuffer;
                if (C2855ab.f20360a < 21) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = this.f15399ah;
                    if (bArr == null || bArr.length < remaining) {
                        this.f15399ah = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.f15399ah, 0, remaining);
                    byteBuffer.position(position);
                    this.f15400ai = 0;
                }
            }
            int remaining2 = byteBuffer.remaining();
            if (C2855ab.f20360a < 21) {
                int b = this.f15415y.m26112b(this.f15389X);
                if (b > 0) {
                    i = this.f15368C.write(this.f15399ah, this.f15400ai, Math.min(remaining2, b));
                    if (i > 0) {
                        this.f15400ai += i;
                        byteBuffer.position(byteBuffer.position() + i);
                    }
                }
            } else if (this.f15405an) {
                if (j == C2423C.f15137b) {
                    z = false;
                }
                Assertions.m22985b(z);
                i = m26200a(this.f15368C, byteBuffer, remaining2, j);
            } else {
                i = m26201a(this.f15368C, byteBuffer, remaining2);
            }
            this.f15406ao = SystemClock.elapsedRealtime();
            if (i >= 0) {
                if (this.f15369D) {
                    this.f15389X += i;
                }
                if (i == remaining2) {
                    if (!this.f15369D) {
                        this.f15390Y += this.f15391Z;
                    }
                    this.f15398ag = null;
                    return;
                }
                return;
            }
            throw new AudioSink.WriteException(i);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: c */
    public void mo26187c() throws AudioSink.WriteException {
        if (!this.f15402ak && m26164q() && m26167n()) {
            this.f15415y.m26108d(m26162s());
            this.f15368C.stop();
            this.f15384S = 0;
            this.f15402ak = true;
        }
    }

    /* renamed from: n */
    private boolean m26167n() throws AudioSink.WriteException {
        boolean z;
        if (this.f15401aj == -1) {
            this.f15401aj = this.f15376K ? 0 : this.f15395ad.length;
            z = true;
        } else {
            z = false;
        }
        while (true) {
            int i = this.f15401aj;
            AudioProcessor[] audioProcessorArr = this.f15395ad;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                if (z) {
                    audioProcessor.mo26007e();
                }
                m26203a(C2423C.f15137b);
                if (!audioProcessor.mo26005g()) {
                    return false;
                }
                this.f15401aj++;
                z = true;
            } else {
                ByteBuffer byteBuffer = this.f15398ag;
                if (byteBuffer != null) {
                    m26188b(byteBuffer, C2423C.f15137b);
                    if (this.f15398ag != null) {
                        return false;
                    }
                }
                this.f15401aj = -1;
                return true;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: d */
    public boolean mo26183d() {
        return !m26164q() || (this.f15402ak && !mo26179e());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: e */
    public boolean mo26179e() {
        return m26164q() && this.f15415y.m26106e(m26162s());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public PlaybackParameters mo26196a(PlaybackParameters uVar) {
        if (!m26164q() || this.f15377L) {
            PlaybackParameters uVar2 = this.f15379N;
            if (uVar2 == null) {
                uVar2 = !this.f15416z.isEmpty() ? this.f15416z.getLast().f15424a : this.f15380O;
            }
            if (!uVar.equals(uVar2)) {
                if (m26164q()) {
                    this.f15379N = uVar;
                } else {
                    this.f15380O = this.f15408r.mo26156a(uVar);
                }
            }
            return this.f15380O;
        }
        this.f15380O = PlaybackParameters.f19730a;
        return this.f15380O;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: f */
    public PlaybackParameters mo26176f() {
        return this.f15380O;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo26197a(AudioAttributes aVar) {
        if (!this.f15375J.equals(aVar)) {
            this.f15375J = aVar;
            if (!this.f15405an) {
                mo26172i();
                this.f15404am = 0;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public void mo26192b(int i) {
        if (this.f15404am != i) {
            this.f15404am = i;
            mo26172i();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: c */
    public void mo26186c(int i) {
        Assertions.m22985b(C2855ab.f20360a >= 21);
        if (!this.f15405an || this.f15404am != i) {
            this.f15405an = true;
            this.f15404am = i;
            mo26172i();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: g */
    public void mo26174g() {
        if (this.f15405an) {
            this.f15405an = false;
            this.f15404am = 0;
            mo26172i();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo26207a(float f) {
        if (this.f15394ac != f) {
            this.f15394ac = f;
            m26166o();
        }
    }

    /* renamed from: o */
    private void m26166o() {
        if (m26164q()) {
            if (C2855ab.f20360a >= 21) {
                m26202a(this.f15368C, this.f15394ac);
            } else {
                m26190b(this.f15368C, this.f15394ac);
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: h */
    public void mo26173h() {
        this.f15403al = false;
        if (m26164q() && this.f15415y.m26111c()) {
            this.f15368C.pause();
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.exoplayer2.audio.DefaultAudioSink$1] */
    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: i */
    public void mo26172i() {
        if (m26164q()) {
            this.f15386U = 0L;
            this.f15387V = 0L;
            this.f15389X = 0L;
            this.f15390Y = 0L;
            this.f15391Z = 0;
            PlaybackParameters uVar = this.f15379N;
            if (uVar != null) {
                this.f15380O = uVar;
                this.f15379N = null;
            } else if (!this.f15416z.isEmpty()) {
                this.f15380O = this.f15416z.getLast().f15424a;
            }
            this.f15416z.clear();
            this.f15381P = 0L;
            this.f15382Q = 0L;
            this.f15397af = null;
            this.f15398ag = null;
            m26169l();
            this.f15402ak = false;
            this.f15401aj = -1;
            this.f15383R = null;
            this.f15384S = 0;
            this.f15392aa = 0;
            if (this.f15415y.m26113b()) {
                this.f15368C.pause();
            }
            final AudioTrack audioTrack = this.f15368C;
            this.f15368C = null;
            this.f15415y.m26109d();
            this.f15414x.close();
            new Thread() { // from class: com.google.android.exoplayer2.audio.DefaultAudioSink.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                    } finally {
                        DefaultAudioSink.this.f15414x.open();
                    }
                }
            }.start();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: j */
    public void mo26171j() {
        mo26172i();
        m26165p();
        for (AudioProcessor audioProcessor : this.f15412v) {
            audioProcessor.mo26003i();
        }
        for (AudioProcessor audioProcessor2 : this.f15413w) {
            audioProcessor2.mo26003i();
        }
        this.f15404am = 0;
        this.f15403al = false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.exoplayer2.audio.DefaultAudioSink$2] */
    /* renamed from: p */
    private void m26165p() {
        final AudioTrack audioTrack = this.f15367B;
        if (audioTrack != null) {
            this.f15367B = null;
            new Thread() { // from class: com.google.android.exoplayer2.audio.DefaultAudioSink.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    audioTrack.release();
                }
            }.start();
        }
    }

    /* renamed from: b */
    private long m26191b(long j) {
        C2449c cVar = null;
        while (!this.f15416z.isEmpty() && j >= this.f15416z.getFirst().f15426c) {
            cVar = this.f15416z.remove();
        }
        if (cVar != null) {
            this.f15380O = cVar.f15424a;
            this.f15382Q = cVar.f15426c;
            this.f15381P = cVar.f15425b - this.f15393ab;
        }
        if (this.f15380O.f19731b == 1.0f) {
            return (j + this.f15381P) - this.f15382Q;
        }
        if (this.f15416z.isEmpty()) {
            return this.f15381P + this.f15408r.mo26157a(j - this.f15382Q);
        }
        return this.f15381P + C2855ab.m22973a(j - this.f15382Q, this.f15380O.f19731b);
    }

    /* renamed from: c */
    private long m26185c(long j) {
        return j + m26178e(this.f15408r.mo26155b());
    }

    /* renamed from: q */
    private boolean m26164q() {
        return this.f15368C != null;
    }

    /* renamed from: d */
    private long m26181d(long j) {
        return (j * 1000000) / this.f15371F;
    }

    /* renamed from: e */
    private long m26178e(long j) {
        return (j * 1000000) / this.f15372G;
    }

    /* renamed from: f */
    private long m26175f(long j) {
        return (j * this.f15372G) / 1000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public long m26163r() {
        return this.f15369D ? this.f15386U / this.f15385T : this.f15387V;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public long m26162s() {
        return this.f15369D ? this.f15389X / this.f15388W : this.f15390Y;
    }

    /* renamed from: t */
    private AudioTrack m26161t() throws AudioSink.InitializationException {
        AudioTrack audioTrack;
        if (C2855ab.f20360a >= 21) {
            audioTrack = m26160u();
        } else {
            int g = C2855ab.m22909g(this.f15375J.f15431d);
            int i = this.f15404am;
            if (i == 0) {
                audioTrack = new AudioTrack(g, this.f15372G, this.f15373H, this.f15374I, this.f15378M, 1);
            } else {
                audioTrack = new AudioTrack(g, this.f15372G, this.f15373H, this.f15374I, this.f15378M, 1, i);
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
        throw new AudioSink.InitializationException(state, this.f15372G, this.f15373H, this.f15378M);
    }

    @TargetApi(21)
    /* renamed from: u */
    private AudioTrack m26160u() {
        AudioAttributes audioAttributes;
        if (this.f15405an) {
            audioAttributes = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            audioAttributes = this.f15375J.m26151a();
        }
        AudioFormat build = new AudioFormat.Builder().setChannelMask(this.f15373H).setEncoding(this.f15374I).setSampleRate(this.f15372G).build();
        int i = this.f15404am;
        return new AudioTrack(audioAttributes, build, this.f15378M, 1, i != 0 ? i : 0);
    }

    /* renamed from: d */
    private AudioTrack m26182d(int i) {
        return new AudioTrack(3, OpenAuthTask.f11161d, 4, 2, 2, 0, i);
    }

    /* renamed from: v */
    private AudioProcessor[] m26159v() {
        return this.f15370E ? this.f15413w : this.f15412v;
    }

    /* renamed from: a */
    private static int m26204a(int i, ByteBuffer byteBuffer) {
        if (i == 7 || i == 8) {
            return DtsUtil.m26093a(byteBuffer);
        }
        if (i == 5) {
            return Ac3Util.m26218a();
        }
        if (i == 6) {
            return Ac3Util.m26214a(byteBuffer);
        }
        if (i == 14) {
            int b = Ac3Util.m26210b(byteBuffer);
            if (b == -1) {
                return 0;
            }
            return Ac3Util.m26213a(byteBuffer, b) * 16;
        }
        throw new IllegalStateException("Unexpected audio encoding: " + i);
    }

    @TargetApi(21)
    /* renamed from: a */
    private static int m26201a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @TargetApi(21)
    /* renamed from: a */
    private int m26200a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (this.f15383R == null) {
            this.f15383R = ByteBuffer.allocate(16);
            this.f15383R.order(ByteOrder.BIG_ENDIAN);
            this.f15383R.putInt(1431633921);
        }
        if (this.f15384S == 0) {
            this.f15383R.putInt(4, i);
            this.f15383R.putLong(8, j * 1000);
            this.f15383R.position(0);
            this.f15384S = i;
        }
        int remaining = this.f15383R.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.f15383R, remaining, 1);
            if (write < 0) {
                this.f15384S = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int a = m26201a(audioTrack, byteBuffer, i);
        if (a < 0) {
            this.f15384S = 0;
            return a;
        }
        this.f15384S -= a;
        return a;
    }

    @TargetApi(21)
    /* renamed from: a */
    private static void m26202a(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    /* renamed from: b */
    private static void m26190b(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$c */
    /* loaded from: classes.dex */
    public static final class C2449c {

        /* renamed from: a */
        private final PlaybackParameters f15424a;

        /* renamed from: b */
        private final long f15425b;

        /* renamed from: c */
        private final long f15426c;

        private C2449c(PlaybackParameters uVar, long j, long j2) {
            this.f15424a = uVar;
            this.f15425b = j;
            this.f15426c = j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$d */
    /* loaded from: classes.dex */
    private final class C2450d implements AudioTrackPositionTracker.AbstractC2464a {
        private C2450d() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.AbstractC2464a
        /* renamed from: a */
        public void mo26097a(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m26163r() + ", " + DefaultAudioSink.this.m26162s();
            if (!DefaultAudioSink.f15352c) {
                Log.w(DefaultAudioSink.f15362m, str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.AbstractC2464a
        /* renamed from: b */
        public void mo26096b(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m26163r() + ", " + DefaultAudioSink.this.m26162s();
            if (!DefaultAudioSink.f15352c) {
                Log.w(DefaultAudioSink.f15362m, str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.AbstractC2464a
        /* renamed from: a */
        public void mo26098a(long j) {
            Log.w(DefaultAudioSink.f15362m, "Ignoring impossibly large audio latency: " + j);
        }

        @Override // com.google.android.exoplayer2.audio.AudioTrackPositionTracker.AbstractC2464a
        /* renamed from: a */
        public void mo26099a(int i, long j) {
            if (DefaultAudioSink.this.f15366A != null) {
                DefaultAudioSink.this.f15366A.mo26041a(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f15406ao);
            }
        }
    }
}
