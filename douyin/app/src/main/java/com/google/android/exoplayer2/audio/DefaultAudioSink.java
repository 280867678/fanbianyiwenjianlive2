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
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.f;
import com.google.android.exoplayer2.s;
import com.google.android.exoplayer2.util.b0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {
    private static final long a0 = 250000;
    private static final long b0 = 750000;
    private static final long c0 = 250000;
    private static final int d0 = 4;
    private static final int e0 = -2;
    private static final int f0 = 0;
    private static final int g0 = 1;
    private static final int h0 = 1;
    @SuppressLint({"InlinedApi"})
    private static final int i0 = 1;
    private static final String j0 = "AudioTrack";
    private static final int k0 = 0;
    private static final int l0 = 1;
    private static final int m0 = 2;
    public static boolean n0;
    public static boolean o0;
    private long A;
    private long B;
    @Nullable
    private ByteBuffer C;
    private int D;
    private int E;
    private long F;
    private long G;
    private int H;
    private long I;
    private long J;
    private int K;
    private int L;
    private long M;
    private float N;
    private AudioProcessor[] O;
    private ByteBuffer[] P;
    @Nullable
    private ByteBuffer Q;
    @Nullable
    private ByteBuffer R;
    private byte[] S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private int X;
    private boolean Y;
    private long Z;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final com.google.android.exoplayer2.audio.b f4462b;

    /* renamed from: c  reason: collision with root package name */
    private final c f4463c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f4464d;
    private final g e;
    private final p f;
    private final AudioProcessor[] g;
    private final AudioProcessor[] h;
    private final ConditionVariable i;
    private final com.google.android.exoplayer2.audio.f j;
    private final ArrayDeque<e> k;
    @Nullable
    private AudioSink.a l;
    @Nullable
    private AudioTrack m;
    private AudioTrack n;
    private boolean o;
    private boolean p;
    private int q;
    private int r;
    private int s;
    private int t;
    private com.google.android.exoplayer2.audio.a u;
    private boolean v;
    private boolean w;
    private int x;
    @Nullable
    private s y;
    private s z;

    /* loaded from: classes.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        /* synthetic */ InvalidAudioTrackTimestampException(String str, a aVar) {
            this(str);
        }

        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends Thread {
        final /* synthetic */ AudioTrack o0;

        a(AudioTrack audioTrack) {
            this.o0 = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.o0.flush();
                this.o0.release();
            } finally {
                DefaultAudioSink.this.i.open();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends Thread {
        final /* synthetic */ AudioTrack o0;

        b(AudioTrack audioTrack) {
            this.o0 = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.o0.release();
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        long a();

        long a(long j);

        s a(s sVar);

        AudioProcessor[] b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        private final s f4468a;

        /* renamed from: b  reason: collision with root package name */
        private final long f4469b;

        /* renamed from: c  reason: collision with root package name */
        private final long f4470c;

        /* synthetic */ e(s sVar, long j, long j2, a aVar) {
            this(sVar, j, j2);
        }

        private e(s sVar, long j, long j2) {
            this.f4468a = sVar;
            this.f4469b = j;
            this.f4470c = j2;
        }
    }

    /* loaded from: classes.dex */
    private final class f implements f.a {
        private f() {
        }

        @Override // com.google.android.exoplayer2.audio.f.a
        public void a(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.l() + ", " + DefaultAudioSink.this.m();
            if (!DefaultAudioSink.o0) {
                Log.w(DefaultAudioSink.j0, str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str, null);
        }

        @Override // com.google.android.exoplayer2.audio.f.a
        public void b(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.l() + ", " + DefaultAudioSink.this.m();
            if (!DefaultAudioSink.o0) {
                Log.w(DefaultAudioSink.j0, str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str, null);
        }

        /* synthetic */ f(DefaultAudioSink defaultAudioSink, a aVar) {
            this();
        }

        @Override // com.google.android.exoplayer2.audio.f.a
        public void a(long j) {
            Log.w(DefaultAudioSink.j0, "Ignoring impossibly large audio latency: " + j);
        }

        @Override // com.google.android.exoplayer2.audio.f.a
        public void a(int i, long j) {
            if (DefaultAudioSink.this.l != null) {
                DefaultAudioSink.this.l.a(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.Z);
            }
        }
    }

    public DefaultAudioSink(@Nullable com.google.android.exoplayer2.audio.b bVar, AudioProcessor[] audioProcessorArr) {
        this(bVar, audioProcessorArr, false);
    }

    private void f(long j) throws AudioSink.WriteException {
        ByteBuffer byteBuffer;
        int length = this.O.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.P[i - 1];
            } else {
                byteBuffer = this.Q;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f4460a;
                }
            }
            if (i == length) {
                b(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.O[i];
                audioProcessor.a(byteBuffer);
                ByteBuffer c2 = audioProcessor.c();
                this.P[i] = c2;
                if (c2.hasRemaining()) {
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

    @TargetApi(21)
    private AudioTrack h() {
        AudioAttributes audioAttributes;
        if (this.Y) {
            audioAttributes = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            audioAttributes = this.u.a();
        }
        AudioFormat build = new AudioFormat.Builder().setChannelMask(this.s).setEncoding(this.t).setSampleRate(this.r).build();
        int i = this.X;
        return new AudioTrack(audioAttributes, build, this.x, 1, i != 0 ? i : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0032 -> B:9:0x0012). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean i() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
        /*
            r9 = this;
            int r0 = r9.U
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L_0x0014
            boolean r0 = r9.v
            if (r0 == 0) goto L_0x000d
            r0 = 0
            goto L_0x0010
        L_0x000d:
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r9.O
            int r0 = r0.length
        L_0x0010:
            r9.U = r0
        L_0x0012:
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            int r4 = r9.U
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.O
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L_0x0038
            r4 = r5[r4]
            if (r0 == 0) goto L_0x0028
            r4.g()
        L_0x0028:
            r9.f(r7)
            boolean r0 = r4.b()
            if (r0 != 0) goto L_0x0032
            return r3
        L_0x0032:
            int r0 = r9.U
            int r0 = r0 + r2
            r9.U = r0
            goto L_0x0012
        L_0x0038:
            java.nio.ByteBuffer r0 = r9.R
            if (r0 == 0) goto L_0x0044
            r9.b(r0, r7)
            java.nio.ByteBuffer r0 = r9.R
            if (r0 == 0) goto L_0x0044
            return r3
        L_0x0044:
            r9.U = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.i():boolean");
    }

    private void j() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.O;
            if (i < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i];
                audioProcessor.flush();
                this.P[i] = audioProcessor.c();
                i++;
            } else {
                return;
            }
        }
    }

    private AudioProcessor[] k() {
        return this.p ? this.h : this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long l() {
        return this.o ? this.F / this.E : this.G;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long m() {
        return this.o ? this.I / this.H : this.J;
    }

    private void n() throws AudioSink.InitializationException {
        this.i.block();
        this.n = o();
        int audioSessionId = this.n.getAudioSessionId();
        if (n0 && b0.f5637a < 21) {
            AudioTrack audioTrack = this.m;
            if (!(audioTrack == null || audioSessionId == audioTrack.getAudioSessionId())) {
                q();
            }
            if (this.m == null) {
                this.m = d(audioSessionId);
            }
        }
        if (this.X != audioSessionId) {
            this.X = audioSessionId;
            AudioSink.a aVar = this.l;
            if (aVar != null) {
                aVar.a(audioSessionId);
            }
        }
        this.z = this.w ? this.f4463c.a(this.z) : s.e;
        s();
        this.j.a(this.n, this.t, this.H, this.x);
        r();
    }

    private AudioTrack o() throws AudioSink.InitializationException {
        AudioTrack audioTrack;
        if (b0.f5637a >= 21) {
            audioTrack = h();
        } else {
            int e2 = b0.e(this.u.f4474c);
            int i = this.X;
            if (i == 0) {
                audioTrack = new AudioTrack(e2, this.r, this.s, this.t, this.x, 1);
            } else {
                audioTrack = new AudioTrack(e2, this.r, this.s, this.t, this.x, 1, i);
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
        throw new AudioSink.InitializationException(state, this.r, this.s, this.x);
    }

    private boolean p() {
        return this.n != null;
    }

    private void q() {
        AudioTrack audioTrack = this.m;
        if (audioTrack != null) {
            this.m = null;
            new b(audioTrack).start();
        }
    }

    private void r() {
        if (p()) {
            if (b0.f5637a >= 21) {
                a(this.n, this.N);
            } else {
                b(this.n, this.N);
            }
        }
    }

    private void s() {
        AudioProcessor[] k;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : k()) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.O = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.P = new ByteBuffer[size];
        j();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void g() {
        if (this.L == 1) {
            this.L = 2;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.W = false;
        if (p() && this.j.b()) {
            this.n.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.W = true;
        if (p()) {
            this.j.d();
            this.n.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void release() {
        a();
        q();
        for (AudioProcessor audioProcessor : this.g) {
            audioProcessor.a();
        }
        for (AudioProcessor audioProcessor2 : this.h) {
            audioProcessor2.a();
        }
        this.X = 0;
        this.W = false;
    }

    public DefaultAudioSink(@Nullable com.google.android.exoplayer2.audio.b bVar, AudioProcessor[] audioProcessorArr, boolean z) {
        this(bVar, new d(audioProcessorArr), z);
    }

    private void b(ByteBuffer byteBuffer, long j) throws AudioSink.WriteException {
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.R;
            boolean z = true;
            int i = 0;
            if (byteBuffer2 != null) {
                com.google.android.exoplayer2.util.a.a(byteBuffer2 == byteBuffer);
            } else {
                this.R = byteBuffer;
                if (b0.f5637a < 21) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = this.S;
                    if (bArr == null || bArr.length < remaining) {
                        this.S = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.S, 0, remaining);
                    byteBuffer.position(position);
                    this.T = 0;
                }
            }
            int remaining2 = byteBuffer.remaining();
            if (b0.f5637a < 21) {
                int a2 = this.j.a(this.I);
                if (a2 > 0) {
                    i = this.n.write(this.S, this.T, Math.min(remaining2, a2));
                    if (i > 0) {
                        this.T += i;
                        byteBuffer.position(byteBuffer.position() + i);
                    }
                }
            } else if (this.Y) {
                if (j == C.f4435b) {
                    z = false;
                }
                com.google.android.exoplayer2.util.a.b(z);
                i = a(this.n, byteBuffer, remaining2, j);
            } else {
                i = a(this.n, byteBuffer, remaining2);
            }
            this.Z = SystemClock.elapsedRealtime();
            if (i >= 0) {
                if (this.o) {
                    this.I += i;
                }
                if (i == remaining2) {
                    if (!this.o) {
                        this.J += this.K;
                    }
                    this.R = null;
                    return;
                }
                return;
            }
            throw new AudioSink.WriteException(i);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(AudioSink.a aVar) {
        this.l = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean c(int i) {
        if (b0.g(i)) {
            return i != 4 || b0.f5637a >= 21;
        }
        com.google.android.exoplayer2.audio.b bVar = this.f4462b;
        return bVar != null && bVar.a(i);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void d() throws AudioSink.WriteException {
        if (!this.V && p() && i()) {
            this.j.b(m());
            this.n.stop();
            this.D = 0;
            this.V = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean e() {
        return p() && this.j.c(m());
    }

    public DefaultAudioSink(@Nullable com.google.android.exoplayer2.audio.b bVar, c cVar, boolean z) {
        this.f4462b = bVar;
        this.f4463c = (c) com.google.android.exoplayer2.util.a.a(cVar);
        this.f4464d = z;
        this.i = new ConditionVariable(true);
        this.j = new com.google.android.exoplayer2.audio.f(new f(this, null));
        this.e = new g();
        this.f = new p();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new k(), this.e, this.f);
        Collections.addAll(arrayList, cVar.b());
        this.g = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[arrayList.size()]);
        this.h = new AudioProcessor[]{new i()};
        this.N = 1.0f;
        this.L = 0;
        this.u = com.google.android.exoplayer2.audio.a.e;
        this.X = 0;
        this.z = s.e;
        this.U = -1;
        this.O = new AudioProcessor[0];
        this.P = new ByteBuffer[0];
        this.k = new ArrayDeque<>();
    }

    private long e(long j) {
        return (j * 1000000) / this.q;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long a(boolean z) {
        if (!p() || this.L == 0) {
            return Long.MIN_VALUE;
        }
        return this.M + a(b(Math.min(this.j.a(z), d(m()))));
    }

    /* loaded from: classes.dex */
    public static class d implements c {

        /* renamed from: a  reason: collision with root package name */
        private final AudioProcessor[] f4465a;

        /* renamed from: b  reason: collision with root package name */
        private final l f4466b = new l();

        /* renamed from: c  reason: collision with root package name */
        private final o f4467c = new o();

        public d(AudioProcessor... audioProcessorArr) {
            this.f4465a = (AudioProcessor[]) Arrays.copyOf(audioProcessorArr, audioProcessorArr.length + 2);
            AudioProcessor[] audioProcessorArr2 = this.f4465a;
            audioProcessorArr2[audioProcessorArr.length] = this.f4466b;
            audioProcessorArr2[audioProcessorArr.length + 1] = this.f4467c;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public s a(s sVar) {
            this.f4466b.a(sVar.f5043c);
            return new s(this.f4467c.b(sVar.f5041a), this.f4467c.a(sVar.f5042b), sVar.f5043c);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public AudioProcessor[] b() {
            return this.f4465a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public long a(long j) {
            return this.f4467c.a(j);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public long a() {
            return this.f4466b.h();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public s c() {
        return this.z;
    }

    private long c(long j) {
        return (j * this.r) / 1000000;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123  */
    @Override // com.google.android.exoplayer2.audio.AudioSink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r9, int r10, int r11, int r12, @androidx.annotation.Nullable int[] r13, int r14, int r15) throws com.google.android.exoplayer2.audio.AudioSink.ConfigurationException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.a(int, int, int, int, int[], int, int):void");
    }

    private long d(long j) {
        return (j * 1000000) / this.r;
    }

    private AudioTrack d(int i) {
        return new AudioTrack(3, OpenAuthTask.j, 4, 2, 2, 0, i);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void f() {
        if (this.Y) {
            this.Y = false;
            this.X = 0;
            a();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean b() {
        return !p() || (this.V && !e());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void b(int i) {
        com.google.android.exoplayer2.util.a.b(b0.f5637a >= 21);
        if (!this.Y || this.X != i) {
            this.Y = true;
            this.X = i;
            a();
        }
    }

    private long b(long j) {
        long j2;
        long a2;
        e eVar = null;
        while (!this.k.isEmpty() && j >= this.k.getFirst().f4470c) {
            eVar = this.k.remove();
        }
        if (eVar != null) {
            this.z = eVar.f4468a;
            this.B = eVar.f4470c;
            this.A = eVar.f4469b - this.M;
        }
        if (this.z.f5041a == 1.0f) {
            return (j + this.A) - this.B;
        }
        if (this.k.isEmpty()) {
            j2 = this.A;
            a2 = this.f4463c.a(j - this.B);
        } else {
            j2 = this.A;
            a2 = b0.a(j - this.B, this.z.f5041a);
        }
        return j2 + a2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean a(ByteBuffer byteBuffer, long j) throws AudioSink.InitializationException, AudioSink.WriteException {
        ByteBuffer byteBuffer2 = this.Q;
        com.google.android.exoplayer2.util.a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!p()) {
            n();
            if (this.W) {
                play();
            }
        }
        if (!this.j.e(m())) {
            return false;
        }
        if (this.Q == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.o && this.K == 0) {
                this.K = a(this.t, byteBuffer);
                if (this.K == 0) {
                    return true;
                }
            }
            if (this.y != null) {
                if (!i()) {
                    return false;
                }
                s sVar = this.y;
                this.y = null;
                this.k.add(new e(this.f4463c.a(sVar), Math.max(0L, j), d(m()), null));
                s();
            }
            if (this.L == 0) {
                this.M = Math.max(0L, j);
                this.L = 1;
            } else {
                long e2 = this.M + e(l());
                if (this.L == 1 && Math.abs(e2 - j) > 200000) {
                    Log.e(j0, "Discontinuity detected [expected " + e2 + ", got " + j + "]");
                    this.L = 2;
                }
                if (this.L == 2) {
                    this.M += j - e2;
                    this.L = 1;
                    AudioSink.a aVar = this.l;
                    if (aVar != null) {
                        aVar.a();
                    }
                }
            }
            if (this.o) {
                this.F += byteBuffer.remaining();
            } else {
                this.G += this.K;
            }
            this.Q = byteBuffer;
        }
        if (this.v) {
            f(j);
        } else {
            b(this.Q, j);
        }
        if (!this.Q.hasRemaining()) {
            this.Q = null;
            return true;
        } else if (!this.j.d(m())) {
            return false;
        } else {
            Log.w(j0, "Resetting stalled audio track");
            a();
            return true;
        }
    }

    private static void b(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public s a(s sVar) {
        if (!p() || this.w) {
            s sVar2 = this.y;
            if (sVar2 == null) {
                sVar2 = !this.k.isEmpty() ? this.k.getLast().f4468a : this.z;
            }
            if (!sVar.equals(sVar2)) {
                if (p()) {
                    this.y = sVar;
                } else {
                    this.z = this.f4463c.a(sVar);
                }
            }
            return this.z;
        }
        this.z = s.e;
        return this.z;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(com.google.android.exoplayer2.audio.a aVar) {
        if (!this.u.equals(aVar)) {
            this.u = aVar;
            if (!this.Y) {
                a();
                this.X = 0;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(int i) {
        if (this.X != i) {
            this.X = i;
            a();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(float f2) {
        if (this.N != f2) {
            this.N = f2;
            r();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a() {
        if (p()) {
            this.F = 0L;
            this.G = 0L;
            this.I = 0L;
            this.J = 0L;
            this.K = 0;
            s sVar = this.y;
            if (sVar != null) {
                this.z = sVar;
                this.y = null;
            } else if (!this.k.isEmpty()) {
                this.z = this.k.getLast().f4468a;
            }
            this.k.clear();
            this.A = 0L;
            this.B = 0L;
            this.Q = null;
            this.R = null;
            j();
            this.V = false;
            this.U = -1;
            this.C = null;
            this.D = 0;
            this.L = 0;
            if (this.j.a()) {
                this.n.pause();
            }
            AudioTrack audioTrack = this.n;
            this.n = null;
            this.j.c();
            this.i.close();
            new a(audioTrack).start();
        }
    }

    private long a(long j) {
        return j + d(this.f4463c.a());
    }

    private static int a(int i, ByteBuffer byteBuffer) {
        if (i == 7 || i == 8) {
            return h.a(byteBuffer);
        }
        if (i == 5) {
            return Ac3Util.a();
        }
        if (i == 6) {
            return Ac3Util.b(byteBuffer);
        }
        if (i == 14) {
            int a2 = Ac3Util.a(byteBuffer);
            if (a2 == -1) {
                return 0;
            }
            return Ac3Util.a(byteBuffer, a2) * 16;
        }
        throw new IllegalStateException("Unexpected audio encoding: " + i);
    }

    @TargetApi(21)
    private static int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @TargetApi(21)
    private int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (this.C == null) {
            this.C = ByteBuffer.allocate(16);
            this.C.order(ByteOrder.BIG_ENDIAN);
            this.C.putInt(1431633921);
        }
        if (this.D == 0) {
            this.C.putInt(4, i);
            this.C.putLong(8, j * 1000);
            this.C.position(0);
            this.D = i;
        }
        int remaining = this.C.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.C, remaining, 1);
            if (write < 0) {
                this.D = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int a2 = a(audioTrack, byteBuffer, i);
        if (a2 < 0) {
            this.D = 0;
            return a2;
        }
        this.D -= a2;
        return a2;
    }

    @TargetApi(21)
    private static void a(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }
}
