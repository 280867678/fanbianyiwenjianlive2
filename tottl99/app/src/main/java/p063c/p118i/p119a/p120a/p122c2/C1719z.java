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
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1701q;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1707t;
import p063c.p118i.p119a.p120a.p122c2.C1714v;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.c2.z */
/* loaded from: classes.dex */
public final class C1719z implements AbstractC1707t {

    /* renamed from: a */
    public static boolean f7586a = false;

    /* renamed from: A */
    private long f7587A;

    /* renamed from: B */
    private long f7588B;

    /* renamed from: C */
    private long f7589C;

    /* renamed from: D */
    private long f7590D;

    /* renamed from: E */
    private int f7591E;

    /* renamed from: F */
    private boolean f7592F;

    /* renamed from: G */
    private boolean f7593G;

    /* renamed from: H */
    private long f7594H;

    /* renamed from: I */
    private float f7595I;

    /* renamed from: J */
    private AbstractC1701q[] f7596J;

    /* renamed from: K */
    private ByteBuffer[] f7597K;

    /* renamed from: L */
    private ByteBuffer f7598L;

    /* renamed from: M */
    private int f7599M;

    /* renamed from: N */
    private ByteBuffer f7600N;

    /* renamed from: O */
    private byte[] f7601O;

    /* renamed from: P */
    private int f7602P;

    /* renamed from: Q */
    private int f7603Q;

    /* renamed from: R */
    private boolean f7604R;

    /* renamed from: S */
    private boolean f7605S;

    /* renamed from: T */
    private boolean f7606T;

    /* renamed from: U */
    private boolean f7607U;

    /* renamed from: V */
    private int f7608V;

    /* renamed from: W */
    private C1716w f7609W;

    /* renamed from: X */
    private boolean f7610X;

    /* renamed from: Y */
    private long f7611Y;

    /* renamed from: Z */
    private boolean f7612Z;

    /* renamed from: a0 */
    private boolean f7613a0;

    /* renamed from: b */
    private final C1699o f7614b;

    /* renamed from: c */
    private final AbstractC1721b f7615c;

    /* renamed from: d */
    private final boolean f7616d;

    /* renamed from: e */
    private final C1718y f7617e;

    /* renamed from: f */
    private final C1685j0 f7618f;

    /* renamed from: g */
    private final AbstractC1701q[] f7619g;

    /* renamed from: h */
    private final AbstractC1701q[] f7620h;

    /* renamed from: i */
    private final ConditionVariable f7621i;

    /* renamed from: j */
    private final C1714v f7622j;

    /* renamed from: k */
    private final ArrayDeque<C1725f> f7623k;

    /* renamed from: l */
    private final boolean f7624l;

    /* renamed from: m */
    private final boolean f7625m;

    /* renamed from: n */
    private C1728i f7626n;

    /* renamed from: o */
    private final C1726g<AbstractC1707t.C1709b> f7627o;

    /* renamed from: p */
    private final C1726g<AbstractC1707t.C1711d> f7628p;

    /* renamed from: q */
    private AbstractC1707t.AbstractC1710c f7629q;

    /* renamed from: r */
    private C1722c f7630r;

    /* renamed from: s */
    private C1722c f7631s;

    /* renamed from: t */
    private AudioTrack f7632t;

    /* renamed from: u */
    private C1696n f7633u;

    /* renamed from: v */
    private C1725f f7634v;

    /* renamed from: w */
    private C1725f f7635w;

    /* renamed from: x */
    private C2048j1 f7636x;

    /* renamed from: y */
    private ByteBuffer f7637y;

    /* renamed from: z */
    private int f7638z;

    /* renamed from: c.i.a.a.c2.z$a */
    /* loaded from: classes.dex */
    public class C1720a extends Thread {

