package p063c.p118i.p119a.p120a.p122c2;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.arialyy.aria.core.command.NormalCmdFactory;
import com.just.agentweb.WebIndicator;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1719q;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1725t;
import p063c.p118i.p119a.p120a.p122c2.C1732v;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.c2.z */
/* loaded from: classes.dex */
public final class C1737z implements AbstractC1725t {

    /* renamed from: a */
    public static boolean f7592a = false;

    /* renamed from: A */
    private long f7593A;

    /* renamed from: B */
    private long f7594B;

    /* renamed from: C */
    private long f7595C;

    /* renamed from: D */
    private long f7596D;

    /* renamed from: E */
    private int f7597E;

    /* renamed from: F */
    private boolean f7598F;

    /* renamed from: G */
    private boolean f7599G;

    /* renamed from: H */
    private long f7600H;

    /* renamed from: I */
    private float f7601I;

    /* renamed from: J */
    private AbstractC1719q[] f7602J;

    /* renamed from: K */
    private ByteBuffer[] f7603K;

    /* renamed from: L */
    private ByteBuffer f7604L;

    /* renamed from: M */
    private int f7605M;

    /* renamed from: N */
    private ByteBuffer f7606N;

    /* renamed from: O */
    private byte[] f7607O;

    /* renamed from: P */
    private int f7608P;

    /* renamed from: Q */
    private int f7609Q;

    /* renamed from: R */
    private boolean f7610R;

    /* renamed from: S */
    private boolean f7611S;

    /* renamed from: T */
    private boolean f7612T;

    /* renamed from: U */
    private boolean f7613U;

    /* renamed from: V */
    private int f7614V;

    /* renamed from: W */
    private C1734w f7615W;

    /* renamed from: X */
    private boolean f7616X;

    /* renamed from: Y */
    private long f7617Y;

    /* renamed from: Z */
    private boolean f7618Z;

    /* renamed from: a0 */
    private boolean f7619a0;

    /* renamed from: b */
    private final C1717o f7620b;

    /* renamed from: c */
    private final AbstractC1739b f7621c;

    /* renamed from: d */
    private final boolean f7622d;

    /* renamed from: e */
    private final C1736y f7623e;

    /* renamed from: f */
    private final C1703j0 f7624f;

    /* renamed from: g */
    private final AbstractC1719q[] f7625g;

    /* renamed from: h */
    private final AbstractC1719q[] f7626h;

    /* renamed from: i */
    private final ConditionVariable f7627i;

    /* renamed from: j */
    private final C1732v f7628j;

    /* renamed from: k */
    private final ArrayDeque<C1743f> f7629k;

    /* renamed from: l */
    private final boolean f7630l;

    /* renamed from: m */
    private final boolean f7631m;

    /* renamed from: n */
    private C1746i f7632n;

    /* renamed from: o */
    private final C1744g<AbstractC1725t.C1727b> f7633o;

    /* renamed from: p */
    private final C1744g<AbstractC1725t.C1729d> f7634p;

    /* renamed from: q */
    private AbstractC1725t.AbstractC1728c f7635q;

    /* renamed from: r */
    private C1740c f7636r;

    /* renamed from: s */
    private C1740c f7637s;

    /* renamed from: t */
    private AudioTrack f7638t;

    /* renamed from: u */
    private C1714n f7639u;

    /* renamed from: v */
    private C1743f f7640v;

    /* renamed from: w */
    private C1743f f7641w;

    /* renamed from: x */
    private C2066j1 f7642x;

    /* renamed from: y */
    private ByteBuffer f7643y;

    /* renamed from: z */
    private int f7644z;

    /* renamed from: c.i.a.a.c2.z$a */
    /* loaded from: classes.dex */
    public class C1738a extends Thread {

