package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import com.alipay.sdk.app.OpenAuthTask;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.C5992g;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: b */
    public static boolean f17314b = false;

    /* renamed from: c */
    public static boolean f17315c = false;

    /* renamed from: d */
    private static final long f17316d = 250000;

    /* renamed from: e */
    private static final long f17317e = 750000;

    /* renamed from: f */
    private static final long f17318f = 250000;

    /* renamed from: g */
    private static final int f17319g = 4;

    /* renamed from: h */
    private static final int f17320h = -2;

    /* renamed from: i */
    private static final int f17321i = 0;

    /* renamed from: j */
    private static final int f17322j = 1;

    /* renamed from: k */
    private static final int f17323k = 1;
    @SuppressLint({"InlinedApi"})

    /* renamed from: l */
    private static final int f17324l = 1;

    /* renamed from: m */
    private static final String f17325m = "AudioTrack";

    /* renamed from: n */
    private static final int f17326n = 0;

    /* renamed from: o */
    private static final int f17327o = 1;

    /* renamed from: p */
    private static final int f17328p = 2;
    @AbstractC0209ag

    /* renamed from: A */
    private AudioSink.AbstractC5963a f17329A;
    @AbstractC0209ag

    /* renamed from: B */
    private AudioTrack f17330B;

    /* renamed from: C */
    private AudioTrack f17331C;

    /* renamed from: D */
    private boolean f17332D;

    /* renamed from: E */
    private boolean f17333E;

    /* renamed from: F */
    private int f17334F;

    /* renamed from: G */
    private int f17335G;

    /* renamed from: H */
    private int f17336H;

    /* renamed from: I */
    private int f17337I;

    /* renamed from: J */
    private C5974b f17338J;

    /* renamed from: K */
    private boolean f17339K;

    /* renamed from: L */
    private boolean f17340L;

    /* renamed from: M */
    private int f17341M;
    @AbstractC0209ag

    /* renamed from: N */
    private C6849v f17342N;

    /* renamed from: O */
    private C6849v f17343O;

    /* renamed from: P */
    private long f17344P;

    /* renamed from: Q */
    private long f17345Q;
    @AbstractC0209ag

    /* renamed from: R */
    private ByteBuffer f17346R;

    /* renamed from: S */
    private int f17347S;

    /* renamed from: T */
    private int f17348T;

    /* renamed from: U */
    private long f17349U;

    /* renamed from: V */
    private long f17350V;

    /* renamed from: W */
    private int f17351W;

    /* renamed from: X */
    private long f17352X;

    /* renamed from: Y */
    private long f17353Y;

    /* renamed from: Z */
    private int f17354Z;

    /* renamed from: aa */
    private int f17355aa;

    /* renamed from: ab */
    private long f17356ab;

    /* renamed from: ac */
    private float f17357ac;

    /* renamed from: ad */
    private AudioProcessor[] f17358ad;

    /* renamed from: ae */
    private ByteBuffer[] f17359ae;
    @AbstractC0209ag

    /* renamed from: af */
    private ByteBuffer f17360af;
    @AbstractC0209ag

    /* renamed from: ag */
    private ByteBuffer f17361ag;

    /* renamed from: ah */
    private byte[] f17362ah;

    /* renamed from: ai */
    private int f17363ai;

    /* renamed from: aj */
    private int f17364aj;

    /* renamed from: ak */
    private boolean f17365ak;

    /* renamed from: al */
    private boolean f17366al;

    /* renamed from: am */
    private int f17367am;

    /* renamed from: an */
    private boolean f17368an;

    /* renamed from: ao */
    private long f17369ao;
    @AbstractC0209ag

    /* renamed from: q */
    private final C5977c f17370q;

    /* renamed from: r */
    private final AbstractC5966a f17371r;

    /* renamed from: s */
    private final boolean f17372s;

    /* renamed from: t */
    private final C5994h f17373t;

    /* renamed from: u */
    private final C6007q f17374u;

    /* renamed from: v */
    private final AudioProcessor[] f17375v;

    /* renamed from: w */
    private final AudioProcessor[] f17376w;

    /* renamed from: x */
    private final ConditionVariable f17377x;

    /* renamed from: y */
    private final C5992g f17378y;

    /* renamed from: z */
    private final ArrayDeque<C5968c> f17379z;

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5966a {
        /* renamed from: a */
        long mo50948a(long j);

        /* renamed from: a */
        C6849v mo50947a(C6849v vVar);

        /* renamed from: a */
        AudioProcessor[] mo50949a();

        /* renamed from: b */
        long mo50946b();
    }

    /* loaded from: classes4.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$b */
    /* loaded from: classes4.dex */
    public static class C5967b implements AbstractC5966a {

        /* renamed from: a */
        private final AudioProcessor[] f17384a;

        /* renamed from: b */
        private final C6001m f17385b = new C6001m();

        /* renamed from: c */
        private final C6006p f17386c = new C6006p();

        public C5967b(AudioProcessor... audioProcessorArr) {
            this.f17384a = (AudioProcessor[]) Arrays.copyOf(audioProcessorArr, audioProcessorArr.length + 2);
            AudioProcessor[] audioProcessorArr2 = this.f17384a;
            audioProcessorArr2[audioProcessorArr.length] = this.f17385b;
            audioProcessorArr2[audioProcessorArr.length + 1] = this.f17386c;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC5966a
        /* renamed from: a */
        public AudioProcessor[] mo50949a() {
            return this.f17384a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC5966a
        /* renamed from: a */
        public C6849v mo50947a(C6849v vVar) {
            this.f17385b.m50852a(vVar.f22669d);
            return new C6849v(this.f17386c.m50799a(vVar.f22667b), this.f17386c.m50796b(vVar.f22668c), vVar.f22669d);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC5966a
        /* renamed from: a */
        public long mo50948a(long j) {
            return this.f17386c.m50797a(j);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AbstractC5966a
        /* renamed from: b */
        public long mo50946b() {
            return this.f17385b.m50844j();
        }
    }

    public DefaultAudioSink(@AbstractC0209ag C5977c cVar, AudioProcessor[] audioProcessorArr) {
        this(cVar, audioProcessorArr, false);
    }

    public DefaultAudioSink(@AbstractC0209ag C5977c cVar, AudioProcessor[] audioProcessorArr, boolean z) {
        this(cVar, new C5967b(audioProcessorArr), z);
    }

    public DefaultAudioSink(@AbstractC0209ag C5977c cVar, AbstractC5966a aVar, boolean z) {
        this.f17370q = cVar;
        this.f17371r = (AbstractC5966a) C6808a.m47828a(aVar);
        this.f17372s = z;
        this.f17377x = new ConditionVariable(true);
        this.f17378y = new C5992g(new C5969d());
        this.f17373t = new C5994h();
        this.f17374u = new C6007q();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C6000l(), this.f17373t, this.f17374u);
        Collections.addAll(arrayList, aVar.mo50949a());
        this.f17375v = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[arrayList.size()]);
        this.f17376w = new AudioProcessor[]{new C5996j()};
        this.f17357ac = 1.0f;
        this.f17355aa = 0;
        this.f17338J = C5974b.f17411a;
        this.f17367am = 0;
        this.f17343O = C6849v.f22666a;
        this.f17364aj = -1;
        this.f17358ad = new AudioProcessor[0];
        this.f17359ae = new ByteBuffer[0];
        this.f17379z = new ArrayDeque<>();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo50990a(AudioSink.AbstractC5963a aVar) {
        this.f17329A = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo50997a(int i) {
        if (C6812ad.m47745c(i)) {
            return i != 4 || C6812ad.f22479a >= 21;
        }
        C5977c cVar = this.f17370q;
        return cVar != null && cVar.m50926a(i);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public long mo50985a(boolean z) {
        if (!m50955q() || this.f17355aa == 0) {
            return Long.MIN_VALUE;
        }
        return this.f17356ab + m50976c(m50982b(Math.min(this.f17378y.m50895a(z), m50969e(m50953s()))));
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
    public void mo50996a(int r9, int r10, int r11, int r12, @android.support.annotation.AbstractC0209ag int[] r13, int r14, int r15) throws com.google.android.exoplayer2.audio.AudioSink.ConfigurationException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.mo50996a(int, int, int, int, int[], int, int):void");
    }

    /* renamed from: k */
    private void m50961k() {
        AudioProcessor[] v;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : m50950v()) {
            if (audioProcessor.mo50795a()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.mo50785h();
            }
        }
        int size = arrayList.size();
        this.f17358ad = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.f17359ae = new ByteBuffer[size];
        m50960l();
    }

    /* renamed from: l */
    private void m50960l() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.f17358ad;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                audioProcessor.mo50785h();
                this.f17359ae[i] = audioProcessor.mo50787f();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: m */
    private void m50959m() throws AudioSink.InitializationException {
        this.f17377x.block();
        this.f17331C = m50952t();
        int audioSessionId = this.f17331C.getAudioSessionId();
        if (f17314b && C6812ad.f22479a < 21) {
            AudioTrack audioTrack = this.f17330B;
            if (!(audioTrack == null || audioSessionId == audioTrack.getAudioSessionId())) {
                m50956p();
            }
            if (this.f17330B == null) {
                this.f17330B = m50973d(audioSessionId);
            }
        }
        if (this.f17367am != audioSessionId) {
            this.f17367am = audioSessionId;
            AudioSink.AbstractC5963a aVar = this.f17329A;
            if (aVar != null) {
                aVar.mo50823a(audioSessionId);
            }
        }
        this.f17343O = this.f17340L ? this.f17371r.mo50947a(this.f17343O) : C6849v.f22666a;
        m50961k();
        this.f17378y.m50896a(this.f17331C, this.f17337I, this.f17351W, this.f17341M);
        m50957o();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo50999a() {
        this.f17366al = true;
        if (m50955q()) {
            this.f17378y.m50900a();
            this.f17331C.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public void mo50984b() {
        if (this.f17355aa == 1) {
            this.f17355aa = 2;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public boolean mo50986a(ByteBuffer byteBuffer, long j) throws AudioSink.InitializationException, AudioSink.WriteException {
        ByteBuffer byteBuffer2 = this.f17360af;
        C6808a.m47824a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!m50955q()) {
            m50959m();
            if (this.f17366al) {
                mo50999a();
            }
        }
        if (!this.f17378y.m50898a(m50953s())) {
            return false;
        }
        if (this.f17360af == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.f17332D && this.f17354Z == 0) {
                this.f17354Z = m50995a(this.f17337I, byteBuffer);
                if (this.f17354Z == 0) {
                    return true;
                }
            }
            if (this.f17342N != null) {
                if (!m50958n()) {
                    return false;
                }
                C6849v vVar = this.f17342N;
                this.f17342N = null;
                this.f17379z.add(new C5968c(this.f17371r.mo50947a(vVar), Math.max(0L, j), m50969e(m50953s())));
                m50961k();
            }
            if (this.f17355aa == 0) {
                this.f17356ab = Math.max(0L, j);
                this.f17355aa = 1;
            } else {
                long d = this.f17356ab + m50972d(m50954r());
                if (this.f17355aa == 1 && Math.abs(d - j) > 200000) {
                    Log.e(f17325m, "Discontinuity detected [expected " + d + ", got " + j + "]");
                    this.f17355aa = 2;
                }
                if (this.f17355aa == 2) {
                    this.f17356ab += j - d;
                    this.f17355aa = 1;
                    AudioSink.AbstractC5963a aVar = this.f17329A;
                    if (aVar != null) {
                        aVar.mo50824a();
                    }
                }
            }
            if (this.f17332D) {
                this.f17349U += byteBuffer.remaining();
            } else {
                this.f17350V += this.f17354Z;
            }
            this.f17360af = byteBuffer;
        }
        if (this.f17339K) {
            m50994a(j);
        } else {
            m50979b(this.f17360af, j);
        }
        if (!this.f17360af.hasRemaining()) {
            this.f17360af = null;
            return true;
        } else if (!this.f17378y.m50891c(m50953s())) {
            return false;
        } else {
            Log.w(f17325m, "Resetting stalled audio track");
            mo50963i();
            return true;
        }
    }

    /* renamed from: a */
    private void m50994a(long j) throws AudioSink.WriteException {
        ByteBuffer byteBuffer;
        int length = this.f17358ad.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f17359ae[i - 1];
            } else {
                byteBuffer = this.f17360af;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f17312a;
                }
            }
            if (i == length) {
                m50979b(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.f17358ad[i];
                audioProcessor.mo50792a(byteBuffer);
                ByteBuffer f = audioProcessor.mo50787f();
                this.f17359ae[i] = f;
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
    private void m50979b(ByteBuffer byteBuffer, long j) throws AudioSink.WriteException {
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f17361ag;
            boolean z = true;
            int i = 0;
            if (byteBuffer2 != null) {
                C6808a.m47824a(byteBuffer2 == byteBuffer);
            } else {
                this.f17361ag = byteBuffer;
                if (C6812ad.f22479a < 21) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = this.f17362ah;
                    if (bArr == null || bArr.length < remaining) {
                        this.f17362ah = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.f17362ah, 0, remaining);
                    byteBuffer.position(position);
                    this.f17363ai = 0;
                }
            }
            int remaining2 = byteBuffer.remaining();
            if (C6812ad.f22479a < 21) {
                int b = this.f17378y.m50893b(this.f17352X);
                if (b > 0) {
                    i = this.f17331C.write(this.f17362ah, this.f17363ai, Math.min(remaining2, b));
                    if (i > 0) {
                        this.f17363ai += i;
                        byteBuffer.position(byteBuffer.position() + i);
                    }
                }
            } else if (this.f17368an) {
                if (j == C6011c.f17743b) {
                    z = false;
                }
                C6808a.m47822b(z);
                i = m50991a(this.f17331C, byteBuffer, remaining2, j);
            } else {
                i = m50992a(this.f17331C, byteBuffer, remaining2);
            }
            this.f17369ao = SystemClock.elapsedRealtime();
            if (i >= 0) {
                if (this.f17332D) {
                    this.f17352X += i;
                }
                if (i == remaining2) {
                    if (!this.f17332D) {
                        this.f17353Y += this.f17354Z;
                    }
                    this.f17361ag = null;
                    return;
                }
                return;
            }
            throw new AudioSink.WriteException(i);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: c */
    public void mo50978c() throws AudioSink.WriteException {
        if (!this.f17365ak && m50955q() && m50958n()) {
            this.f17378y.m50889d(m50953s());
            this.f17331C.stop();
            this.f17347S = 0;
            this.f17365ak = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0032 -> B:9:0x0012). Please submit an issue!!! */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m50958n() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
        /*
            r9 = this;
            int r0 = r9.f17364aj
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L14
            boolean r0 = r9.f17339K
            if (r0 == 0) goto Ld
            r0 = 0
            goto L10
        Ld:
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r9.f17358ad
            int r0 = r0.length
        L10:
            r9.f17364aj = r0
        L12:
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            int r4 = r9.f17364aj
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.f17358ad
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L38
            r4 = r5[r4]
            if (r0 == 0) goto L28
            r4.mo50788e()
        L28:
            r9.m50994a(r7)
            boolean r0 = r4.mo50786g()
            if (r0 != 0) goto L32
            return r3
        L32:
            int r0 = r9.f17364aj
            int r0 = r0 + r2
            r9.f17364aj = r0
            goto L12
        L38:
            java.nio.ByteBuffer r0 = r9.f17361ag
            if (r0 == 0) goto L44
            r9.m50979b(r0, r7)
            java.nio.ByteBuffer r0 = r9.f17361ag
            if (r0 == 0) goto L44
            return r3
        L44:
            r9.f17364aj = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.m50958n():boolean");
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: d */
    public boolean mo50974d() {
        return !m50955q() || (this.f17365ak && !mo50970e());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: e */
    public boolean mo50970e() {
        return m50955q() && this.f17378y.m50887e(m50953s());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public C6849v mo50987a(C6849v vVar) {
        if (!m50955q() || this.f17340L) {
            C6849v vVar2 = this.f17342N;
            if (vVar2 == null) {
                vVar2 = !this.f17379z.isEmpty() ? this.f17379z.getLast().f17387a : this.f17343O;
            }
            if (!vVar.equals(vVar2)) {
                if (m50955q()) {
                    this.f17342N = vVar;
                } else {
                    this.f17343O = this.f17371r.mo50947a(vVar);
                }
            }
            return this.f17343O;
        }
        this.f17343O = C6849v.f22666a;
        return this.f17343O;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: f */
    public C6849v mo50967f() {
        return this.f17343O;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo50988a(C5974b bVar) {
        if (!this.f17338J.equals(bVar)) {
            this.f17338J = bVar;
            if (!this.f17368an) {
                mo50963i();
                this.f17367am = 0;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: b */
    public void mo50983b(int i) {
        if (this.f17367am != i) {
            this.f17367am = i;
            mo50963i();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: c */
    public void mo50977c(int i) {
        C6808a.m47822b(C6812ad.f22479a >= 21);
        if (!this.f17368an || this.f17367am != i) {
            this.f17368an = true;
            this.f17367am = i;
            mo50963i();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: g */
    public void mo50965g() {
        if (this.f17368an) {
            this.f17368an = false;
            this.f17367am = 0;
            mo50963i();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: a */
    public void mo50998a(float f) {
        if (this.f17357ac != f) {
            this.f17357ac = f;
            m50957o();
        }
    }

    /* renamed from: o */
    private void m50957o() {
        if (m50955q()) {
            if (C6812ad.f22479a >= 21) {
                m50993a(this.f17331C, this.f17357ac);
            } else {
                m50981b(this.f17331C, this.f17357ac);
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: h */
    public void mo50964h() {
        this.f17366al = false;
        if (m50955q() && this.f17378y.m50892c()) {
            this.f17331C.pause();
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.exoplayer2.audio.DefaultAudioSink$1] */
    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: i */
    public void mo50963i() {
        if (m50955q()) {
            this.f17349U = 0L;
            this.f17350V = 0L;
            this.f17352X = 0L;
            this.f17353Y = 0L;
            this.f17354Z = 0;
            C6849v vVar = this.f17342N;
            if (vVar != null) {
                this.f17343O = vVar;
                this.f17342N = null;
            } else if (!this.f17379z.isEmpty()) {
                this.f17343O = this.f17379z.getLast().f17387a;
            }
            this.f17379z.clear();
            this.f17344P = 0L;
            this.f17345Q = 0L;
            this.f17360af = null;
            this.f17361ag = null;
            m50960l();
            this.f17365ak = false;
            this.f17364aj = -1;
            this.f17346R = null;
            this.f17347S = 0;
            this.f17355aa = 0;
            if (this.f17378y.m50894b()) {
                this.f17331C.pause();
            }
            final AudioTrack audioTrack = this.f17331C;
            this.f17331C = null;
            this.f17378y.m50890d();
            this.f17377x.close();
            new Thread() { // from class: com.google.android.exoplayer2.audio.DefaultAudioSink.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                    } finally {
                        DefaultAudioSink.this.f17377x.open();
                    }
                }
            }.start();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: j */
    public void mo50962j() {
        mo50963i();
        m50956p();
        for (AudioProcessor audioProcessor : this.f17375v) {
            audioProcessor.mo50784i();
        }
        for (AudioProcessor audioProcessor2 : this.f17376w) {
            audioProcessor2.mo50784i();
        }
        this.f17367am = 0;
        this.f17366al = false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.exoplayer2.audio.DefaultAudioSink$2] */
    /* renamed from: p */
    private void m50956p() {
        final AudioTrack audioTrack = this.f17330B;
        if (audioTrack != null) {
            this.f17330B = null;
            new Thread() { // from class: com.google.android.exoplayer2.audio.DefaultAudioSink.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    audioTrack.release();
                }
            }.start();
        }
    }

    /* renamed from: b */
    private long m50982b(long j) {
        long j2;
        long a;
        C5968c cVar = null;
        while (!this.f17379z.isEmpty() && j >= this.f17379z.getFirst().f17389c) {
            cVar = this.f17379z.remove();
        }
        if (cVar != null) {
            this.f17343O = cVar.f17387a;
            this.f17345Q = cVar.f17389c;
            this.f17344P = cVar.f17388b - this.f17356ab;
        }
        if (this.f17343O.f22667b == 1.0f) {
            return (j + this.f17344P) - this.f17345Q;
        }
        if (this.f17379z.isEmpty()) {
            j2 = this.f17344P;
            a = this.f17371r.mo50948a(j - this.f17345Q);
        } else {
            j2 = this.f17344P;
            a = C6812ad.m47796a(j - this.f17345Q, this.f17343O.f22667b);
        }
        return j2 + a;
    }

    /* renamed from: c */
    private long m50976c(long j) {
        return j + m50969e(this.f17371r.mo50946b());
    }

    /* renamed from: q */
    private boolean m50955q() {
        return this.f17331C != null;
    }

    /* renamed from: d */
    private long m50972d(long j) {
        return (j * 1000000) / this.f17334F;
    }

    /* renamed from: e */
    private long m50969e(long j) {
        return (j * 1000000) / this.f17335G;
    }

    /* renamed from: f */
    private long m50966f(long j) {
        return (j * this.f17335G) / 1000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public long m50954r() {
        return this.f17332D ? this.f17349U / this.f17348T : this.f17350V;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public long m50953s() {
        return this.f17332D ? this.f17352X / this.f17351W : this.f17353Y;
    }

    /* renamed from: t */
    private AudioTrack m50952t() throws AudioSink.InitializationException {
        AudioTrack audioTrack;
        if (C6812ad.f22479a >= 21) {
            audioTrack = m50951u();
        } else {
            int g = C6812ad.m47732g(this.f17338J.f17414d);
            int i = this.f17367am;
            if (i == 0) {
                audioTrack = new AudioTrack(g, this.f17335G, this.f17336H, this.f17337I, this.f17341M, 1);
            } else {
                audioTrack = new AudioTrack(g, this.f17335G, this.f17336H, this.f17337I, this.f17341M, 1, i);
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
        throw new AudioSink.InitializationException(state, this.f17335G, this.f17336H, this.f17341M);
    }

    @TargetApi(21)
    /* renamed from: u */
    private AudioTrack m50951u() {
        AudioAttributes audioAttributes;
        if (this.f17368an) {
            audioAttributes = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            audioAttributes = this.f17338J.m50932a();
        }
        AudioAttributes audioAttributes2 = audioAttributes;
        AudioFormat build = new AudioFormat.Builder().setChannelMask(this.f17336H).setEncoding(this.f17337I).setSampleRate(this.f17335G).build();
        int i = this.f17367am;
        return new AudioTrack(audioAttributes2, build, this.f17341M, 1, i != 0 ? i : 0);
    }

    /* renamed from: d */
    private AudioTrack m50973d(int i) {
        return new AudioTrack(3, OpenAuthTask.f5402d, 4, 2, 2, 0, i);
    }

    /* renamed from: v */
    private AudioProcessor[] m50950v() {
        return this.f17333E ? this.f17376w : this.f17375v;
    }

    /* renamed from: a */
    private static int m50995a(int i, ByteBuffer byteBuffer) {
        if (i == 7 || i == 8) {
            return C5995i.m50874a(byteBuffer);
        }
        if (i == 5) {
            return C5970a.m50942a();
        }
        if (i == 6) {
            return C5970a.m50938a(byteBuffer);
        }
        if (i == 14) {
            int b = C5970a.m50934b(byteBuffer);
            if (b == -1) {
                return 0;
            }
            return C5970a.m50937a(byteBuffer, b) * 16;
        }
        throw new IllegalStateException("Unexpected audio encoding: " + i);
    }

    @TargetApi(21)
    /* renamed from: a */
    private static int m50992a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @TargetApi(21)
    /* renamed from: a */
    private int m50991a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (this.f17346R == null) {
            this.f17346R = ByteBuffer.allocate(16);
            this.f17346R.order(ByteOrder.BIG_ENDIAN);
            this.f17346R.putInt(1431633921);
        }
        if (this.f17347S == 0) {
            this.f17346R.putInt(4, i);
            this.f17346R.putLong(8, j * 1000);
            this.f17346R.position(0);
            this.f17347S = i;
        }
        int remaining = this.f17346R.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.f17346R, remaining, 1);
            if (write < 0) {
                this.f17347S = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int a = m50992a(audioTrack, byteBuffer, i);
        if (a < 0) {
            this.f17347S = 0;
            return a;
        }
        this.f17347S -= a;
        return a;
    }

    @TargetApi(21)
    /* renamed from: a */
    private static void m50993a(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    /* renamed from: b */
    private static void m50981b(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$c */
    /* loaded from: classes4.dex */
    public static final class C5968c {

        /* renamed from: a */
        private final C6849v f17387a;

        /* renamed from: b */
        private final long f17388b;

        /* renamed from: c */
        private final long f17389c;

        private C5968c(C6849v vVar, long j, long j2) {
            this.f17387a = vVar;
            this.f17388b = j;
            this.f17389c = j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$d */
    /* loaded from: classes4.dex */
    private final class C5969d implements C5992g.AbstractC5993a {
        private C5969d() {
        }

        @Override // com.google.android.exoplayer2.audio.C5992g.AbstractC5993a
        /* renamed from: a */
        public void mo50878a(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m50954r() + ", " + DefaultAudioSink.this.m50953s();
            if (!DefaultAudioSink.f17315c) {
                Log.w(DefaultAudioSink.f17325m, str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str);
        }

        @Override // com.google.android.exoplayer2.audio.C5992g.AbstractC5993a
        /* renamed from: b */
        public void mo50877b(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m50954r() + ", " + DefaultAudioSink.this.m50953s();
            if (!DefaultAudioSink.f17315c) {
                Log.w(DefaultAudioSink.f17325m, str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str);
        }

        @Override // com.google.android.exoplayer2.audio.C5992g.AbstractC5993a
        /* renamed from: a */
        public void mo50879a(long j) {
            Log.w(DefaultAudioSink.f17325m, "Ignoring impossibly large audio latency: " + j);
        }

        @Override // com.google.android.exoplayer2.audio.C5992g.AbstractC5993a
        /* renamed from: a */
        public void mo50880a(int i, long j) {
            if (DefaultAudioSink.this.f17329A != null) {
                DefaultAudioSink.this.f17329A.mo50822a(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f17369ao);
            }
        }
    }
}
