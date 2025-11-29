package p451h.p452k0.p459i;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7609q;
import p426f.p440x.p442c.C7610r;
import p451h.p452k0.C7687b;
import p451h.p452k0.p455e.AbstractC7709a;
import p451h.p452k0.p455e.C7711c;
import p451h.p452k0.p455e.C7712d;
import p451h.p452k0.p455e.C7713e;
import p451h.p452k0.p459i.C7798h;
import p451h.p452k0.p461k.C7837h;
import p466i.AbstractC7953g;
import p466i.AbstractC7954h;
import p466i.C7949f;
import p466i.C7955i;

/* renamed from: h.k0.i.f */
/* loaded from: classes2.dex */
public final class C7777f implements Closeable {

    /* renamed from: a */
    private static final C7814m f30632a;

    /* renamed from: b */
    public static final C7780c f30633b = new C7780c(null);

    /* renamed from: A */
    private final Socket f30634A;

    /* renamed from: B */
    private final C7807j f30635B;

    /* renamed from: C */
    private final C7784e f30636C;

    /* renamed from: D */
    private final Set<Integer> f30637D;

    /* renamed from: c */
    private final boolean f30638c;

    /* renamed from: d */
    private final AbstractC7781d f30639d;

    /* renamed from: e */
    private final Map<Integer, C7802i> f30640e = new LinkedHashMap();

    /* renamed from: f */
    private final String f30641f;

    /* renamed from: g */
    private int f30642g;

    /* renamed from: h */
    private int f30643h;

    /* renamed from: i */
    private boolean f30644i;

    /* renamed from: j */
    private final C7713e f30645j;

    /* renamed from: k */
    private final C7712d f30646k;

    /* renamed from: l */
    private final C7712d f30647l;

    /* renamed from: m */
    private final C7712d f30648m;

    /* renamed from: n */
    private final AbstractC7811l f30649n;

    /* renamed from: o */
    private long f30650o;

    /* renamed from: p */
    private long f30651p;

    /* renamed from: q */
    private long f30652q;

    /* renamed from: r */
    private long f30653r;

    /* renamed from: s */
    private long f30654s;

    /* renamed from: t */
    private long f30655t;

    /* renamed from: u */
    private final C7814m f30656u;

    /* renamed from: v */
    private C7814m f30657v;

    /* renamed from: w */
    private long f30658w;

    /* renamed from: x */
    private long f30659x;

    /* renamed from: y */
    private long f30660y;

    /* renamed from: z */
    private long f30661z;

    /* renamed from: h.k0.i.f$a */
    /* loaded from: classes2.dex */
    public static final class C7778a extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30662e;

        /* renamed from: f */
        final /* synthetic */ C7777f f30663f;

