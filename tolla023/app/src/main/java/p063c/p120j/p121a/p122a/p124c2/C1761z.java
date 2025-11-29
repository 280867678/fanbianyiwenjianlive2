package p063c.p120j.p121a.p122a.p124c2;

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
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1743q;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1749t;
import p063c.p120j.p121a.p122a.p124c2.C1756v;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.c2.z */
/* loaded from: classes.dex */
public final class C1761z implements AbstractC1749t {

    /* renamed from: a */
    public static boolean f7620a = false;

    /* renamed from: A */
    private long f7621A;

    /* renamed from: B */
    private long f7622B;

    /* renamed from: C */
    private long f7623C;

    /* renamed from: D */
    private long f7624D;

    /* renamed from: E */
    private int f7625E;

    /* renamed from: F */
    private boolean f7626F;

    /* renamed from: G */
    private boolean f7627G;

    /* renamed from: H */
    private long f7628H;

    /* renamed from: I */
    private float f7629I;

    /* renamed from: J */
    private AbstractC1743q[] f7630J;

    /* renamed from: K */
    private ByteBuffer[] f7631K;

    /* renamed from: L */
    private ByteBuffer f7632L;

    /* renamed from: M */
    private int f7633M;

    /* renamed from: N */
    private ByteBuffer f7634N;

    /* renamed from: O */
    private byte[] f7635O;

    /* renamed from: P */
    private int f7636P;

    /* renamed from: Q */
    private int f7637Q;

    /* renamed from: R */
    private boolean f7638R;

    /* renamed from: S */
    private boolean f7639S;

    /* renamed from: T */
    private boolean f7640T;

    /* renamed from: U */
    private boolean f7641U;

    /* renamed from: V */
    private int f7642V;

    /* renamed from: W */
    private C1758w f7643W;

    /* renamed from: X */
    private boolean f7644X;

    /* renamed from: Y */
    private long f7645Y;

    /* renamed from: Z */
    private boolean f7646Z;

    /* renamed from: a0 */
    private boolean f7647a0;

    /* renamed from: b */
    private final C1741o f7648b;

    /* renamed from: c */
    private final AbstractC1763b f7649c;

    /* renamed from: d */
    private final boolean f7650d;

    /* renamed from: e */
    private final C1760y f7651e;

    /* renamed from: f */
    private final C1727j0 f7652f;

    /* renamed from: g */
    private final AbstractC1743q[] f7653g;

    /* renamed from: h */
    private final AbstractC1743q[] f7654h;

    /* renamed from: i */
    private final ConditionVariable f7655i;

    /* renamed from: j */
    private final C1756v f7656j;

    /* renamed from: k */
    private final ArrayDeque<C1767f> f7657k;

    /* renamed from: l */
    private final boolean f7658l;

    /* renamed from: m */
    private final boolean f7659m;

    /* renamed from: n */
    private C1770i f7660n;

    /* renamed from: o */
    private final C1768g<AbstractC1749t.C1751b> f7661o;

    /* renamed from: p */
    private final C1768g<AbstractC1749t.C1753d> f7662p;

    /* renamed from: q */
    private AbstractC1749t.AbstractC1752c f7663q;

    /* renamed from: r */
    private C1764c f7664r;

    /* renamed from: s */
    private C1764c f7665s;

    /* renamed from: t */
    private AudioTrack f7666t;

    /* renamed from: u */
    private C1738n f7667u;

    /* renamed from: v */
    private C1767f f7668v;

    /* renamed from: w */
    private C1767f f7669w;

    /* renamed from: x */
    private C2090j1 f7670x;

    /* renamed from: y */
    private ByteBuffer f7671y;

    /* renamed from: z */
    private int f7672z;

    /* renamed from: c.j.a.a.c2.z$a */
    /* loaded from: classes.dex */
    public class C1762a extends Thread {