        /* renamed from: a */
        final /* synthetic */ AudioTrack f7639a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1720a(String str, AudioTrack audioTrack) {
            super(str);
            C1719z.this = r1;
            this.f7639a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f7639a.flush();
                this.f7639a.release();
            } finally {
                C1719z.this.f7621i.open();
            }
        }
    }

    /* renamed from: c.i.a.a.c2.z$b */
    /* loaded from: classes.dex */
    public interface AbstractC1721b {
        /* renamed from: a */
        C2048j1 mo7315a(C2048j1 c2048j1);

        /* renamed from: b */
        long mo7316b(long j);

        /* renamed from: c */
        long mo7317c();

        /* renamed from: d */
        boolean mo7318d(boolean z);

        /* renamed from: e */
        AbstractC1701q[] mo7319e();
    }

    /* renamed from: c.i.a.a.c2.z$c */
    /* loaded from: classes.dex */
    public static final class C1722c {

        /* renamed from: a */
        public final C2503v0 f7641a;

        /* renamed from: b */
        public final int f7642b;

        /* renamed from: c */
        public final int f7643c;

        /* renamed from: d */
        public final int f7644d;

        /* renamed from: e */
        public final int f7645e;

        /* renamed from: f */
        public final int f7646f;

        /* renamed from: g */
        public final int f7647g;

        /* renamed from: h */
        public final int f7648h;

        /* renamed from: i */
        public final AbstractC1701q[] f7649i;

        public C1722c(C2503v0 c2503v0, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, AbstractC1701q[] abstractC1701qArr) {
            this.f7641a = c2503v0;
            this.f7642b = i;
            this.f7643c = i2;
            this.f7644d = i3;
            this.f7645e = i4;
            this.f7646f = i5;
            this.f7647g = i6;
            this.f7649i = abstractC1701qArr;
            this.f7648h = m8349c(i7, z);
        }

        /* renamed from: c */
        private int m8349c(int i, boolean z) {
            long j;
            if (i != 0) {
                return i;
            }
            int i2 = this.f7643c;
            if (i2 == 0) {
                return m8357m(z ? 8.0f : 1.0f);
            }
            if (i2 == 1) {
                j = 50000000;
            } else if (i2 != 2) {
                throw new IllegalStateException();
            } else {
                j = 250000;
            }
            return m8356l(j);
        }

        /* renamed from: d */
        private AudioTrack m8350d(boolean z, C1696n c1696n, int i) {
            int i2 = C2458p0.f10466a;
            return i2 >= 29 ? m8352f(z, c1696n, i) : i2 >= 21 ? m8351e(z, c1696n, i) : m8353g(c1696n, i);
        }

        /* renamed from: e */
        private AudioTrack m8351e(boolean z, C1696n c1696n, int i) {
            return new AudioTrack(m8354j(c1696n, z), C1719z.m8284K(this.f7645e, this.f7646f, this.f7647g), this.f7648h, 1, i);
        }

        /* renamed from: f */
        private AudioTrack m8352f(boolean z, C1696n c1696n, int i) {
            AudioFormat m8284K = C1719z.m8284K(this.f7645e, this.f7646f, this.f7647g);
            AudioAttributes m8354j = m8354j(c1696n, z);
            boolean z2 = true;
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(m8354j).setAudioFormat(m8284K).setTransferMode(1).setBufferSizeInBytes(this.f7648h).setSessionId(i);
            if (this.f7643c != 1) {
                z2 = false;
            }
            return sessionId.setOffloadedPlayback(z2).build();
        }

        /* renamed from: g */
        private AudioTrack m8353g(C1696n c1696n, int i) {
            int m11951c0 = C2458p0.m11951c0(c1696n.f7506d);
            int i2 = this.f7645e;
            int i3 = this.f7646f;
            int i4 = this.f7647g;
            int i5 = this.f7648h;
            return i == 0 ? new AudioTrack(m11951c0, i2, i3, i4, i5, 1) : new AudioTrack(m11951c0, i2, i3, i4, i5, 1, i);
        }

        /* renamed from: j */
        private static AudioAttributes m8354j(C1696n c1696n, boolean z) {
            return z ? m8355k() : c1696n.mo7226a();
        }

        /* renamed from: k */
        private static AudioAttributes m8355k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* renamed from: l */
        private int m8356l(long j) {
            int m8290Q = C1719z.m8290Q(this.f7647g);
            if (this.f7647g == 5) {
                m8290Q *= 2;
            }
            return (int) ((j * m8290Q) / 1000000);
        }

        /* renamed from: m */
        private int m8357m(float f) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f7645e, this.f7646f, this.f7647g);
            C2427f.m11767f(minBufferSize != -2);
            int m11978q = C2458p0.m11978q(minBufferSize * 4, ((int) mo7322h(250000L)) * this.f7644d, Math.max(minBufferSize, ((int) mo7322h(750000L)) * this.f7644d));
            return f != 1.0f ? Math.round(m11978q * f) : m11978q;
        }

        /* renamed from: a */
        public AudioTrack mo7320a(boolean z, C1696n c1696n, int i) {
            try {
                AudioTrack m8350d = m8350d(z, c1696n, i);
                int state = m8350d.getState();
                if (state == 1) {
                    return m8350d;
                }
                try {
                    m8350d.release();
                } catch (Exception unused) {
                }
                throw new AbstractC1707t.C1709b(state, this.f7645e, this.f7646f, this.f7648h, this.f7641a, mo7325o(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                throw new AbstractC1707t.C1709b(0, this.f7645e, this.f7646f, this.f7648h, this.f7641a, mo7325o(), e);
            }
        }

        /* renamed from: b */
        public boolean mo7321b(C1722c c1722c) {
            return c1722c.f7643c == this.f7643c && c1722c.f7647g == this.f7647g && c1722c.f7645e == this.f7645e && c1722c.f7646f == this.f7646f && c1722c.f7644d == this.f7644d;
        }

        /* renamed from: h */
        public long mo7322h(long j) {
            return (j * this.f7645e) / 1000000;
        }

        /* renamed from: i */
        public long mo7323i(long j) {
            return (j * 1000000) / this.f7645e;
        }

        /* renamed from: n */
        public long mo7324n(long j) {
            return (j * 1000000) / this.f7641a.f10676z;
        }

        /* renamed from: o */
        public boolean mo7325o() {
            return this.f7643c == 1;
        }
    }

    /* renamed from: c.i.a.a.c2.z$d */
    /* loaded from: classes.dex */
    public static class C1723d implements AbstractC1721b {

        /* renamed from: a */
        private final AbstractC1701q[] f7650a;

        /* renamed from: b */
        private final C1679g0 f7651b;

        /* renamed from: c */
        private final C1683i0 f7652c;

        public C1723d(AbstractC1701q... abstractC1701qArr) {
            this(abstractC1701qArr, new C1679g0(), new C1683i0());
        }

        public C1723d(AbstractC1701q[] abstractC1701qArr, C1679g0 c1679g0, C1683i0 c1683i0) {
            AbstractC1701q[] abstractC1701qArr2 = new AbstractC1701q[abstractC1701qArr.length + 2];
            this.f7650a = abstractC1701qArr2;
            System.arraycopy(abstractC1701qArr, 0, abstractC1701qArr2, 0, abstractC1701qArr.length);
            this.f7651b = c1679g0;
            this.f7652c = c1683i0;
            abstractC1701qArr2[abstractC1701qArr.length] = c1679g0;
            abstractC1701qArr2[abstractC1701qArr.length + 1] = c1683i0;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1719z.AbstractC1721b
        /* renamed from: a */
        public C2048j1 mo7315a(C2048j1 c2048j1) {
            this.f7652c.mo7220i(c2048j1.f9031b);
            this.f7652c.mo7219h(c2048j1.f9032c);
            return c2048j1;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1719z.AbstractC1721b
        /* renamed from: b */
        public long mo7316b(long j) {
            return this.f7652c.mo7218g(j);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1719z.AbstractC1721b
        /* renamed from: c */
        public long mo7317c() {
            return this.f7651b.mo7203p();
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1719z.AbstractC1721b
        /* renamed from: d */
        public boolean mo7318d(boolean z) {
            this.f7651b.mo7204v(z);
            return z;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1719z.AbstractC1721b
        /* renamed from: e */
        public AbstractC1701q[] mo7319e() {
            return this.f7650a;
        }
    }

    /* renamed from: c.i.a.a.c2.z$e */
    /* loaded from: classes.dex */
    public static final class C1724e extends RuntimeException {
        private C1724e(String str) {
            super(str);
        }

        /* synthetic */ C1724e(String str, C1720a c1720a) {
            this(str);
        }
    }

    /* renamed from: c.i.a.a.c2.z$f */
    /* loaded from: classes.dex */
    public static final class C1725f {

        /* renamed from: a */
        public final C2048j1 f7653a;

        /* renamed from: b */
        public final boolean f7654b;

        /* renamed from: c */
        public final long f7655c;

        /* renamed from: d */
        public final long f7656d;

        private C1725f(C2048j1 c2048j1, boolean z, long j, long j2) {
            this.f7653a = c2048j1;
            this.f7654b = z;
            this.f7655c = j;
            this.f7656d = j2;
        }

        /* synthetic */ C1725f(C2048j1 c2048j1, boolean z, long j, long j2, C1720a c1720a) {
            this(c2048j1, z, j, j2);
        }
    }

    /* renamed from: c.i.a.a.c2.z$g */
    /* loaded from: classes.dex */
    public static final class C1726g<T extends Exception> {

        /* renamed from: a */
        private final long f7657a;

        /* renamed from: b */
        private T f7658b;

        /* renamed from: c */
        private long f7659c;

        public C1726g(long j) {
            this.f7657a = j;
        }

        /* renamed from: a */
        public void mo7326a() {
            this.f7658b = null;
        }

        /* renamed from: b */
        public void mo7327b(T t) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f7658b == null) {
                this.f7658b = t;
                this.f7659c = this.f7657a + elapsedRealtime;
            }
            if (elapsedRealtime >= this.f7659c) {
                T t2 = this.f7658b;
                if (t2 != t) {
                    t2.addSuppressed(t);
                }
                T t3 = this.f7658b;
                mo7326a();
                throw t3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.c2.z$h */
    /* loaded from: classes.dex */
    public final class C1727h implements C1714v.AbstractC1715a {
        private C1727h() {
            C1719z.this = r1;
        }

        /* synthetic */ C1727h(C1719z c1719z, C1720a c1720a) {
            this();
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1714v.AbstractC1715a
        /* renamed from: a */
        public void mo7303a(long j) {
            if (C1719z.this.f7629q != null) {
                C1719z.this.f7629q.mo7187a(j);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1714v.AbstractC1715a
        /* renamed from: b */
        public void mo7304b(int i, long j) {
            if (C1719z.this.f7629q != null) {
                C1719z.this.f7629q.mo7188b(i, j, SystemClock.elapsedRealtime() - C1719z.this.f7611Y);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1714v.AbstractC1715a
        /* renamed from: c */
        public void mo7305c(long j) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Ignoring impossibly large audio latency: ");
            sb.append(j);
            C2467u.m12054h("DefaultAudioSink", sb.toString());
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1714v.AbstractC1715a
        /* renamed from: d */
        public void mo7306d(long j, long j2, long j3, long j4) {
            long m8292T = C1719z.this.m8292T();
            long m8293U = C1719z.this.m8293U();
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
            sb.append(m8292T);
            sb.append(", ");
            sb.append(m8293U);
            String sb2 = sb.toString();
            if (!C1719z.f7586a) {
                C2467u.m12054h("DefaultAudioSink", sb2);
                return;
            }
            throw new C1724e(sb2, null);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.C1714v.AbstractC1715a
        /* renamed from: e */
        public void mo7307e(long j, long j2, long j3, long j4) {
            long m8292T = C1719z.this.m8292T();
            long m8293U = C1719z.this.m8293U();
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
            sb.append(m8292T);
            sb.append(", ");
            sb.append(m8293U);
            String sb2 = sb.toString();
            if (!C1719z.f7586a) {
                C2467u.m12054h("DefaultAudioSink", sb2);
                return;
            }
            throw new C1724e(sb2, null);
        }
    }

    /* renamed from: c.i.a.a.c2.z$i */
    /* loaded from: classes.dex */
    public final class C1728i {

        /* renamed from: a */
        private final Handler f7661a = new Handler();

        /* renamed from: b */
        private final AudioTrack.StreamEventCallback f7662b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c.i.a.a.c2.z$i$a */
        /* loaded from: classes.dex */
        public class C1729a extends AudioTrack.StreamEventCallback {

            /* renamed from: a */
            final /* synthetic */ C1719z f7664a;

            C1729a(C1719z c1719z) {
                C1728i.this = r1;
                this.f7664a = c1719z;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i) {
                C2427f.m11767f(audioTrack == C1719z.this.f7632t);
                if (C1719z.this.f7629q == null || !C1719z.this.f7606T) {
                    return;
                }
                C1719z.this.f7629q.mo7191e();
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                C2427f.m11767f(audioTrack == C1719z.this.f7632t);
                if (C1719z.this.f7629q == null || !C1719z.this.f7606T) {
                    return;
                }
                C1719z.this.f7629q.mo7191e();
            }
        }

        public C1728i() {
            C1719z.this = r2;
            this.f7662b = new C1729a(r2);
        }

        /* renamed from: a */
        public void mo7328a(AudioTrack audioTrack) {
            final Handler handler = this.f7661a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new Executor() { // from class: c.i.a.a.c2.j
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, this.f7662b);
        }

        /* renamed from: b */
        public void mo7329b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f7662b);
            this.f7661a.removeCallbacksAndMessages(null);
        }
    }

    public C1719z(C1699o c1699o, AbstractC1721b abstractC1721b, boolean z, boolean z2, boolean z3) {
        this.f7614b = c1699o;
        this.f7615c = (AbstractC1721b) C2427f.m11766e(abstractC1721b);
        int i = C2458p0.f10466a;
        this.f7616d = i >= 21 && z;
        this.f7624l = i >= 23 && z2;
        this.f7625m = i >= 29 && z3;
        this.f7621i = new ConditionVariable(true);
        this.f7622j = new C1714v(new C1727h(this, null));
        C1718y c1718y = new C1718y();
        this.f7617e = c1718y;
        C1685j0 c1685j0 = new C1685j0();
        this.f7618f = c1685j0;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C1677f0(), c1718y, c1685j0);
        Collections.addAll(arrayList, abstractC1721b.mo7319e());
        this.f7619g = (AbstractC1701q[]) arrayList.toArray(new AbstractC1701q[0]);
        this.f7620h = new AbstractC1701q[]{new C1666b0()};
        this.f7595I = 1.0f;
        this.f7633u = C1696n.f7503a;
        this.f7608V = 0;
        this.f7609W = new C1716w(0, 0.0f);
        C2048j1 c2048j1 = C2048j1.f9030a;
        this.f7635w = new C1725f(c2048j1, false, 0L, 0L, null);
        this.f7636x = c2048j1;
        this.f7603Q = -1;
        this.f7596J = new AbstractC1701q[0];
        this.f7597K = new ByteBuffer[0];
        this.f7623k = new ArrayDeque<>();
        this.f7627o = new C1726g<>(100L);
        this.f7628p = new C1726g<>(100L);
    }

    /* renamed from: E */
    private void m8278E(long j) {
        C2048j1 mo7315a = m8312n0() ? this.f7615c.mo7315a(m8285L()) : C2048j1.f9030a;
        boolean mo7318d = m8312n0() ? this.f7615c.mo7318d(mo7313S()) : false;
        this.f7623k.add(new C1725f(mo7315a, mo7318d, Math.max(0L, j), this.f7631s.mo7323i(m8293U()), null));
        m8311m0();
        AbstractC1707t.AbstractC1710c abstractC1710c = this.f7629q;
        if (abstractC1710c != null) {
            abstractC1710c.onSkipSilenceEnabledChanged(mo7318d);
        }
    }

    /* renamed from: F */
    private long m8279F(long j) {
        while (!this.f7623k.isEmpty() && j >= this.f7623k.getFirst().f7656d) {
            this.f7635w = this.f7623k.remove();
        }
        C1725f c1725f = this.f7635w;
        long j2 = j - c1725f.f7656d;
        if (c1725f.f7653a.equals(C2048j1.f9030a)) {
            return this.f7635w.f7655c + j2;
        }
        if (this.f7623k.isEmpty()) {
            return this.f7635w.f7655c + this.f7615c.mo7316b(j2);
        }
        C1725f first = this.f7623k.getFirst();
        return first.f7655c - C2458p0.m11934U(first.f7656d - j, this.f7635w.f7653a.f9031b);
    }

    /* renamed from: G */
    private long m8280G(long j) {
        return j + this.f7631s.mo7323i(this.f7615c.mo7317c());
    }

    /* renamed from: H */
    private AudioTrack m8281H() {
        try {
            return ((C1722c) C2427f.m11766e(this.f7631s)).mo7320a(this.f7610X, this.f7633u, this.f7608V);
        } catch (AbstractC1707t.C1709b e) {
            m8301c0();
            AbstractC1707t.AbstractC1710c abstractC1710c = this.f7629q;
            if (abstractC1710c != null) {
                abstractC1710c.onAudioSinkError(e);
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
    private boolean m8282I() {
        boolean z;
        int i;
        AbstractC1701q[] abstractC1701qArr;
        if (this.f7603Q == -1) {
            this.f7603Q = 0;
            z = true;
            i = this.f7603Q;
            abstractC1701qArr = this.f7596J;
            if (i < abstractC1701qArr.length) {
                AbstractC1701q abstractC1701q = abstractC1701qArr[i];
                if (z) {
                    abstractC1701q.mo7216e();
                }
                m8303e0(-9223372036854775807L);
                if (!abstractC1701q.mo7214b()) {
                    return false;
                }
                this.f7603Q++;
                z = true;
                i = this.f7603Q;
                abstractC1701qArr = this.f7596J;
                if (i < abstractC1701qArr.length) {
                    ByteBuffer byteBuffer = this.f7600N;
                    if (byteBuffer != null) {
                        m8314p0(byteBuffer, -9223372036854775807L);
                        if (this.f7600N != null) {
                            return false;
                        }
                    }
                    this.f7603Q = -1;
                    return true;
                }
            }
        } else {
            z = false;
            i = this.f7603Q;
            abstractC1701qArr = this.f7596J;
            if (i < abstractC1701qArr.length) {
            }
        }
    }

    /* renamed from: J */
    private void m8283J() {
        int i = 0;
        while (true) {
            AbstractC1701q[] abstractC1701qArr = this.f7596J;
            if (i < abstractC1701qArr.length) {
                AbstractC1701q abstractC1701q = abstractC1701qArr[i];
                abstractC1701q.flush();
                this.f7597K[i] = abstractC1701q.mo7213a();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: K */
    public static AudioFormat m8284K(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    /* renamed from: L */
    private C2048j1 m8285L() {
        return m8291R().f7653a;
    }

    /* renamed from: M */
    private static int m8286M(int i) {
        int i2 = C2458p0.f10466a;
        if (i2 <= 28) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (i2 <= 26 && "fugu".equals(C2458p0.f10467b) && i == 1) {
            i = 2;
        }
        return C2458p0.m11904F(i);
    }

    /* renamed from: N */
    private static Pair<Integer, Integer> m8287N(C2503v0 c2503v0, C1699o c1699o) {
        if (c1699o == null) {
            return null;
        }
        int m12068f = C2470x.m12068f((String) C2427f.m11766e(c2503v0.f10662l), c2503v0.f10659i);
        int i = 6;
        if (!(m12068f == 5 || m12068f == 6 || m12068f == 18 || m12068f == 17 || m12068f == 7 || m12068f == 8 || m12068f == 14)) {
            return null;
        }
        if (m12068f == 18 && !c1699o.mo7231e(18)) {
            m12068f = 6;
        }
        if (!c1699o.mo7231e(m12068f)) {
            return null;
        }
        if (m12068f != 18) {
            i = c2503v0.f10675y;
            if (i > c1699o.mo7230d()) {
                return null;
            }
        } else if (C2458p0.f10466a >= 29 && (i = m8289P(18, c2503v0.f10676z)) == 0) {
            C2467u.m12054h("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
            return null;
        }
        int m8286M = m8286M(i);
        if (m8286M != 0) {
            return Pair.create(Integer.valueOf(m12068f), Integer.valueOf(m8286M));
        }
        return null;
    }

    /* renamed from: O */
    private static int m8288O(int i, ByteBuffer byteBuffer) {
        switch (i) {
            case 5:
            case 6:
            case 18:
                return C1690l.m8134d(byteBuffer);
            case 7:
            case 8:
                return C1664a0.m7996e(byteBuffer);
            case 9:
                int m8054m = C1672d0.m8054m(C2458p0.m11906G(byteBuffer, byteBuffer.position()));
                if (m8054m == -1) {
                    throw new IllegalArgumentException();
                }
                return m8054m;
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
                int m8131a = C1690l.m8131a(byteBuffer);
                if (m8131a != -1) {
                    return C1690l.m8138h(byteBuffer, m8131a) * 16;
                }
                return 0;
            case 15:
                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            case 16:
                return 1024;
            case 17:
                return C1693m.m8142c(byteBuffer);
        }
    }

    /* renamed from: P */
    private static int m8289P(int i, int i2) {
        AudioAttributes build = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i3 = 8; i3 > 0; i3--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(C2458p0.m11904F(i3)).build(), build)) {
                return i3;
            }
        }
        return 0;
    }

    /* renamed from: Q */
    public static int m8290Q(int i) {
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
    private C1725f m8291R() {
        C1725f c1725f = this.f7634v;
        return c1725f != null ? c1725f : !this.f7623k.isEmpty() ? this.f7623k.getLast() : this.f7635w;
    }

    /* renamed from: T */
    public long m8292T() {
        C1722c c1722c = this.f7631s;
        return c1722c.f7643c == 0 ? this.f7587A / c1722c.f7642b : this.f7588B;
    }

    /* renamed from: U */
    public long m8293U() {
        C1722c c1722c = this.f7631s;
        return c1722c.f7643c == 0 ? this.f7589C / c1722c.f7644d : this.f7590D;
    }

    /* renamed from: V */
    private void m8294V() {
        this.f7621i.block();
        AudioTrack m8281H = m8281H();
        this.f7632t = m8281H;
        if (m8298Z(m8281H)) {
            m8304f0(this.f7632t);
            AudioTrack audioTrack = this.f7632t;
            C2503v0 c2503v0 = this.f7631s.f7641a;
            audioTrack.setOffloadDelayPadding(c2503v0.f10646B, c2503v0.f10647C);
        }
        this.f7608V = this.f7632t.getAudioSessionId();
        C1714v c1714v = this.f7622j;
        AudioTrack audioTrack2 = this.f7632t;
        C1722c c1722c = this.f7631s;
        c1714v.mo7300t(audioTrack2, c1722c.f7643c == 2, c1722c.f7647g, c1722c.f7644d, c1722c.f7648h);
        m8308j0();
        int i = this.f7609W.f7575a;
        if (i != 0) {
            this.f7632t.attachAuxEffect(i);
            this.f7632t.setAuxEffectSendLevel(this.f7609W.f7576b);
        }
        this.f7593G = true;
    }

    /* renamed from: W */
    private static boolean m8295W(int i) {
        return (C2458p0.f10466a >= 24 && i == -6) || i == -32;
    }

    /* renamed from: X */
    private boolean m8296X() {
        return this.f7632t != null;
    }

    /* renamed from: Y */
    private static boolean m8297Y() {
        return C2458p0.f10466a >= 30 && C2458p0.f10469d.startsWith("Pixel");
    }

    /* renamed from: Z */
    private static boolean m8298Z(AudioTrack audioTrack) {
        return C2458p0.f10466a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* renamed from: a0 */
    private static boolean m8299a0(C2503v0 c2503v0, C1696n c1696n) {
        int m12068f;
        int m11904F;
        if (C2458p0.f10466a >= 29 && (m12068f = C2470x.m12068f((String) C2427f.m11766e(c2503v0.f10662l), c2503v0.f10659i)) != 0 && (m11904F = C2458p0.m11904F(c2503v0.f10675y)) != 0 && AudioManager.isOffloadedPlaybackSupported(m8284K(c2503v0.f10676z, m11904F, m12068f), c1696n.mo7226a())) {
            return (c2503v0.f10646B == 0 && c2503v0.f10647C == 0) || m8297Y();
        }
        return false;
    }

    /* renamed from: b0 */
    private static boolean m8300b0(C2503v0 c2503v0, C1699o c1699o) {
        return m8287N(c2503v0, c1699o) != null;
    }

    /* renamed from: c0 */
    private void m8301c0() {
        if (!this.f7631s.mo7325o()) {
            return;
        }
        this.f7612Z = true;
    }

    /* renamed from: d0 */
    private void m8302d0() {
        if (!this.f7605S) {
            this.f7605S = true;
            this.f7622j.mo7293h(m8293U());
            this.f7632t.stop();
            this.f7638z = 0;
        }
    }

    /* renamed from: e0 */
    private void m8303e0(long j) {
        ByteBuffer byteBuffer;
        int length = this.f7596J.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f7597K[i - 1];
            } else {
                byteBuffer = this.f7598L;
                if (byteBuffer == null) {
                    byteBuffer = AbstractC1701q.f7517a;
                }
            }
            if (i == length) {
                m8314p0(byteBuffer, j);
            } else {
                AbstractC1701q abstractC1701q = this.f7596J[i];
                if (i > this.f7603Q) {
                    abstractC1701q.mo7153c(byteBuffer);
                }
                ByteBuffer mo7213a = abstractC1701q.mo7213a();
                this.f7597K[i] = mo7213a;
                if (mo7213a.hasRemaining()) {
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
    private void m8304f0(AudioTrack audioTrack) {
        if (this.f7626n == null) {
            this.f7626n = new C1728i();
        }
        this.f7626n.mo7328a(audioTrack);
    }

    /* renamed from: g0 */
    private void m8305g0() {
        this.f7587A = 0L;
        this.f7588B = 0L;
        this.f7589C = 0L;
        this.f7590D = 0L;
        this.f7613a0 = false;
        this.f7591E = 0;
        this.f7635w = new C1725f(m8285L(), mo7313S(), 0L, 0L, null);
        this.f7594H = 0L;
        this.f7634v = null;
        this.f7623k.clear();
        this.f7598L = null;
        this.f7599M = 0;
        this.f7600N = null;
        this.f7605S = false;
        this.f7604R = false;
        this.f7603Q = -1;
        this.f7637y = null;
        this.f7638z = 0;
        this.f7618f.mo7224n();
        m8283J();
    }

    /* renamed from: h0 */
    private void m8306h0(C2048j1 c2048j1, boolean z) {
        C1725f m8291R = m8291R();
        if (!c2048j1.equals(m8291R.f7653a) || z != m8291R.f7654b) {
            C1725f c1725f = new C1725f(c2048j1, z, -9223372036854775807L, -9223372036854775807L, null);
            if (m8296X()) {
                this.f7634v = c1725f;
            } else {
                this.f7635w = c1725f;
            }
        }
    }

    /* renamed from: i0 */
    private void m8307i0(C2048j1 c2048j1) {
        if (m8296X()) {
            try {
                this.f7632t.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(c2048j1.f9031b).setPitch(c2048j1.f9032c).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                C2467u.m12055i("DefaultAudioSink", "Failed to set playback params", e);
            }
            c2048j1 = new C2048j1(this.f7632t.getPlaybackParams().getSpeed(), this.f7632t.getPlaybackParams().getPitch());
            this.f7622j.mo7301u(c2048j1.f9031b);
        }
        this.f7636x = c2048j1;
    }

    /* renamed from: j0 */
    private void m8308j0() {
        if (!m8296X()) {
            return;
        }
        if (C2458p0.f10466a >= 21) {
            m8309k0(this.f7632t, this.f7595I);
        } else {
            m8310l0(this.f7632t, this.f7595I);
        }
    }

    /* renamed from: k0 */
    private static void m8309k0(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    /* renamed from: l0 */
    private static void m8310l0(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* renamed from: m0 */
    private void m8311m0() {
        AbstractC1701q[] abstractC1701qArr = this.f7631s.f7649i;
        ArrayList arrayList = new ArrayList();
        for (AbstractC1701q abstractC1701q : abstractC1701qArr) {
            if (abstractC1701q.mo7199f()) {
                arrayList.add(abstractC1701q);
            } else {
                abstractC1701q.flush();
            }
        }
        int size = arrayList.size();
        this.f7596J = (AbstractC1701q[]) arrayList.toArray(new AbstractC1701q[size]);
        this.f7597K = new ByteBuffer[size];
        m8283J();
    }

    /* renamed from: n0 */
    private boolean m8312n0() {
        return !this.f7610X && "audio/raw".equals(this.f7631s.f7641a.f10662l) && !m8313o0(this.f7631s.f7641a.f10645A);
    }

    /* renamed from: o0 */
    private boolean m8313o0(int i) {
        return this.f7616d && C2458p0.m11975o0(i);
    }

    /* renamed from: p0 */
    private void m8314p0(ByteBuffer byteBuffer, long j) {
        int m8315q0;
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.f7600N;
        boolean z = true;
        if (byteBuffer2 != null) {
            C2427f.m11762a(byteBuffer2 == byteBuffer);
        } else {
            this.f7600N = byteBuffer;
            if (C2458p0.f10466a < 21) {
                int remaining = byteBuffer.remaining();
                byte[] bArr = this.f7601O;
                if (bArr == null || bArr.length < remaining) {
                    this.f7601O = new byte[remaining];
                }
                int position = byteBuffer.position();
                byteBuffer.get(this.f7601O, 0, remaining);
                byteBuffer.position(position);
                this.f7602P = 0;
            }
        }
        int remaining2 = byteBuffer.remaining();
        if (C2458p0.f10466a < 21) {
            int mo7290c = this.f7622j.mo7290c(this.f7589C);
            if (mo7290c > 0) {
                m8315q0 = this.f7632t.write(this.f7601O, this.f7602P, Math.min(remaining2, mo7290c));
                if (m8315q0 > 0) {
                    this.f7602P += m8315q0;
                    byteBuffer.position(byteBuffer.position() + m8315q0);
                }
            } else {
                m8315q0 = 0;
            }
        } else if (this.f7610X) {
            C2427f.m11767f(j != -9223372036854775807L);
            m8315q0 = m8316r0(this.f7632t, byteBuffer, remaining2, j);
        } else {
            m8315q0 = m8315q0(this.f7632t, byteBuffer, remaining2);
        }
        this.f7611Y = SystemClock.elapsedRealtime();
        if (m8315q0 < 0) {
            boolean m8295W = m8295W(m8315q0);
            if (m8295W) {
                m8301c0();
            }
            AbstractC1707t.C1711d c1711d = new AbstractC1707t.C1711d(m8315q0, this.f7631s.f7641a, m8295W);
            AbstractC1707t.AbstractC1710c abstractC1710c = this.f7629q;
            if (abstractC1710c != null) {
                abstractC1710c.onAudioSinkError(c1711d);
            }
            if (c1711d.f7530b) {
                throw c1711d;
            }
            this.f7628p.mo7327b(c1711d);
            return;
        }
        this.f7628p.mo7326a();
        if (m8298Z(this.f7632t)) {
            long j2 = this.f7590D;
            if (j2 > 0) {
                this.f7613a0 = false;
            }
            if (this.f7606T && this.f7629q != null && m8315q0 < remaining2 && !this.f7613a0) {
                this.f7629q.mo7189c(this.f7622j.mo7292e(j2));
            }
        }
        int i = this.f7631s.f7643c;
        if (i == 0) {
            this.f7589C += m8315q0;
        }
        if (m8315q0 != remaining2) {
            return;
        }
        if (i != 0) {
            if (byteBuffer != this.f7598L) {
                z = false;
            }
            C2427f.m11767f(z);
            this.f7590D += this.f7591E * this.f7599M;
        }
        this.f7600N = null;
    }

    /* renamed from: q0 */
    private static int m8315q0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    /* renamed from: r0 */
    private int m8316r0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (C2458p0.f10466a >= 26) {
            return audioTrack.write(byteBuffer, i, 1, j * 1000);
        }
        if (this.f7637y == null) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            this.f7637y = allocate;
            allocate.order(ByteOrder.BIG_ENDIAN);
            this.f7637y.putInt(1431633921);
        }
        if (this.f7638z == 0) {
            this.f7637y.putInt(4, i);
            this.f7637y.putLong(8, j * 1000);
            this.f7637y.position(0);
            this.f7638z = i;
        }
        int remaining = this.f7637y.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.f7637y, remaining, 1);
            if (write < 0) {
                this.f7638z = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int m8315q0 = m8315q0(audioTrack, byteBuffer, i);
        if (m8315q0 < 0) {
            this.f7638z = 0;
            return m8315q0;
        }
        this.f7638z -= m8315q0;
        return m8315q0;
    }

    /* renamed from: S */
    public boolean mo7313S() {
        return m8291R().f7654b;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: a */
    public boolean mo7256a(C2503v0 c2503v0) {
        return mo7274q(c2503v0) != 0;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: b */
    public boolean mo7257b() {
        return !m8296X() || (this.f7604R && !mo7261f());
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: c */
    public C2048j1 mo7258c() {
        return this.f7624l ? this.f7636x : m8285L();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: d */
    public void mo7259d(C2048j1 c2048j1) {
        C2048j1 c2048j12 = new C2048j1(C2458p0.m11976p(c2048j1.f9031b, 0.1f, 8.0f), C2458p0.m11976p(c2048j1.f9032c, 0.1f, 8.0f));
        if (!this.f7624l || C2458p0.f10466a < 23) {
            m8306h0(c2048j12, mo7313S());
        } else {
            m8307i0(c2048j12);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: e */
    public void mo7260e() {
        if (this.f7604R || !m8296X() || !m8282I()) {
            return;
        }
        m8302d0();
        this.f7604R = true;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: f */
    public boolean mo7261f() {
        return m8296X() && this.f7622j.mo7294i(m8293U());
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    public void flush() {
        if (m8296X()) {
            m8305g0();
            if (this.f7622j.mo7295j()) {
                this.f7632t.pause();
            }
            if (m8298Z(this.f7632t)) {
                ((C1728i) C2427f.m11766e(this.f7626n)).mo7329b(this.f7632t);
            }
            AudioTrack audioTrack = this.f7632t;
            this.f7632t = null;
            if (C2458p0.f10466a < 21 && !this.f7607U) {
                this.f7608V = 0;
            }
            C1722c c1722c = this.f7630r;
            if (c1722c != null) {
                this.f7631s = c1722c;
                this.f7630r = null;
            }
            this.f7622j.mo7299r();
            this.f7621i.close();
            new C1720a("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.f7628p.mo7326a();
        this.f7627o.mo7326a();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: g */
    public void mo7263g(int i) {
        if (this.f7608V != i) {
            this.f7608V = i;
            this.f7607U = i != 0;
            flush();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: h */
    public long mo7264h(boolean z) {
        if (!m8296X() || this.f7593G) {
            return Long.MIN_VALUE;
        }
        return m8280G(m8279F(Math.min(this.f7622j.mo7291d(z), this.f7631s.mo7323i(m8293U()))));
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: i */
    public void mo7265i() {
        if (this.f7610X) {
            this.f7610X = false;
            flush();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: j */
    public void mo7266j(C1696n c1696n) {
        if (this.f7633u.equals(c1696n)) {
            return;
        }
        this.f7633u = c1696n;
        if (this.f7610X) {
            return;
        }
        flush();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: k */
    public void mo7267k() {
        this.f7592F = true;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: l */
    public void mo7268l(float f) {
        if (this.f7595I != f) {
            this.f7595I = f;
            m8308j0();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: m */
    public void mo7269m() {
        C2427f.m11767f(C2458p0.f10466a >= 21);
        C2427f.m11767f(this.f7607U);
        if (!this.f7610X) {
            this.f7610X = true;
            flush();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: n */
    public void mo7270n() {
        this.f7606T = true;
        if (m8296X()) {
            this.f7622j.mo7302v();
            this.f7632t.play();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: o */
    public boolean mo7271o(ByteBuffer byteBuffer, long j, int i) {
        ByteBuffer byteBuffer2 = this.f7598L;
        C2427f.m11762a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f7630r != null) {
            if (!m8282I()) {
                return false;
            }
            if (!this.f7630r.mo7321b(this.f7631s)) {
                m8302d0();
                if (mo7261f()) {
                    return false;
                }
                flush();
            } else {
                this.f7631s = this.f7630r;
                this.f7630r = null;
                if (m8298Z(this.f7632t)) {
                    this.f7632t.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f7632t;
                    C2503v0 c2503v0 = this.f7631s.f7641a;
                    audioTrack.setOffloadDelayPadding(c2503v0.f10646B, c2503v0.f10647C);
                    this.f7613a0 = true;
                }
            }
            m8278E(j);
        }
        if (!m8296X()) {
            try {
                m8294V();
            } catch (AbstractC1707t.C1709b e) {
                if (e.f7527b) {
                    throw e;
                }
                this.f7627o.mo7327b(e);
                return false;
            }
        }
        this.f7627o.mo7326a();
        if (this.f7593G) {
            this.f7594H = Math.max(0L, j);
            this.f7592F = false;
            this.f7593G = false;
            if (this.f7624l && C2458p0.f10466a >= 23) {
                m8307i0(this.f7636x);
            }
            m8278E(j);
            if (this.f7606T) {
                mo7270n();
            }
        }
        if (!this.f7622j.mo7297l(m8293U())) {
            return false;
        }
        if (this.f7598L == null) {
            C2427f.m11762a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            C1722c c1722c = this.f7631s;
            if (c1722c.f7643c != 0 && this.f7591E == 0) {
                int m8288O = m8288O(c1722c.f7647g, byteBuffer);
                this.f7591E = m8288O;
                if (m8288O == 0) {
                    return true;
                }
            }
            if (this.f7634v != null) {
                if (!m8282I()) {
                    return false;
                }
                m8278E(j);
                this.f7634v = null;
            }
            long mo7324n = this.f7594H + this.f7631s.mo7324n(m8292T() - this.f7618f.mo7223m());
            if (!this.f7592F && Math.abs(mo7324n - j) > 200000) {
                StringBuilder sb = new StringBuilder(80);
                sb.append("Discontinuity detected [expected ");
                sb.append(mo7324n);
                sb.append(", got ");
                sb.append(j);
                sb.append("]");
                C2467u.m12049c("DefaultAudioSink", sb.toString());
                this.f7592F = true;
            }
            if (this.f7592F) {
                if (!m8282I()) {
                    return false;
                }
                long j2 = j - mo7324n;
                this.f7594H += j2;
                this.f7592F = false;
                m8278E(j);
                AbstractC1707t.AbstractC1710c abstractC1710c = this.f7629q;
                if (abstractC1710c != null && j2 != 0) {
                    abstractC1710c.mo7190d();
                }
            }
            if (this.f7631s.f7643c == 0) {
                this.f7587A += byteBuffer.remaining();
            } else {
                this.f7588B += this.f7591E * i;
            }
            this.f7598L = byteBuffer;
            this.f7599M = i;
        }
        m8303e0(j);
        if (!this.f7598L.hasRemaining()) {
            this.f7598L = null;
            this.f7599M = 0;
            return true;
        } else if (!this.f7622j.mo7296k(m8293U())) {
            return false;
        } else {
            C2467u.m12054h("DefaultAudioSink", "Resetting stalled audio track");
            flush();
            return true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: p */
    public void mo7272p(AbstractC1707t.AbstractC1710c abstractC1710c) {
        this.f7629q = abstractC1710c;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    public void pause() {
        this.f7606T = false;
        if (!m8296X() || !this.f7622j.mo7298q()) {
            return;
        }
        this.f7632t.pause();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: q */
    public int mo7274q(C2503v0 c2503v0) {
        if (!"audio/raw".equals(c2503v0.f10662l)) {
            return ((!this.f7625m || this.f7612Z || !m8299a0(c2503v0, this.f7633u)) && !m8300b0(c2503v0, this.f7614b)) ? 0 : 2;
        }
        boolean m11977p0 = C2458p0.m11977p0(c2503v0.f10645A);
        int i = c2503v0.f10645A;
        if (m11977p0) {
            return (i == 2 || (this.f7616d && i == 4)) ? 2 : 1;
        }
        StringBuilder sb = new StringBuilder(33);
        sb.append("Invalid PCM encoding: ");
        sb.append(i);
        C2467u.m12054h("DefaultAudioSink", sb.toString());
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: r */
    public void mo7275r(C2503v0 c2503v0, int i, int[] iArr) {
        AbstractC1701q[] abstractC1701qArr;
        int intValue;
        int i2;
        int i3;
        int intValue2;
        int i4;
        int i5;
        int[] iArr2;
        if ("audio/raw".equals(c2503v0.f10662l)) {
            C2427f.m11762a(C2458p0.m11977p0(c2503v0.f10645A));
            i2 = C2458p0.m11947a0(c2503v0.f10645A, c2503v0.f10675y);
            AbstractC1701q[] abstractC1701qArr2 = m8313o0(c2503v0.f10645A) ? this.f7620h : this.f7619g;
            this.f7618f.mo7225o(c2503v0.f10646B, c2503v0.f10647C);
            if (C2458p0.f10466a < 21 && c2503v0.f10675y == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i6 = 0; i6 < 6; i6++) {
                    iArr2[i6] = i6;
                }
            } else {
                iArr2 = iArr;
            }
            this.f7617e.mo7312m(iArr2);
            AbstractC1701q.C1702a c1702a = new AbstractC1701q.C1702a(c2503v0.f10676z, c2503v0.f10675y, c2503v0.f10645A);
            for (AbstractC1701q abstractC1701q : abstractC1701qArr2) {
                try {
                    AbstractC1701q.C1702a mo7215d = abstractC1701q.mo7215d(c1702a);
                    if (abstractC1701q.mo7199f()) {
                        c1702a = mo7215d;
                    }
                } catch (AbstractC1701q.C1703b e) {
                    throw new AbstractC1707t.C1708a(e, c2503v0);
                }
            }
            int i7 = c1702a.f7521d;
            i4 = c1702a.f7519b;
            intValue2 = C2458p0.m11904F(c1702a.f7520c);
            abstractC1701qArr = abstractC1701qArr2;
            intValue = i7;
            i3 = C2458p0.m11947a0(i7, c1702a.f7520c);
            i5 = 0;
        } else {
            AbstractC1701q[] abstractC1701qArr3 = new AbstractC1701q[0];
            int i8 = c2503v0.f10676z;
            if (!this.f7625m || !m8299a0(c2503v0, this.f7633u)) {
                Pair<Integer, Integer> m8287N = m8287N(c2503v0, this.f7614b);
                if (m8287N == null) {
                    String valueOf = String.valueOf(c2503v0);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 37);
                    sb.append("Unable to configure passthrough for: ");
                    sb.append(valueOf);
                    throw new AbstractC1707t.C1708a(sb.toString(), c2503v0);
                }
                abstractC1701qArr = abstractC1701qArr3;
                intValue = ((Integer) m8287N.first).intValue();
                i2 = -1;
                i3 = -1;
                intValue2 = ((Integer) m8287N.second).intValue();
                i4 = i8;
                i5 = 2;
            } else {
                abstractC1701qArr = abstractC1701qArr3;
                intValue = C2470x.m12068f((String) C2427f.m11766e(c2503v0.f10662l), c2503v0.f10659i);
                intValue2 = C2458p0.m11904F(c2503v0.f10675y);
                i2 = -1;
                i3 = -1;
                i4 = i8;
                i5 = 1;
            }
        }
        if (intValue == 0) {
            String valueOf2 = String.valueOf(c2503v0);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 48);
            sb2.append("Invalid output encoding (mode=");
            sb2.append(i5);
            sb2.append(") for: ");
            sb2.append(valueOf2);
            throw new AbstractC1707t.C1708a(sb2.toString(), c2503v0);
        } else if (intValue2 == 0) {
            String valueOf3 = String.valueOf(c2503v0);
            StringBuilder sb3 = new StringBuilder(valueOf3.length() + 54);
            sb3.append("Invalid output channel config (mode=");
            sb3.append(i5);
            sb3.append(") for: ");
            sb3.append(valueOf3);
            throw new AbstractC1707t.C1708a(sb3.toString(), c2503v0);
        } else {
            this.f7612Z = false;
            C1722c c1722c = new C1722c(c2503v0, i2, i5, i3, i4, intValue2, intValue, i, this.f7624l, abstractC1701qArr);
            if (m8296X()) {
                this.f7630r = c1722c;
            } else {
                this.f7631s = c1722c;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    public void reset() {
        flush();
        for (AbstractC1701q abstractC1701q : this.f7619g) {
            abstractC1701q.reset();
        }
        for (AbstractC1701q abstractC1701q2 : this.f7620h) {
            abstractC1701q2.reset();
        }
        this.f7606T = false;
        this.f7612Z = false;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: s */
    public void mo7277s() {
        if (C2458p0.f10466a < 25) {
            flush();
            return;
        }
        this.f7628p.mo7326a();
        this.f7627o.mo7326a();
        if (!m8296X()) {
            return;
        }
        m8305g0();
        if (this.f7622j.mo7295j()) {
            this.f7632t.pause();
        }
        this.f7632t.flush();
        this.f7622j.mo7299r();
        C1714v c1714v = this.f7622j;
        AudioTrack audioTrack = this.f7632t;
        C1722c c1722c = this.f7631s;
        c1714v.mo7300t(audioTrack, c1722c.f7643c == 2, c1722c.f7647g, c1722c.f7644d, c1722c.f7648h);
        this.f7593G = true;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: t */
    public void mo7278t(boolean z) {
        m8306h0(m8285L(), z);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t
    /* renamed from: u */
    public void mo7279u(C1716w c1716w) {
        if (this.f7609W.equals(c1716w)) {
            return;
        }
        int i = c1716w.f7575a;
        float f = c1716w.f7576b;
        AudioTrack audioTrack = this.f7632t;
        if (audioTrack != null) {
            if (this.f7609W.f7575a != i) {
                audioTrack.attachAuxEffect(i);
            }
            if (i != 0) {
                this.f7632t.setAuxEffectSendLevel(f);
            }
        }
        this.f7609W = c1716w;
    }
}
