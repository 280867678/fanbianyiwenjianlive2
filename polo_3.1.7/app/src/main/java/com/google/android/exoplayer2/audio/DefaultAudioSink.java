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
import e.j.a.a.i0.g;
import e.j.a.a.i0.h;
import e.j.a.a.i0.i;
import e.j.a.a.i0.n;
import e.j.a.a.i0.o;
import e.j.a.a.i0.p;
import e.j.a.a.i0.q;
import e.j.a.a.i0.r;
import e.j.a.a.i0.t;
import e.j.a.a.i0.w;
import e.j.a.a.i0.x;
import e.j.a.a.u;
import e.j.a.a.w0.i0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {
    public static boolean a0 = false;
    public static boolean b0 = false;
    public long A;
    @Nullable
    public ByteBuffer B;
    public int C;
    public int D;
    public long E;
    public long F;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public long L;
    public float M;
    public AudioProcessor[] N;
    public ByteBuffer[] O;
    @Nullable
    public ByteBuffer P;
    @Nullable
    public ByteBuffer Q;
    public byte[] R;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public int W;
    public o X;
    public boolean Y;
    public long Z;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final i f2382a;

    /* renamed from: b  reason: collision with root package name */
    public final c f2383b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2384c;

    /* renamed from: d  reason: collision with root package name */
    public final p f2385d;

    /* renamed from: e  reason: collision with root package name */
    public final x f2386e;

    /* renamed from: f  reason: collision with root package name */
    public final AudioProcessor[] f2387f;

    /* renamed from: g  reason: collision with root package name */
    public final AudioProcessor[] f2388g;

    /* renamed from: h  reason: collision with root package name */
    public final ConditionVariable f2389h;

    /* renamed from: i  reason: collision with root package name */
    public final n f2390i;
    public final ArrayDeque<e> j;
    @Nullable
    public AudioSink.a k;
    @Nullable
    public AudioTrack l;
    public AudioTrack m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;
    public h t;
    public boolean u;
    public boolean v;
    public int w;
    @Nullable
    public u x;
    public u y;
    public long z;

    /* loaded from: classes.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public /* synthetic */ InvalidAudioTrackTimestampException(String str, a aVar) {
            this(str);
        }

        public InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public class a extends Thread {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ AudioTrack f2391b;

        public a(AudioTrack audioTrack) {
            this.f2391b = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f2391b.flush();
                this.f2391b.release();
            } finally {
                DefaultAudioSink.this.f2389h.open();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends Thread {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ AudioTrack f2393b;

        public b(DefaultAudioSink defaultAudioSink, AudioTrack audioTrack) {
            this.f2393b = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f2393b.release();
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        long a();

        long a(long j);

        u a(u uVar);

        AudioProcessor[] b();
    }

    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final u f2397a;

        /* renamed from: b  reason: collision with root package name */
        public final long f2398b;

        /* renamed from: c  reason: collision with root package name */
        public final long f2399c;

        public /* synthetic */ e(u uVar, long j, long j2, a aVar) {
            this(uVar, j, j2);
        }

        public e(u uVar, long j, long j2) {
            this.f2397a = uVar;
            this.f2398b = j;
            this.f2399c = j2;
        }
    }

    /* loaded from: classes.dex */
    public final class f implements n.a {
        public f() {
        }

        @Override // e.j.a.a.i0.n.a
        public void a(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.l() + ", " + DefaultAudioSink.this.m();
            if (!DefaultAudioSink.b0) {
                e.j.a.a.w0.o.d("AudioTrack", str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str, null);
        }

        @Override // e.j.a.a.i0.n.a
        public void b(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.l() + ", " + DefaultAudioSink.this.m();
            if (!DefaultAudioSink.b0) {
                e.j.a.a.w0.o.d("AudioTrack", str);
                return;
            }
            throw new InvalidAudioTrackTimestampException(str, null);
        }

        public /* synthetic */ f(DefaultAudioSink defaultAudioSink, a aVar) {
            this();
        }

        @Override // e.j.a.a.i0.n.a
        public void a(long j) {
            e.j.a.a.w0.o.d("AudioTrack", "Ignoring impossibly large audio latency: " + j);
        }

        @Override // e.j.a.a.i0.n.a
        public void a(int i2, long j) {
            if (DefaultAudioSink.this.k != null) {
                DefaultAudioSink.this.k.a(i2, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.Z);
            }
        }
    }

    public DefaultAudioSink(@Nullable i iVar, AudioProcessor[] audioProcessorArr) {
        this(iVar, audioProcessorArr, false);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void f() {
        if (this.K == 1) {
            this.K = 2;
        }
    }

    @TargetApi(21)
    public final AudioTrack g() {
        AudioAttributes audioAttributes;
        if (this.Y) {
            audioAttributes = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            audioAttributes = this.t.a();
        }
        AudioFormat build = new AudioFormat.Builder().setChannelMask(this.r).setEncoding(this.s).setSampleRate(this.q).build();
        int i2 = this.W;
        return new AudioTrack(audioAttributes, build, this.w, 1, i2 != 0 ? i2 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0032 -> B:9:0x0012). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h() throws com.google.android.exoplayer2.audio.AudioSink.WriteException {
        /*
            r9 = this;
            int r0 = r9.T
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L_0x0014
            boolean r0 = r9.u
            if (r0 == 0) goto L_0x000d
            r0 = 0
            goto L_0x0010
        L_0x000d:
            com.google.android.exoplayer2.audio.AudioProcessor[] r0 = r9.N
            int r0 = r0.length
        L_0x0010:
            r9.T = r0
        L_0x0012:
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            int r4 = r9.T
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.N
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L_0x0038
            r4 = r5[r4]
            if (r0 == 0) goto L_0x0028
            r4.f()
        L_0x0028:
            r9.f(r7)
            boolean r0 = r4.a()
            if (r0 != 0) goto L_0x0032
            return r3
        L_0x0032:
            int r0 = r9.T
            int r0 = r0 + r2
            r9.T = r0
            goto L_0x0012
        L_0x0038:
            java.nio.ByteBuffer r0 = r9.Q
            if (r0 == 0) goto L_0x0044
            r9.b(r0, r7)
            java.nio.ByteBuffer r0 = r9.Q
            if (r0 == 0) goto L_0x0044
            return r3
        L_0x0044:
            r9.T = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.h():boolean");
    }

    public final void i() {
        int i2 = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.N;
            if (i2 < audioProcessorArr.length) {
                AudioProcessor audioProcessor = audioProcessorArr[i2];
                audioProcessor.flush();
                this.O[i2] = audioProcessor.b();
                i2++;
            } else {
                return;
            }
        }
    }

    public final AudioProcessor[] j() {
        return this.o ? this.f2388g : this.f2387f;
    }

    public final int k() {
        if (this.n) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.q, this.r, this.s);
            e.j.a.a.w0.e.b(minBufferSize != -2);
            return i0.a(minBufferSize * 4, ((int) c(250000L)) * this.G, (int) Math.max(minBufferSize, c(750000L) * this.G));
        }
        int c2 = c(this.s);
        if (this.s == 5) {
            c2 *= 2;
        }
        return (int) ((c2 * 250000) / 1000000);
    }

    public final long l() {
        return this.n ? this.E / this.D : this.F;
    }

    public final long m() {
        return this.n ? this.H / this.G : this.I;
    }

    public final void n() throws AudioSink.InitializationException {
        this.f2389h.block();
        this.m = o();
        int audioSessionId = this.m.getAudioSessionId();
        if (a0 && i0.f10860a < 21) {
            AudioTrack audioTrack = this.l;
            if (!(audioTrack == null || audioSessionId == audioTrack.getAudioSessionId())) {
                q();
            }
            if (this.l == null) {
                this.l = b(audioSessionId);
            }
        }
        if (this.W != audioSessionId) {
            this.W = audioSessionId;
            AudioSink.a aVar = this.k;
            if (aVar != null) {
                aVar.onAudioSessionId(audioSessionId);
            }
        }
        this.y = this.v ? this.f2383b.a(this.y) : u.f10620e;
        s();
        this.f2390i.a(this.m, this.s, this.G, this.w);
        r();
        int i2 = this.X.f9011a;
        if (i2 != 0) {
            this.m.attachAuxEffect(i2);
            this.m.setAuxEffectSendLevel(this.X.f9012b);
        }
    }

    public final AudioTrack o() throws AudioSink.InitializationException {
        AudioTrack audioTrack;
        if (i0.f10860a >= 21) {
            audioTrack = g();
        } else {
            int d2 = i0.d(this.t.f8971c);
            int i2 = this.W;
            if (i2 == 0) {
                audioTrack = new AudioTrack(d2, this.q, this.r, this.s, this.w, 1);
            } else {
                audioTrack = new AudioTrack(d2, this.q, this.r, this.s, this.w, 1, i2);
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
        throw new AudioSink.InitializationException(state, this.q, this.r, this.w);
    }

    public final boolean p() {
        return this.m != null;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.V = false;
        if (p() && this.f2390i.f()) {
            this.m.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.V = true;
        if (p()) {
            this.f2390i.i();
            this.m.play();
        }
    }

    public final void q() {
        AudioTrack audioTrack = this.l;
        if (audioTrack != null) {
            this.l = null;
            new b(this, audioTrack).start();
        }
    }

    public final void r() {
        if (p()) {
            if (i0.f10860a >= 21) {
                a(this.m, this.M);
            } else {
                b(this.m, this.M);
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void release() {
        reset();
        q();
        for (AudioProcessor audioProcessor : this.f2387f) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.f2388g) {
            audioProcessor2.reset();
        }
        this.W = 0;
        this.V = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        if (p()) {
            this.E = 0L;
            this.F = 0L;
            this.H = 0L;
            this.I = 0L;
            this.J = 0;
            u uVar = this.x;
            if (uVar != null) {
                this.y = uVar;
                this.x = null;
            } else if (!this.j.isEmpty()) {
                this.y = this.j.getLast().f2397a;
            }
            this.j.clear();
            this.z = 0L;
            this.A = 0L;
            this.f2386e.h();
            this.P = null;
            this.Q = null;
            i();
            this.U = false;
            this.T = -1;
            this.B = null;
            this.C = 0;
            this.K = 0;
            if (this.f2390i.d()) {
                this.m.pause();
            }
            AudioTrack audioTrack = this.m;
            this.m = null;
            this.f2390i.g();
            this.f2389h.close();
            new a(audioTrack).start();
        }
    }

    public final void s() {
        AudioProcessor[] j;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : j()) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.N = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.O = new ByteBuffer[size];
        i();
    }

    public DefaultAudioSink(@Nullable i iVar, AudioProcessor[] audioProcessorArr, boolean z) {
        this(iVar, new d(audioProcessorArr), z);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(AudioSink.a aVar) {
        this.k = aVar;
    }

    public final void b(ByteBuffer byteBuffer, long j) throws AudioSink.WriteException {
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.Q;
            boolean z = true;
            int i2 = 0;
            if (byteBuffer2 != null) {
                e.j.a.a.w0.e.a(byteBuffer2 == byteBuffer);
            } else {
                this.Q = byteBuffer;
                if (i0.f10860a < 21) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = this.R;
                    if (bArr == null || bArr.length < remaining) {
                        this.R = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.R, 0, remaining);
                    byteBuffer.position(position);
                    this.S = 0;
                }
            }
            int remaining2 = byteBuffer.remaining();
            if (i0.f10860a < 21) {
                int b2 = this.f2390i.b(this.H);
                if (b2 > 0) {
                    i2 = this.m.write(this.R, this.S, Math.min(remaining2, b2));
                    if (i2 > 0) {
                        this.S += i2;
                        byteBuffer.position(byteBuffer.position() + i2);
                    }
                }
            } else if (this.Y) {
                if (j == -9223372036854775807L) {
                    z = false;
                }
                e.j.a.a.w0.e.b(z);
                i2 = a(this.m, byteBuffer, remaining2, j);
            } else {
                i2 = a(this.m, byteBuffer, remaining2);
            }
            this.Z = SystemClock.elapsedRealtime();
            if (i2 >= 0) {
                if (this.n) {
                    this.H += i2;
                }
                if (i2 == remaining2) {
                    if (!this.n) {
                        this.I += this.J;
                    }
                    this.Q = null;
                    return;
                }
                return;
            }
            throw new AudioSink.WriteException(i2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void c() throws AudioSink.WriteException {
        if (!this.U && p() && h()) {
            this.f2390i.c(m());
            this.m.stop();
            this.C = 0;
            this.U = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean d() {
        return p() && this.f2390i.d(m());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void e() {
        if (this.Y) {
            this.Y = false;
            this.W = 0;
            reset();
        }
    }

    public DefaultAudioSink(@Nullable i iVar, c cVar, boolean z) {
        this.f2382a = iVar;
        e.j.a.a.w0.e.a(cVar);
        this.f2383b = cVar;
        this.f2384c = z;
        this.f2389h = new ConditionVariable(true);
        this.f2390i = new n(new f(this, null));
        this.f2385d = new p();
        this.f2386e = new x();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new t(), this.f2385d, this.f2386e);
        Collections.addAll(arrayList, cVar.b());
        this.f2387f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[arrayList.size()]);
        this.f2388g = new AudioProcessor[]{new r()};
        this.M = 1.0f;
        this.K = 0;
        this.t = h.f8968e;
        this.W = 0;
        this.X = new o(0, 0.0f);
        this.y = u.f10620e;
        this.T = -1;
        this.N = new AudioProcessor[0];
        this.O = new ByteBuffer[0];
        this.j = new ArrayDeque<>();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean a(int i2, int i3) {
        if (i0.f(i3)) {
            return i3 != 4 || i0.f10860a >= 21;
        }
        i iVar = this.f2382a;
        return iVar != null && iVar.a(i3) && (i2 == -1 || i2 <= this.f2382a.a());
    }

    public final long d(long j) {
        return (j * 1000000) / this.q;
    }

    public final void f(long j) throws AudioSink.WriteException {
        ByteBuffer byteBuffer;
        int length = this.N.length;
        int i2 = length;
        while (i2 >= 0) {
            if (i2 > 0) {
                byteBuffer = this.O[i2 - 1];
            } else {
                byteBuffer = this.P;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f2381a;
                }
            }
            if (i2 == length) {
                b(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.N[i2];
                audioProcessor.a(byteBuffer);
                ByteBuffer b2 = audioProcessor.b();
                this.O[i2] = b2;
                if (b2.hasRemaining()) {
                    i2++;
                }
            }
            if (!byteBuffer.hasRemaining()) {
                i2--;
            } else {
                return;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class d implements c {

        /* renamed from: a  reason: collision with root package name */
        public final AudioProcessor[] f2394a;

        /* renamed from: b  reason: collision with root package name */
        public final e.j.a.a.i0.u f2395b = new e.j.a.a.i0.u();

        /* renamed from: c  reason: collision with root package name */
        public final w f2396c = new w();

        public d(AudioProcessor... audioProcessorArr) {
            this.f2394a = (AudioProcessor[]) Arrays.copyOf(audioProcessorArr, audioProcessorArr.length + 2);
            AudioProcessor[] audioProcessorArr2 = this.f2394a;
            audioProcessorArr2[audioProcessorArr.length] = this.f2395b;
            audioProcessorArr2[audioProcessorArr.length + 1] = this.f2396c;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public u a(u uVar) {
            this.f2395b.a(uVar.f10623c);
            return new u(this.f2396c.b(uVar.f10621a), this.f2396c.a(uVar.f10622b), uVar.f10623c);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public AudioProcessor[] b() {
            return this.f2394a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public long a(long j) {
            return this.f2396c.a(j);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c
        public long a() {
            return this.f2395b.g();
        }
    }

    public final long e(long j) {
        return (j * 1000000) / this.p;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long a(boolean z) {
        if (!p() || this.K == 0) {
            return Long.MIN_VALUE;
        }
        return this.L + a(b(Math.min(this.f2390i.a(z), d(m()))));
    }

    public final long c(long j) {
        return (j * this.q) / 1000000;
    }

    public static int c(int i2) {
        if (i2 == 5) {
            return 80000;
        }
        if (i2 == 6) {
            return 768000;
        }
        if (i2 == 7) {
            return 192000;
        }
        if (i2 == 8) {
            return 2250000;
        }
        if (i2 == 14) {
            return 3062500;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(int i2, int i3, int i4, int i5, @Nullable int[] iArr, int i6, int i7) throws AudioSink.ConfigurationException {
        int i8;
        int i9;
        boolean z;
        AudioProcessor[] j;
        this.p = i4;
        this.n = i0.f(i2);
        boolean z2 = true;
        this.o = this.f2384c && a(i3, AntiCollisionHashMap.MAXIMUM_CAPACITY) && i0.e(i2);
        if (this.n) {
            this.D = i0.b(i2, i3);
        }
        boolean z3 = this.n && i2 != 4;
        if (!z3 || this.o) {
            z2 = false;
        }
        this.v = z2;
        if (i0.f10860a < 21 && i3 == 8 && iArr == null) {
            iArr = new int[6];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                iArr[i10] = i10;
            }
        }
        if (z3) {
            this.f2386e.a(i6, i7);
            this.f2385d.a(iArr);
            i8 = i4;
            i9 = i2;
            z = false;
            for (AudioProcessor audioProcessor : j()) {
                try {
                    z |= audioProcessor.a(i8, i3, i9);
                    if (audioProcessor.isActive()) {
                        i3 = audioProcessor.c();
                        i8 = audioProcessor.d();
                        i9 = audioProcessor.e();
                    }
                } catch (AudioProcessor.UnhandledFormatException e2) {
                    throw new AudioSink.ConfigurationException(e2);
                }
            }
        } else {
            i8 = i4;
            i9 = i2;
            z = false;
        }
        int a2 = a(i3, this.n);
        if (a2 == 0) {
            throw new AudioSink.ConfigurationException("Unsupported channel count: " + i3);
        } else if (z || !p() || this.s != i9 || this.q != i8 || this.r != a2) {
            reset();
            this.u = z3;
            this.q = i8;
            this.r = a2;
            this.s = i9;
            this.G = this.n ? i0.b(this.s, i3) : -1;
            if (i5 == 0) {
                i5 = k();
            }
            this.w = i5;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public u b() {
        return this.y;
    }

    public final long b(long j) {
        long j2;
        long a2;
        e eVar = null;
        while (!this.j.isEmpty() && j >= this.j.getFirst().f2399c) {
            eVar = this.j.remove();
        }
        if (eVar != null) {
            this.y = eVar.f2397a;
            this.A = eVar.f2399c;
            this.z = eVar.f2398b - this.L;
        }
        if (this.y.f10621a == 1.0f) {
            return (j + this.z) - this.A;
        }
        if (this.j.isEmpty()) {
            j2 = this.z;
            a2 = this.f2383b.a(j - this.A);
        } else {
            j2 = this.z;
            a2 = i0.a(j - this.A, this.y.f10621a);
        }
        return j2 + a2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean a(ByteBuffer byteBuffer, long j) throws AudioSink.InitializationException, AudioSink.WriteException {
        ByteBuffer byteBuffer2 = this.P;
        e.j.a.a.w0.e.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!p()) {
            n();
            if (this.V) {
                play();
            }
        }
        if (!this.f2390i.f(m())) {
            return false;
        }
        if (this.P == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.n && this.J == 0) {
                this.J = a(this.s, byteBuffer);
                if (this.J == 0) {
                    return true;
                }
            }
            if (this.x != null) {
                if (!h()) {
                    return false;
                }
                u uVar = this.x;
                this.x = null;
                this.j.add(new e(this.f2383b.a(uVar), Math.max(0L, j), d(m()), null));
                s();
            }
            if (this.K == 0) {
                this.L = Math.max(0L, j);
                this.K = 1;
            } else {
                long e2 = this.L + e(l() - this.f2386e.g());
                if (this.K == 1 && Math.abs(e2 - j) > 200000) {
                    e.j.a.a.w0.o.b("AudioTrack", "Discontinuity detected [expected " + e2 + ", got " + j + "]");
                    this.K = 2;
                }
                if (this.K == 2) {
                    long j2 = j - e2;
                    this.L += j2;
                    this.K = 1;
                    AudioSink.a aVar = this.k;
                    if (!(aVar == null || j2 == 0)) {
                        aVar.a();
                    }
                }
            }
            if (this.n) {
                this.E += byteBuffer.remaining();
            } else {
                this.F += this.J;
            }
            this.P = byteBuffer;
        }
        if (this.u) {
            f(j);
        } else {
            b(this.P, j);
        }
        if (!this.P.hasRemaining()) {
            this.P = null;
            return true;
        } else if (!this.f2390i.e(m())) {
            return false;
        } else {
            e.j.a.a.w0.o.d("AudioTrack", "Resetting stalled audio track");
            reset();
            return true;
        }
    }

    public final AudioTrack b(int i2) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i2);
    }

    public static void b(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean a() {
        return !p() || (this.U && !d());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public u a(u uVar) {
        if (!p() || this.v) {
            u uVar2 = this.x;
            if (uVar2 == null) {
                uVar2 = !this.j.isEmpty() ? this.j.getLast().f2397a : this.y;
            }
            if (!uVar.equals(uVar2)) {
                if (p()) {
                    this.x = uVar;
                } else {
                    this.y = this.f2383b.a(uVar);
                }
            }
            return this.y;
        }
        this.y = u.f10620e;
        return this.y;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(h hVar) {
        if (!this.t.equals(hVar)) {
            this.t = hVar;
            if (!this.Y) {
                reset();
                this.W = 0;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(o oVar) {
        if (!this.X.equals(oVar)) {
            int i2 = oVar.f9011a;
            float f2 = oVar.f9012b;
            AudioTrack audioTrack = this.m;
            if (audioTrack != null) {
                if (this.X.f9011a != i2) {
                    audioTrack.attachAuxEffect(i2);
                }
                if (i2 != 0) {
                    this.m.setAuxEffectSendLevel(f2);
                }
            }
            this.X = oVar;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(int i2) {
        e.j.a.a.w0.e.b(i0.f10860a >= 21);
        if (!this.Y || this.W != i2) {
            this.Y = true;
            this.W = i2;
            reset();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void a(float f2) {
        if (this.M != f2) {
            this.M = f2;
            r();
        }
    }

    public final long a(long j) {
        return j + d(this.f2383b.a());
    }

    public static int a(int i2, boolean z) {
        if (i0.f10860a <= 28 && !z) {
            if (i2 == 7) {
                i2 = 8;
            } else if (i2 == 3 || i2 == 4 || i2 == 5) {
                i2 = 6;
            }
        }
        if (i0.f10860a <= 26 && "fugu".equals(i0.f10861b) && !z && i2 == 1) {
            i2 = 2;
        }
        return i0.a(i2);
    }

    public static int a(int i2, ByteBuffer byteBuffer) {
        if (i2 == 7 || i2 == 8) {
            return q.a(byteBuffer);
        }
        if (i2 == 5) {
            return g.a();
        }
        if (i2 == 6) {
            return g.b(byteBuffer);
        }
        if (i2 == 14) {
            int a2 = g.a(byteBuffer);
            if (a2 == -1) {
                return 0;
            }
            return g.a(byteBuffer, a2) * 16;
        }
        throw new IllegalStateException("Unexpected audio encoding: " + i2);
    }

    @TargetApi(21)
    public static int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2) {
        return audioTrack.write(byteBuffer, i2, 1);
    }

    @TargetApi(21)
    public final int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2, long j) {
        if (this.B == null) {
            this.B = ByteBuffer.allocate(16);
            this.B.order(ByteOrder.BIG_ENDIAN);
            this.B.putInt(1431633921);
        }
        if (this.C == 0) {
            this.B.putInt(4, i2);
            this.B.putLong(8, j * 1000);
            this.B.position(0);
            this.C = i2;
        }
        int remaining = this.B.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.B, remaining, 1);
            if (write < 0) {
                this.C = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int a2 = a(audioTrack, byteBuffer, i2);
        if (a2 < 0) {
            this.C = 0;
            return a2;
        }
        this.C -= a2;
        return a2;
    }

    @TargetApi(21)
    public static void a(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }
}