        /* renamed from: a */
        final /* synthetic */ AudioTrack f7673a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1762a(String str, AudioTrack audioTrack) {
            super(str);
            C1761z.this = r1;
            this.f7673a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f7673a.flush();
                this.f7673a.release();
            } finally {
                C1761z.this.f7655i.open();
            }
        }
    }

    /* renamed from: c.j.a.a.c2.z$b */
    /* loaded from: classes.dex */
    public interface AbstractC1763b {
        /* renamed from: a */
        C2090j1 mo20917a(C2090j1 c2090j1);

        /* renamed from: b */
        long mo20916b(long j);

        /* renamed from: c */
        long mo20915c();

        /* renamed from: d */
        boolean mo20914d(boolean z);

        /* renamed from: e */
        AbstractC1743q[] mo20913e();
    }

    /* renamed from: c.j.a.a.c2.z$c */
    /* loaded from: classes.dex */
    public static final class C1764c {

        /* renamed from: a */
        public final C2545v0 f7675a;

        /* renamed from: b */
        public final int f7676b;

        /* renamed from: c */
        public final int f7677c;

        /* renamed from: d */
        public final int f7678d;

        /* renamed from: e */
        public final int f7679e;

        /* renamed from: f */
        public final int f7680f;

        /* renamed from: g */
        public final int f7681g;

        /* renamed from: h */
        public final int f7682h;

        /* renamed from: i */
        public final AbstractC1743q[] f7683i;

        public C1764c(C2545v0 c2545v0, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, AbstractC1743q[] abstractC1743qArr) {
            this.f7675a = c2545v0;
            this.f7676b = i;
            this.f7677c = i2;
            this.f7678d = i3;
            this.f7679e = i4;
            this.f7680f = i5;
            this.f7681g = i6;
            this.f7683i = abstractC1743qArr;
            this.f7682h = m20930c(i7, z);
        }

        /* renamed from: c */
        private int m20930c(int i, boolean z) {
            long j;
            if (i != 0) {
                return i;
            }
            int i2 = this.f7677c;
            if (i2 == 0) {
                return m20920m(z ? 8.0f : 1.0f);
            }
            if (i2 == 1) {
                j = 50000000;
            } else if (i2 != 2) {
                throw new IllegalStateException();
            } else {
                j = 250000;
            }
            return m20921l(j);
        }

        /* renamed from: d */
        private AudioTrack m20929d(boolean z, C1738n c1738n, int i) {
            int i2 = C2500p0.f10500a;
            return i2 >= 29 ? m20927f(z, c1738n, i) : i2 >= 21 ? m20928e(z, c1738n, i) : m20926g(c1738n, i);
        }

        /* renamed from: e */
        private AudioTrack m20928e(boolean z, C1738n c1738n, int i) {
            return new AudioTrack(m20923j(c1738n, z), C1761z.m20992K(this.f7679e, this.f7680f, this.f7681g), this.f7682h, 1, i);
        }

        /* renamed from: f */
        private AudioTrack m20927f(boolean z, C1738n c1738n, int i) {
            AudioFormat m20992K = C1761z.m20992K(this.f7679e, this.f7680f, this.f7681g);
            AudioAttributes m20923j = m20923j(c1738n, z);
            boolean z2 = true;
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(m20923j).setAudioFormat(m20992K).setTransferMode(1).setBufferSizeInBytes(this.f7682h).setSessionId(i);
            if (this.f7677c != 1) {
                z2 = false;
            }
            return sessionId.setOffloadedPlayback(z2).build();
        }

        /* renamed from: g */
        private AudioTrack m20926g(C1738n c1738n, int i) {
            int m18405c0 = C2500p0.m18405c0(c1738n.f7540d);
            int i2 = this.f7679e;
            int i3 = this.f7680f;
            int i4 = this.f7681g;
            int i5 = this.f7682h;
            return i == 0 ? new AudioTrack(m18405c0, i2, i3, i4, i5, 1) : new AudioTrack(m18405c0, i2, i3, i4, i5, 1, i);
        }

        /* renamed from: j */
        private static AudioAttributes m20923j(C1738n c1738n, boolean z) {
            return z ? m20922k() : c1738n.m21095a();
        }

        /* renamed from: k */
        private static AudioAttributes m20922k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* renamed from: l */
        private int m20921l(long j) {
            int m20986Q = C1761z.m20986Q(this.f7681g);
            if (this.f7681g == 5) {
                m20986Q *= 2;
            }
            return (int) ((j * m20986Q) / 1000000);
        }

        /* renamed from: m */
        private int m20920m(float f) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f7679e, this.f7680f, this.f7681g);
            C2469f.m18566f(minBufferSize != -2);
            int m18378q = C2500p0.m18378q(minBufferSize * 4, ((int) m20925h(250000L)) * this.f7678d, Math.max(minBufferSize, ((int) m20925h(750000L)) * this.f7678d));
            return f != 1.0f ? Math.round(m18378q * f) : m18378q;
        }

        /* renamed from: a */
        public AudioTrack m20932a(boolean z, C1738n c1738n, int i) {
            try {
                AudioTrack m20929d = m20929d(z, c1738n, i);
                int state = m20929d.getState();
                if (state == 1) {
                    return m20929d;
                }
                try {
                    m20929d.release();
                } catch (Exception unused) {
                }
                throw new AbstractC1749t.C1751b(state, this.f7679e, this.f7680f, this.f7682h, this.f7675a, m20918o(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                throw new AbstractC1749t.C1751b(0, this.f7679e, this.f7680f, this.f7682h, this.f7675a, m20918o(), e);
            }
        }

        /* renamed from: b */
        public boolean m20931b(C1764c c1764c) {
            return c1764c.f7677c == this.f7677c && c1764c.f7681g == this.f7681g && c1764c.f7679e == this.f7679e && c1764c.f7680f == this.f7680f && c1764c.f7678d == this.f7678d;
        }

        /* renamed from: h */
        public long m20925h(long j) {
            return (j * this.f7679e) / 1000000;
        }

        /* renamed from: i */
        public long m20924i(long j) {
            return (j * 1000000) / this.f7679e;
        }

        /* renamed from: n */
        public long m20919n(long j) {
            return (j * 1000000) / this.f7675a.f10710z;
        }

        /* renamed from: o */
        public boolean m20918o() {
            return this.f7677c == 1;
        }
    }

    /* renamed from: c.j.a.a.c2.z$d */
    /* loaded from: classes.dex */
    public static class C1765d implements AbstractC1763b {

        /* renamed from: a */
        private final AbstractC1743q[] f7684a;

        /* renamed from: b */
        private final C1721g0 f7685b;

        /* renamed from: c */
        private final C1725i0 f7686c;

        public C1765d(AbstractC1743q... abstractC1743qArr) {
            this(abstractC1743qArr, new C1721g0(), new C1725i0());
        }

        public C1765d(AbstractC1743q[] abstractC1743qArr, C1721g0 c1721g0, C1725i0 c1725i0) {
            AbstractC1743q[] abstractC1743qArr2 = new AbstractC1743q[abstractC1743qArr.length + 2];
            this.f7684a = abstractC1743qArr2;
            System.arraycopy(abstractC1743qArr, 0, abstractC1743qArr2, 0, abstractC1743qArr.length);
            this.f7685b = c1721g0;
            this.f7686c = c1725i0;
            abstractC1743qArr2[abstractC1743qArr.length] = c1721g0;
            abstractC1743qArr2[abstractC1743qArr.length + 1] = c1725i0;
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1761z.AbstractC1763b
        /* renamed from: a */
        public C2090j1 mo20917a(C2090j1 c2090j1) {
            this.f7686c.m21123i(c2090j1.f9065b);
            this.f7686c.m21124h(c2090j1.f9066c);
            return c2090j1;
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1761z.AbstractC1763b
        /* renamed from: b */
        public long mo20916b(long j) {
            return this.f7686c.m21125g(j);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1761z.AbstractC1763b
        /* renamed from: c */
        public long mo20915c() {
            return this.f7685b.m21156p();
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1761z.AbstractC1763b
        /* renamed from: d */
        public boolean mo20914d(boolean z) {
            this.f7685b.m21150v(z);
            return z;
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1761z.AbstractC1763b
        /* renamed from: e */
        public AbstractC1743q[] mo20913e() {
            return this.f7684a;
        }
    }

    /* renamed from: c.j.a.a.c2.z$e */
    /* loaded from: classes.dex */
    public static final class C1766e extends RuntimeException {
        private C1766e(String str) {
            super(str);
        }

        /* synthetic */ C1766e(String str, C1762a c1762a) {
            this(str);
        }
    }

    /* renamed from: c.j.a.a.c2.z$f */
    /* loaded from: classes.dex */
    public static final class C1767f {

        /* renamed from: a */
        public final C2090j1 f7687a;

        /* renamed from: b */
        public final boolean f7688b;

        /* renamed from: c */
        public final long f7689c;

        /* renamed from: d */
        public final long f7690d;

        private C1767f(C2090j1 c2090j1, boolean z, long j, long j2) {
            this.f7687a = c2090j1;
            this.f7688b = z;
            this.f7689c = j;
            this.f7690d = j2;
        }

        /* synthetic */ C1767f(C2090j1 c2090j1, boolean z, long j, long j2, C1762a c1762a) {
            this(c2090j1, z, j, j2);
        }
    }

    /* renamed from: c.j.a.a.c2.z$g */
    /* loaded from: classes.dex */
    public static final class C1768g<T extends Exception> {

        /* renamed from: a */
        private final long f7691a;

        /* renamed from: b */
        private T f7692b;

        /* renamed from: c */
        private long f7693c;

        public C1768g(long j) {
            this.f7691a = j;
        }

        /* renamed from: a */
        public void m20912a() {
            this.f7692b = null;
        }

        /* renamed from: b */
        public void m20911b(T t) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f7692b == null) {
                this.f7692b = t;
                this.f7693c = this.f7691a + elapsedRealtime;
            }
            if (elapsedRealtime >= this.f7693c) {
                T t2 = this.f7692b;
                if (t2 != t) {
                    t2.addSuppressed(t);
                }
                T t3 = this.f7692b;
                m20912a();
                throw t3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.c2.z$h */
    /* loaded from: classes.dex */
    public final class C1769h implements C1756v.AbstractC1757a {
        private C1769h() {
            C1761z.this = r1;
        }

        /* synthetic */ C1769h(C1761z c1761z, C1762a c1762a) {
            this();
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1756v.AbstractC1757a
        /* renamed from: a */
        public void mo20910a(long j) {
            if (C1761z.this.f7663q != null) {
                C1761z.this.f7663q.mo21053a(j);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1756v.AbstractC1757a
        /* renamed from: b */
        public void mo20909b(int i, long j) {
            if (C1761z.this.f7663q != null) {
                C1761z.this.f7663q.mo21052b(i, j, SystemClock.elapsedRealtime() - C1761z.this.f7645Y);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1756v.AbstractC1757a
        /* renamed from: c */
        public void mo20908c(long j) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Ignoring impossibly large audio latency: ");
            sb.append(j);
            C2509u.m18303h("DefaultAudioSink", sb.toString());
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1756v.AbstractC1757a
        /* renamed from: d */
        public void mo20907d(long j, long j2, long j3, long j4) {
            long m20983T = C1761z.this.m20983T();
            long m20982U = C1761z.this.m20982U();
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
            sb.append(m20983T);
            sb.append(", ");
            sb.append(m20982U);
            String sb2 = sb.toString();
            if (!C1761z.f7620a) {
                C2509u.m18303h("DefaultAudioSink", sb2);
                return;
            }
            throw new C1766e(sb2, null);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.C1756v.AbstractC1757a
        /* renamed from: e */
        public void mo20906e(long j, long j2, long j3, long j4) {
            long m20983T = C1761z.this.m20983T();
            long m20982U = C1761z.this.m20982U();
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
            sb.append(m20983T);
            sb.append(", ");
            sb.append(m20982U);
            String sb2 = sb.toString();
            if (!C1761z.f7620a) {
                C2509u.m18303h("DefaultAudioSink", sb2);
                return;
            }
            throw new C1766e(sb2, null);
        }
    }

    /* renamed from: c.j.a.a.c2.z$i */
    /* loaded from: classes.dex */
    public final class C1770i {

        /* renamed from: a */
        private final Handler f7695a = new Handler();

        /* renamed from: b */
        private final AudioTrack.StreamEventCallback f7696b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c.j.a.a.c2.z$i$a */
        /* loaded from: classes.dex */
        public class C1771a extends AudioTrack.StreamEventCallback {

            /* renamed from: a */
            final /* synthetic */ C1761z f7698a;

            C1771a(C1761z c1761z) {
                C1770i.this = r1;
                this.f7698a = c1761z;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i) {
                C2469f.m18566f(audioTrack == C1761z.this.f7666t);
                if (C1761z.this.f7663q == null || !C1761z.this.f7640T) {
                    return;
                }
                C1761z.this.f7663q.mo21049e();
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                C2469f.m18566f(audioTrack == C1761z.this.f7666t);
                if (C1761z.this.f7663q == null || !C1761z.this.f7640T) {
                    return;
                }
                C1761z.this.f7663q.mo21049e();
            }
        }

        public C1770i() {
            C1761z.this = r2;
            this.f7696b = new C1771a(r2);
        }

        /* renamed from: a */
        public void m20905a(AudioTrack audioTrack) {
            final Handler handler = this.f7695a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new Executor() { // from class: c.j.a.a.c2.j
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, this.f7696b);
        }

        /* renamed from: b */
        public void m20904b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f7696b);
            this.f7695a.removeCallbacksAndMessages(null);
        }
    }

    public C1761z(C1741o c1741o, AbstractC1763b abstractC1763b, boolean z, boolean z2, boolean z3) {
        this.f7648b = c1741o;
        this.f7649c = (AbstractC1763b) C2469f.m18567e(abstractC1763b);
        int i = C2500p0.f10500a;
        this.f7650d = i >= 21 && z;
        this.f7658l = i >= 23 && z2;
        this.f7659m = i >= 29 && z3;
        this.f7655i = new ConditionVariable(true);
        this.f7656j = new C1756v(new C1769h(this, null));
        C1760y c1760y = new C1760y();
        this.f7651e = c1760y;
        C1727j0 c1727j0 = new C1727j0();
        this.f7652f = c1727j0;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C1719f0(), c1760y, c1727j0);
        Collections.addAll(arrayList, abstractC1763b.mo20913e());
        this.f7653g = (AbstractC1743q[]) arrayList.toArray(new AbstractC1743q[0]);
        this.f7654h = new AbstractC1743q[]{new C1708b0()};
        this.f7629I = 1.0f;
        this.f7667u = C1738n.f7537a;
        this.f7642V = 0;
        this.f7643W = new C1758w(0, 0.0f);
        C2090j1 c2090j1 = C2090j1.f9064a;
        this.f7669w = new C1767f(c2090j1, false, 0L, 0L, null);
        this.f7670x = c2090j1;
        this.f7637Q = -1;
        this.f7630J = new AbstractC1743q[0];
        this.f7631K = new ByteBuffer[0];
        this.f7657k = new ArrayDeque<>();
        this.f7661o = new C1768g<>(100L);
        this.f7662p = new C1768g<>(100L);
    }

    /* renamed from: E */
    private void m20998E(long j) {
        C2090j1 mo20917a = m20949n0() ? this.f7649c.mo20917a(m20991L()) : C2090j1.f9064a;
        boolean mo20914d = m20949n0() ? this.f7649c.mo20914d(m20984S()) : false;
        this.f7657k.add(new C1767f(mo20917a, mo20914d, Math.max(0L, j), this.f7665s.m20924i(m20982U()), null));
        m20951m0();
        AbstractC1749t.AbstractC1752c abstractC1752c = this.f7663q;
        if (abstractC1752c != null) {
            abstractC1752c.onSkipSilenceEnabledChanged(mo20914d);
        }
    }

    /* renamed from: F */
    private long m20997F(long j) {
        while (!this.f7657k.isEmpty() && j >= this.f7657k.getFirst().f7690d) {
            this.f7669w = this.f7657k.remove();
        }
        C1767f c1767f = this.f7669w;
        long j2 = j - c1767f.f7690d;
        if (c1767f.f7687a.equals(C2090j1.f9064a)) {
            return this.f7669w.f7689c + j2;
        }
        if (this.f7657k.isEmpty()) {
            return this.f7669w.f7689c + this.f7649c.mo20916b(j2);
        }
        C1767f first = this.f7657k.getFirst();
        return first.f7689c - C2500p0.m18422U(first.f7690d - j, this.f7669w.f7687a.f9065b);
    }

    /* renamed from: G */
    private long m20996G(long j) {
        return j + this.f7665s.m20924i(this.f7649c.mo20915c());
    }

    /* renamed from: H */
    private AudioTrack m20995H() {
        try {
            return ((C1764c) C2469f.m18567e(this.f7665s)).m20932a(this.f7644X, this.f7667u, this.f7642V);
        } catch (AbstractC1749t.C1751b e) {
            m20971c0();
            AbstractC1749t.AbstractC1752c abstractC1752c = this.f7663q;
            if (abstractC1752c != null) {
                abstractC1752c.onAudioSinkError(e);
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
    private boolean m20994I() {
        boolean z;
        int i;
        AbstractC1743q[] abstractC1743qArr;
        if (this.f7637Q == -1) {
            this.f7637Q = 0;
            z = true;
            i = this.f7637Q;
            abstractC1743qArr = this.f7630J;
            if (i < abstractC1743qArr.length) {
                AbstractC1743q abstractC1743q = abstractC1743qArr[i];
                if (z) {
                    abstractC1743q.mo21012e();
                }
                m20967e0(-9223372036854775807L);
                if (!abstractC1743q.mo21014b()) {
                    return false;
                }
                this.f7637Q++;
                z = true;
                i = this.f7637Q;
                abstractC1743qArr = this.f7630J;
                if (i < abstractC1743qArr.length) {
                    ByteBuffer byteBuffer = this.f7634N;
                    if (byteBuffer != null) {
                        m20945p0(byteBuffer, -9223372036854775807L);
                        if (this.f7634N != null) {
                            return false;
                        }
                    }
                    this.f7637Q = -1;
                    return true;
                }
            }
        } else {
            z = false;
            i = this.f7637Q;
            abstractC1743qArr = this.f7630J;
            if (i < abstractC1743qArr.length) {
            }
        }
    }

    /* renamed from: J */
    private void m20993J() {
        int i = 0;
        while (true) {
            AbstractC1743q[] abstractC1743qArr = this.f7630J;
            if (i < abstractC1743qArr.length) {
                AbstractC1743q abstractC1743q = abstractC1743qArr[i];
                abstractC1743q.flush();
                this.f7631K[i] = abstractC1743q.mo21015a();
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: K */
    public static AudioFormat m20992K(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    /* renamed from: L */
    private C2090j1 m20991L() {
        return m20985R().f7687a;
    }

    /* renamed from: M */
    private static int m20990M(int i) {
        int i2 = C2500p0.f10500a;
        if (i2 <= 28) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (i2 <= 26 && "fugu".equals(C2500p0.f10501b) && i == 1) {
            i = 2;
        }
        return C2500p0.m18452F(i);
    }

    /* renamed from: N */
    private static Pair<Integer, Integer> m20989N(C2545v0 c2545v0, C1741o c1741o) {
        if (c1741o == null) {
            return null;
        }
        int m18289f = C2512x.m18289f((String) C2469f.m18567e(c2545v0.f10696l), c2545v0.f10693i);
        int i = 6;
        if (!(m18289f == 5 || m18289f == 6 || m18289f == 18 || m18289f == 17 || m18289f == 7 || m18289f == 8 || m18289f == 14)) {
            return null;
        }
        if (m18289f == 18 && !c1741o.m21089e(18)) {
            m18289f = 6;
        }
        if (!c1741o.m21089e(m18289f)) {
            return null;
        }
        if (m18289f != 18) {
            i = c2545v0.f10709y;
            if (i > c1741o.m21090d()) {
                return null;
            }
        } else if (C2500p0.f10500a >= 29 && (i = m20987P(18, c2545v0.f10710z)) == 0) {
            C2509u.m18303h("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
            return null;
        }
        int m20990M = m20990M(i);
        if (m20990M != 0) {
            return Pair.create(Integer.valueOf(m18289f), Integer.valueOf(m20990M));
        }
        return null;
    }

    /* renamed from: O */
    private static int m20988O(int i, ByteBuffer byteBuffer) {
        switch (i) {
            case 5:
            case 6:
            case 18:
                return C1732l.m21107d(byteBuffer);
            case 7:
            case 8:
                return C1706a0.m21191e(byteBuffer);
            case 9:
                int m21166m = C1714d0.m21166m(C2500p0.m18450G(byteBuffer, byteBuffer.position()));
                if (m21166m == -1) {
                    throw new IllegalArgumentException();
                }
                return m21166m;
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
                int m21110a = C1732l.m21110a(byteBuffer);
                if (m21110a != -1) {
                    return C1732l.m21103h(byteBuffer, m21110a) * 16;
                }
                return 0;
            case 15:
                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
            case 16:
                return 1024;
            case 17:
                return C1735m.m21099c(byteBuffer);
        }
    }

    /* renamed from: P */
    private static int m20987P(int i, int i2) {
        AudioAttributes build = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i3 = 8; i3 > 0; i3--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(C2500p0.m18452F(i3)).build(), build)) {
                return i3;
            }
        }
        return 0;
    }

    /* renamed from: Q */
    public static int m20986Q(int i) {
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
    private C1767f m20985R() {
        C1767f c1767f = this.f7668v;
        return c1767f != null ? c1767f : !this.f7657k.isEmpty() ? this.f7657k.getLast() : this.f7669w;
    }

    /* renamed from: T */
    public long m20983T() {
        C1764c c1764c = this.f7665s;
        return c1764c.f7677c == 0 ? this.f7621A / c1764c.f7676b : this.f7622B;
    }

    /* renamed from: U */
    public long m20982U() {
        C1764c c1764c = this.f7665s;
        return c1764c.f7677c == 0 ? this.f7623C / c1764c.f7678d : this.f7624D;
    }

    /* renamed from: V */
    private void m20981V() {
        this.f7655i.block();
        AudioTrack m20995H = m20995H();
        this.f7666t = m20995H;
        if (m20977Z(m20995H)) {
            m20965f0(this.f7666t);
            AudioTrack audioTrack = this.f7666t;
            C2545v0 c2545v0 = this.f7665s.f7675a;
            audioTrack.setOffloadDelayPadding(c2545v0.f10680B, c2545v0.f10681C);
        }
        this.f7642V = this.f7666t.getAudioSessionId();
        C1756v c1756v = this.f7656j;
        AudioTrack audioTrack2 = this.f7666t;
        C1764c c1764c = this.f7665s;
        c1756v.m21018t(audioTrack2, c1764c.f7677c == 2, c1764c.f7681g, c1764c.f7678d, c1764c.f7682h);
        m20957j0();
        int i = this.f7643W.f7609a;
        if (i != 0) {
            this.f7666t.attachAuxEffect(i);
            this.f7666t.setAuxEffectSendLevel(this.f7643W.f7610b);
        }
        this.f7627G = true;
    }

    /* renamed from: W */
    private static boolean m20980W(int i) {
        return (C2500p0.f10500a >= 24 && i == -6) || i == -32;
    }

    /* renamed from: X */
    private boolean m20979X() {
        return this.f7666t != null;
    }

    /* renamed from: Y */
    private static boolean m20978Y() {
        return C2500p0.f10500a >= 30 && C2500p0.f10503d.startsWith("Pixel");
    }

    /* renamed from: Z */
    private static boolean m20977Z(AudioTrack audioTrack) {
        return C2500p0.f10500a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* renamed from: a0 */
    private static boolean m20975a0(C2545v0 c2545v0, C1738n c1738n) {
        int m18289f;
        int m18452F;
        if (C2500p0.f10500a >= 29 && (m18289f = C2512x.m18289f((String) C2469f.m18567e(c2545v0.f10696l), c2545v0.f10693i)) != 0 && (m18452F = C2500p0.m18452F(c2545v0.f10709y)) != 0 && AudioManager.isOffloadedPlaybackSupported(m20992K(c2545v0.f10710z, m18452F, m18289f), c1738n.m21095a())) {
            return (c2545v0.f10680B == 0 && c2545v0.f10681C == 0) || m20978Y();
        }
        return false;
    }

    /* renamed from: b0 */
    private static boolean m20973b0(C2545v0 c2545v0, C1741o c1741o) {
        return m20989N(c2545v0, c1741o) != null;
    }

    /* renamed from: c0 */
    private void m20971c0() {
        if (!this.f7665s.m20918o()) {
            return;
        }
        this.f7646Z = true;
    }

    /* renamed from: d0 */
    private void m20969d0() {
        if (!this.f7639S) {
            this.f7639S = true;
            this.f7656j.m21030h(m20982U());
            this.f7666t.stop();
            this.f7672z = 0;
        }
    }

    /* renamed from: e0 */
    private void m20967e0(long j) {
        ByteBuffer byteBuffer;
        int length = this.f7630J.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f7631K[i - 1];
            } else {
                byteBuffer = this.f7632L;
                if (byteBuffer == null) {
                    byteBuffer = AbstractC1743q.f7551a;
                }
            }
            if (i == length) {
                m20945p0(byteBuffer, j);
            } else {
                AbstractC1743q abstractC1743q = this.f7630J[i];
                if (i > this.f7637Q) {
                    abstractC1743q.mo21007c(byteBuffer);
                }
                ByteBuffer mo21015a = abstractC1743q.mo21015a();
                this.f7631K[i] = mo21015a;
                if (mo21015a.hasRemaining()) {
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
    private void m20965f0(AudioTrack audioTrack) {
        if (this.f7660n == null) {
            this.f7660n = new C1770i();
        }
        this.f7660n.m20905a(audioTrack);
    }

    /* renamed from: g0 */
    private void m20963g0() {
        this.f7621A = 0L;
        this.f7622B = 0L;
        this.f7623C = 0L;
        this.f7624D = 0L;
        this.f7647a0 = false;
        this.f7625E = 0;
        this.f7669w = new C1767f(m20991L(), m20984S(), 0L, 0L, null);
        this.f7628H = 0L;
        this.f7668v = null;
        this.f7657k.clear();
        this.f7632L = null;
        this.f7633M = 0;
        this.f7634N = null;
        this.f7639S = false;
        this.f7638R = false;
        this.f7637Q = -1;
        this.f7671y = null;
        this.f7672z = 0;
        this.f7652f.m21121n();
        m20993J();
    }

    /* renamed from: h0 */
    private void m20961h0(C2090j1 c2090j1, boolean z) {
        C1767f m20985R = m20985R();
        if (!c2090j1.equals(m20985R.f7687a) || z != m20985R.f7688b) {
            C1767f c1767f = new C1767f(c2090j1, z, -9223372036854775807L, -9223372036854775807L, null);
            if (m20979X()) {
                this.f7668v = c1767f;
            } else {
                this.f7669w = c1767f;
            }
        }
    }

    /* renamed from: i0 */
    private void m20959i0(C2090j1 c2090j1) {
        if (m20979X()) {
            try {
                this.f7666t.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(c2090j1.f9065b).setPitch(c2090j1.f9066c).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                C2509u.m18302i("DefaultAudioSink", "Failed to set playback params", e);
            }
            c2090j1 = new C2090j1(this.f7666t.getPlaybackParams().getSpeed(), this.f7666t.getPlaybackParams().getPitch());
            this.f7656j.m21017u(c2090j1.f9065b);
        }
        this.f7670x = c2090j1;
    }

    /* renamed from: j0 */
    private void m20957j0() {
        if (!m20979X()) {
            return;
        }
        if (C2500p0.f10500a >= 21) {
            m20955k0(this.f7666t, this.f7629I);
        } else {
            m20953l0(this.f7666t, this.f7629I);
        }
    }

    /* renamed from: k0 */
    private static void m20955k0(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    /* renamed from: l0 */
    private static void m20953l0(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* renamed from: m0 */
    private void m20951m0() {
        AbstractC1743q[] abstractC1743qArr = this.f7665s.f7683i;
        ArrayList arrayList = new ArrayList();
        for (AbstractC1743q abstractC1743q : abstractC1743qArr) {
            if (abstractC1743q.mo21011f()) {
                arrayList.add(abstractC1743q);
            } else {
                abstractC1743q.flush();
            }
        }
        int size = arrayList.size();
        this.f7630J = (AbstractC1743q[]) arrayList.toArray(new AbstractC1743q[size]);
        this.f7631K = new ByteBuffer[size];
        m20993J();
    }

    /* renamed from: n0 */
    private boolean m20949n0() {
        return !this.f7644X && "audio/raw".equals(this.f7665s.f7675a.f10696l) && !m20947o0(this.f7665s.f7675a.f10679A);
    }

    /* renamed from: o0 */
    private boolean m20947o0(int i) {
        return this.f7650d && C2500p0.m18381o0(i);
    }

    /* renamed from: p0 */
    private void m20945p0(ByteBuffer byteBuffer, long j) {
        int m20943q0;
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.f7634N;
        boolean z = true;
        if (byteBuffer2 != null) {
            C2469f.m18571a(byteBuffer2 == byteBuffer);
        } else {
            this.f7634N = byteBuffer;
            if (C2500p0.f10500a < 21) {
                int remaining = byteBuffer.remaining();
                byte[] bArr = this.f7635O;
                if (bArr == null || bArr.length < remaining) {
                    this.f7635O = new byte[remaining];
                }
                int position = byteBuffer.position();
                byteBuffer.get(this.f7635O, 0, remaining);
                byteBuffer.position(position);
                this.f7636P = 0;
            }
        }
        int remaining2 = byteBuffer.remaining();
        if (C2500p0.f10500a < 21) {
            int m21035c = this.f7656j.m21035c(this.f7623C);
            if (m21035c > 0) {
                m20943q0 = this.f7666t.write(this.f7635O, this.f7636P, Math.min(remaining2, m21035c));
                if (m20943q0 > 0) {
                    this.f7636P += m20943q0;
                    byteBuffer.position(byteBuffer.position() + m20943q0);
                }
            } else {
                m20943q0 = 0;
            }
        } else if (this.f7644X) {
            C2469f.m18566f(j != -9223372036854775807L);
            m20943q0 = m20941r0(this.f7666t, byteBuffer, remaining2, j);
        } else {
            m20943q0 = m20943q0(this.f7666t, byteBuffer, remaining2);
        }
        this.f7645Y = SystemClock.elapsedRealtime();
        if (m20943q0 < 0) {
            boolean m20980W = m20980W(m20943q0);
            if (m20980W) {
                m20971c0();
            }
            AbstractC1749t.C1753d c1753d = new AbstractC1749t.C1753d(m20943q0, this.f7665s.f7675a, m20980W);
            AbstractC1749t.AbstractC1752c abstractC1752c = this.f7663q;
            if (abstractC1752c != null) {
                abstractC1752c.onAudioSinkError(c1753d);
            }
            if (c1753d.f7564b) {
                throw c1753d;
            }
            this.f7662p.m20911b(c1753d);
            return;
        }
        this.f7662p.m20912a();
        if (m20977Z(this.f7666t)) {
            long j2 = this.f7624D;
            if (j2 > 0) {
                this.f7647a0 = false;
            }
            if (this.f7640T && this.f7663q != null && m20943q0 < remaining2 && !this.f7647a0) {
                this.f7663q.mo21051c(this.f7656j.m21033e(j2));
            }
        }
        int i = this.f7665s.f7677c;
        if (i == 0) {
            this.f7623C += m20943q0;
        }
        if (m20943q0 != remaining2) {
            return;
        }
        if (i != 0) {
            if (byteBuffer != this.f7632L) {
                z = false;
            }
            C2469f.m18566f(z);
            this.f7624D += this.f7625E * this.f7633M;
        }
        this.f7634N = null;
    }

    /* renamed from: q0 */
    private static int m20943q0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    /* renamed from: r0 */
    private int m20941r0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (C2500p0.f10500a >= 26) {
            return audioTrack.write(byteBuffer, i, 1, j * 1000);
        }
        if (this.f7671y == null) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            this.f7671y = allocate;
            allocate.order(ByteOrder.BIG_ENDIAN);
            this.f7671y.putInt(1431633921);
        }
        if (this.f7672z == 0) {
            this.f7671y.putInt(4, i);
            this.f7671y.putLong(8, j * 1000);
            this.f7671y.position(0);
            this.f7672z = i;
        }
        int remaining = this.f7671y.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.f7671y, remaining, 1);
            if (write < 0) {
                this.f7672z = 0;
                return write;
            } else if (write < remaining) {
                return 0;
            }
        }
        int m20943q0 = m20943q0(audioTrack, byteBuffer, i);
        if (m20943q0 < 0) {
            this.f7672z = 0;
            return m20943q0;
        }
        this.f7672z -= m20943q0;
        return m20943q0;
    }

    /* renamed from: S */
    public boolean m20984S() {
        return m20985R().f7688b;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: a */
    public boolean mo20976a(C2545v0 c2545v0) {
        return mo20944q(c2545v0) != 0;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: b */
    public boolean mo20974b() {
        return !m20979X() || (this.f7638R && !mo20966f());
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: c */
    public C2090j1 mo20972c() {
        return this.f7658l ? this.f7670x : m20991L();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: d */
    public void mo20970d(C2090j1 c2090j1) {
        C2090j1 c2090j12 = new C2090j1(C2500p0.m18380p(c2090j1.f9065b, 0.1f, 8.0f), C2500p0.m18380p(c2090j1.f9066c, 0.1f, 8.0f));
        if (!this.f7658l || C2500p0.f10500a < 23) {
            m20961h0(c2090j12, m20984S());
        } else {
            m20959i0(c2090j12);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: e */
    public void mo20968e() {
        if (this.f7638R || !m20979X() || !m20994I()) {
            return;
        }
        m20969d0();
        this.f7638R = true;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: f */
    public boolean mo20966f() {
        return m20979X() && this.f7656j.m21029i(m20982U());
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    public void flush() {
        if (m20979X()) {
            m20963g0();
            if (this.f7656j.m21028j()) {
                this.f7666t.pause();
            }
            if (m20977Z(this.f7666t)) {
                ((C1770i) C2469f.m18567e(this.f7660n)).m20904b(this.f7666t);
            }
            AudioTrack audioTrack = this.f7666t;
            this.f7666t = null;
            if (C2500p0.f10500a < 21 && !this.f7641U) {
                this.f7642V = 0;
            }
            C1764c c1764c = this.f7664r;
            if (c1764c != null) {
                this.f7665s = c1764c;
                this.f7664r = null;
            }
            this.f7656j.m21020r();
            this.f7655i.close();
            new C1762a("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.f7662p.m20912a();
        this.f7661o.m20912a();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: g */
    public void mo20964g(int i) {
        if (this.f7642V != i) {
            this.f7642V = i;
            this.f7641U = i != 0;
            flush();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: h */
    public long mo20962h(boolean z) {
        if (!m20979X() || this.f7627G) {
            return Long.MIN_VALUE;
        }
        return m20996G(m20997F(Math.min(this.f7656j.m21034d(z), this.f7665s.m20924i(m20982U()))));
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: i */
    public void mo20960i() {
        if (this.f7644X) {
            this.f7644X = false;
            flush();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: j */
    public void mo20958j(C1738n c1738n) {
        if (this.f7667u.equals(c1738n)) {
            return;
        }
        this.f7667u = c1738n;
        if (this.f7644X) {
            return;
        }
        flush();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: k */
    public void mo20956k() {
        this.f7626F = true;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: l */
    public void mo20954l(float f) {
        if (this.f7629I != f) {
            this.f7629I = f;
            m20957j0();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: m */
    public void mo20952m() {
        C2469f.m18566f(C2500p0.f10500a >= 21);
        C2469f.m18566f(this.f7641U);
        if (!this.f7644X) {
            this.f7644X = true;
            flush();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: n */
    public void mo20950n() {
        this.f7640T = true;
        if (m20979X()) {
            this.f7656j.m21016v();
            this.f7666t.play();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: o */
    public boolean mo20948o(ByteBuffer byteBuffer, long j, int i) {
        ByteBuffer byteBuffer2 = this.f7632L;
        C2469f.m18571a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f7664r != null) {
            if (!m20994I()) {
                return false;
            }
            if (!this.f7664r.m20931b(this.f7665s)) {
                m20969d0();
                if (mo20966f()) {
                    return false;
                }
                flush();
            } else {
                this.f7665s = this.f7664r;
                this.f7664r = null;
                if (m20977Z(this.f7666t)) {
                    this.f7666t.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f7666t;
                    C2545v0 c2545v0 = this.f7665s.f7675a;
                    audioTrack.setOffloadDelayPadding(c2545v0.f10680B, c2545v0.f10681C);
                    this.f7647a0 = true;
                }
            }
            m20998E(j);
        }
        if (!m20979X()) {
            try {
                m20981V();
            } catch (AbstractC1749t.C1751b e) {
                if (e.f7561b) {
                    throw e;
                }
                this.f7661o.m20911b(e);
                return false;
            }
        }
        this.f7661o.m20912a();
        if (this.f7627G) {
            this.f7628H = Math.max(0L, j);
            this.f7626F = false;
            this.f7627G = false;
            if (this.f7658l && C2500p0.f10500a >= 23) {
                m20959i0(this.f7670x);
            }
            m20998E(j);
            if (this.f7640T) {
                mo20950n();
            }
        }
        if (!this.f7656j.m21026l(m20982U())) {
            return false;
        }
        if (this.f7632L == null) {
            C2469f.m18571a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            C1764c c1764c = this.f7665s;
            if (c1764c.f7677c != 0 && this.f7625E == 0) {
                int m20988O = m20988O(c1764c.f7681g, byteBuffer);
                this.f7625E = m20988O;
                if (m20988O == 0) {
                    return true;
                }
            }
            if (this.f7668v != null) {
                if (!m20994I()) {
                    return false;
                }
                m20998E(j);
                this.f7668v = null;
            }
            long m20919n = this.f7628H + this.f7665s.m20919n(m20983T() - this.f7652f.m21122m());
            if (!this.f7626F && Math.abs(m20919n - j) > 200000) {
                StringBuilder sb = new StringBuilder(80);
                sb.append("Discontinuity detected [expected ");
                sb.append(m20919n);
                sb.append(", got ");
                sb.append(j);
                sb.append("]");
                C2509u.m18308c("DefaultAudioSink", sb.toString());
                this.f7626F = true;
            }
            if (this.f7626F) {
                if (!m20994I()) {
                    return false;
                }
                long j2 = j - m20919n;
                this.f7628H += j2;
                this.f7626F = false;
                m20998E(j);
                AbstractC1749t.AbstractC1752c abstractC1752c = this.f7663q;
                if (abstractC1752c != null && j2 != 0) {
                    abstractC1752c.mo21050d();
                }
            }
            if (this.f7665s.f7677c == 0) {
                this.f7621A += byteBuffer.remaining();
            } else {
                this.f7622B += this.f7625E * i;
            }
            this.f7632L = byteBuffer;
            this.f7633M = i;
        }
        m20967e0(j);
        if (!this.f7632L.hasRemaining()) {
            this.f7632L = null;
            this.f7633M = 0;
            return true;
        } else if (!this.f7656j.m21027k(m20982U())) {
            return false;
        } else {
            C2509u.m18303h("DefaultAudioSink", "Resetting stalled audio track");
            flush();
            return true;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: p */
    public void mo20946p(AbstractC1749t.AbstractC1752c abstractC1752c) {
        this.f7663q = abstractC1752c;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    public void pause() {
        this.f7640T = false;
        if (!m20979X() || !this.f7656j.m21021q()) {
            return;
        }
        this.f7666t.pause();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: q */
    public int mo20944q(C2545v0 c2545v0) {
        if (!"audio/raw".equals(c2545v0.f10696l)) {
            return ((!this.f7659m || this.f7646Z || !m20975a0(c2545v0, this.f7667u)) && !m20973b0(c2545v0, this.f7648b)) ? 0 : 2;
        }
        boolean m18379p0 = C2500p0.m18379p0(c2545v0.f10679A);
        int i = c2545v0.f10679A;
        if (m18379p0) {
            return (i == 2 || (this.f7650d && i == 4)) ? 2 : 1;
        }
        StringBuilder sb = new StringBuilder(33);
        sb.append("Invalid PCM encoding: ");
        sb.append(i);
        C2509u.m18303h("DefaultAudioSink", sb.toString());
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: r */
    public void mo20942r(C2545v0 c2545v0, int i, int[] iArr) {
        AbstractC1743q[] abstractC1743qArr;
        int intValue;
        int i2;
        int i3;
        int intValue2;
        int i4;
        int i5;
        int[] iArr2;
        if ("audio/raw".equals(c2545v0.f10696l)) {
            C2469f.m18571a(C2500p0.m18379p0(c2545v0.f10679A));
            i2 = C2500p0.m18409a0(c2545v0.f10679A, c2545v0.f10709y);
            AbstractC1743q[] abstractC1743qArr2 = m20947o0(c2545v0.f10679A) ? this.f7654h : this.f7653g;
            this.f7652f.m21120o(c2545v0.f10680B, c2545v0.f10681C);
            if (C2500p0.f10500a < 21 && c2545v0.f10709y == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i6 = 0; i6 < 6; i6++) {
                    iArr2[i6] = i6;
                }
            } else {
                iArr2 = iArr;
            }
            this.f7651e.m21003m(iArr2);
            AbstractC1743q.C1744a c1744a = new AbstractC1743q.C1744a(c2545v0.f10710z, c2545v0.f10709y, c2545v0.f10679A);
            for (AbstractC1743q abstractC1743q : abstractC1743qArr2) {
                try {
                    AbstractC1743q.C1744a mo21013d = abstractC1743q.mo21013d(c1744a);
                    if (abstractC1743q.mo21011f()) {
                        c1744a = mo21013d;
                    }
                } catch (AbstractC1743q.C1745b e) {
                    throw new AbstractC1749t.C1750a(e, c2545v0);
                }
            }
            int i7 = c1744a.f7555d;
            i4 = c1744a.f7553b;
            intValue2 = C2500p0.m18452F(c1744a.f7554c);
            abstractC1743qArr = abstractC1743qArr2;
            intValue = i7;
            i3 = C2500p0.m18409a0(i7, c1744a.f7554c);
            i5 = 0;
        } else {
            AbstractC1743q[] abstractC1743qArr3 = new AbstractC1743q[0];
            int i8 = c2545v0.f10710z;
            if (!this.f7659m || !m20975a0(c2545v0, this.f7667u)) {
                Pair<Integer, Integer> m20989N = m20989N(c2545v0, this.f7648b);
                if (m20989N == null) {
                    String valueOf = String.valueOf(c2545v0);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 37);
                    sb.append("Unable to configure passthrough for: ");
                    sb.append(valueOf);
                    throw new AbstractC1749t.C1750a(sb.toString(), c2545v0);
                }
                abstractC1743qArr = abstractC1743qArr3;
                intValue = ((Integer) m20989N.first).intValue();
                i2 = -1;
                i3 = -1;
                intValue2 = ((Integer) m20989N.second).intValue();
                i4 = i8;
                i5 = 2;
            } else {
                abstractC1743qArr = abstractC1743qArr3;
                intValue = C2512x.m18289f((String) C2469f.m18567e(c2545v0.f10696l), c2545v0.f10693i);
                intValue2 = C2500p0.m18452F(c2545v0.f10709y);
                i2 = -1;
                i3 = -1;
                i4 = i8;
                i5 = 1;
            }
        }
        if (intValue == 0) {
            String valueOf2 = String.valueOf(c2545v0);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 48);
            sb2.append("Invalid output encoding (mode=");
            sb2.append(i5);
            sb2.append(") for: ");
            sb2.append(valueOf2);
            throw new AbstractC1749t.C1750a(sb2.toString(), c2545v0);
        } else if (intValue2 == 0) {
            String valueOf3 = String.valueOf(c2545v0);
            StringBuilder sb3 = new StringBuilder(valueOf3.length() + 54);
            sb3.append("Invalid output channel config (mode=");
            sb3.append(i5);
            sb3.append(") for: ");
            sb3.append(valueOf3);
            throw new AbstractC1749t.C1750a(sb3.toString(), c2545v0);
        } else {
            this.f7646Z = false;
            C1764c c1764c = new C1764c(c2545v0, i2, i5, i3, i4, intValue2, intValue, i, this.f7658l, abstractC1743qArr);
            if (m20979X()) {
                this.f7664r = c1764c;
            } else {
                this.f7665s = c1764c;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    public void reset() {
        flush();
        for (AbstractC1743q abstractC1743q : this.f7653g) {
            abstractC1743q.reset();
        }
        for (AbstractC1743q abstractC1743q2 : this.f7654h) {
            abstractC1743q2.reset();
        }
        this.f7640T = false;
        this.f7646Z = false;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: s */
    public void mo20940s() {
        if (C2500p0.f10500a < 25) {
            flush();
            return;
        }
        this.f7662p.m20912a();
        this.f7661o.m20912a();
        if (!m20979X()) {
            return;
        }
        m20963g0();
        if (this.f7656j.m21028j()) {
            this.f7666t.pause();
        }
        this.f7666t.flush();
        this.f7656j.m21020r();
        C1756v c1756v = this.f7656j;
        AudioTrack audioTrack = this.f7666t;
        C1764c c1764c = this.f7665s;
        c1756v.m21018t(audioTrack, c1764c.f7677c == 2, c1764c.f7681g, c1764c.f7678d, c1764c.f7682h);
        this.f7627G = true;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: t */
    public void mo20939t(boolean z) {
        m20961h0(m20991L(), z);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t
    /* renamed from: u */
    public void mo20938u(C1758w c1758w) {
        if (this.f7643W.equals(c1758w)) {
            return;
        }
        int i = c1758w.f7609a;
        float f = c1758w.f7610b;
        AudioTrack audioTrack = this.f7666t;
        if (audioTrack != null) {
            if (this.f7643W.f7609a != i) {
                audioTrack.attachAuxEffect(i);
            }
            if (i != 0) {
                this.f7666t.setAuxEffectSendLevel(f);
            }
        }
        this.f7643W = c1758w;
    }
}