        /* renamed from: a */
        final /* synthetic */ AudioTrack f7645a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1738a(String str, AudioTrack audioTrack) {
            super(str);
            C1737z.this = r1;
            this.f7645a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f7645a.flush();
                this.f7645a.release();
            } finally {
                C1737z.this.f7627i.open();
            }
        }
    }

    /* renamed from: c.i.a.a.c2.z$b */
    /* loaded from: classes.dex */
    public interface AbstractC1739b {
        /* renamed from: a */
        C2066j1 mo19910a(C2066j1 c2066j1);

        /* renamed from: b */
        long mo19909b(long j);

        /* renamed from: c */
        long mo19908c();

        /* renamed from: d */
        boolean mo19907d(boolean z);

        /* renamed from: e */
        AbstractC1719q[] mo19906e();
    }

    /* renamed from: c.i.a.a.c2.z$c */
    /* loaded from: classes.dex */
    public static final class C1740c {

        /* renamed from: a */
        public final C2521v0 f7647a;

        /* renamed from: b */
        public final int f7648b;

        /* renamed from: c */
        public final int f7649c;

        /* renamed from: d */
        public final int f7650d;

        /* renamed from: e */
        public final int f7651e;

        /* renamed from: f */
        public final int f7652f;

        /* renamed from: g */
        public final int f7653g;

        /* renamed from: h */
        public final int f7654h;

        /* renamed from: i */
        public final AbstractC1719q[] f7655i;

        public C1740c(C2521v0 c2521v0, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, AbstractC1719q[] abstractC1719qArr) {
            this.f7647a = c2521v0;
            this.f7648b = i;
            this.f7649c = i2;
            this.f7650d = i3;
            this.f7651e = i4;
            this.f7652f = i5;
            this.f7653g = i6;
            this.f7655i = abstractC1719qArr;
            this.f7654h = m19923c(i7, z);
        }

        /* renamed from: c */
        private int m19923c(int i, boolean z) {
            long j;
            if (i != 0) {
                return i;
            }
            int i2 = this.f7649c;
            if (i2 == 0) {
                return m19913m(z ? 8.0f : 1.0f);
            }
            if (i2 == 1) {
                j = 50000000;
            } else if (i2 != 2) {
                throw new IllegalStateException();
            } else {
                j = 250000;
            }
            return m19914l(j);
        }

        /* renamed from: d */
        private AudioTrack m19922d(boolean z, C1714n c1714n, int i) {
            int i2 = C2476p0.f10472a;
            return i2 >= 29 ? m19920f(z, c1714n, i) : i2 >= 21 ? m19921e(z, c1714n, i) : m19919g(c1714n, i);
        }

        /* renamed from: e */
        private AudioTrack m19921e(boolean z, C1714n c1714n, int i) {
            return new AudioTrack(m19916j(c1714n, z), C1737z.m19985K(this.f7651e, this.f7652f, this.f7653g), this.f7654h, 1, i);
        }

        /* renamed from: f */
        private AudioTrack m19920f(boolean z, C1714n c1714n, int i) {
            AudioFormat m19985K = C1737z.m19985K(this.f7651e, this.f7652f, this.f7653g);
            AudioAttributes m19916j = m19916j(c1714n, z);
            boolean z2 = true;
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(m19916j).setAudioFormat(m19985K).setTransferMode(1).setBufferSizeInBytes(this.f7654h).setSessionId(i);
            if (this.f7649c != 1) {
                z2 = false;
            }
            return sessionId.setOffloadedPlayback(z2).build();
        }

        /* renamed from: g */
        private AudioTrack m19919g(C1714n c1714n, int i) {
            int m17398c0 = C2476p0.m17398c0(c1714n.f7512d);
            int i2 = this.f7651e;
            int i3 = this.f7652f;
            int i4 = this.f7653g;
            int i5 = this.f7654h;
            return i == 0 ? new AudioTrack(m17398c0, i2, i3, i4, i5, 1) : new AudioTrack(m17398c0, i2, i3, i4, i5, 1, i);
        }

        /* renamed from: j */
        private static AudioAttributes m19916j(C1714n c1714n, boolean z) {
            return z ? m19915k() : c1714n.m20088a();
        }

        /* renamed from: k */
        private static AudioAttributes m19915k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* renamed from: l */
        private int m19914l(long j) {
            int m19979Q = C1737z.m19979Q(this.f7653g);
            if (this.f7653g == 5) {
                m19979Q *= 2;
            }
            return (int) ((j * m19979Q) / 1000000);
        }

        /* renamed from: m */
        private int m19913m(float f) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f7651e, this.f7652f, this.f7653g);
            C2445f.m17559f(minBufferSize != -2);
            int m17371q = C2476p0.m17371q(minBufferSize * 4, ((int) m19918h(250000L)) * this.f7650d, Math.max(minBufferSize, ((int) m19918h(750000L)) * this.f7650d));
            return f != 1.0f ? Math.round(m17371q * f) : m17371q;
        }

        /* renamed from: a */
        public AudioTrack m19925a(boolean z, C1714n c1714n, int i) {
            try {
                AudioTrack m19922d = m19922d(z, c1714n, i);
                int state = m19922d.getState();
                if (state == 1) {
                    return m19922d;
                }
                try {
                    m19922d.release();
                } catch (Exception unused) {
                }
                throw new AbstractC1725t.C1727b(state, this.f7651e, this.f7652f, this.f7654h, this.f7647a, m19911o(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                throw new AbstractC1725t.C1727b(0, this.f7651e, this.f7652f, this.f7654h, this.f7647a, m19911o(), e);
            }
        }

        /* renamed from: b */
        public boolean m19924b(C1740c c1740c) {
            return c1740c.f7649c == this.f7649c && c1740c.f7653g == this.f7653g && c1740c.f7651e == this.f7651e && c1740c.f7652f == this.f7652f && c1740c.f7650d == this.f7650d;
        }

        /* renamed from: h */
        public long m19918h(long j) {
            return (j * this.f7651e) / 1000000;
        }

        /* renamed from: i */
        public long m19917i(long j) {
            return (j * 1000000) / this.f7651e;
        }

        /* renamed from: n */
        public long m19912n(long j) {
            return (j * 1000000) / this.f7647a.f10682z;
        }

        /* renamed from: o */
        public boolean m19911o() {
            return this.f7649c == 1;
        }
    }

    /* renamed from: c.i.a.a.c2.z$d */
    /* loaded from: classes.dex */
    public static class C1741d implements AbstractC1739b {

        /* renamed from: a */
        private final AbstractC1719q[] f7656a;

        /* renamed from: b */
        private final C1697g0 f7657b;

        /* renamed from: c */
        private final C1701i0 f7658c;

        public C1741d(AbstractC1719q... abstractC1719qArr) {
            this(abstractC1719qArr, new C1697g0(), new C1701i0());
        }

        public C1741d(AbstractC1719q[] abstractC1719qArr, C1697g0 c1697g0, C1701i0 c1701i0) {
            AbstractC1719q[] abstractC1719qArr2 = new AbstractC1719q[abstractC1719qArr.length + 2];
            this.f7656a = abstractC1719qArr2;
            System.arraycopy(abstractC1719qArr, 0, abstractC1719qArr2, 0, abstractC1719qArr.length);
            this.f7657b = c1697g0;
            this.f7658c = c1701i0;
            abstractC1719qArr2[abstractC1719qArr.length] = c1697g0;
            abstractC1719qArr2[abstractC1719qArr.length + 1] = c1701i0;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1737z.AbstractC1739b
        /* renamed from: a */
        public C2066j1 mo19910a(C2066j1 c2066j1) {
            this.f7658c.m20116i(c2066j1.f9037b);
            this.f7658c.m20117h(c2066j1.f9038c);
            return c2066j1;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1737z.AbstractC1739b
        /* renamed from: b */
        public long mo19909b(long j) {
            return this.f7658c.m20118g(j);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1737z.AbstractC1739b
        /* renamed from: c */
        public long mo19908c() {
            return this.f7657b.m20149p();
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1737z.AbstractC1739b
        /* renamed from: d */
        public boolean mo19907d(boolean z) {
            this.f7657b.m20143v(z);
            return z;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1737z.AbstractC1739b
        /* renamed from: e */
        public AbstractC1719q[] mo19906e() {
            return this.f7656a;
        }
    }

    /* renamed from: c.i.a.a.c2.z$e */
    /* loaded from: classes.dex */
    public static final class C1742e extends RuntimeException {
        private C1742e(String str) {
            super(str);
        }

        /* synthetic */ C1742e(String str, C1738a c1738a) {
            this(str);
        }
    }

    /* renamed from: c.i.a.a.c2.z$f */
    /* loaded from: classes.dex */
    public static final class C1743f {

        /* renamed from: a */
        public final C2066j1 f7659a;

        /* renamed from: b */
        public final boolean f7660b;

        /* renamed from: c */
        public final long f7661c;

        /* renamed from: d */
        public final long f7662d;

        private C1743f(C2066j1 c2066j1, boolean z, long j, long j2) {
            this.f7659a = c2066j1;
            this.f7660b = z;
            this.f7661c = j;
            this.f7662d = j2;
        }

        /* synthetic */ C1743f(C2066j1 c2066j1, boolean z, long j, long j2, C1738a c1738a) {
            this(c2066j1, z, j, j2);
        }
    }

    /* renamed from: c.i.a.a.c2.z$g */
    /* loaded from: classes.dex */
    public static final class C1744g<T extends Exception> {

        /* renamed from: a */
        private final long f7663a;

        /* renamed from: b */
        private T f7664b;

        /* renamed from: c */
        private long f7665c;

        public C1744g(long j) {
            this.f7663a = j;
        }

        /* renamed from: a */
        public void m19905a() {
            this.f7664b = null;
        }

        /* renamed from: b */
        public void m19904b(T t) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f7664b == null) {
                this.f7664b = t;
                this.f7665c = this.f7663a + elapsedRealtime;
            }
            if (elapsedRealtime >= this.f7665c) {
                T t2 = this.f7664b;
                if (t2 != t) {
                    t2.addSuppressed(t);
                }
                T t3 = this.f7664b;
                m19905a();
                throw t3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.c2.z$h */
    /* loaded from: classes.dex */
    public final class C1745h implements C1732v.AbstractC1733a {
        private C1745h() {
            C1737z.this = r1;
        }

        /* synthetic */ C1745h(C1737z c1737z, C1738a c1738a) {
            this();
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1732v.AbstractC1733a
        /* renamed from: a */
        public void mo19903a(long j) {
            if (C1737z.this.f7635q != null) {
                C1737z.this.f7635q.mo20046a(j);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1732v.AbstractC1733a
        /* renamed from: b */
        public void mo19902b(int i, long j) {
            if (C1737z.this.f7635q != null) {
                C1737z.this.f7635q.mo20045b(i, j, SystemClock.elapsedRealtime() - C1737z.this.f7617Y);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1732v.AbstractC1733a
        /* renamed from: c */
        public void mo19901c(long j) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Ignoring impossibly large audio latency: ");
            sb.append(j);
            C2485u.m17296h("DefaultAudioSink", sb.toString());
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1732v.AbstractC1733a
        /* renamed from: d */
        public void mo19900d(long j, long j2, long j3, long j4) {
            long m19976T = C1737z.this.m19976T();
            long m19975U = C1737z.this.m19975U();
            StringBuilder sb = new StringBuilder((int) NormalCmdFactory.TASK_HIGHEST_PRIORITY);
            sb.append("Spurious audio timestamp (frame position mismatch): ");
            sb.append(j);
            sb.append(", ");
            sb.append(j2);
            sb.append(", ");
            sb.append(j3);
            sb.append(", ");
            sb.append(j4);
            sb.append(", ");
            sb.append(m19976T);
            sb.append(", ");
            sb.append(m19975U);
            String sb2 = sb.toString();
            if (!C1737z.f7592a) {
                C2485u.m17296h("DefaultAudioSink", sb2);
                return;
            }
            throw new C1742e(sb2, null);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1732v.AbstractC1733a
        /* renamed from: e */
        public void mo19899e(long j, long j2, long j3, long j4) {
            long m19976T = C1737z.this.m19976T();
            long m19975U = C1737z.this.m19975U();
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
            sb.append(m19976T);
            sb.append(", ");
            sb.append(m19975U);
            String sb2 = sb.toString();
            if (!C1737z.f7592a) {
                C2485u.m17296h("DefaultAudioSink", sb2);
                return;
            }
            throw new C1742e(sb2, null);
        }
    }

    /* renamed from: c.i.a.a.c2.z$i */
    /* loaded from: classes.dex */
    public final class C1746i {

        /* renamed from: a */
        private final Handler f7667a = new Handler();

        /* renamed from: b */
        private final AudioTrack.StreamEventCallback f7668b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c.i.a.a.c2.z$i$a */
        /* loaded from: classes.dex */
        public class C1747a extends AudioTrack.StreamEventCallback {

            /* renamed from: a */
            final /* synthetic */ C1737z f7670a;

            C1747a(C1737z c1737z) {
                C1746i.this = r1;
                this.f7670a = c1737z;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i) {
                C2445f.m17559f(audioTrack == C1737z.this.f7638t);
                if (C1737z.this.f7635q == null || !C1737z.this.f7612T) {
                    return;
                }
                C1737z.this.f7635q.mo20042e();
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                C2445f.m17559f(audioTrack == C1737z.this.f7638t);
                if (C1737z.this.f7635q == null || !C1737z.this.f7612T) {
                    return;
                }
                C1737z.this.f7635q.mo20042e();
            }
        }

        public C1746i() {
            C1737z.this = r2;
            this.f7668b = new C1747a(r2);
        }

        /* renamed from: a */
        public void m19898a(AudioTrack audioTrack) {
            final Handler handler = this.f7667a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new Executor() { // from class: c.i.a.a.c2.j
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, this.f7668b);
        }

        /* renamed from: b */
        public void m19897b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f7668b);
            this.f7667a.removeCallbacksAndMessages(null);
        }
    }

    public C1737z(C1717o c1717o, AbstractC1739b abstractC1739b, boolean z, boolean z2, boolean z3) {
        this.f7620b = c1717o;
        this.f7621c = (AbstractC1739b) C2445f.m17560e(abstractC1739b);
        int i = C2476p0.f10472a;
        this.f7622d = i >= 21 && z;
        this.f7630l = i >= 23 && z2;
        this.f7631m = i >= 29 && z3;
        this.f7627i = new ConditionVariable(true);
        this.f7628j = new C1732v(new C1745h(this, null));
        C1736y c1736y = new C1736y();
        this.f7623e = c1736y;
        C1703j0 c1703j0 = new C1703j0();
        this.f7624f = c1703j0;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C1695f0(), c1736y, c1703j0);
        Collections.addAll(arrayList, abstractC1739b.mo19906e());
        this.f7625g = (AbstractC1719q[]) arrayList.toArray(new AbstractC1719q[0]);
        this.f7626h = new AbstractC1719q[]{new C1684b0()};
        this.f7601I = 1.0f;
        this.f7639u = C1714n.f7509a;
        this.f7614V = 0;
        this.f7615W = new C1734w(0, 0.0f);
        C2066j1 c2066j1 = C2066j1.f9036a;
        this.f7641w = new C1743f(c2066j1, false, 0L, 0L, null);
        this.f7642x = c2066j1;
        this.f7609Q = -1;
        this.f7602J = new AbstractC1719q[0];
        this.f7603K = new ByteBuffer[0];
        this.f7629k = new ArrayDeque<>();
        this.f7633o = new C1744g<>(100L);
        this.f7634p = new C1744g<>(100L);
    }

    /* renamed from: E */
    private void m19991E(long j) {
        C2066j1 mo19910a = m19942n0() ? this.f7621c.mo19910a(m19984L()) : C2066j1.f9036a;
        boolean mo19907d = m19942n0() ? this.f7621c.mo19907d(m19977S()) : false;
        this.f7629k.add(new C1743f(mo19910a, mo19907d, Math.max(0L, j), this.f7637s.m19917i(m19975U()), null));
        m19944m0();
        AbstractC1725t.AbstractC1728c abstractC1728c = this.f7635q;
        if (abstractC1728c != null) {
            abstractC1728c.onSkipSilenceEnabledChanged(mo19907d);
        }
    }

    /* renamed from: F */
    private long m19990F(long j) {
        while (!this.f7629k.isEmpty() && j >= this.f7629k.getFirst().f7662d) {
            this.f7641w = this.f7629k.remove();
        }
        C1743f c1743f = this.f7641w;
        long j2 = j - c1743f.f7662d;
        if (c1743f.f7659a.equals(C2066j1.f9036a)) {
            return this.f7641w.f7661c + j2;
        }
        if (this.f7629k.isEmpty()) {
            return this.f7641w.f7661c + this.f7621c.mo19909b(j2);
        }
        C1743f first = this.f7629k.getFirst();
        return first.f7661c - C2476p0.m17415U(first.f7662d - j, this.f7641w.f7659a.f9037b);
    }

    /* renamed from: G */
    private long m19989G(long j) {
        return j + this.f7637s.m19917i(this.f7621c.mo19908c());
    }

    /* renamed from: H */
    private AudioTrack m19988H() {
        try {
            return ((C1740c) C2445f.m17560e(this.f7637s)).m19925a(this.f7616X, this.f7639u, this.f7614V);
        } catch (AbstractC1725t.C1727b e) {
            m19964c0();
            AbstractC1725t.AbstractC1728c abstractC1728c = this.f7635q;
            if (abstractC1728c != null) {
                abstractC1728c.onAudioSinkError(e);
            }
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0029 -> B:4:0x0009). Please submit an issue!!! */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m19987I() {
        boolean z;
        int i;
        AbstractC1719q[] abstractC1719qArr;
        if (this.f7609Q == -1) {
            this.f7609Q = 0;
            z = true;
            i = this.f7609Q;
            abstractC1719qArr = this.f7602J;
            if (i < abstractC1719qArr.length) {
                AbstractC1719q abstractC1719q = abstractC1719qArr[i];
                if (z) {
                    abstractC1719q.mo20005e();
                }
                m19960e0(-9223372036854775807L);
                if (!abstractC1719q.mo20007b()) {
                    return false;
                }
                this.f7609Q++;
                z = true;
                i = this.f7609Q;
                abstractC1719qArr = this.f7602J;
                if (i < abstractC1719qArr.length) {
                    ByteBuffer byteBuffer = this.f7606N;
                    if (byteBuffer != null) {
                        m19938p0(byteBuffer, -9223372036854775807L);
                        if (this.f7606N != null) {
                            return false;
                        }
                    }
                    this.f7609Q = -1;
                    return true;
                }
            }
        } else {
            z = false;
            i = this.f7609Q;
            abstractC1719qArr = this.f7602J;
            if (i < abstractC1719qArr.length) {
            }
        }
    }

    /* renamed from: J */
    private void m19986J() {
        int i = 0;
        while (true) {
            AbstractC1719q[] abstractC1719qArr = this.f7602J;
            if (i < abstractC1719qArr.length) {
                AbstractC1719q abstractC1719q = abstractC1719qArr[i];
                abstractC1719q.flush();
                this.f7603K[i] = abstractC1719q.mo20008a();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: K */
    public static AudioFormat m19985K(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    /* renamed from: L */
    private C2066j1 m19984L() {
        return m19978R().f7659a;
    }

    /* renamed from: M */
    private static int m19983M(int i) {
        int i2 = C2476p0.f10472a;
        if (i2 <= 28) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (i2 <= 26 && "fugu".equals(C2476p0.f10473b) && i == 1) {
            i = 2;
        }
        return C2476p0.m17445F(i);
    }

    /* renamed from: N */
    private static Pair<Integer, Integer> m19982N(C2521v0 c2521v0, C1717o c1717o) {
        if (c1717o == null) {
            return null;
        }
        int m17282f = C2488x.m17282f((String) C2445f.m17560e(c2521v0.f10668l), c2521v0.f10665i);
        int i = 6;
        if (!(m17282f == 5 || m17282f == 6 || m17282f == 18 || m17282f == 17 || m17282f == 7 || m17282f == 8 || m17282f == 14)) {
            return null;
        }
        if (m17282f == 18 && !c1717o.m20082e(18)) {
            m17282f = 6;
        }
        if (!c1717o.m20082e(m17282f)) {
            return null;
        }
        if (m17282f != 18) {
            i = c2521v0.f10681y;
            if (i > c1717o.m20083d()) {
                return null;
            }
        } else if (C2476p0.f10472a >= 29 && (i = m19980P(18, c2521v0.f10682z)) == 0) {
            C2485u.m17296h("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
            return null;
        }
        int m19983M = m19983M(i);
        if (m19983M != 0) {
            return Pair.create(Integer.valueOf(m17282f), Integer.valueOf(m19983M));
        }
        return null;
    }

    /* renamed from: O */
    private static int m19981O(int i, ByteBuffer byteBuffer) {
        switch (i) {
            case 5:
            case 6:
            case 18:
                return C1708l.m20100d(byteBuffer);
            case 7:
            case 8:
                return C1682a0.m20184e(byteBuffer);
            case 9:
                int m20159m = C1690d0.m20159m(C2476p0.m17443G(byteBuffer, byteBuffer.position()));
                if (m20159m == -1) {
                    throw new IllegalArgumentException();
                }
                return m20159m;
            case 10:
                return 1024;
            case 11:
            case 12:
                return IjkMediaMeta.FF_PROFILE_H264_INTRA;
            case 13:
            default:
                StringBuilder sb = new StringBuilder(38);
                sb.append("Unexpected audio encoding: ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
            case 14:
                int m20103a = C1708l.m20103a(byteBuffer);
                if (m20103a != -1) {
                    return C1708l.m20096h(byteBuffer, m20103a) * 16;
                }
                return 0;
            case 15:
                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            case 16:
                return 1024;
            case 17:
                return C1711m.m20092c(byteBuffer);
        }
    }

    /* renamed from: P */
    private static int m19980P(int i, int i2) {
        AudioAttributes build = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i3 = 8; i3 > 0; i3--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(C2476p0.m17445F(i3)).build(), build)) {
                return i3;
            }
        }
        return 0;
    }

    /* renamed from: Q */
    public static int m19979Q(int i) {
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
                return 100000;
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
                return WebIndicator.MAX_UNIFORM_SPEED_DURATION;
            case 16:
                return 256000;
            case 17:
                return 336000;
        }
    }

    /* renamed from: R */
    private C1743f m19978R() {
        C1743f c1743f = this.f7640v;
        return c1743f != null ? c1743f : !this.f7629k.isEmpty() ? this.f7629k.getLast() : this.f7641w;
    }

    /* renamed from: T */
    public long m19976T() {
        C1740c c1740c = this.f7637s;
        return c1740c.f7649c == 0 ? this.f7593A / c1740c.f7648b : this.f7594B;
    }

    /* renamed from: U */
    public long m19975U() {
        C1740c c1740c = this.f7637s;
        return c1740c.f7649c == 0 ? this.f7595C / c1740c.f7650d : this.f7596D;
    }

    /* renamed from: V */
    private void m19974V() {
        this.f7627i.block();
        AudioTrack m19988H = m19988H();
        this.f7638t = m19988H;
        if (m19970Z(m19988H)) {
            m19958f0(this.f7638t);
            AudioTrack audioTrack = this.f7638t;
            C2521v0 c2521v0 = this.f7637s.f7647a;
            audioTrack.setOffloadDelayPadding(c2521v0.f10652B, c2521v0.f10653C);
        }
        this.f7614V = this.f7638t.getAudioSessionId();
        C1732v c1732v = this.f7628j;
        AudioTrack audioTrack2 = this.f7638t;
        C1740c c1740c = this.f7637s;
        c1732v.m20011t(audioTrack2, c1740c.f7649c == 2, c1740c.f7653g, c1740c.f7650d, c1740c.f7654h);
        m19950j0();
        int i = this.f7615W.f7581a;
        if (i != 0) {
            this.f7638t.attachAuxEffect(i);
            this.f7638t.setAuxEffectSendLevel(this.f7615W.f7582b);
        }
        this.f7599G = true;
    }

    /* renamed from: W */
    private static boolean m19973W(int i) {
        return (C2476p0.f10472a >= 24 && i == -6) || i == -32;
    }

    /* renamed from: X */
    private boolean m19972X() {
        return this.f7638t != null;
    }

    /* renamed from: Y */
    private static boolean m19971Y() {
        return C2476p0.f10472a >= 30 && C2476p0.f10475d.startsWith("Pixel");
    }

    /* renamed from: Z */
    private static boolean m19970Z(AudioTrack audioTrack) {
        return C2476p0.f10472a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* renamed from: a0 */
    private static boolean m19968a0(C2521v0 c2521v0, C1714n c1714n) {
        int m17282f;
        int m17445F;
        if (C2476p0.f10472a >= 29 && (m17282f = C2488x.m17282f((String) C2445f.m17560e(c2521v0.f10668l), c2521v0.f10665i)) != 0 && (m17445F = C2476p0.m17445F(c2521v0.f10681y)) != 0 && AudioManager.isOffloadedPlaybackSupported(m19985K(c2521v0.f10682z, m17445F, m17282f), c1714n.m20088a())) {
            return (c2521v0.f10652B == 0 && c2521v0.f10653C == 0) || m19971Y();
        }
        return false;
    }

    /* renamed from: b0 */
    private static boolean m19966b0(C2521v0 c2521v0, C1717o c1717o) {
        return m19982N(c2521v0, c1717o) != null;
    }

    /* renamed from: c0 */
    private void m19964c0() {
        if (!this.f7637s.m19911o()) {
            return;
        }
        this.f7618Z = true;
    }

    /* renamed from: d0 */
    private void m19962d0() {
        if (!this.f7611S) {
            this.f7611S = true;
            this.f7628j.m20023h(m19975U());
            this.f7638t.stop();
            this.f7644z = 0;
        }
    }

    /* renamed from: e0 */
    private void m19960e0(long j) {
        ByteBuffer byteBuffer;
        int length = this.f7602J.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f7603K[i - 1];
            } else {
                byteBuffer = this.f7604L;
                if (byteBuffer == null) {
                    byteBuffer = AbstractC1719q.f7523a;
                }
            }
            if (i == length) {
                m19938p0(byteBuffer, j);
            } else {
                AbstractC1719q abstractC1719q = this.f7602J[i];
                if (i > this.f7609Q) {
                    abstractC1719q.mo20000c(byteBuffer);
                }
                ByteBuffer mo20008a = abstractC1719q.mo20008a();
                this.f7603K[i] = mo20008a;
                if (mo20008a.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            }
            i--;
        }
    }

    /* renamed from: f0 */
    private void m19958f0(AudioTrack audioTrack) {
        if (this.f7632n == null) {
            this.f7632n = new C1746i();
        }
        this.f7632n.m19898a(audioTrack);
    }

    /* renamed from: g0 */
    private void m19956g0() {
        this.f7593A = 0L;
        this.f7594B = 0L;
        this.f7595C = 0L;
        this.f7596D = 0L;
        this.f7619a0 = false;
        this.f7597E = 0;
        this.f7641w = new C1743f(m19984L(), m19977S(), 0L, 0L, null);
        this.f7600H = 0L;
        this.f7640v = null;
        this.f7629k.clear();
        this.f7604L = null;
        this.f7605M = 0;
        this.f7606N = null;
        this.f7611S = false;
        this.f7610R = false;
        this.f7609Q = -1;
        this.f7643y = null;
        this.f7644z = 0;
        this.f7624f.m20114n();
        m19986J();
    }

    /* renamed from: h0 */
    private void m19954h0(C2066j1 c2066j1, boolean z) {
        C1743f m19978R = m19978R();
        if (!c2066j1.equals(m19978R.f7659a) || z != m19978R.f7660b) {
            C1743f c1743f = new C1743f(c2066j1, z, -9223372036854775807L, -9223372036854775807L, null);
            if (m19972X()) {
                this.f7640v = c1743f;
            } else {
                this.f7641w = c1743f;
            }
        }
    }

    /* renamed from: i0 */
    private void m19952i0(C2066j1 c2066j1) {
        if (m19972X()) {
            try {
                this.f7638t.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(c2066j1.f9037b).setPitch(c2066j1.f9038c).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                C2485u.m17295i("DefaultAudioSink", "Failed to set playback params", e);
            }
            c2066j1 = new C2066j1(this.f7638t.getPlaybackParams().getSpeed(), this.f7638t.getPlaybackParams().getPitch());
            this.f7628j.m20010u(c2066j1.f9037b);
        }
        this.f7642x = c2066j1;
    }

    /* renamed from: j0 */
    private void m19950j0() {
        if (!m19972X()) {
            return;
        }
        if (C2476p0.f10472a >= 21) {
            m19948k0(this.f7638t, this.f7601I);
        } else {
            m19946l0(this.f7638t, this.f7601I);
        }
    }

    /* renamed from: k0 */
    private static void m19948k0(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    /* renamed from: l0 */
    private static void m19946l0(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* renamed from: m0 */
    private void m19944m0() {
        AbstractC1719q[] abstractC1719qArr = this.f7637s.f7655i;
        ArrayList arrayList = new ArrayList();
        for (AbstractC1719q abstractC1719q : abstractC1719qArr) {
            if (abstractC1719q.mo20004f()) {
                arrayList.add(abstractC1719q);
            } else {
                abstractC1719q.flush();
            }
        }
        int size = arrayList.size();
        this.f7602J = (AbstractC1719q[]) arrayList.toArray(new AbstractC1719q[size]);
        this.f7603K = new ByteBuffer[size];
        m19986J();
    }

    /* renamed from: n0 */
    private boolean m19942n0() {
        return !this.f7616X && "audio/raw".equals(this.f7637s.f7647a.f10668l) && !m19940o0(this.f7637s.f7647a.f10651A);
    }

    /* renamed from: o0 */
    private boolean m19940o0(int i) {
        return this.f7622d && C2476p0.m17374o0(i);
    }

    /* renamed from: p0 */
    private void m19938p0(ByteBuffer byteBuffer, long j) {
        int m19936q0;
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.f7606N;
        boolean z = true;
        if (byteBuffer2 != null) {
            C2445f.m17564a(byteBuffer2 == byteBuffer);
        } else {
            this.f7606N = byteBuffer;
            if (C2476p0.f10472a < 21) {
                int remaining = byteBuffer.remaining();
                byte[] bArr = this.f7607O;
                if (bArr == null || bArr.length < remaining) {
                    this.f7607O = new byte[remaining];
                }
                int position = byteBuffer.position();
                byteBuffer.get(this.f7607O, 0, remaining);
                byteBuffer.position(position);
                this.f7608P = 0;
            }
        }
        int remaining2 = byteBuffer.remaining();
        if (C2476p0.f10472a < 21) {
            int m20028c = this.f7628j.m20028c(this.f7595C);
            if (m20028c > 0) {
                m19936q0 = this.f7638t.write(this.f7607O, this.f7608P, Math.min(remaining2, m20028c));
                if (m19936q0 > 0) {
                    this.f7608P += m19936q0;
                    byteBuffer.position(byteBuffer.position() + m19936q0);
                }
            } else {
                m19936q0 = 0;
            }
        } else if (this.f7616X) {
            C2445f.m17559f(j != -9223372036854775807L);
            m19936q0 = m19934r0(this.f7638t, byteBuffer, remaining2, j);
        } else {
            m19936q0 = m19936q0(this.f7638t, byteBuffer, remaining2);
        }
        this.f7617Y = SystemClock.elapsedRealtime();
        if (m19936q0 < 0) {
            boolean m19973W = m19973W(m19936q0);
            if (m19973W) {
                m19964c0();
            }
            AbstractC1725t.C1729d c1729d = new AbstractC1725t.C1729d(m19936q0, this.f7637s.f7647a, m19973W);
            AbstractC1725t.AbstractC1728c abstractC1728c = this.f7635q;
            if (abstractC1728c != null) {
                abstractC1728c.onAudioSinkError(c1729d);
            }
            if (c1729d.f7536b) {
                throw c1729d;
            }
            this.f7634p.m19904b(c1729d);
            return;
        }
        this.f7634p.m19905a();
        if (m19970Z(this.f7638t)) {
            long j2 = this.f7596D;
            if (j2 > 0) {
                this.f7619a0 = false;
            }
            if (this.f7612T && this.f7635q != null && m19936q0 < remaining2 && !this.f7619a0) {
                this.f7635q.mo20044c(this.f7628j.m20026e(j2));
            }
        }
        int i = this.f7637s.f7649c;
        if (i == 0) {
            this.f7595C += m19936q0;
        }
        if (m19936q0 != remaining2) {
            return;
        }
        if (i != 0) {
            if (byteBuffer != this.f7604L) {
                z = false;
            }
            C2445f.m17559f(z);
            this.f7596D += this.f7597E * this.f7605M;
        }
        this.f7606N = null;
    }

    /* renamed from: q0 */
    private static int m19936q0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    /* renamed from: r0 */
    private int m19934r0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (C2476p0.f10472a >= 26) {
            return audioTrack.write(byteBuffer, i, 1, j * 1000);
        }
        if (this.f7643y == null) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            this.f7643y = allocate;
            allocate.order(ByteOrder.BIG_ENDIAN);
            this.f7643y.putInt(1431633921);
        }
        if (this.f7644z == 0) {
            this.f7643y.putInt(4, i);
            this.f7643y.putLong(8, j * 1000);
            this.f7643y.position(0);
            this.f7644z = i;
        }
        int remaining = this.f7643y.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.f7643y, remaining, 1);
            if (write < 0) {
                this.f7644z = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int m19936q0 = m19936q0(audioTrack, byteBuffer, i);
        if (m19936q0 < 0) {
            this.f7644z = 0;
            return m19936q0;
        }
        this.f7644z -= m19936q0;
        return m19936q0;
    }

    /* renamed from: S */
    public boolean m19977S() {
        return m19978R().f7660b;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: a */
    public boolean mo19969a(C2521v0 c2521v0) {
        return mo19937q(c2521v0) != 0;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: b */
    public boolean mo19967b() {
        return !m19972X() || (this.f7610R && !mo19959f());
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: c */
    public C2066j1 mo19965c() {
        return this.f7630l ? this.f7642x : m19984L();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: d */
    public void mo19963d(C2066j1 c2066j1) {
        C2066j1 c2066j12 = new C2066j1(C2476p0.m17373p(c2066j1.f9037b, 0.1f, 8.0f), C2476p0.m17373p(c2066j1.f9038c, 0.1f, 8.0f));
        if (!this.f7630l || C2476p0.f10472a < 23) {
            m19954h0(c2066j12, m19977S());
        } else {
            m19952i0(c2066j12);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: e */
    public void mo19961e() {
        if (this.f7610R || !m19972X() || !m19987I()) {
            return;
        }
        m19962d0();
        this.f7610R = true;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: f */
    public boolean mo19959f() {
        return m19972X() && this.f7628j.m20022i(m19975U());
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    public void flush() {
        if (m19972X()) {
            m19956g0();
            if (this.f7628j.m20021j()) {
                this.f7638t.pause();
            }
            if (m19970Z(this.f7638t)) {
                ((C1746i) C2445f.m17560e(this.f7632n)).m19897b(this.f7638t);
            }
            AudioTrack audioTrack = this.f7638t;
            this.f7638t = null;
            if (C2476p0.f10472a < 21 && !this.f7613U) {
                this.f7614V = 0;
            }
            C1740c c1740c = this.f7636r;
            if (c1740c != null) {
                this.f7637s = c1740c;
                this.f7636r = null;
            }
            this.f7628j.m20013r();
            this.f7627i.close();
            new C1738a("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.f7634p.m19905a();
        this.f7633o.m19905a();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: g */
    public void mo19957g(int i) {
        if (this.f7614V != i) {
            this.f7614V = i;
            this.f7613U = i != 0;
            flush();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: h */
    public long mo19955h(boolean z) {
        if (!m19972X() || this.f7599G) {
            return Long.MIN_VALUE;
        }
        return m19989G(m19990F(Math.min(this.f7628j.m20027d(z), this.f7637s.m19917i(m19975U()))));
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: i */
    public void mo19953i() {
        if (this.f7616X) {
            this.f7616X = false;
            flush();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: j */
    public void mo19951j(C1714n c1714n) {
        if (this.f7639u.equals(c1714n)) {
            return;
        }
        this.f7639u = c1714n;
        if (this.f7616X) {
            return;
        }
        flush();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: k */
    public void mo19949k() {
        this.f7598F = true;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: l */
    public void mo19947l(float f) {
        if (this.f7601I != f) {
            this.f7601I = f;
            m19950j0();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: m */
    public void mo19945m() {
        C2445f.m17559f(C2476p0.f10472a >= 21);
        C2445f.m17559f(this.f7613U);
        if (!this.f7616X) {
            this.f7616X = true;
            flush();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: n */
    public void mo19943n() {
        this.f7612T = true;
        if (m19972X()) {
            this.f7628j.m20009v();
            this.f7638t.play();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: o */
    public boolean mo19941o(ByteBuffer byteBuffer, long j, int i) {
        ByteBuffer byteBuffer2 = this.f7604L;
        C2445f.m17564a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f7636r != null) {
            if (!m19987I()) {
                return false;
            }
            if (!this.f7636r.m19924b(this.f7637s)) {
                m19962d0();
                if (mo19959f()) {
                    return false;
                }
                flush();
            } else {
                this.f7637s = this.f7636r;
                this.f7636r = null;
                if (m19970Z(this.f7638t)) {
                    this.f7638t.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f7638t;
                    C2521v0 c2521v0 = this.f7637s.f7647a;
                    audioTrack.setOffloadDelayPadding(c2521v0.f10652B, c2521v0.f10653C);
                    this.f7619a0 = true;
                }
            }
            m19991E(j);
        }
        if (!m19972X()) {
            try {
                m19974V();
            } catch (AbstractC1725t.C1727b e) {
                if (e.f7533b) {
                    throw e;
                }
                this.f7633o.m19904b(e);
                return false;
            }
        }
        this.f7633o.m19905a();
        if (this.f7599G) {
            this.f7600H = Math.max(0L, j);
            this.f7598F = false;
            this.f7599G = false;
            if (this.f7630l && C2476p0.f10472a >= 23) {
                m19952i0(this.f7642x);
            }
            m19991E(j);
            if (this.f7612T) {
                mo19943n();
            }
        }
        if (!this.f7628j.m20019l(m19975U())) {
            return false;
        }
        if (this.f7604L == null) {
            C2445f.m17564a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            C1740c c1740c = this.f7637s;
            if (c1740c.f7649c != 0 && this.f7597E == 0) {
                int m19981O = m19981O(c1740c.f7653g, byteBuffer);
                this.f7597E = m19981O;
                if (m19981O == 0) {
                    return true;
                }
            }
            if (this.f7640v != null) {
                if (!m19987I()) {
                    return false;
                }
                m19991E(j);
                this.f7640v = null;
            }
            long m19912n = this.f7600H + this.f7637s.m19912n(m19976T() - this.f7624f.m20115m());
            if (!this.f7598F && Math.abs(m19912n - j) > 200000) {
                StringBuilder sb = new StringBuilder(80);
                sb.append("Discontinuity detected [expected ");
                sb.append(m19912n);
                sb.append(", got ");
                sb.append(j);
                sb.append("]");
                C2485u.m17301c("DefaultAudioSink", sb.toString());
                this.f7598F = true;
            }
            if (this.f7598F) {
                if (!m19987I()) {
                    return false;
                }
                long j2 = j - m19912n;
                this.f7600H += j2;
                this.f7598F = false;
                m19991E(j);
                AbstractC1725t.AbstractC1728c abstractC1728c = this.f7635q;
                if (abstractC1728c != null && j2 != 0) {
                    abstractC1728c.mo20043d();
                }
            }
            if (this.f7637s.f7649c == 0) {
                this.f7593A += byteBuffer.remaining();
            } else {
                this.f7594B += this.f7597E * i;
            }
            this.f7604L = byteBuffer;
            this.f7605M = i;
        }
        m19960e0(j);
        if (!this.f7604L.hasRemaining()) {
            this.f7604L = null;
            this.f7605M = 0;
            return true;
        } else if (!this.f7628j.m20020k(m19975U())) {
            return false;
        } else {
            C2485u.m17296h("DefaultAudioSink", "Resetting stalled audio track");
            flush();
            return true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: p */
    public void mo19939p(AbstractC1725t.AbstractC1728c abstractC1728c) {
        this.f7635q = abstractC1728c;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    public void pause() {
        this.f7612T = false;
        if (!m19972X() || !this.f7628j.m20014q()) {
            return;
        }
        this.f7638t.pause();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: q */
    public int mo19937q(C2521v0 c2521v0) {
        if (!"audio/raw".equals(c2521v0.f10668l)) {
            return ((!this.f7631m || this.f7618Z || !m19968a0(c2521v0, this.f7639u)) && !m19966b0(c2521v0, this.f7620b)) ? 0 : 2;
        }
        boolean m17372p0 = C2476p0.m17372p0(c2521v0.f10651A);
        int i = c2521v0.f10651A;
        if (m17372p0) {
            return (i == 2 || (this.f7622d && i == 4)) ? 2 : 1;
        }
        StringBuilder sb = new StringBuilder(33);
        sb.append("Invalid PCM encoding: ");
        sb.append(i);
        C2485u.m17296h("DefaultAudioSink", sb.toString());
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: r */
    public void mo19935r(C2521v0 c2521v0, int i, int[] iArr) {
        AbstractC1719q[] abstractC1719qArr;
        int intValue;
        int i2;
        int i3;
        int intValue2;
        int i4;
        int i5;
        int[] iArr2;
        if ("audio/raw".equals(c2521v0.f10668l)) {
            C2445f.m17564a(C2476p0.m17372p0(c2521v0.f10651A));
            i2 = C2476p0.m17402a0(c2521v0.f10651A, c2521v0.f10681y);
            AbstractC1719q[] abstractC1719qArr2 = m19940o0(c2521v0.f10651A) ? this.f7626h : this.f7625g;
            this.f7624f.m20113o(c2521v0.f10652B, c2521v0.f10653C);
            if (C2476p0.f10472a < 21 && c2521v0.f10681y == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i6 = 0; i6 < 6; i6++) {
                    iArr2[i6] = i6;
                }
            } else {
                iArr2 = iArr;
            }
            this.f7623e.m19996m(iArr2);
            AbstractC1719q.C1720a c1720a = new AbstractC1719q.C1720a(c2521v0.f10682z, c2521v0.f10681y, c2521v0.f10651A);
            for (AbstractC1719q abstractC1719q : abstractC1719qArr2) {
                try {
                    AbstractC1719q.C1720a mo20006d = abstractC1719q.mo20006d(c1720a);
                    if (abstractC1719q.mo20004f()) {
                        c1720a = mo20006d;
                    }
                } catch (AbstractC1719q.C1721b e) {
                    throw new AbstractC1725t.C1726a(e, c2521v0);
                }
            }
            int i7 = c1720a.f7527d;
            i4 = c1720a.f7525b;
            intValue2 = C2476p0.m17445F(c1720a.f7526c);
            abstractC1719qArr = abstractC1719qArr2;
            intValue = i7;
            i3 = C2476p0.m17402a0(i7, c1720a.f7526c);
            i5 = 0;
        } else {
            AbstractC1719q[] abstractC1719qArr3 = new AbstractC1719q[0];
            int i8 = c2521v0.f10682z;
            if (!this.f7631m || !m19968a0(c2521v0, this.f7639u)) {
                Pair<Integer, Integer> m19982N = m19982N(c2521v0, this.f7620b);
                if (m19982N == null) {
                    String valueOf = String.valueOf(c2521v0);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 37);
                    sb.append("Unable to configure passthrough for: ");
                    sb.append(valueOf);
                    throw new AbstractC1725t.C1726a(sb.toString(), c2521v0);
                }
                abstractC1719qArr = abstractC1719qArr3;
                intValue = ((Integer) m19982N.first).intValue();
                i2 = -1;
                i3 = -1;
                intValue2 = ((Integer) m19982N.second).intValue();
                i4 = i8;
                i5 = 2;
            } else {
                abstractC1719qArr = abstractC1719qArr3;
                intValue = C2488x.m17282f((String) C2445f.m17560e(c2521v0.f10668l), c2521v0.f10665i);
                intValue2 = C2476p0.m17445F(c2521v0.f10681y);
                i2 = -1;
                i3 = -1;
                i4 = i8;
                i5 = 1;
            }
        }
        if (intValue == 0) {
            String valueOf2 = String.valueOf(c2521v0);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 48);
            sb2.append("Invalid output encoding (mode=");
            sb2.append(i5);
            sb2.append(") for: ");
            sb2.append(valueOf2);
            throw new AbstractC1725t.C1726a(sb2.toString(), c2521v0);
        } else if (intValue2 == 0) {
            String valueOf3 = String.valueOf(c2521v0);
            StringBuilder sb3 = new StringBuilder(valueOf3.length() + 54);
            sb3.append("Invalid output channel config (mode=");
            sb3.append(i5);
            sb3.append(") for: ");
            sb3.append(valueOf3);
            throw new AbstractC1725t.C1726a(sb3.toString(), c2521v0);
        } else {
            this.f7618Z = false;
            C1740c c1740c = new C1740c(c2521v0, i2, i5, i3, i4, intValue2, intValue, i, this.f7630l, abstractC1719qArr);
            if (m19972X()) {
                this.f7636r = c1740c;
            } else {
                this.f7637s = c1740c;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    public void reset() {
        flush();
        for (AbstractC1719q abstractC1719q : this.f7625g) {
            abstractC1719q.reset();
        }
        for (AbstractC1719q abstractC1719q2 : this.f7626h) {
            abstractC1719q2.reset();
        }
        this.f7612T = false;
        this.f7618Z = false;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: s */
    public void mo19933s() {
        if (C2476p0.f10472a < 25) {
            flush();
            return;
        }
        this.f7634p.m19905a();
        this.f7633o.m19905a();
        if (!m19972X()) {
            return;
        }
        m19956g0();
        if (this.f7628j.m20021j()) {
            this.f7638t.pause();
        }
        this.f7638t.flush();
        this.f7628j.m20013r();
        C1732v c1732v = this.f7628j;
        AudioTrack audioTrack = this.f7638t;
        C1740c c1740c = this.f7637s;
        c1732v.m20011t(audioTrack, c1740c.f7649c == 2, c1740c.f7653g, c1740c.f7650d, c1740c.f7654h);
        this.f7599G = true;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: t */
    public void mo19932t(boolean z) {
        m19954h0(m19984L(), z);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t
    /* renamed from: u */
    public void mo19931u(C1734w c1734w) {
        if (this.f7615W.equals(c1734w)) {
            return;
        }
        int i = c1734w.f7581a;
        float f = c1734w.f7582b;
        AudioTrack audioTrack = this.f7638t;
        if (audioTrack != null) {
            if (this.f7615W.f7581a != i) {
                audioTrack.attachAuxEffect(i);
            }
            if (i != 0) {
                this.f7638t.setAuxEffectSendLevel(f);
            }
        }
        this.f7615W = c1734w;
    }
}