        /* renamed from: g */
        final /* synthetic */ long f30664g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7778a(String str, String str2, C7777f c7777f, long j) {
            super(str2, false, 2, null);
            this.f30662e = str;
            this.f30663f = c7777f;
            this.f30664g = j;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            boolean z;
            synchronized (this.f30663f) {
                if (this.f30663f.f30651p < this.f30663f.f30650o) {
                    z = true;
                } else {
                    this.f30663f.f30650o++;
                    z = false;
                }
            }
            C7777f c7777f = this.f30663f;
            if (z) {
                c7777f.m1234T(null);
                return -1L;
            }
            c7777f.m1201x0(false, 1, 0);
            return this.f30664g;
        }
    }

    /* renamed from: h.k0.i.f$b */
    /* loaded from: classes2.dex */
    public static final class C7779b {

        /* renamed from: a */
        public Socket f30665a;

        /* renamed from: b */
        public String f30666b;

        /* renamed from: c */
        public AbstractC7954h f30667c;

        /* renamed from: d */
        public AbstractC7953g f30668d;

        /* renamed from: e */
        private AbstractC7781d f30669e = AbstractC7781d.f30674a;

        /* renamed from: f */
        private AbstractC7811l f30670f = AbstractC7811l.f30804a;

        /* renamed from: g */
        private int f30671g;

        /* renamed from: h */
        private boolean f30672h;

        /* renamed from: i */
        private final C7713e f30673i;

        public C7779b(boolean z, C7713e c7713e) {
            C7603l.m1980e(c7713e, "taskRunner");
            this.f30672h = z;
            this.f30673i = c7713e;
        }

        /* renamed from: a */
        public final C7777f m1198a() {
            return new C7777f(this);
        }

        /* renamed from: b */
        public final boolean m1197b() {
            return this.f30672h;
        }

        /* renamed from: c */
        public final String m1196c() {
            String str = this.f30666b;
            if (str == null) {
                C7603l.m1968q("connectionName");
            }
            return str;
        }

        /* renamed from: d */
        public final AbstractC7781d m1195d() {
            return this.f30669e;
        }

        /* renamed from: e */
        public final int m1194e() {
            return this.f30671g;
        }

        /* renamed from: f */
        public final AbstractC7811l m1193f() {
            return this.f30670f;
        }

        /* renamed from: g */
        public final AbstractC7953g m1192g() {
            AbstractC7953g abstractC7953g = this.f30668d;
            if (abstractC7953g == null) {
                C7603l.m1968q("sink");
            }
            return abstractC7953g;
        }

        /* renamed from: h */
        public final Socket m1191h() {
            Socket socket = this.f30665a;
            if (socket == null) {
                C7603l.m1968q("socket");
            }
            return socket;
        }

        /* renamed from: i */
        public final AbstractC7954h m1190i() {
            AbstractC7954h abstractC7954h = this.f30667c;
            if (abstractC7954h == null) {
                C7603l.m1968q("source");
            }
            return abstractC7954h;
        }

        /* renamed from: j */
        public final C7713e m1189j() {
            return this.f30673i;
        }

        /* renamed from: k */
        public final C7779b m1188k(AbstractC7781d abstractC7781d) {
            C7603l.m1980e(abstractC7781d, "listener");
            this.f30669e = abstractC7781d;
            return this;
        }

        /* renamed from: l */
        public final C7779b m1187l(int i) {
            this.f30671g = i;
            return this;
        }

        /* renamed from: m */
        public final C7779b m1186m(Socket socket, String str, AbstractC7954h abstractC7954h, AbstractC7953g abstractC7953g) {
            StringBuilder sb;
            C7603l.m1980e(socket, "socket");
            C7603l.m1980e(str, "peerName");
            C7603l.m1980e(abstractC7954h, "source");
            C7603l.m1980e(abstractC7953g, "sink");
            this.f30665a = socket;
            if (this.f30672h) {
                sb = new StringBuilder();
                sb.append(C7687b.f30321i);
                sb.append(' ');
            } else {
                sb = new StringBuilder();
                sb.append("MockWebServer ");
            }
            sb.append(str);
            this.f30666b = sb.toString();
            this.f30667c = abstractC7954h;
            this.f30668d = abstractC7953g;
            return this;
        }
    }

    /* renamed from: h.k0.i.f$c */
    /* loaded from: classes2.dex */
    public static final class C7780c {
        private C7780c() {
        }

        public /* synthetic */ C7780c(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7814m m1185a() {
            return C7777f.f30632a;
        }
    }

    /* renamed from: h.k0.i.f$d */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7781d {

        /* renamed from: b */
        public static final C7783b f30675b = new C7783b(null);

        /* renamed from: a */
        public static final AbstractC7781d f30674a = new C7782a();

        /* renamed from: h.k0.i.f$d$a */
        /* loaded from: classes2.dex */
        public static final class C7782a extends AbstractC7781d {
            C7782a() {
            }

            @Override // p451h.p452k0.p459i.C7777f.AbstractC7781d
            /* renamed from: b */
            public void mo1183b(C7802i c7802i) {
                C7603l.m1980e(c7802i, "stream");
                c7802i.m1127d(EnumC7769b.REFUSED_STREAM, null);
            }
        }

        /* renamed from: h.k0.i.f$d$b */
        /* loaded from: classes2.dex */
        public static final class C7783b {
            private C7783b() {
            }

            public /* synthetic */ C7783b(C7598g c7598g) {
                this();
            }
        }

        /* renamed from: a */
        public void mo1184a(C7777f c7777f, C7814m c7814m) {
            C7603l.m1980e(c7777f, "connection");
            C7603l.m1980e(c7814m, "settings");
        }

        /* renamed from: b */
        public abstract void mo1183b(C7802i c7802i);
    }

    /* renamed from: h.k0.i.f$e */
    /* loaded from: classes2.dex */
    public final class C7784e implements C7798h.AbstractC7801c, AbstractC7567a<C7487r> {

        /* renamed from: a */
        private final C7798h f30676a;

        /* renamed from: b */
        final /* synthetic */ C7777f f30677b;

        /* renamed from: h.k0.i.f$e$a */
        /* loaded from: classes2.dex */
        public static final class C7785a extends AbstractC7709a {

            /* renamed from: e */
            final /* synthetic */ String f30678e;

            /* renamed from: f */
            final /* synthetic */ boolean f30679f;

            /* renamed from: g */
            final /* synthetic */ C7784e f30680g;

            /* renamed from: h */
            final /* synthetic */ C7610r f30681h;

            /* renamed from: i */
            final /* synthetic */ boolean f30682i;

            /* renamed from: j */
            final /* synthetic */ C7814m f30683j;

            /* renamed from: k */
            final /* synthetic */ C7609q f30684k;

            /* renamed from: l */
            final /* synthetic */ C7610r f30685l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7785a(String str, boolean z, String str2, boolean z2, C7784e c7784e, C7610r c7610r, boolean z3, C7814m c7814m, C7609q c7609q, C7610r c7610r2) {
                super(str2, z2);
                this.f30678e = str;
                this.f30679f = z;
                this.f30680g = c7784e;
                this.f30681h = c7610r;
                this.f30682i = z3;
                this.f30683j = c7814m;
                this.f30684k = c7609q;
                this.f30685l = c7610r2;
            }

            @Override // p451h.p452k0.p455e.AbstractC7709a
            /* renamed from: f */
            public long mo932f() {
                this.f30680g.f30677b.m1230X().mo1184a(this.f30680g.f30677b, (C7814m) this.f30681h.f29961a);
                return -1L;
            }
        }

        /* renamed from: h.k0.i.f$e$b */
        /* loaded from: classes2.dex */
        public static final class C7786b extends AbstractC7709a {

            /* renamed from: e */
            final /* synthetic */ String f30686e;

            /* renamed from: f */
            final /* synthetic */ boolean f30687f;

            /* renamed from: g */
            final /* synthetic */ C7802i f30688g;

            /* renamed from: h */
            final /* synthetic */ C7784e f30689h;

            /* renamed from: i */
            final /* synthetic */ C7802i f30690i;

            /* renamed from: j */
            final /* synthetic */ int f30691j;

            /* renamed from: k */
            final /* synthetic */ List f30692k;

            /* renamed from: l */
            final /* synthetic */ boolean f30693l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7786b(String str, boolean z, String str2, boolean z2, C7802i c7802i, C7784e c7784e, C7802i c7802i2, int i, List list, boolean z3) {
                super(str2, z2);
                this.f30686e = str;
                this.f30687f = z;
                this.f30688g = c7802i;
                this.f30689h = c7784e;
                this.f30690i = c7802i2;
                this.f30691j = i;
                this.f30692k = list;
                this.f30693l = z3;
            }

            @Override // p451h.p452k0.p455e.AbstractC7709a
            /* renamed from: f */
            public long mo932f() {
                try {
                    this.f30689h.f30677b.m1230X().mo1183b(this.f30688g);
                    return -1L;
                } catch (IOException e) {
                    C7837h m1008g = C7837h.f30844c.m1008g();
                    m1008g.m1020k("Http2Connection.Listener failure for " + this.f30689h.f30677b.m1232V(), 4, e);
                    try {
                        this.f30688g.m1127d(EnumC7769b.PROTOCOL_ERROR, e);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* renamed from: h.k0.i.f$e$c */
        /* loaded from: classes2.dex */
        public static final class C7787c extends AbstractC7709a {

            /* renamed from: e */
            final /* synthetic */ String f30694e;

            /* renamed from: f */
            final /* synthetic */ boolean f30695f;

            /* renamed from: g */
            final /* synthetic */ C7784e f30696g;

            /* renamed from: h */
            final /* synthetic */ int f30697h;

            /* renamed from: i */
            final /* synthetic */ int f30698i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7787c(String str, boolean z, String str2, boolean z2, C7784e c7784e, int i, int i2) {
                super(str2, z2);
                this.f30694e = str;
                this.f30695f = z;
                this.f30696g = c7784e;
                this.f30697h = i;
                this.f30698i = i2;
            }

            @Override // p451h.p452k0.p455e.AbstractC7709a
            /* renamed from: f */
            public long mo932f() {
                this.f30696g.f30677b.m1201x0(true, this.f30697h, this.f30698i);
                return -1L;
            }
        }

        /* renamed from: h.k0.i.f$e$d */
        /* loaded from: classes2.dex */
        public static final class C7788d extends AbstractC7709a {

            /* renamed from: e */
            final /* synthetic */ String f30699e;

            /* renamed from: f */
            final /* synthetic */ boolean f30700f;

            /* renamed from: g */
            final /* synthetic */ C7784e f30701g;

            /* renamed from: h */
            final /* synthetic */ boolean f30702h;

            /* renamed from: i */
            final /* synthetic */ C7814m f30703i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7788d(String str, boolean z, String str2, boolean z2, C7784e c7784e, boolean z3, C7814m c7814m) {
                super(str2, z2);
                this.f30699e = str;
                this.f30700f = z;
                this.f30701g = c7784e;
                this.f30702h = z3;
                this.f30703i = c7814m;
            }

            @Override // p451h.p452k0.p455e.AbstractC7709a
            /* renamed from: f */
            public long mo932f() {
                this.f30701g.m1182l(this.f30702h, this.f30703i);
                return -1L;
            }
        }

        public C7784e(C7777f c7777f, C7798h c7798h) {
            C7603l.m1980e(c7798h, "reader");
            this.f30677b = c7777f;
            this.f30676a = c7798h;
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: a */
        public void mo1145a() {
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7487r mo851b() {
            m1181m();
            return C7487r.f29901a;
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: c */
        public void mo1144c(boolean z, C7814m c7814m) {
            C7603l.m1980e(c7814m, "settings");
            String str = this.f30677b.m1232V() + " applyAndAckSettings";
            this.f30677b.f30646k.m1495i(new C7788d(str, true, str, true, this, z, c7814m), 0L);
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: d */
        public void mo1143d(boolean z, int i, int i2, List<C7771c> list) {
            C7603l.m1980e(list, "headerBlock");
            if (this.f30677b.m1213m0(i)) {
                this.f30677b.m1216j0(i, list, z);
                return;
            }
            synchronized (this.f30677b) {
                C7802i m1225b0 = this.f30677b.m1225b0(i);
                if (m1225b0 != null) {
                    C7487r c7487r = C7487r.f29901a;
                    m1225b0.m1107x(C7687b.m1630L(list), z);
                } else if (this.f30677b.f30644i) {
                } else {
                    if (i <= this.f30677b.m1231W()) {
                        return;
                    }
                    if (i % 2 == this.f30677b.m1229Y() % 2) {
                        return;
                    }
                    C7802i c7802i = new C7802i(i, this.f30677b, false, z, C7687b.m1630L(list));
                    this.f30677b.m1209p0(i);
                    this.f30677b.m1224c0().put(Integer.valueOf(i), c7802i);
                    String str = this.f30677b.m1232V() + '[' + i + "] onStream";
                    this.f30677b.f30645j.m1481i().m1495i(new C7786b(str, true, str, true, c7802i, this, m1225b0, i, list, z), 0L);
                }
            }
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: e */
        public void mo1142e(int i, long j) {
            Object obj;
            if (i == 0) {
                Object obj2 = this.f30677b;
                synchronized (obj2) {
                    C7777f c7777f = this.f30677b;
                    c7777f.f30661z = c7777f.m1222d0() + j;
                    C7777f c7777f2 = this.f30677b;
                    if (c7777f2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                    }
                    c7777f2.notifyAll();
                    C7487r c7487r = C7487r.f29901a;
                    obj = obj2;
                }
            } else {
                C7802i m1225b0 = this.f30677b.m1225b0(i);
                if (m1225b0 == null) {
                    return;
                }
                synchronized (m1225b0) {
                    m1225b0.m1130a(j);
                    C7487r c7487r2 = C7487r.f29901a;
                    obj = m1225b0;
                }
            }
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: f */
        public void mo1141f(boolean z, int i, AbstractC7954h abstractC7954h, int i2) {
            C7603l.m1980e(abstractC7954h, "source");
            if (this.f30677b.m1213m0(i)) {
                this.f30677b.m1217i0(i, abstractC7954h, i2, z);
                return;
            }
            C7802i m1225b0 = this.f30677b.m1225b0(i);
            if (m1225b0 == null) {
                this.f30677b.m1199z0(i, EnumC7769b.PROTOCOL_ERROR);
                long j = i2;
                this.f30677b.m1204u0(j);
                abstractC7954h.skip(j);
                return;
            }
            m1225b0.m1108w(abstractC7954h, i2);
            if (!z) {
                return;
            }
            m1225b0.m1107x(C7687b.f30314b, true);
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: g */
        public void mo1140g(boolean z, int i, int i2) {
            if (!z) {
                String str = this.f30677b.m1232V() + " ping";
                this.f30677b.f30646k.m1495i(new C7787c(str, true, str, true, this, i, i2), 0L);
                return;
            }
            synchronized (this.f30677b) {
                if (i == 1) {
                    this.f30677b.f30651p++;
                } else if (i != 2) {
                    if (i == 3) {
                        this.f30677b.f30654s++;
                        C7777f c7777f = this.f30677b;
                        if (c7777f == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                        }
                        c7777f.notifyAll();
                    }
                    C7487r c7487r = C7487r.f29901a;
                } else {
                    this.f30677b.f30653r++;
                }
            }
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: h */
        public void mo1139h(int i, int i2, int i3, boolean z) {
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: i */
        public void mo1138i(int i, EnumC7769b enumC7769b) {
            C7603l.m1980e(enumC7769b, "errorCode");
            if (this.f30677b.m1213m0(i)) {
                this.f30677b.m1214l0(i, enumC7769b);
                return;
            }
            C7802i m1211n0 = this.f30677b.m1211n0(i);
            if (m1211n0 == null) {
                return;
            }
            m1211n0.m1106y(enumC7769b);
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: j */
        public void mo1137j(int i, int i2, List<C7771c> list) {
            C7603l.m1980e(list, "requestHeaders");
            this.f30677b.m1215k0(i2, list);
        }

        @Override // p451h.p452k0.p459i.C7798h.AbstractC7801c
        /* renamed from: k */
        public void mo1136k(int i, EnumC7769b enumC7769b, C7955i c7955i) {
            int i2;
            C7802i[] c7802iArr;
            C7603l.m1980e(enumC7769b, "errorCode");
            C7603l.m1980e(c7955i, "debugData");
            c7955i.m635s();
            synchronized (this.f30677b) {
                Object[] array = this.f30677b.m1224c0().values().toArray(new C7802i[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                c7802iArr = (C7802i[]) array;
                this.f30677b.f30644i = true;
                C7487r c7487r = C7487r.f29901a;
            }
            for (C7802i c7802i : c7802iArr) {
                if (c7802i.m1121j() > i && c7802i.m1111t()) {
                    c7802i.m1106y(EnumC7769b.REFUSED_STREAM);
                    this.f30677b.m1211n0(c7802i.m1121j());
                }
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(8:(2:15|(10:17|18|19|20|21|22|23|24|25|26)(2:51|52))|20|21|22|23|24|25|26) */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d8, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
            r21.f30677b.m1234T(r0);
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m1182l(boolean z, C7814m c7814m) {
            C7777f c7777f;
            T t;
            T t2;
            C7603l.m1980e(c7814m, "settings");
            C7609q c7609q = new C7609q();
            C7610r c7610r = new C7610r();
            C7610r c7610r2 = new C7610r();
            synchronized (this.f30677b.m1221e0()) {
                C7777f c7777f2 = this.f30677b;
                synchronized (c7777f2) {
                    try {
                        C7814m m1227a0 = this.f30677b.m1227a0();
                        if (z) {
                            t = c7814m;
                        } else {
                            C7814m c7814m2 = new C7814m();
                            c7814m2.m1063g(m1227a0);
                            c7814m2.m1063g(c7814m);
                            C7487r c7487r = C7487r.f29901a;
                            t = c7814m2;
                        }
                        c7610r2.f29961a = t;
                        long m1067c = ((C7814m) t).m1067c() - m1227a0.m1067c();
                        c7609q.f29960a = m1067c;
                        try {
                            if (m1067c != 0 && !this.f30677b.m1224c0().isEmpty()) {
                                Object[] array = this.f30677b.m1224c0().values().toArray(new C7802i[0]);
                                if (array == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                                }
                                t2 = (C7802i[]) array;
                                c7610r.f29961a = t2;
                                this.f30677b.m1208q0((C7814m) c7610r2.f29961a);
                                String str = this.f30677b.m1232V() + " onSettings";
                                c7777f = c7777f2;
                                this.f30677b.f30648m.m1495i(new C7785a(str, true, str, true, this, c7610r2, z, c7814m, c7609q, c7610r), 0L);
                                C7487r c7487r2 = C7487r.f29901a;
                                this.f30677b.m1221e0().m1083b((C7814m) c7610r2.f29961a);
                                C7487r c7487r3 = C7487r.f29901a;
                            }
                            this.f30677b.f30648m.m1495i(new C7785a(str, true, str, true, this, c7610r2, z, c7814m, c7609q, c7610r), 0L);
                            C7487r c7487r22 = C7487r.f29901a;
                            this.f30677b.m1221e0().m1083b((C7814m) c7610r2.f29961a);
                            C7487r c7487r32 = C7487r.f29901a;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                        t2 = 0;
                        c7610r.f29961a = t2;
                        this.f30677b.m1208q0((C7814m) c7610r2.f29961a);
                        String str2 = this.f30677b.m1232V() + " onSettings";
                        c7777f = c7777f2;
                    } catch (Throwable th2) {
                        th = th2;
                        c7777f = c7777f2;
                    }
                }
            }
            T t3 = c7610r.f29961a;
            if (((C7802i[]) t3) != null) {
                C7802i[] c7802iArr = (C7802i[]) t3;
                C7603l.m1982c(c7802iArr);
                for (C7802i c7802i : c7802iArr) {
                    synchronized (c7802i) {
                        c7802i.m1130a(c7609q.f29960a);
                        C7487r c7487r4 = C7487r.f29901a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [h.k0.i.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, h.k0.i.h] */
        /* renamed from: m */
        public void m1181m() {
            EnumC7769b enumC7769b;
            EnumC7769b enumC7769b2 = EnumC7769b.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.f30676a.m1155n(this);
                    while (this.f30676a.m1156d(false, this)) {
                    }
                    EnumC7769b enumC7769b3 = EnumC7769b.NO_ERROR;
                    try {
                        this.f30677b.m1235S(enumC7769b3, EnumC7769b.CANCEL, null);
                        enumC7769b = enumC7769b3;
                    } catch (IOException e2) {
                        e = e2;
                        EnumC7769b enumC7769b4 = EnumC7769b.PROTOCOL_ERROR;
                        C7777f c7777f = this.f30677b;
                        c7777f.m1235S(enumC7769b4, enumC7769b4, e);
                        enumC7769b = c7777f;
                        enumC7769b2 = this.f30676a;
                        C7687b.m1608j(enumC7769b2);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f30677b.m1235S(enumC7769b, enumC7769b2, e);
                    C7687b.m1608j(this.f30676a);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                enumC7769b = enumC7769b2;
                this.f30677b.m1235S(enumC7769b, enumC7769b2, e);
                C7687b.m1608j(this.f30676a);
                throw th;
            }
            enumC7769b2 = this.f30676a;
            C7687b.m1608j(enumC7769b2);
        }
    }

    /* renamed from: h.k0.i.f$f */
    /* loaded from: classes2.dex */
    public static final class C7789f extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30704e;

        /* renamed from: f */
        final /* synthetic */ boolean f30705f;

        /* renamed from: g */
        final /* synthetic */ C7777f f30706g;

        /* renamed from: h */
        final /* synthetic */ int f30707h;

        /* renamed from: i */
        final /* synthetic */ C7949f f30708i;

        /* renamed from: j */
        final /* synthetic */ int f30709j;

        /* renamed from: k */
        final /* synthetic */ boolean f30710k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7789f(String str, boolean z, String str2, boolean z2, C7777f c7777f, int i, C7949f c7949f, int i2, boolean z3) {
            super(str2, z2);
            this.f30704e = str;
            this.f30705f = z;
            this.f30706g = c7777f;
            this.f30707h = i;
            this.f30708i = c7949f;
            this.f30709j = i2;
            this.f30710k = z3;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            try {
                boolean mo1070d = this.f30706g.f30649n.mo1070d(this.f30707h, this.f30708i, this.f30709j, this.f30710k);
                if (mo1070d) {
                    this.f30706g.m1221e0().m1087K(this.f30707h, EnumC7769b.CANCEL);
                }
                if (!mo1070d && !this.f30710k) {
                    return -1L;
                }
                synchronized (this.f30706g) {
                    this.f30706g.f30637D.remove(Integer.valueOf(this.f30707h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* renamed from: h.k0.i.f$g */
    /* loaded from: classes2.dex */
    public static final class C7790g extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30711e;

        /* renamed from: f */
        final /* synthetic */ boolean f30712f;

        /* renamed from: g */
        final /* synthetic */ C7777f f30713g;

        /* renamed from: h */
        final /* synthetic */ int f30714h;

        /* renamed from: i */
        final /* synthetic */ List f30715i;

        /* renamed from: j */
        final /* synthetic */ boolean f30716j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7790g(String str, boolean z, String str2, boolean z2, C7777f c7777f, int i, List list, boolean z3) {
            super(str2, z2);
            this.f30711e = str;
            this.f30712f = z;
            this.f30713g = c7777f;
            this.f30714h = i;
            this.f30715i = list;
            this.f30716j = z3;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            boolean mo1072b = this.f30713g.f30649n.mo1072b(this.f30714h, this.f30715i, this.f30716j);
            if (mo1072b) {
                try {
                    this.f30713g.m1221e0().m1087K(this.f30714h, EnumC7769b.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (mo1072b || this.f30716j) {
                synchronized (this.f30713g) {
                    this.f30713g.f30637D.remove(Integer.valueOf(this.f30714h));
                }
                return -1L;
            }
            return -1L;
        }
    }

    /* renamed from: h.k0.i.f$h */
    /* loaded from: classes2.dex */
    public static final class C7791h extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30717e;

        /* renamed from: f */
        final /* synthetic */ boolean f30718f;

        /* renamed from: g */
        final /* synthetic */ C7777f f30719g;

        /* renamed from: h */
        final /* synthetic */ int f30720h;

        /* renamed from: i */
        final /* synthetic */ List f30721i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7791h(String str, boolean z, String str2, boolean z2, C7777f c7777f, int i, List list) {
            super(str2, z2);
            this.f30717e = str;
            this.f30718f = z;
            this.f30719g = c7777f;
            this.f30720h = i;
            this.f30721i = list;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            if (this.f30719g.f30649n.mo1073a(this.f30720h, this.f30721i)) {
                try {
                    this.f30719g.m1221e0().m1087K(this.f30720h, EnumC7769b.CANCEL);
                    synchronized (this.f30719g) {
                        this.f30719g.f30637D.remove(Integer.valueOf(this.f30720h));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            }
            return -1L;
        }
    }

    /* renamed from: h.k0.i.f$i */
    /* loaded from: classes2.dex */
    public static final class C7792i extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30722e;

        /* renamed from: f */
        final /* synthetic */ boolean f30723f;

        /* renamed from: g */
        final /* synthetic */ C7777f f30724g;

        /* renamed from: h */
        final /* synthetic */ int f30725h;

        /* renamed from: i */
        final /* synthetic */ EnumC7769b f30726i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7792i(String str, boolean z, String str2, boolean z2, C7777f c7777f, int i, EnumC7769b enumC7769b) {
            super(str2, z2);
            this.f30722e = str;
            this.f30723f = z;
            this.f30724g = c7777f;
            this.f30725h = i;
            this.f30726i = enumC7769b;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            this.f30724g.f30649n.mo1071c(this.f30725h, this.f30726i);
            synchronized (this.f30724g) {
                this.f30724g.f30637D.remove(Integer.valueOf(this.f30725h));
                C7487r c7487r = C7487r.f29901a;
            }
            return -1L;
        }
    }

    /* renamed from: h.k0.i.f$j */
    /* loaded from: classes2.dex */
    public static final class C7793j extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30727e;

        /* renamed from: f */
        final /* synthetic */ boolean f30728f;

        /* renamed from: g */
        final /* synthetic */ C7777f f30729g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7793j(String str, boolean z, String str2, boolean z2, C7777f c7777f) {
            super(str2, z2);
            this.f30727e = str;
            this.f30728f = z;
            this.f30729g = c7777f;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            this.f30729g.m1201x0(false, 2, 0);
            return -1L;
        }
    }

    /* renamed from: h.k0.i.f$k */
    /* loaded from: classes2.dex */
    public static final class C7794k extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30730e;

        /* renamed from: f */
        final /* synthetic */ boolean f30731f;

        /* renamed from: g */
        final /* synthetic */ C7777f f30732g;

        /* renamed from: h */
        final /* synthetic */ int f30733h;

        /* renamed from: i */
        final /* synthetic */ EnumC7769b f30734i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7794k(String str, boolean z, String str2, boolean z2, C7777f c7777f, int i, EnumC7769b enumC7769b) {
            super(str2, z2);
            this.f30730e = str;
            this.f30731f = z;
            this.f30732g = c7777f;
            this.f30733h = i;
            this.f30734i = enumC7769b;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            try {
                this.f30732g.m1200y0(this.f30733h, this.f30734i);
                return -1L;
            } catch (IOException e) {
                this.f30732g.m1234T(e);
                return -1L;
            }
        }
    }

    /* renamed from: h.k0.i.f$l */
    /* loaded from: classes2.dex */
    public static final class C7795l extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30735e;

        /* renamed from: f */
        final /* synthetic */ boolean f30736f;

        /* renamed from: g */
        final /* synthetic */ C7777f f30737g;

        /* renamed from: h */
        final /* synthetic */ int f30738h;

        /* renamed from: i */
        final /* synthetic */ long f30739i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7795l(String str, boolean z, String str2, boolean z2, C7777f c7777f, int i, long j) {
            super(str2, z2);
            this.f30735e = str;
            this.f30736f = z;
            this.f30737g = c7777f;
            this.f30738h = i;
            this.f30739i = j;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            try {
                this.f30737g.m1221e0().m1085M(this.f30738h, this.f30739i);
                return -1L;
            } catch (IOException e) {
                this.f30737g.m1234T(e);
                return -1L;
            }
        }
    }

    static {
        C7814m c7814m = new C7814m();
        c7814m.m1062h(7, 65535);
        c7814m.m1062h(5, 16384);
        f30632a = c7814m;
    }

    public C7777f(C7779b c7779b) {
        C7814m c7814m;
        C7603l.m1980e(c7779b, "builder");
        boolean m1197b = c7779b.m1197b();
        this.f30638c = m1197b;
        this.f30639d = c7779b.m1195d();
        String m1196c = c7779b.m1196c();
        this.f30641f = m1196c;
        this.f30643h = c7779b.m1197b() ? 3 : 2;
        C7713e m1189j = c7779b.m1189j();
        this.f30645j = m1189j;
        C7712d m1481i = m1189j.m1481i();
        this.f30646k = m1481i;
        this.f30647l = m1189j.m1481i();
        this.f30648m = m1189j.m1481i();
        this.f30649n = c7779b.m1193f();
        C7814m c7814m2 = new C7814m();
        if (c7779b.m1197b()) {
            c7814m2.m1062h(7, 16777216);
        }
        C7487r c7487r = C7487r.f29901a;
        this.f30656u = c7814m2;
        this.f30657v = f30632a;
        this.f30661z = c7814m.m1067c();
        this.f30634A = c7779b.m1191h();
        this.f30635B = new C7807j(c7779b.m1192g(), m1197b);
        this.f30636C = new C7784e(this, new C7798h(c7779b.m1190i(), m1197b));
        this.f30637D = new LinkedHashSet();
        if (c7779b.m1194e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(c7779b.m1194e());
            String str = m1196c + " ping";
            m1481i.m1495i(new C7778a(str, str, this, nanos), nanos);
        }
    }

    /* renamed from: T */
    public final void m1234T(IOException iOException) {
        EnumC7769b enumC7769b = EnumC7769b.PROTOCOL_ERROR;
        m1235S(enumC7769b, enumC7769b, iOException);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048 A[Catch: all -> 0x0081, TryCatch #1 {, blocks: (B:4:0x0006, B:22:0x0053, B:24:0x0056, B:30:0x005c, B:32:0x0061, B:33:0x006f, B:34:0x007a, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002a, B:14:0x0032, B:18:0x0042, B:20:0x0048, B:21:0x0051, B:36:0x007b, B:37:0x0080), top: B:3:0x0006 }] */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C7802i m1219g0(int i, List<C7771c> list, boolean z) {
        int i2;
        C7802i c7802i;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.f30635B) {
            synchronized (this) {
                if (this.f30643h > 1073741823) {
                    m1207r0(EnumC7769b.REFUSED_STREAM);
                }
                if (this.f30644i) {
                    throw new C7768a();
                }
                i2 = this.f30643h;
                this.f30643h = i2 + 2;
                c7802i = new C7802i(i2, this, z3, false, null);
                if (z && this.f30660y < this.f30661z && c7802i.m1113r() < c7802i.m1114q()) {
                    z2 = false;
                    if (c7802i.m1110u()) {
                        this.f30640e.put(Integer.valueOf(i2), c7802i);
                    }
                    C7487r c7487r = C7487r.f29901a;
                }
                z2 = true;
                if (c7802i.m1110u()) {
                }
                C7487r c7487r2 = C7487r.f29901a;
            }
            if (i == 0) {
                this.f30635B.m1091G(z3, i2, list);
            } else if (!(true ^ this.f30638c)) {
                throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());
            } else {
                this.f30635B.m1088J(i, i2, list);
            }
        }
        if (z2) {
            this.f30635B.flush();
        }
        return c7802i;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m1205t0(C7777f c7777f, boolean z, C7713e c7713e, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            c7713e = C7713e.f30422a;
        }
        c7777f.m1206s0(z, c7713e);
    }

    /* renamed from: A0 */
    public final void m1251A0(int i, long j) {
        String str = this.f30641f + '[' + i + "] windowUpdate";
        this.f30646k.m1495i(new C7795l(str, true, str, true, this, i, j), 0L);
    }

    /* renamed from: S */
    public final void m1235S(EnumC7769b enumC7769b, EnumC7769b enumC7769b2, IOException iOException) {
        int i;
        C7603l.m1980e(enumC7769b, "connectionCode");
        C7603l.m1980e(enumC7769b2, "streamCode");
        if (C7687b.f30320h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        try {
            m1207r0(enumC7769b);
        } catch (IOException unused) {
        }
        C7802i[] c7802iArr = null;
        synchronized (this) {
            if (!this.f30640e.isEmpty()) {
                Object[] array = this.f30640e.values().toArray(new C7802i[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                c7802iArr = (C7802i[]) array;
                this.f30640e.clear();
            }
            C7487r c7487r = C7487r.f29901a;
        }
        if (c7802iArr != null) {
            for (C7802i c7802i : c7802iArr) {
                try {
                    c7802i.m1127d(enumC7769b2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f30635B.close();
        } catch (IOException unused3) {
        }
        try {
            this.f30634A.close();
        } catch (IOException unused4) {
        }
        this.f30646k.m1490n();
        this.f30647l.m1490n();
        this.f30648m.m1490n();
    }

    /* renamed from: U */
    public final boolean m1233U() {
        return this.f30638c;
    }

    /* renamed from: V */
    public final String m1232V() {
        return this.f30641f;
    }

    /* renamed from: W */
    public final int m1231W() {
        return this.f30642g;
    }

    /* renamed from: X */
    public final AbstractC7781d m1230X() {
        return this.f30639d;
    }

    /* renamed from: Y */
    public final int m1229Y() {
        return this.f30643h;
    }

    /* renamed from: Z */
    public final C7814m m1228Z() {
        return this.f30656u;
    }

    /* renamed from: a0 */
    public final C7814m m1227a0() {
        return this.f30657v;
    }

    /* renamed from: b0 */
    public final synchronized C7802i m1225b0(int i) {
        return this.f30640e.get(Integer.valueOf(i));
    }

    /* renamed from: c0 */
    public final Map<Integer, C7802i> m1224c0() {
        return this.f30640e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m1235S(EnumC7769b.NO_ERROR, EnumC7769b.CANCEL, null);
    }

    /* renamed from: d0 */
    public final long m1222d0() {
        return this.f30661z;
    }

    /* renamed from: e0 */
    public final C7807j m1221e0() {
        return this.f30635B;
    }

    /* renamed from: f0 */
    public final synchronized boolean m1220f0(long j) {
        if (this.f30644i) {
            return false;
        }
        if (this.f30653r < this.f30652q) {
            if (j >= this.f30655t) {
                return false;
            }
        }
        return true;
    }

    public final void flush() {
        this.f30635B.flush();
    }

    /* renamed from: h0 */
    public final C7802i m1218h0(List<C7771c> list, boolean z) {
        C7603l.m1980e(list, "requestHeaders");
        return m1219g0(0, list, z);
    }

    /* renamed from: i0 */
    public final void m1217i0(int i, AbstractC7954h abstractC7954h, int i2, boolean z) {
        C7603l.m1980e(abstractC7954h, "source");
        C7949f c7949f = new C7949f();
        long j = i2;
        abstractC7954h.mo540y(j);
        abstractC7954h.mo352c(c7949f, j);
        String str = this.f30641f + '[' + i + "] onData";
        this.f30647l.m1495i(new C7789f(str, true, str, true, this, i, c7949f, i2, z), 0L);
    }

    /* renamed from: j0 */
    public final void m1216j0(int i, List<C7771c> list, boolean z) {
        C7603l.m1980e(list, "requestHeaders");
        String str = this.f30641f + '[' + i + "] onHeaders";
        this.f30647l.m1495i(new C7790g(str, true, str, true, this, i, list, z), 0L);
    }

    /* renamed from: k0 */
    public final void m1215k0(int i, List<C7771c> list) {
        C7603l.m1980e(list, "requestHeaders");
        synchronized (this) {
            if (this.f30637D.contains(Integer.valueOf(i))) {
                m1199z0(i, EnumC7769b.PROTOCOL_ERROR);
                return;
            }
            this.f30637D.add(Integer.valueOf(i));
            String str = this.f30641f + '[' + i + "] onRequest";
            this.f30647l.m1495i(new C7791h(str, true, str, true, this, i, list), 0L);
        }
    }

    /* renamed from: l0 */
    public final void m1214l0(int i, EnumC7769b enumC7769b) {
        C7603l.m1980e(enumC7769b, "errorCode");
        String str = this.f30641f + '[' + i + "] onReset";
        this.f30647l.m1495i(new C7792i(str, true, str, true, this, i, enumC7769b), 0L);
    }

    /* renamed from: m0 */
    public final boolean m1213m0(int i) {
        return i != 0 && (i & 1) == 0;
    }

    /* renamed from: n0 */
    public final synchronized C7802i m1211n0(int i) {
        C7802i remove;
        remove = this.f30640e.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    /* renamed from: o0 */
    public final void m1210o0() {
        synchronized (this) {
            long j = this.f30653r;
            long j2 = this.f30652q;
            if (j < j2) {
                return;
            }
            this.f30652q = j2 + 1;
            this.f30655t = System.nanoTime() + 1000000000;
            C7487r c7487r = C7487r.f29901a;
            String str = this.f30641f + " ping";
            this.f30646k.m1495i(new C7793j(str, true, str, true, this), 0L);
        }
    }

    /* renamed from: p0 */
    public final void m1209p0(int i) {
        this.f30642g = i;
    }

    /* renamed from: q0 */
    public final void m1208q0(C7814m c7814m) {
        C7603l.m1980e(c7814m, "<set-?>");
        this.f30657v = c7814m;
    }

    /* renamed from: r0 */
    public final void m1207r0(EnumC7769b enumC7769b) {
        C7603l.m1980e(enumC7769b, "statusCode");
        synchronized (this.f30635B) {
            synchronized (this) {
                if (this.f30644i) {
                    return;
                }
                this.f30644i = true;
                int i = this.f30642g;
                C7487r c7487r = C7487r.f29901a;
                this.f30635B.m1092F(i, enumC7769b, C7687b.f30313a);
            }
        }
    }

    /* renamed from: s0 */
    public final void m1206s0(boolean z, C7713e c7713e) {
        C7603l.m1980e(c7713e, "taskRunner");
        if (z) {
            this.f30635B.m1082d();
            this.f30635B.m1086L(this.f30656u);
            int m1067c = this.f30656u.m1067c();
            if (m1067c != 65535) {
                this.f30635B.m1085M(0, m1067c - 65535);
            }
        }
        C7712d m1481i = c7713e.m1481i();
        String str = this.f30641f;
        m1481i.m1495i(new C7711c(this.f30636C, str, true, str, true), 0L);
    }

    /* renamed from: u0 */
    public final synchronized void m1204u0(long j) {
        long j2 = this.f30658w + j;
        this.f30658w = j2;
        long j3 = j2 - this.f30659x;
        if (j3 >= this.f30656u.m1067c() / 2) {
            m1251A0(0, j3);
            this.f30659x += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.f30635B.m1090H());
        r6 = r3;
        r8.f30660y += r6;
        r4 = p426f.C7487r.f29901a;
     */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1203v0(int i, boolean z, C7949f c7949f, long j) {
        int min;
        long j2;
        if (j == 0) {
            this.f30635B.m1081n(z, i, c7949f, 0);
            return;
        }
        loop0: while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        long j3 = this.f30660y;
                        long j4 = this.f30661z;
                        if (j3 < j4) {
                            break;
                        } else if (!this.f30640e.containsKey(Integer.valueOf(i))) {
                            break loop0;
                        } else {
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
            }
            j -= j2;
            this.f30635B.m1081n(z && j == 0, i, c7949f, min);
        }
    }

    /* renamed from: w0 */
    public final void m1202w0(int i, boolean z, List<C7771c> list) {
        C7603l.m1980e(list, "alternating");
        this.f30635B.m1091G(z, i, list);
    }

    /* renamed from: x0 */
    public final void m1201x0(boolean z, int i, int i2) {
        try {
            this.f30635B.m1089I(z, i, i2);
        } catch (IOException e) {
            m1234T(e);
        }
    }

    /* renamed from: y0 */
    public final void m1200y0(int i, EnumC7769b enumC7769b) {
        C7603l.m1980e(enumC7769b, "statusCode");
        this.f30635B.m1087K(i, enumC7769b);
    }

    /* renamed from: z0 */
    public final void m1199z0(int i, EnumC7769b enumC7769b) {
        C7603l.m1980e(enumC7769b, "errorCode");
        String str = this.f30641f + '[' + i + "] writeSynReset";
        this.f30646k.m1495i(new C7794k(str, true, str, true, this, i, enumC7769b), 0L);
    }
}
