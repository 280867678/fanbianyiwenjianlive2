package tencent.p741x4;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import tencent.p583s1.outline;
import tencent.p679v4.Format;
import tencent.p679v4.PlaybackParameters;
import tencent.p679v4.Renderer;
import tencent.p681v6.C5817h0;
import tencent.p741x4.AudioProcessor;
import tencent.p741x4.AudioRendererEventListener;
import tencent.p741x4.AudioSink;
import tencent.p741x4.AudioTrackPositionTracker;
import tencent.p741x4.MediaCodecAudioRenderer;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.x4.z */
/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: A */
    public long f25111A;

    /* renamed from: B */
    public long f25112B;

    /* renamed from: C */
    public long f25113C;

    /* renamed from: D */
    public int f25114D;

    /* renamed from: E */
    public boolean f25115E;

    /* renamed from: F */
    public boolean f25116F;

    /* renamed from: G */
    public long f25117G;

    /* renamed from: H */
    public float f25118H;

    /* renamed from: I */
    public AudioProcessor[] f25119I;

    /* renamed from: J */
    public ByteBuffer[] f25120J;

    /* renamed from: K */
    public ByteBuffer f25121K;

    /* renamed from: L */
    public int f25122L;

    /* renamed from: M */
    public ByteBuffer f25123M;

    /* renamed from: N */
    public byte[] f25124N;

    /* renamed from: O */
    public int f25125O;

    /* renamed from: P */
    public int f25126P;

    /* renamed from: Q */
    public boolean f25127Q;

    /* renamed from: R */
    public boolean f25128R;

    /* renamed from: S */
    public boolean f25129S;

    /* renamed from: T */
    public boolean f25130T;

    /* renamed from: U */
    public int f25131U;

    /* renamed from: V */
    public AuxEffectInfo f25132V;

    /* renamed from: W */
    public boolean f25133W;

    /* renamed from: X */
    public long f25134X;

    /* renamed from: Y */
    public boolean f25135Y;

    /* renamed from: Z */
    public boolean f25136Z;

    /* renamed from: a */
    public final AudioCapabilities f25137a;

    /* renamed from: b */
    public final AbstractC6716b f25138b;

    /* renamed from: c */
    public final boolean f25139c;

    /* renamed from: d */
    public final ChannelMappingAudioProcessor f25140d;

    /* renamed from: e */
    public final TrimmingAudioProcessor f25141e;

    /* renamed from: f */
    public final AudioProcessor[] f25142f;

    /* renamed from: g */
    public final AudioProcessor[] f25143g;

    /* renamed from: h */
    public final ConditionVariable f25144h;

    /* renamed from: i */
    public final AudioTrackPositionTracker f25145i;

    /* renamed from: j */
    public final ArrayDeque<C6719e> f25146j;

    /* renamed from: k */
    public final boolean f25147k;

    /* renamed from: l */
    public final int f25148l;

    /* renamed from: m */
    public C6722h f25149m;

    /* renamed from: n */
    public final C6720f<AudioSink.C6709b> f25150n;

    /* renamed from: o */
    public final C6720f<AudioSink.C6712e> f25151o;

    /* renamed from: p */
    public AudioSink.AbstractC6710c f25152p;

    /* renamed from: q */
    public C6717c f25153q;

    /* renamed from: r */
    public C6717c f25154r;

    /* renamed from: s */
    public AudioTrack f25155s;

    /* renamed from: t */
    public AudioAttributes f25156t;

    /* renamed from: u */
    public C6719e f25157u;

    /* renamed from: v */
    public C6719e f25158v;

    /* renamed from: w */
    public PlaybackParameters f25159w;

    /* renamed from: x */
    public ByteBuffer f25160x;

    /* renamed from: y */
    public int f25161y;

    /* renamed from: z */
    public long f25162z;

    /* compiled from: DefaultAudioSink.java */
    /* renamed from: tencent.x4.z$a */
    /* loaded from: classes.dex */
    public class C6715a extends Thread {

        /* renamed from: a */
        public final /* synthetic */ AudioTrack f25163a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6715a(String str, AudioTrack audioTrack) {
            super(str);
            this.f25163a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f25163a.flush();
                this.f25163a.release();
            } finally {
                DefaultAudioSink.this.f25144h.open();
            }
        }
    }

    /* compiled from: DefaultAudioSink.java */
    /* renamed from: tencent.x4.z$b */
    /* loaded from: classes.dex */
    public interface AbstractC6716b {
        /* renamed from: a */
        PlaybackParameters mo1359a(PlaybackParameters m1Var);

        /* renamed from: b */
        long mo1358b();

        /* renamed from: c */
        boolean mo1357c(boolean z);

        /* renamed from: d */
        long mo1356d(long j);
    }

    /* compiled from: DefaultAudioSink.java */
    /* renamed from: tencent.x4.z$c */
    /* loaded from: classes.dex */
    public static final class C6717c {

        /* renamed from: a */
        public final Format f25164a;

        /* renamed from: b */
        public final int f25165b;

        /* renamed from: c */
        public final int f25166c;

        /* renamed from: d */
        public final int f25167d;

        /* renamed from: e */
        public final int f25168e;

        /* renamed from: f */
        public final int f25169f;

        /* renamed from: g */
        public final int f25170g;

        /* renamed from: h */
        public final int f25171h;

        /* renamed from: i */
        public final AudioProcessor[] f25172i;

        public C6717c(Format y0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, AudioProcessor[] rVarArr) {
            int i8;
            this.f25164a = y0Var;
            this.f25165b = i;
            this.f25166c = i2;
            this.f25167d = i3;
            this.f25168e = i4;
            this.f25169f = i5;
            this.f25170g = i6;
            this.f25172i = rVarArr;
            if (i7 != 0) {
                i8 = i7;
            } else {
                boolean z2 = true;
                if (i2 == 0) {
                    float f = z ? 8.0f : 1.0f;
                    int minBufferSize = AudioTrack.getMinBufferSize(i4, i5, i6);
                    C5817h0.m2426r(minBufferSize == -2 ? false : z2);
                    long j = i4;
                    int i9 = C6958m0.m620i(minBufferSize * 4, ((int) ((250000 * j) / 1000000)) * i3, Math.max(minBufferSize, ((int) ((j * 750000) / 1000000)) * i3));
                    i8 = f != 1.0f ? Math.round(i9 * f) : i9;
                } else if (i2 == 1) {
                    i8 = m1361e(50000000L);
                } else if (i2 == 2) {
                    i8 = m1361e(250000L);
                } else {
                    throw new IllegalStateException();
                }
            }
            this.f25171h = i8;
        }

        /* renamed from: d */
        public static AudioAttributes m1362d(AudioAttributes oVar, boolean z) {
            if (z) {
                return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            }
            return oVar.m1428a();
        }

        /* renamed from: a */
        public AudioTrack m1365a(boolean z, AudioAttributes oVar, int i) {
            try {
                AudioTrack b = m1364b(z, oVar, i);
                int state = b.getState();
                if (state == 1) {
                    return b;
                }
                try {
                    b.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.C6709b(state, this.f25168e, this.f25169f, this.f25171h, this.f25164a, m1360f(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                throw new AudioSink.C6709b(0, this.f25168e, this.f25169f, this.f25171h, this.f25164a, m1360f(), e);
            }
        }

        /* renamed from: b */
        public final AudioTrack m1364b(boolean z, AudioAttributes oVar, int i) {
            int i2 = C6958m0.f26345a;
            if (i2 >= 29) {
                AudioFormat x = DefaultAudioSink.m1368x(this.f25168e, this.f25169f, this.f25170g);
                AudioAttributes d = m1362d(oVar, z);
                boolean z2 = true;
                AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(d).setAudioFormat(x).setTransferMode(1).setBufferSizeInBytes(this.f25171h).setSessionId(i);
                if (this.f25166c != 1) {
                    z2 = false;
                }
                return sessionId.setOffloadedPlayback(z2).build();
            } else if (i2 >= 21) {
                return new AudioTrack(m1362d(oVar, z), DefaultAudioSink.m1368x(this.f25168e, this.f25169f, this.f25170g), this.f25171h, 1, i);
            } else {
                int z3 = C6958m0.m603z(oVar.f25041c);
                if (i == 0) {
                    return new AudioTrack(z3, this.f25168e, this.f25169f, this.f25170g, this.f25171h, 1);
                }
                return new AudioTrack(z3, this.f25168e, this.f25169f, this.f25170g, this.f25171h, 1, i);
            }
        }

        /* renamed from: c */
        public long m1363c(long j) {
            return (j * 1000000) / this.f25168e;
        }

        /* renamed from: e */
        public final int m1361e(long j) {
            int i;
            int i2 = this.f25170g;
            switch (i2) {
                case 5:
                    i = 80000;
                    break;
                case 6:
                case 18:
                    i = 768000;
                    break;
                case 7:
                    i = 192000;
                    break;
                case 8:
                    i = 2250000;
                    break;
                case 9:
                    i = 40000;
                    break;
                case 10:
                    i = 100000;
                    break;
                case 11:
                    i = 16000;
                    break;
                case 12:
                    i = 7000;
                    break;
                case 13:
                default:
                    throw new IllegalArgumentException();
                case 14:
                    i = 3062500;
                    break;
                case 15:
                    i = 8000;
                    break;
                case 16:
                    i = 256000;
                    break;
                case 17:
                    i = 336000;
                    break;
            }
            if (i2 == 5) {
                i *= 2;
            }
            return (int) ((j * i) / 1000000);
        }

        /* renamed from: f */
        public boolean m1360f() {
            return this.f25166c == 1;
        }
    }

    /* compiled from: DefaultAudioSink.java */
    /* renamed from: tencent.x4.z$d */
    /* loaded from: classes.dex */
    public static class C6718d implements AbstractC6716b {

        /* renamed from: a */
        public final AudioProcessor[] f25173a;

        /* renamed from: b */
        public final SilenceSkippingAudioProcessor f25174b;

        /* renamed from: c */
        public final SonicAudioProcessor f25175c;

        public C6718d(AudioProcessor... rVarArr) {
            SilenceSkippingAudioProcessor f0Var = new SilenceSkippingAudioProcessor();
            SonicAudioProcessor h0Var = new SonicAudioProcessor();
            AudioProcessor[] rVarArr2 = new AudioProcessor[rVarArr.length + 2];
            this.f25173a = rVarArr2;
            System.arraycopy(rVarArr, 0, rVarArr2, 0, rVarArr.length);
            this.f25174b = f0Var;
            this.f25175c = h0Var;
            rVarArr2[rVarArr.length] = f0Var;
            rVarArr2[rVarArr.length + 1] = h0Var;
        }

        @Override // tencent.p741x4.DefaultAudioSink.AbstractC6716b
        /* renamed from: a */
        public PlaybackParameters mo1359a(PlaybackParameters m1Var) {
            SonicAudioProcessor h0Var = this.f25175c;
            float f = m1Var.f21943a;
            if (h0Var.f24990c != f) {
                h0Var.f24990c = f;
                h0Var.f24996i = true;
            }
            float f2 = m1Var.f21944b;
            if (h0Var.f24991d != f2) {
                h0Var.f24991d = f2;
                h0Var.f24996i = true;
            }
            return m1Var;
        }

        @Override // tencent.p741x4.DefaultAudioSink.AbstractC6716b
        /* renamed from: b */
        public long mo1358b() {
            return this.f25174b.f24962t;
        }

        @Override // tencent.p741x4.DefaultAudioSink.AbstractC6716b
        /* renamed from: c */
        public boolean mo1357c(boolean z) {
            this.f25174b.f24955m = z;
            return z;
        }

        @Override // tencent.p741x4.DefaultAudioSink.AbstractC6716b
        /* renamed from: d */
        public long mo1356d(long j) {
            SonicAudioProcessor h0Var = this.f25175c;
            if (h0Var.f25002o < IjkMediaMeta.AV_CH_SIDE_RIGHT) {
                return (long) (h0Var.f24990c * j);
            }
            long j2 = h0Var.f25001n;
            Sonic g0Var = h0Var.f24997j;
            Objects.requireNonNull(g0Var);
            long j3 = j2 - ((g0Var.f24975k * g0Var.f24966b) * 2);
            int i = h0Var.f24995h.f25051a;
            int i2 = h0Var.f24994g.f25051a;
            if (i == i2) {
                return C6958m0.m637P(j, j3, h0Var.f25002o);
            }
            return C6958m0.m637P(j, j3 * i, h0Var.f25002o * i2);
        }
    }

    /* compiled from: DefaultAudioSink.java */
    /* renamed from: tencent.x4.z$e */
    /* loaded from: classes.dex */
    public static final class C6719e {

        /* renamed from: a */
        public final PlaybackParameters f25176a;

        /* renamed from: b */
        public final boolean f25177b;

        /* renamed from: c */
        public final long f25178c;

        /* renamed from: d */
        public final long f25179d;

        public C6719e(PlaybackParameters m1Var, boolean z, long j, long j2, C6715a aVar) {
            this.f25176a = m1Var;
            this.f25177b = z;
            this.f25178c = j;
            this.f25179d = j2;
        }
    }

    /* compiled from: DefaultAudioSink.java */
    /* renamed from: tencent.x4.z$f */
    /* loaded from: classes.dex */
    public static final class C6720f<T extends Exception> {

        /* renamed from: a */
        public T f25180a;

        /* renamed from: b */
        public long f25181b;

        public C6720f(long j) {
        }

        /* renamed from: a */
        public void m1355a(T t) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f25180a == null) {
                this.f25180a = t;
                this.f25181b = 100 + elapsedRealtime;
            }
            if (elapsedRealtime >= this.f25181b) {
                T t2 = this.f25180a;
                if (t2 != t) {
                    t2.addSuppressed(t);
                }
                T t3 = this.f25180a;
                this.f25180a = null;
                throw t3;
            }
        }
    }

    /* compiled from: DefaultAudioSink.java */
    /* renamed from: tencent.x4.z$g */
    /* loaded from: classes.dex */
    public final class C6721g implements AudioTrackPositionTracker.AbstractC6714a {
        public C6721g(C6715a aVar) {
        }

        @Override // tencent.p741x4.AudioTrackPositionTracker.AbstractC6714a
        /* renamed from: a */
        public void mo1354a(final long j) {
            final AudioRendererEventListener.C6707a aVar;
            Handler handler;
            AudioSink.AbstractC6710c cVar = DefaultAudioSink.this.f25152p;
            if (cVar != null && (handler = (aVar = MediaCodecAudioRenderer.this.f24918S0).f25055a) != null) {
                handler.post(new Runnable() { // from class: tencent.x4.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.C6707a aVar2 = AudioRendererEventListener.C6707a.this;
                        long j2 = j;
                        AudioRendererEventListener sVar = aVar2.f25056b;
                        int i = C6958m0.f26345a;
                        sVar.onAudioPositionAdvancing(j2);
                    }
                });
            }
        }

        @Override // tencent.p741x4.AudioTrackPositionTracker.AbstractC6714a
        /* renamed from: b */
        public void mo1353b(final int i, final long j) {
            if (DefaultAudioSink.this.f25152p != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                DefaultAudioSink zVar = DefaultAudioSink.this;
                final long j2 = elapsedRealtime - zVar.f25134X;
                final AudioRendererEventListener.C6707a aVar = MediaCodecAudioRenderer.this.f24918S0;
                Handler handler = aVar.f25055a;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: tencent.x4.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            AudioRendererEventListener.C6707a aVar2 = AudioRendererEventListener.C6707a.this;
                            int i2 = i;
                            long j3 = j;
                            long j4 = j2;
                            AudioRendererEventListener sVar = aVar2.f25056b;
                            int i3 = C6958m0.f26345a;
                            sVar.onAudioUnderrun(i2, j3, j4);
                        }
                    });
                }
            }
        }

        @Override // tencent.p741x4.AudioTrackPositionTracker.AbstractC6714a
        /* renamed from: c */
        public void mo1352c(long j, long j2, long j3, long j4) {
            long j5;
            DefaultAudioSink zVar = DefaultAudioSink.this;
            C6717c cVar = zVar.f25154r;
            if (cVar.f25166c == 0) {
                j5 = zVar.f25162z / cVar.f25165b;
            } else {
                j5 = zVar.f25111A;
            }
            long C = zVar.m1404C();
            StringBuilder Q = outline.m3649Q(182, "Spurious audio timestamp (frame position mismatch): ", j, ", ");
            Q.append(j2);
            Q.append(", ");
            Q.append(j3);
            Q.append(", ");
            Q.append(j4);
            Q.append(", ");
            Q.append(j5);
            Q.append(", ");
            Q.append(C);
            Log.w("DefaultAudioSink", Q.toString());
        }

        @Override // tencent.p741x4.AudioTrackPositionTracker.AbstractC6714a
        /* renamed from: d */
        public void mo1351d(long j, long j2, long j3, long j4) {
            long j5;
            DefaultAudioSink zVar = DefaultAudioSink.this;
            C6717c cVar = zVar.f25154r;
            if (cVar.f25166c == 0) {
                j5 = zVar.f25162z / cVar.f25165b;
            } else {
                j5 = zVar.f25111A;
            }
            long C = zVar.m1404C();
            StringBuilder Q = outline.m3649Q(180, "Spurious audio timestamp (system clock mismatch): ", j, ", ");
            Q.append(j2);
            Q.append(", ");
            Q.append(j3);
            Q.append(", ");
            Q.append(j4);
            Q.append(", ");
            Q.append(j5);
            Q.append(", ");
            Q.append(C);
            Log.w("DefaultAudioSink", Q.toString());
        }

        @Override // tencent.p741x4.AudioTrackPositionTracker.AbstractC6714a
        /* renamed from: e */
        public void mo1350e(long j) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Ignoring impossibly large audio latency: ");
            sb.append(j);
            Log.w("DefaultAudioSink", sb.toString());
        }
    }

    /* compiled from: DefaultAudioSink.java */
    /* renamed from: tencent.x4.z$h */
    /* loaded from: classes.dex */
    public final class C6722h {

        /* renamed from: a */
        public final Handler f25182a = new Handler();

        /* renamed from: b */
        public final AudioTrack.StreamEventCallback f25183b;

        /* compiled from: DefaultAudioSink.java */
        /* renamed from: tencent.x4.z$h$a */
        /* loaded from: classes.dex */
        public class C6723a extends AudioTrack.StreamEventCallback {
            public C6723a(DefaultAudioSink zVar) {
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i) {
                Renderer.AbstractC5763a aVar;
                C5817h0.m2426r(audioTrack == DefaultAudioSink.this.f25155s);
                DefaultAudioSink zVar = DefaultAudioSink.this;
                AudioSink.AbstractC6710c cVar = zVar.f25152p;
                if (cVar != null && zVar.f25129S && (aVar = MediaCodecAudioRenderer.this.f24927b1) != null) {
                    aVar.mo2714a();
                }
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                Renderer.AbstractC5763a aVar;
                C5817h0.m2426r(audioTrack == DefaultAudioSink.this.f25155s);
                DefaultAudioSink zVar = DefaultAudioSink.this;
                AudioSink.AbstractC6710c cVar = zVar.f25152p;
                if (cVar != null && zVar.f25129S && (aVar = MediaCodecAudioRenderer.this.f24927b1) != null) {
                    aVar.mo2714a();
                }
            }
        }

        public C6722h() {
            this.f25183b = new C6723a(DefaultAudioSink.this);
        }
    }

    public DefaultAudioSink(AudioCapabilities pVar, AbstractC6716b bVar, boolean z, boolean z2, int i) {
        this.f25137a = pVar;
        this.f25138b = bVar;
        int i2 = C6958m0.f26345a;
        this.f25139c = i2 >= 21 && z;
        this.f25147k = i2 >= 23 && z2;
        this.f25148l = i2 >= 29 ? i : 0;
        this.f25144h = new ConditionVariable(true);
        this.f25145i = new AudioTrackPositionTracker(new C6721g(null));
        ChannelMappingAudioProcessor yVar = new ChannelMappingAudioProcessor();
        this.f25140d = yVar;
        TrimmingAudioProcessor i0Var = new TrimmingAudioProcessor();
        this.f25141e = i0Var;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new ResamplingAudioProcessor(), yVar, i0Var);
        Collections.addAll(arrayList, ((C6718d) bVar).f25173a);
        this.f25142f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.f25143g = new AudioProcessor[]{new FloatResamplingAudioProcessor()};
        this.f25118H = 1.0f;
        this.f25156t = AudioAttributes.f25038f;
        this.f25131U = 0;
        this.f25132V = new AuxEffectInfo(0, 0.0f);
        PlaybackParameters m1Var = PlaybackParameters.f21942d;
        this.f25158v = new C6719e(m1Var, false, 0L, 0L, null);
        this.f25159w = m1Var;
        this.f25126P = -1;
        this.f25119I = new AudioProcessor[0];
        this.f25120J = new ByteBuffer[0];
        this.f25146j = new ArrayDeque<>();
        this.f25150n = new C6720f<>(100L);
        this.f25151o = new C6720f<>(100L);
    }

    /* renamed from: F */
    public static boolean m1401F(AudioTrack audioTrack) {
        return C6958m0.f26345a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* renamed from: x */
    public static AudioFormat m1368x(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b0, code lost:
        if (r2 != 5) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cc  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> m1366z(tencent.p679v4.Format r13, tencent.p741x4.AudioCapabilities r14) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.DefaultAudioSink.m1366z(tencent.v4.y0, tencent.x4.p):android.util.Pair");
    }

    /* renamed from: A */
    public final C6719e m1406A() {
        C6719e eVar = this.f25157u;
        if (eVar != null) {
            return eVar;
        }
        if (!this.f25146j.isEmpty()) {
            return this.f25146j.getLast();
        }
        return this.f25158v;
    }

    /* renamed from: B */
    public boolean m1405B() {
        return m1406A().f25177b;
    }

    /* renamed from: C */
    public final long m1404C() {
        C6717c cVar = this.f25154r;
        if (cVar.f25166c == 0) {
            return this.f25112B / cVar.f25167d;
        }
        return this.f25113C;
    }

    /* renamed from: D */
    public final void m1403D() {
        this.f25144h.block();
        try {
            C6717c cVar = this.f25154r;
            Objects.requireNonNull(cVar);
            AudioTrack a = cVar.m1365a(this.f25133W, this.f25156t, this.f25131U);
            this.f25155s = a;
            if (m1401F(a)) {
                AudioTrack audioTrack = this.f25155s;
                if (this.f25149m == null) {
                    this.f25149m = new C6722h();
                }
                C6722h hVar = this.f25149m;
                final Handler handler = hVar.f25182a;
                Objects.requireNonNull(handler);
                audioTrack.registerStreamEventCallback(new Executor() { // from class: tencent.x4.k
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        handler.post(runnable);
                    }
                }, hVar.f25183b);
                AudioTrack audioTrack2 = this.f25155s;
                Format y0Var = this.f25154r.f25164a;
                audioTrack2.setOffloadDelayPadding(y0Var.f22189B, y0Var.f22190C);
            }
            this.f25131U = this.f25155s.getAudioSessionId();
            AudioTrackPositionTracker vVar = this.f25145i;
            AudioTrack audioTrack3 = this.f25155s;
            C6717c cVar2 = this.f25154r;
            vVar.m1418e(audioTrack3, cVar2.f25166c == 2, cVar2.f25170g, cVar2.f25167d, cVar2.f25171h);
            m1395L();
            int i = this.f25132V.f25100a;
            if (i != 0) {
                this.f25155s.attachAuxEffect(i);
                this.f25155s.setAuxEffectSendLevel(this.f25132V.f25101b);
            }
            this.f25116F = true;
        } catch (AudioSink.C6709b e) {
            if (this.f25154r.m1360f()) {
                this.f25135Y = true;
            }
            AudioSink.AbstractC6710c cVar3 = this.f25152p;
            if (cVar3 != null) {
                ((MediaCodecAudioRenderer.C6687b) cVar3).m1453a(e);
            }
            throw e;
        }
    }

    /* renamed from: E */
    public final boolean m1402E() {
        return this.f25155s != null;
    }

    /* renamed from: G */
    public final void m1400G() {
        if (!this.f25128R) {
            this.f25128R = true;
            AudioTrackPositionTracker vVar = this.f25145i;
            long C = m1404C();
            vVar.f25099z = vVar.m1421b();
            vVar.f25097x = SystemClock.elapsedRealtime() * 1000;
            vVar.f25068A = C;
            this.f25155s.stop();
            this.f25161y = 0;
        }
    }

    /* renamed from: H */
    public final void m1399H(long j) {
        ByteBuffer byteBuffer;
        int length = this.f25119I.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f25120J[i - 1];
            } else {
                byteBuffer = this.f25121K;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f25049a;
                }
            }
            if (i == length) {
                m1392O(byteBuffer, j);
            } else {
                AudioProcessor rVar = this.f25119I[i];
                if (i > this.f25126P) {
                    rVar.mo1410e(byteBuffer);
                }
                ByteBuffer b = rVar.mo1416b();
                this.f25120J[i] = b;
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

    /* renamed from: I */
    public final void m1398I() {
        this.f25162z = 0L;
        this.f25111A = 0L;
        this.f25112B = 0L;
        this.f25113C = 0L;
        this.f25136Z = false;
        this.f25114D = 0;
        this.f25158v = new C6719e(m1367y(), m1405B(), 0L, 0L, null);
        this.f25117G = 0L;
        this.f25157u = null;
        this.f25146j.clear();
        this.f25121K = null;
        this.f25122L = 0;
        this.f25123M = null;
        this.f25128R = false;
        this.f25127Q = false;
        this.f25126P = -1;
        this.f25160x = null;
        this.f25161y = 0;
        this.f25141e.f25014o = 0L;
        m1369w();
    }

    /* renamed from: J */
    public final void m1397J(PlaybackParameters m1Var, boolean z) {
        C6719e A = m1406A();
        if (!m1Var.equals(A.f25176a) || z != A.f25177b) {
            C6719e eVar = new C6719e(m1Var, z, -9223372036854775807L, -9223372036854775807L, null);
            if (m1402E()) {
                this.f25157u = eVar;
            } else {
                this.f25158v = eVar;
            }
        }
    }

    /* renamed from: K */
    public final void m1396K(PlaybackParameters m1Var) {
        if (m1402E()) {
            try {
                this.f25155s.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(m1Var.f21943a).setPitch(m1Var.f21944b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                tencent.p774y6.Log.m583d("DefaultAudioSink", "Failed to set playback params", e);
            }
            m1Var = new PlaybackParameters(this.f25155s.getPlaybackParams().getSpeed(), this.f25155s.getPlaybackParams().getPitch());
            AudioTrackPositionTracker vVar = this.f25145i;
            vVar.f25083j = m1Var.f21943a;
            AudioTimestampPoller uVar = vVar.f25079f;
            if (uVar != null) {
                uVar.m1424a();
            }
        }
        this.f25159w = m1Var;
    }

    /* renamed from: L */
    public final void m1395L() {
        if (m1402E()) {
            if (C6958m0.f26345a >= 21) {
                this.f25155s.setVolume(this.f25118H);
                return;
            }
            AudioTrack audioTrack = this.f25155s;
            float f = this.f25118H;
            audioTrack.setStereoVolume(f, f);
        }
    }

    /* renamed from: M */
    public final boolean m1394M() {
        if (!this.f25133W && "audio/raw".equals(this.f25154r.f25164a.f22205l)) {
            if (!(this.f25139c && C6958m0.m646G(this.f25154r.f25164a.f22188A))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: N */
    public final boolean m1393N(Format y0Var, AudioAttributes oVar) {
        int q;
        int i = C6958m0.f26345a;
        if (i < 29 || this.f25148l == 0) {
            return false;
        }
        String str = y0Var.f22205l;
        Objects.requireNonNull(str);
        int d = MimeTypes.m574d(str, y0Var.f22202i);
        if (d == 0 || (q = C6958m0.m612q(y0Var.f22218y)) == 0 || !AudioManager.isOffloadedPlaybackSupported(m1368x(y0Var.f22219z, q, d), oVar.m1428a())) {
            return false;
        }
        boolean z = (y0Var.f22189B == 0 && y0Var.f22190C == 0) ? false : true;
        boolean z2 = this.f25148l == 1;
        if (z && z2) {
            if (!(i >= 30 && C6958m0.f26348d.startsWith("Pixel"))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e0, code lost:
        if (r15 < r14) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0137  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1392O(java.nio.ByteBuffer r13, long r14) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.DefaultAudioSink.m1392O(java.nio.ByteBuffer, long):void");
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: a */
    public boolean mo1391a() {
        return !m1402E() || (this.f25127Q && !mo1385g());
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: b */
    public PlaybackParameters mo1390b() {
        if (this.f25147k) {
            return this.f25159w;
        }
        return m1367y();
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: c */
    public boolean mo1389c(Format y0Var) {
        return mo1377o(y0Var) != 0;
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: d */
    public void mo1388d(PlaybackParameters m1Var) {
        PlaybackParameters m1Var2 = new PlaybackParameters(C6958m0.m621h(m1Var.f21943a, 0.1f, 8.0f), C6958m0.m621h(m1Var.f21944b, 0.1f, 8.0f));
        if (!this.f25147k || C6958m0.f26345a < 23) {
            m1397J(m1Var2, m1405B());
        } else {
            m1396K(m1Var2);
        }
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: e */
    public void mo1387e() {
        C5817h0.m2426r(C6958m0.f26345a >= 21);
        C5817h0.m2426r(this.f25130T);
        if (!this.f25133W) {
            this.f25133W = true;
            flush();
        }
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: f */
    public void mo1386f() {
        if (!this.f25127Q && m1402E() && m1370v()) {
            m1400G();
            this.f25127Q = true;
        }
    }

    @Override // tencent.p741x4.AudioSink
    public void flush() {
        if (m1402E()) {
            m1398I();
            AudioTrack audioTrack = this.f25145i.f25076c;
            Objects.requireNonNull(audioTrack);
            if (audioTrack.getPlayState() == 3) {
                this.f25155s.pause();
            }
            if (m1401F(this.f25155s)) {
                C6722h hVar = this.f25149m;
                Objects.requireNonNull(hVar);
                this.f25155s.unregisterStreamEventCallback(hVar.f25183b);
                hVar.f25182a.removeCallbacksAndMessages(null);
            }
            AudioTrack audioTrack2 = this.f25155s;
            this.f25155s = null;
            if (C6958m0.f26345a < 21 && !this.f25130T) {
                this.f25131U = 0;
            }
            C6717c cVar = this.f25153q;
            if (cVar != null) {
                this.f25154r = cVar;
                this.f25153q = null;
            }
            this.f25145i.m1419d();
            this.f25144h.close();
            new C6715a("ExoPlayer:AudioTrackReleaseThread", audioTrack2).start();
        }
        this.f25151o.f25180a = null;
        this.f25150n.f25180a = null;
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: g */
    public boolean mo1385g() {
        return m1402E() && this.f25145i.m1420c(m1404C());
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: h */
    public void mo1384h(int i) {
        if (this.f25131U != i) {
            this.f25131U = i;
            this.f25130T = i != 0;
            flush();
        }
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: i */
    public void mo1383i() {
        this.f25129S = true;
        if (m1402E()) {
            AudioTimestampPoller uVar = this.f25145i.f25079f;
            Objects.requireNonNull(uVar);
            uVar.m1424a();
            this.f25155s.play();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e5, code lost:
        if (r5.m1421b() == 0) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0107 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0108  */
    @Override // tencent.p741x4.AudioSink
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo1382j(java.nio.ByteBuffer r18, long r19, int r21) {
        /*
            Method dump skipped, instructions count: 906
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.DefaultAudioSink.mo1382j(java.nio.ByteBuffer, long, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ab A[Catch: Exception -> 0x01b5, TRY_LEAVE, TryCatch #0 {Exception -> 0x01b5, blocks: (B:80:0x0181, B:82:0x01ab), top: B:132:0x0181 }] */
    @Override // tencent.p741x4.AudioSink
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo1381k(boolean r27) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.DefaultAudioSink.mo1381k(boolean):long");
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: l */
    public void mo1380l() {
        if (this.f25133W) {
            this.f25133W = false;
            flush();
        }
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: m */
    public void mo1379m(AudioSink.AbstractC6710c cVar) {
        this.f25152p = cVar;
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: n */
    public void mo1378n(AudioAttributes oVar) {
        if (!this.f25156t.equals(oVar)) {
            this.f25156t = oVar;
            if (!this.f25133W) {
                flush();
            }
        }
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: o */
    public int mo1377o(Format y0Var) {
        boolean z = true;
        if ("audio/raw".equals(y0Var.f22205l)) {
            if (!C6958m0.m645H(y0Var.f22188A)) {
                outline.m3624h0(33, "Invalid PCM encoding: ", y0Var.f22188A, "DefaultAudioSink");
                return 0;
            }
            int i = y0Var.f22188A;
            return (i == 2 || (this.f25139c && i == 4)) ? 2 : 1;
        } else if (!this.f25135Y && m1393N(y0Var, this.f25156t)) {
            return 2;
        } else {
            if (m1366z(y0Var, this.f25137a) == null) {
                z = false;
            }
            return z ? 2 : 0;
        }
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: p */
    public void mo1376p(Format y0Var, int i, int[] iArr) {
        AudioProcessor[] rVarArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        AudioProcessor[] rVarArr2;
        int[] iArr2;
        int i8 = 1;
        int i9 = -1;
        if ("audio/raw".equals(y0Var.f22205l)) {
            C5817h0.m2460f(C6958m0.m645H(y0Var.f22188A));
            i9 = C6958m0.m605x(y0Var.f22188A, y0Var.f22218y);
            int i10 = y0Var.f22188A;
            if (!this.f25139c || !C6958m0.m646G(i10)) {
                i8 = 0;
            }
            if (i8 != 0) {
                rVarArr2 = this.f25143g;
            } else {
                rVarArr2 = this.f25142f;
            }
            TrimmingAudioProcessor i0Var = this.f25141e;
            int i11 = y0Var.f22189B;
            int i12 = y0Var.f22190C;
            i0Var.f25008i = i11;
            i0Var.f25009j = i12;
            if (C6958m0.f26345a < 21 && y0Var.f22218y == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i13 = 0; i13 < 6; i13++) {
                    iArr2[i13] = i13;
                }
            } else {
                iArr2 = iArr;
            }
            this.f25140d.f25109i = iArr2;
            AudioProcessor.C6705a aVar = new AudioProcessor.C6705a(y0Var.f22219z, y0Var.f22218y, y0Var.f22188A);
            for (AudioProcessor rVar : rVarArr2) {
                try {
                    AudioProcessor.C6705a f = rVar.mo1413f(aVar);
                    if (rVar.mo1414d()) {
                        aVar = f;
                    }
                } catch (AudioProcessor.C6706b e) {
                    throw new AudioSink.C6708a(e, y0Var);
                }
            }
            int i14 = aVar.f25053c;
            i4 = aVar.f25051a;
            i3 = C6958m0.m612q(aVar.f25052b);
            i5 = C6958m0.m605x(i14, aVar.f25052b);
            rVarArr = rVarArr2;
            i2 = i14;
            i6 = 0;
        } else {
            rVarArr = new AudioProcessor[0];
            int i15 = y0Var.f22219z;
            if (m1393N(y0Var, this.f25156t)) {
                String str = y0Var.f22205l;
                Objects.requireNonNull(str);
                i7 = MimeTypes.m574d(str, y0Var.f22202i);
                i3 = C6958m0.m612q(y0Var.f22218y);
            } else {
                i8 = 2;
                Pair<Integer, Integer> z = m1366z(y0Var, this.f25137a);
                if (z != null) {
                    i7 = ((Integer) z.first).intValue();
                    i3 = ((Integer) z.second).intValue();
                } else {
                    String valueOf = String.valueOf(y0Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 37);
                    sb.append("Unable to configure passthrough for: ");
                    sb.append(valueOf);
                    throw new AudioSink.C6708a(sb.toString(), y0Var);
                }
            }
            i6 = i8;
            i2 = i7;
            i4 = i15;
            i5 = -1;
        }
        if (i2 == 0) {
            String valueOf2 = String.valueOf(y0Var);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 48);
            sb2.append("Invalid output encoding (mode=");
            sb2.append(i6);
            sb2.append(") for: ");
            sb2.append(valueOf2);
            throw new AudioSink.C6708a(sb2.toString(), y0Var);
        } else if (i3 != 0) {
            this.f25135Y = false;
            C6717c cVar = new C6717c(y0Var, i9, i6, i5, i4, i3, i2, i, this.f25147k, rVarArr);
            if (m1402E()) {
                this.f25153q = cVar;
            } else {
                this.f25154r = cVar;
            }
        } else {
            String valueOf3 = String.valueOf(y0Var);
            StringBuilder sb3 = new StringBuilder(valueOf3.length() + 54);
            sb3.append("Invalid output channel config (mode=");
            sb3.append(i6);
            sb3.append(") for: ");
            sb3.append(valueOf3);
            throw new AudioSink.C6708a(sb3.toString(), y0Var);
        }
    }

    @Override // tencent.p741x4.AudioSink
    public void pause() {
        boolean z = false;
        this.f25129S = false;
        if (m1402E()) {
            AudioTrackPositionTracker vVar = this.f25145i;
            vVar.f25085l = 0L;
            vVar.f25096w = 0;
            vVar.f25095v = 0;
            vVar.f25086m = 0L;
            vVar.f25070C = 0L;
            vVar.f25073F = 0L;
            vVar.f25084k = false;
            if (vVar.f25097x == -9223372036854775807L) {
                AudioTimestampPoller uVar = vVar.f25079f;
                Objects.requireNonNull(uVar);
                uVar.m1424a();
                z = true;
            }
            if (z) {
                this.f25155s.pause();
            }
        }
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: q */
    public void mo1375q(boolean z) {
        m1397J(m1367y(), z);
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: r */
    public void mo1374r(AuxEffectInfo wVar) {
        if (!this.f25132V.equals(wVar)) {
            int i = wVar.f25100a;
            float f = wVar.f25101b;
            AudioTrack audioTrack = this.f25155s;
            if (audioTrack != null) {
                if (this.f25132V.f25100a != i) {
                    audioTrack.attachAuxEffect(i);
                }
                if (i != 0) {
                    this.f25155s.setAuxEffectSendLevel(f);
                }
            }
            this.f25132V = wVar;
        }
    }

    @Override // tencent.p741x4.AudioSink
    public void reset() {
        flush();
        for (AudioProcessor rVar : this.f25142f) {
            rVar.reset();
        }
        for (AudioProcessor rVar2 : this.f25143g) {
            rVar2.reset();
        }
        this.f25129S = false;
        this.f25135Y = false;
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: s */
    public void mo1373s() {
        this.f25115E = true;
    }

    @Override // tencent.p741x4.AudioSink
    /* renamed from: t */
    public void mo1372t(float f) {
        if (this.f25118H != f) {
            this.f25118H = f;
            m1395L();
        }
    }

    /* renamed from: u */
    public final void m1371u(long j) {
        PlaybackParameters m1Var;
        final AudioRendererEventListener.C6707a aVar;
        Handler handler;
        if (m1394M()) {
            m1Var = this.f25138b.mo1359a(m1367y());
        } else {
            m1Var = PlaybackParameters.f21942d;
        }
        PlaybackParameters m1Var2 = m1Var;
        final boolean c = m1394M() ? this.f25138b.mo1357c(m1405B()) : false;
        this.f25146j.add(new C6719e(m1Var2, c, Math.max(0L, j), this.f25154r.m1363c(m1404C()), null));
        AudioProcessor[] rVarArr = this.f25154r.f25172i;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor rVar : rVarArr) {
            if (rVar.mo1414d()) {
                arrayList.add(rVar);
            } else {
                rVar.flush();
            }
        }
        int size = arrayList.size();
        this.f25119I = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.f25120J = new ByteBuffer[size];
        m1369w();
        AudioSink.AbstractC6710c cVar = this.f25152p;
        if (!(cVar == null || (handler = (aVar = MediaCodecAudioRenderer.this.f24918S0).f25055a) == null)) {
            handler.post(new Runnable() { // from class: tencent.x4.a
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.C6707a aVar2 = AudioRendererEventListener.C6707a.this;
                    boolean z = c;
                    AudioRendererEventListener sVar = aVar2.f25056b;
                    int i = C6958m0.f26345a;
                    sVar.onSkipSilenceEnabledChanged(z);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please submit an issue!!! */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1370v() {
        /*
            r9 = this;
            int r0 = r9.f25126P
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lb
            r9.f25126P = r3
        L9:
            r0 = r2
            goto Lc
        Lb:
            r0 = r3
        Lc:
            int r4 = r9.f25126P
            tencent.x4.r[] r5 = r9.f25119I
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.mo1415c()
        L1f:
            r9.m1399H(r7)
            boolean r0 = r4.mo1417a()
            if (r0 != 0) goto L29
            return r3
        L29:
            int r0 = r9.f25126P
            int r0 = r0 + r2
            r9.f25126P = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.f25123M
            if (r0 == 0) goto L3b
            r9.m1392O(r0, r7)
            java.nio.ByteBuffer r0 = r9.f25123M
            if (r0 == 0) goto L3b
            return r3
        L3b:
            r9.f25126P = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.DefaultAudioSink.m1370v():boolean");
    }

    /* renamed from: w */
    public final void m1369w() {
        int i = 0;
        while (true) {
            AudioProcessor[] rVarArr = this.f25119I;
            if (i < rVarArr.length) {
                AudioProcessor rVar = rVarArr[i];
                rVar.flush();
                this.f25120J[i] = rVar.mo1416b();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: y */
    public final PlaybackParameters m1367y() {
        return m1406A().f25176a;
    }
}
