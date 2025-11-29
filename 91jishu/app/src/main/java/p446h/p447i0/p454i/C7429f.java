package p446h.p447i0.p454i;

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
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7266p;
import p421f.p435x.p437c.C7267q;
import p446h.p447i0.C7340b;
import p446h.p447i0.p450e.AbstractC7362a;
import p446h.p447i0.p450e.C7364c;
import p446h.p447i0.p450e.C7365d;
import p446h.p447i0.p450e.C7366e;
import p446h.p447i0.p454i.C7450h;
import p446h.p447i0.p456k.C7489h;
import p460i.AbstractC7587g;
import p460i.AbstractC7588h;
import p460i.C7584f;
import p460i.C7589i;

/* renamed from: h.i0.i.f */
/* loaded from: classes2.dex */
public final class C7429f implements Closeable {

    /* renamed from: a */
    private static final C7466m f29869a;

    /* renamed from: b */
    public static final C7432c f29870b = new C7432c(null);

    /* renamed from: A */
    private final Socket f29871A;

    /* renamed from: B */
    private final C7459j f29872B;

    /* renamed from: C */
    private final C7436e f29873C;

    /* renamed from: D */
    private final Set<Integer> f29874D;

    /* renamed from: c */
    private final boolean f29875c;

    /* renamed from: d */
    private final AbstractC7433d f29876d;

    /* renamed from: e */
    private final Map<Integer, C7454i> f29877e = new LinkedHashMap();

    /* renamed from: f */
    private final String f29878f;

    /* renamed from: g */
    private int f29879g;

    /* renamed from: h */
    private int f29880h;

    /* renamed from: i */
    private boolean f29881i;

    /* renamed from: j */
    private final C7366e f29882j;

    /* renamed from: k */
    private final C7365d f29883k;

    /* renamed from: l */
    private final C7365d f29884l;

    /* renamed from: m */
    private final C7365d f29885m;

    /* renamed from: n */
    private final AbstractC7463l f29886n;

    /* renamed from: o */
    private long f29887o;

    /* renamed from: p */
    private long f29888p;

    /* renamed from: q */
    private long f29889q;

    /* renamed from: r */
    private long f29890r;

    /* renamed from: s */
    private long f29891s;

    /* renamed from: t */
    private long f29892t;

    /* renamed from: u */
    private final C7466m f29893u;

    /* renamed from: v */
    private C7466m f29894v;

    /* renamed from: w */
    private long f29895w;

    /* renamed from: x */
    private long f29896x;

    /* renamed from: y */
    private long f29897y;

    /* renamed from: z */
    private long f29898z;

    /* renamed from: h.i0.i.f$a */
    /* loaded from: classes2.dex */
    public static final class C7430a extends AbstractC7362a {

        /* renamed from: e */
        final /* synthetic */ String f29899e;

        /* renamed from: f */
        final /* synthetic */ C7429f f29900f;

        /* renamed from: g */
        final /* synthetic */ long f29901g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7430a(String str, String str2, C7429f c7429f, long j) {
            super(str2, false, 2, null);
            this.f29899e = str;
            this.f29900f = c7429f;
            this.f29901g = j;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            boolean z;
            synchronized (this.f29900f) {
                if (this.f29900f.f29888p < this.f29900f.f29887o) {
                    z = true;
                } else {
                    this.f29900f.f29887o++;
                    z = false;
                }
            }
            C7429f c7429f = this.f29900f;
            if (z) {
                c7429f.m1136R(null);
                return -1L;
            }
            c7429f.m1103v0(false, 1, 0);
            return this.f29901g;
        }
    }

    /* renamed from: h.i0.i.f$b */
    /* loaded from: classes2.dex */
    public static final class C7431b {

        /* renamed from: a */
        public Socket f29902a;

        /* renamed from: b */
        public String f29903b;

        /* renamed from: c */
        public AbstractC7588h f29904c;

        /* renamed from: d */
        public AbstractC7587g f29905d;

        /* renamed from: e */
        private AbstractC7433d f29906e = AbstractC7433d.f29911a;

        /* renamed from: f */
        private AbstractC7463l f29907f = AbstractC7463l.f30041a;

        /* renamed from: g */
        private int f29908g;

        /* renamed from: h */
        private boolean f29909h;

        /* renamed from: i */
        private final C7366e f29910i;

        public C7431b(boolean z, C7366e c7366e) {
            C7261l.m1863e(c7366e, "taskRunner");
            this.f29909h = z;
            this.f29910i = c7366e;
        }

        /* renamed from: a */
        public final C7429f m1099a() {
            return new C7429f(this);
        }

        /* renamed from: b */
        public final boolean m1098b() {
            return this.f29909h;
        }

        /* renamed from: c */
        public final String m1097c() {
            String str = this.f29903b;
            if (str == null) {
                C7261l.m1851q("connectionName");
            }
            return str;
        }

        /* renamed from: d */
        public final AbstractC7433d m1096d() {
            return this.f29906e;
        }

        /* renamed from: e */
        public final int m1095e() {
            return this.f29908g;
        }

        /* renamed from: f */
        public final AbstractC7463l m1094f() {
            return this.f29907f;
        }

        /* renamed from: g */
        public final AbstractC7587g m1093g() {
            AbstractC7587g abstractC7587g = this.f29905d;
            if (abstractC7587g == null) {
                C7261l.m1851q("sink");
            }
            return abstractC7587g;
        }

        /* renamed from: h */
        public final Socket m1092h() {
            Socket socket = this.f29902a;
            if (socket == null) {
                C7261l.m1851q("socket");
            }
            return socket;
        }

        /* renamed from: i */
        public final AbstractC7588h m1091i() {
            AbstractC7588h abstractC7588h = this.f29904c;
            if (abstractC7588h == null) {
                C7261l.m1851q("source");
            }
            return abstractC7588h;
        }

        /* renamed from: j */
        public final C7366e m1090j() {
            return this.f29910i;
        }

        /* renamed from: k */
        public final C7431b m1089k(AbstractC7433d abstractC7433d) {
            C7261l.m1863e(abstractC7433d, "listener");
            this.f29906e = abstractC7433d;
            return this;
        }

        /* renamed from: l */
        public final C7431b m1088l(int i) {
            this.f29908g = i;
            return this;
        }

        /* renamed from: m */
        public final C7431b m1087m(Socket socket, String str, AbstractC7588h abstractC7588h, AbstractC7587g abstractC7587g) {
            StringBuilder sb;
            C7261l.m1863e(socket, "socket");
            C7261l.m1863e(str, "peerName");
            C7261l.m1863e(abstractC7588h, "source");
            C7261l.m1863e(abstractC7587g, "sink");
            this.f29902a = socket;
            if (this.f29909h) {
                sb = new StringBuilder();
                sb.append(C7340b.f29561i);
                sb.append(' ');
            } else {
                sb = new StringBuilder();
                sb.append("MockWebServer ");
            }
            sb.append(str);
            this.f29903b = sb.toString();
            this.f29904c = abstractC7588h;
            this.f29905d = abstractC7587g;
            return this;
        }
    }

    /* renamed from: h.i0.i.f$c */
    /* loaded from: classes2.dex */
    public static final class C7432c {
        private C7432c() {
        }

        public /* synthetic */ C7432c(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7466m m1086a() {
            return C7429f.f29869a;
        }
    }

    /* renamed from: h.i0.i.f$d */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7433d {

        /* renamed from: b */
        public static final C7435b f29912b = new C7435b(null);

        /* renamed from: a */
        public static final AbstractC7433d f29911a = new C7434a();

        /* renamed from: h.i0.i.f$d$a */
        /* loaded from: classes2.dex */
        public static final class C7434a extends AbstractC7433d {
            C7434a() {
            }

            @Override // p446h.p447i0.p454i.C7429f.AbstractC7433d
            /* renamed from: b */
            public void mo1084b(C7454i c7454i) {
                C7261l.m1863e(c7454i, "stream");
                c7454i.m1027d(EnumC7421b.REFUSED_STREAM, null);
            }
        }

        /* renamed from: h.i0.i.f$d$b */
        /* loaded from: classes2.dex */
        public static final class C7435b {
            private C7435b() {
            }

            public /* synthetic */ C7435b(C7256g c7256g) {
                this();
            }
        }

        /* renamed from: a */
        public void mo1085a(C7429f c7429f, C7466m c7466m) {
            C7261l.m1863e(c7429f, "connection");
            C7261l.m1863e(c7466m, "settings");
        }

        /* renamed from: b */
        public abstract void mo1084b(C7454i c7454i);
    }

    /* renamed from: h.i0.i.f$e */
    /* loaded from: classes2.dex */
    public final class C7436e implements C7450h.AbstractC7453c, AbstractC7225a<C7145r> {

        /* renamed from: a */
        private final C7450h f29913a;

        /* renamed from: b */
        final /* synthetic */ C7429f f29914b;

        /* renamed from: h.i0.i.f$e$a */
        /* loaded from: classes2.dex */
        public static final class C7437a extends AbstractC7362a {

            /* renamed from: e */
            final /* synthetic */ String f29915e;

            /* renamed from: f */
            final /* synthetic */ boolean f29916f;

            /* renamed from: g */
            final /* synthetic */ C7436e f29917g;

            /* renamed from: h */
            final /* synthetic */ C7267q f29918h;

            /* renamed from: i */
            final /* synthetic */ boolean f29919i;

            /* renamed from: j */
            final /* synthetic */ C7466m f29920j;

            /* renamed from: k */
            final /* synthetic */ C7266p f29921k;

            /* renamed from: l */
            final /* synthetic */ C7267q f29922l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7437a(String str, boolean z, String str2, boolean z2, C7436e c7436e, C7267q c7267q, boolean z3, C7466m c7466m, C7266p c7266p, C7267q c7267q2) {
                super(str2, z2);
                this.f29915e = str;
                this.f29916f = z;
                this.f29917g = c7436e;
                this.f29918h = c7267q;
                this.f29919i = z3;
                this.f29920j = c7466m;
                this.f29921k = c7266p;
                this.f29922l = c7267q2;
            }

            @Override // p446h.p447i0.p450e.AbstractC7362a
            /* renamed from: f */
            public long mo1081f() {
                this.f29917g.f29914b.m1132V().mo1085a(this.f29917g.f29914b, (C7466m) this.f29918h.f29202a);
                return -1L;
            }
        }

        /* renamed from: h.i0.i.f$e$b */
        /* loaded from: classes2.dex */
        public static final class C7438b extends AbstractC7362a {

            /* renamed from: e */
            final /* synthetic */ String f29923e;

            /* renamed from: f */
            final /* synthetic */ boolean f29924f;

            /* renamed from: g */
            final /* synthetic */ C7454i f29925g;

            /* renamed from: h */
            final /* synthetic */ C7436e f29926h;

            /* renamed from: i */
            final /* synthetic */ C7454i f29927i;

            /* renamed from: j */
            final /* synthetic */ int f29928j;

            /* renamed from: k */
            final /* synthetic */ List f29929k;

            /* renamed from: l */
            final /* synthetic */ boolean f29930l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7438b(String str, boolean z, String str2, boolean z2, C7454i c7454i, C7436e c7436e, C7454i c7454i2, int i, List list, boolean z3) {
                super(str2, z2);
                this.f29923e = str;
                this.f29924f = z;
                this.f29925g = c7454i;
                this.f29926h = c7436e;
                this.f29927i = c7454i2;
                this.f29928j = i;
                this.f29929k = list;
                this.f29930l = z3;
            }

            @Override // p446h.p447i0.p450e.AbstractC7362a
            /* renamed from: f */
            public long mo1081f() {
                try {
                    this.f29926h.f29914b.m1132V().mo1084b(this.f29925g);
                    return -1L;
                } catch (IOException e) {
                    C7489h m908g = C7489h.f30081c.m908g();
                    m908g.m920k("Http2Connection.Listener failure for " + this.f29926h.f29914b.m1134T(), 4, e);
                    try {
                        this.f29925g.m1027d(EnumC7421b.PROTOCOL_ERROR, e);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* renamed from: h.i0.i.f$e$c */
        /* loaded from: classes2.dex */
        public static final class C7439c extends AbstractC7362a {

            /* renamed from: e */
            final /* synthetic */ String f29931e;

            /* renamed from: f */
            final /* synthetic */ boolean f29932f;

            /* renamed from: g */
            final /* synthetic */ C7436e f29933g;

            /* renamed from: h */
            final /* synthetic */ int f29934h;

            /* renamed from: i */
            final /* synthetic */ int f29935i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7439c(String str, boolean z, String str2, boolean z2, C7436e c7436e, int i, int i2) {
                super(str2, z2);
                this.f29931e = str;
                this.f29932f = z;
                this.f29933g = c7436e;
                this.f29934h = i;
                this.f29935i = i2;
            }

            @Override // p446h.p447i0.p450e.AbstractC7362a
            /* renamed from: f */
            public long mo1081f() {
                this.f29933g.f29914b.m1103v0(true, this.f29934h, this.f29935i);
                return -1L;
            }
        }

        /* renamed from: h.i0.i.f$e$d */
        /* loaded from: classes2.dex */
        public static final class C7440d extends AbstractC7362a {

            /* renamed from: e */
            final /* synthetic */ String f29936e;

            /* renamed from: f */
            final /* synthetic */ boolean f29937f;

            /* renamed from: g */
            final /* synthetic */ C7436e f29938g;

            /* renamed from: h */
            final /* synthetic */ boolean f29939h;

            /* renamed from: i */
            final /* synthetic */ C7466m f29940i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7440d(String str, boolean z, String str2, boolean z2, C7436e c7436e, boolean z3, C7466m c7466m) {
                super(str2, z2);
                this.f29936e = str;
                this.f29937f = z;
                this.f29938g = c7436e;
                this.f29939h = z3;
                this.f29940i = c7466m;
            }

            @Override // p446h.p447i0.p450e.AbstractC7362a
            /* renamed from: f */
            public long mo1081f() {
                this.f29938g.m1083l(this.f29939h, this.f29940i);
                return -1L;
            }
        }

        public C7436e(C7429f c7429f, C7450h c7450h) {
            C7261l.m1863e(c7450h, "reader");
            this.f29914b = c7429f;
            this.f29913a = c7450h;
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: a */
        public void mo1045a() {
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7145r mo803b() {
            m1082m();
            return C7145r.f29143a;
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: c */
        public void mo1044c(boolean z, C7466m c7466m) {
            C7261l.m1863e(c7466m, "settings");
            String str = this.f29914b.m1134T() + " applyAndAckSettings";
            this.f29914b.f29883k.m1393i(new C7440d(str, true, str, true, this, z, c7466m), 0L);
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: d */
        public void mo1043d(boolean z, int i, int i2, List<C7423c> list) {
            C7261l.m1863e(list, "headerBlock");
            if (this.f29914b.m1115k0(i)) {
                this.f29914b.m1118h0(i, list, z);
                return;
            }
            synchronized (this.f29914b) {
                C7454i m1128Z = this.f29914b.m1128Z(i);
                if (m1128Z != null) {
                    C7145r c7145r = C7145r.f29143a;
                    m1128Z.m1007x(C7340b.m1526L(list), z);
                } else if (this.f29914b.f29881i) {
                } else {
                    if (i <= this.f29914b.m1133U()) {
                        return;
                    }
                    if (i % 2 == this.f29914b.m1131W() % 2) {
                        return;
                    }
                    C7454i c7454i = new C7454i(i, this.f29914b, false, z, C7340b.m1526L(list));
                    this.f29914b.m1111n0(i);
                    this.f29914b.m1127a0().put(Integer.valueOf(i), c7454i);
                    String str = this.f29914b.m1134T() + '[' + i + "] onStream";
                    this.f29914b.f29882j.m1379i().m1393i(new C7438b(str, true, str, true, c7454i, this, m1128Z, i, list, z), 0L);
                }
            }
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: e */
        public void mo1042e(int i, long j) {
            Object obj;
            if (i == 0) {
                Object obj2 = this.f29914b;
                synchronized (obj2) {
                    C7429f c7429f = this.f29914b;
                    c7429f.f29898z = c7429f.m1125b0() + j;
                    C7429f c7429f2 = this.f29914b;
                    if (c7429f2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                    }
                    c7429f2.notifyAll();
                    C7145r c7145r = C7145r.f29143a;
                    obj = obj2;
                }
            } else {
                C7454i m1128Z = this.f29914b.m1128Z(i);
                if (m1128Z == null) {
                    return;
                }
                synchronized (m1128Z) {
                    m1128Z.m1030a(j);
                    C7145r c7145r2 = C7145r.f29143a;
                    obj = m1128Z;
                }
            }
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: f */
        public void mo1041f(boolean z, int i, AbstractC7588h abstractC7588h, int i2) {
            C7261l.m1863e(abstractC7588h, "source");
            if (this.f29914b.m1115k0(i)) {
                this.f29914b.m1119g0(i, abstractC7588h, i2, z);
                return;
            }
            C7454i m1128Z = this.f29914b.m1128Z(i);
            if (m1128Z == null) {
                this.f29914b.m1101x0(i, EnumC7421b.PROTOCOL_ERROR);
                long j = i2;
                this.f29914b.m1106s0(j);
                abstractC7588h.skip(j);
                return;
            }
            m1128Z.m1008w(abstractC7588h, i2);
            if (!z) {
                return;
            }
            m1128Z.m1007x(C7340b.f29554b, true);
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: g */
        public void mo1040g(boolean z, int i, int i2) {
            if (!z) {
                String str = this.f29914b.m1134T() + " ping";
                this.f29914b.f29883k.m1393i(new C7439c(str, true, str, true, this, i, i2), 0L);
                return;
            }
            synchronized (this.f29914b) {
                if (i == 1) {
                    this.f29914b.f29888p++;
                } else if (i != 2) {
                    if (i == 3) {
                        this.f29914b.f29891s++;
                        C7429f c7429f = this.f29914b;
                        if (c7429f == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                        }
                        c7429f.notifyAll();
                    }
                    C7145r c7145r = C7145r.f29143a;
                } else {
                    this.f29914b.f29890r++;
                }
            }
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: h */
        public void mo1039h(int i, int i2, int i3, boolean z) {
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: i */
        public void mo1038i(int i, EnumC7421b enumC7421b) {
            C7261l.m1863e(enumC7421b, "errorCode");
            if (this.f29914b.m1115k0(i)) {
                this.f29914b.m1116j0(i, enumC7421b);
                return;
            }
            C7454i m1113l0 = this.f29914b.m1113l0(i);
            if (m1113l0 == null) {
                return;
            }
            m1113l0.m1006y(enumC7421b);
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: j */
        public void mo1037j(int i, int i2, List<C7423c> list) {
            C7261l.m1863e(list, "requestHeaders");
            this.f29914b.m1117i0(i2, list);
        }

        @Override // p446h.p447i0.p454i.C7450h.AbstractC7453c
        /* renamed from: k */
        public void mo1036k(int i, EnumC7421b enumC7421b, C7589i c7589i) {
            int i2;
            C7454i[] c7454iArr;
            C7261l.m1863e(enumC7421b, "errorCode");
            C7261l.m1863e(c7589i, "debugData");
            c7589i.m597s();
            synchronized (this.f29914b) {
                Object[] array = this.f29914b.m1127a0().values().toArray(new C7454i[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                c7454iArr = (C7454i[]) array;
                this.f29914b.f29881i = true;
                C7145r c7145r = C7145r.f29143a;
            }
            for (C7454i c7454i : c7454iArr) {
                if (c7454i.m1021j() > i && c7454i.m1011t()) {
                    c7454i.m1006y(EnumC7421b.REFUSED_STREAM);
                    this.f29914b.m1113l0(c7454i.m1021j());
                }
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(8:(2:15|(10:17|18|19|20|21|22|23|24|25|26)(2:51|52))|20|21|22|23|24|25|26) */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d8, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
            r21.f29914b.m1136R(r0);
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m1083l(boolean z, C7466m c7466m) {
            C7429f c7429f;
            T t;
            T t2;
            C7261l.m1863e(c7466m, "settings");
            C7266p c7266p = new C7266p();
            C7267q c7267q = new C7267q();
            C7267q c7267q2 = new C7267q();
            synchronized (this.f29914b.m1124c0()) {
                C7429f c7429f2 = this.f29914b;
                synchronized (c7429f2) {
                    try {
                        C7466m m1129Y = this.f29914b.m1129Y();
                        if (z) {
                            t = c7466m;
                        } else {
                            C7466m c7466m2 = new C7466m();
                            c7466m2.m963g(m1129Y);
                            c7466m2.m963g(c7466m);
                            C7145r c7145r = C7145r.f29143a;
                            t = c7466m2;
                        }
                        c7267q2.f29202a = t;
                        long m967c = ((C7466m) t).m967c() - m1129Y.m967c();
                        c7266p.f29201a = m967c;
                        try {
                            if (m967c != 0 && !this.f29914b.m1127a0().isEmpty()) {
                                Object[] array = this.f29914b.m1127a0().values().toArray(new C7454i[0]);
                                if (array == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                                }
                                t2 = (C7454i[]) array;
                                c7267q.f29202a = t2;
                                this.f29914b.m1110o0((C7466m) c7267q2.f29202a);
                                String str = this.f29914b.m1134T() + " onSettings";
                                c7429f = c7429f2;
                                this.f29914b.f29885m.m1393i(new C7437a(str, true, str, true, this, c7267q2, z, c7466m, c7266p, c7267q), 0L);
                                C7145r c7145r2 = C7145r.f29143a;
                                this.f29914b.m1124c0().m983b((C7466m) c7267q2.f29202a);
                                C7145r c7145r3 = C7145r.f29143a;
                            }
                            this.f29914b.f29885m.m1393i(new C7437a(str, true, str, true, this, c7267q2, z, c7466m, c7266p, c7267q), 0L);
                            C7145r c7145r22 = C7145r.f29143a;
                            this.f29914b.m1124c0().m983b((C7466m) c7267q2.f29202a);
                            C7145r c7145r32 = C7145r.f29143a;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                        t2 = 0;
                        c7267q.f29202a = t2;
                        this.f29914b.m1110o0((C7466m) c7267q2.f29202a);
                        String str2 = this.f29914b.m1134T() + " onSettings";
                        c7429f = c7429f2;
                    } catch (Throwable th2) {
                        th = th2;
                        c7429f = c7429f2;
                    }
                }
            }
            T t3 = c7267q.f29202a;
            if (((C7454i[]) t3) != null) {
                C7454i[] c7454iArr = (C7454i[]) t3;
                C7261l.m1865c(c7454iArr);
                for (C7454i c7454i : c7454iArr) {
                    synchronized (c7454i) {
                        c7454i.m1030a(c7266p.f29201a);
                        C7145r c7145r4 = C7145r.f29143a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [h.i0.i.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [h.i0.i.h, java.io.Closeable] */
        /* renamed from: m */
        public void m1082m() {
            EnumC7421b enumC7421b;
            EnumC7421b enumC7421b2 = EnumC7421b.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.f29913a.m1055l(this);
                    while (this.f29913a.m1056d(false, this)) {
                    }
                    EnumC7421b enumC7421b3 = EnumC7421b.NO_ERROR;
                    try {
                        this.f29914b.m1137Q(enumC7421b3, EnumC7421b.CANCEL, null);
                        enumC7421b = enumC7421b3;
                    } catch (IOException e2) {
                        e = e2;
                        EnumC7421b enumC7421b4 = EnumC7421b.PROTOCOL_ERROR;
                        C7429f c7429f = this.f29914b;
                        c7429f.m1137Q(enumC7421b4, enumC7421b4, e);
                        enumC7421b = c7429f;
                        enumC7421b2 = this.f29913a;
                        C7340b.m1506j(enumC7421b2);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f29914b.m1137Q(enumC7421b, enumC7421b2, e);
                    C7340b.m1506j(this.f29913a);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                enumC7421b = enumC7421b2;
                this.f29914b.m1137Q(enumC7421b, enumC7421b2, e);
                C7340b.m1506j(this.f29913a);
                throw th;
            }
            enumC7421b2 = this.f29913a;
            C7340b.m1506j(enumC7421b2);
        }
    }

    /* renamed from: h.i0.i.f$f */
    /* loaded from: classes2.dex */
    public static final class C7441f extends AbstractC7362a {

        /* renamed from: e */
        final /* synthetic */ String f29941e;

        /* renamed from: f */
        final /* synthetic */ boolean f29942f;

        /* renamed from: g */
        final /* synthetic */ C7429f f29943g;

        /* renamed from: h */
        final /* synthetic */ int f29944h;

        /* renamed from: i */
        final /* synthetic */ C7584f f29945i;

        /* renamed from: j */
        final /* synthetic */ int f29946j;

        /* renamed from: k */
        final /* synthetic */ boolean f29947k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7441f(String str, boolean z, String str2, boolean z2, C7429f c7429f, int i, C7584f c7584f, int i2, boolean z3) {
            super(str2, z2);
            this.f29941e = str;
            this.f29942f = z;
            this.f29943g = c7429f;
            this.f29944h = i;
            this.f29945i = c7584f;
            this.f29946j = i2;
            this.f29947k = z3;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            try {
                boolean mo970d = this.f29943g.f29886n.mo970d(this.f29944h, this.f29945i, this.f29946j, this.f29947k);
                if (mo970d) {
                    this.f29943g.m1124c0().m987I(this.f29944h, EnumC7421b.CANCEL);
                }
                if (!mo970d && !this.f29947k) {
                    return -1L;
                }
                synchronized (this.f29943g) {
                    this.f29943g.f29874D.remove(Integer.valueOf(this.f29944h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* renamed from: h.i0.i.f$g */
    /* loaded from: classes2.dex */
    public static final class C7442g extends AbstractC7362a {

        /* renamed from: e */
        final /* synthetic */ String f29948e;

        /* renamed from: f */
        final /* synthetic */ boolean f29949f;

        /* renamed from: g */
        final /* synthetic */ C7429f f29950g;

        /* renamed from: h */
        final /* synthetic */ int f29951h;

        /* renamed from: i */
        final /* synthetic */ List f29952i;

        /* renamed from: j */
        final /* synthetic */ boolean f29953j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7442g(String str, boolean z, String str2, boolean z2, C7429f c7429f, int i, List list, boolean z3) {
            super(str2, z2);
            this.f29948e = str;
            this.f29949f = z;
            this.f29950g = c7429f;
            this.f29951h = i;
            this.f29952i = list;
            this.f29953j = z3;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            boolean mo972b = this.f29950g.f29886n.mo972b(this.f29951h, this.f29952i, this.f29953j);
            if (mo972b) {
                try {
                    this.f29950g.m1124c0().m987I(this.f29951h, EnumC7421b.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (mo972b || this.f29953j) {
                synchronized (this.f29950g) {
                    this.f29950g.f29874D.remove(Integer.valueOf(this.f29951h));
                }
                return -1L;
            }
            return -1L;
        }
    }

    /* renamed from: h.i0.i.f$h */
    /* loaded from: classes2.dex */
    public static final class C7443h extends AbstractC7362a {

        /* renamed from: e */
        final /* synthetic */ String f29954e;

        /* renamed from: f */
        final /* synthetic */ boolean f29955f;

        /* renamed from: g */
        final /* synthetic */ C7429f f29956g;

        /* renamed from: h */
        final /* synthetic */ int f29957h;

        /* renamed from: i */
        final /* synthetic */ List f29958i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7443h(String str, boolean z, String str2, boolean z2, C7429f c7429f, int i, List list) {
            super(str2, z2);
            this.f29954e = str;
            this.f29955f = z;
            this.f29956g = c7429f;
            this.f29957h = i;
            this.f29958i = list;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            if (this.f29956g.f29886n.mo973a(this.f29957h, this.f29958i)) {
                try {
                    this.f29956g.m1124c0().m987I(this.f29957h, EnumC7421b.CANCEL);
                    synchronized (this.f29956g) {
                        this.f29956g.f29874D.remove(Integer.valueOf(this.f29957h));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            }
            return -1L;
        }
    }

    /* renamed from: h.i0.i.f$i */
    /* loaded from: classes2.dex */
    public static final class C7444i extends AbstractC7362a {

        /* renamed from: e */
        final /* synthetic */ String f29959e;

        /* renamed from: f */
        final /* synthetic */ boolean f29960f;

        /* renamed from: g */
        final /* synthetic */ C7429f f29961g;

        /* renamed from: h */
        final /* synthetic */ int f29962h;

        /* renamed from: i */
        final /* synthetic */ EnumC7421b f29963i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7444i(String str, boolean z, String str2, boolean z2, C7429f c7429f, int i, EnumC7421b enumC7421b) {
            super(str2, z2);
            this.f29959e = str;
            this.f29960f = z;
            this.f29961g = c7429f;
            this.f29962h = i;
            this.f29963i = enumC7421b;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            this.f29961g.f29886n.mo971c(this.f29962h, this.f29963i);
            synchronized (this.f29961g) {
                this.f29961g.f29874D.remove(Integer.valueOf(this.f29962h));
                C7145r c7145r = C7145r.f29143a;
            }
            return -1L;
        }
    }

    /* renamed from: h.i0.i.f$j */
    /* loaded from: classes2.dex */
    public static final class C7445j extends AbstractC7362a {

        /* renamed from: e */
        final /* synthetic */ String f29964e;

        /* renamed from: f */
        final /* synthetic */ boolean f29965f;

        /* renamed from: g */
        final /* synthetic */ C7429f f29966g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7445j(String str, boolean z, String str2, boolean z2, C7429f c7429f) {
            super(str2, z2);
            this.f29964e = str;
            this.f29965f = z;
            this.f29966g = c7429f;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            this.f29966g.m1103v0(false, 2, 0);
            return -1L;
        }
    }

    /* renamed from: h.i0.i.f$k */
    /* loaded from: classes2.dex */
    public static final class C7446k extends AbstractC7362a {

        /* renamed from: e */
        final /* synthetic */ String f29967e;

        /* renamed from: f */
        final /* synthetic */ boolean f29968f;

        /* renamed from: g */
        final /* synthetic */ C7429f f29969g;

        /* renamed from: h */
        final /* synthetic */ int f29970h;

        /* renamed from: i */
        final /* synthetic */ EnumC7421b f29971i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7446k(String str, boolean z, String str2, boolean z2, C7429f c7429f, int i, EnumC7421b enumC7421b) {
            super(str2, z2);
            this.f29967e = str;
            this.f29968f = z;
            this.f29969g = c7429f;
            this.f29970h = i;
            this.f29971i = enumC7421b;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            try {
                this.f29969g.m1102w0(this.f29970h, this.f29971i);
                return -1L;
            } catch (IOException e) {
                this.f29969g.m1136R(e);
                return -1L;
            }
        }
    }

    /* renamed from: h.i0.i.f$l */
    /* loaded from: classes2.dex */
    public static final class C7447l extends AbstractC7362a {

        /* renamed from: e */
        final /* synthetic */ String f29972e;

        /* renamed from: f */
        final /* synthetic */ boolean f29973f;

        /* renamed from: g */
        final /* synthetic */ C7429f f29974g;

        /* renamed from: h */
        final /* synthetic */ int f29975h;

        /* renamed from: i */
        final /* synthetic */ long f29976i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7447l(String str, boolean z, String str2, boolean z2, C7429f c7429f, int i, long j) {
            super(str2, z2);
            this.f29972e = str;
            this.f29973f = z;
            this.f29974g = c7429f;
            this.f29975h = i;
            this.f29976i = j;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            try {
                this.f29974g.m1124c0().m985K(this.f29975h, this.f29976i);
                return -1L;
            } catch (IOException e) {
                this.f29974g.m1136R(e);
                return -1L;
            }
        }
    }

    static {
        C7466m c7466m = new C7466m();
        c7466m.m962h(7, 65535);
        c7466m.m962h(5, 16384);
        f29869a = c7466m;
    }

    public C7429f(C7431b c7431b) {
        C7466m c7466m;
        C7261l.m1863e(c7431b, "builder");
        boolean m1098b = c7431b.m1098b();
        this.f29875c = m1098b;
        this.f29876d = c7431b.m1096d();
        String m1097c = c7431b.m1097c();
        this.f29878f = m1097c;
        this.f29880h = c7431b.m1098b() ? 3 : 2;
        C7366e m1090j = c7431b.m1090j();
        this.f29882j = m1090j;
        C7365d m1379i = m1090j.m1379i();
        this.f29883k = m1379i;
        this.f29884l = m1090j.m1379i();
        this.f29885m = m1090j.m1379i();
        this.f29886n = c7431b.m1094f();
        C7466m c7466m2 = new C7466m();
        if (c7431b.m1098b()) {
            c7466m2.m962h(7, 16777216);
        }
        C7145r c7145r = C7145r.f29143a;
        this.f29893u = c7466m2;
        this.f29894v = f29869a;
        this.f29898z = c7466m.m967c();
        this.f29871A = c7431b.m1092h();
        this.f29872B = new C7459j(c7431b.m1093g(), m1098b);
        this.f29873C = new C7436e(this, new C7450h(c7431b.m1091i(), m1098b));
        this.f29874D = new LinkedHashSet();
        if (c7431b.m1095e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(c7431b.m1095e());
            String str = m1097c + " ping";
            m1379i.m1393i(new C7430a(str, str, this, nanos), nanos);
        }
    }

    /* renamed from: R */
    public final void m1136R(IOException iOException) {
        EnumC7421b enumC7421b = EnumC7421b.PROTOCOL_ERROR;
        m1137Q(enumC7421b, enumC7421b, iOException);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048 A[Catch: all -> 0x0081, TryCatch #1 {, blocks: (B:4:0x0006, B:22:0x0053, B:24:0x0056, B:30:0x005c, B:32:0x0061, B:33:0x006f, B:34:0x007a, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002a, B:14:0x0032, B:18:0x0042, B:20:0x0048, B:21:0x0051, B:36:0x007b, B:37:0x0080), top: B:3:0x0006 }] */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C7454i m1121e0(int i, List<C7423c> list, boolean z) {
        int i2;
        C7454i c7454i;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.f29872B) {
            synchronized (this) {
                if (this.f29880h > 1073741823) {
                    m1109p0(EnumC7421b.REFUSED_STREAM);
                }
                if (this.f29881i) {
                    throw new C7420a();
                }
                i2 = this.f29880h;
                this.f29880h = i2 + 2;
                c7454i = new C7454i(i2, this, z3, false, null);
                if (z && this.f29897y < this.f29898z && c7454i.m1013r() < c7454i.m1014q()) {
                    z2 = false;
                    if (c7454i.m1010u()) {
                        this.f29877e.put(Integer.valueOf(i2), c7454i);
                    }
                    C7145r c7145r = C7145r.f29143a;
                }
                z2 = true;
                if (c7454i.m1010u()) {
                }
                C7145r c7145r2 = C7145r.f29143a;
            }
            if (i == 0) {
                this.f29872B.m991E(z3, i2, list);
            } else if (!(true ^ this.f29875c)) {
                throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());
            } else {
                this.f29872B.m988H(i, i2, list);
            }
        }
        if (z2) {
            this.f29872B.flush();
        }
        return c7454i;
    }

    /* renamed from: r0 */
    public static /* synthetic */ void m1107r0(C7429f c7429f, boolean z, C7366e c7366e, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            c7366e = C7366e.f29662a;
        }
        c7429f.m1108q0(z, c7366e);
    }

    /* renamed from: Q */
    public final void m1137Q(EnumC7421b enumC7421b, EnumC7421b enumC7421b2, IOException iOException) {
        int i;
        C7261l.m1863e(enumC7421b, "connectionCode");
        C7261l.m1863e(enumC7421b2, "streamCode");
        if (C7340b.f29560h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        try {
            m1109p0(enumC7421b);
        } catch (IOException unused) {
        }
        C7454i[] c7454iArr = null;
        synchronized (this) {
            if (!this.f29877e.isEmpty()) {
                Object[] array = this.f29877e.values().toArray(new C7454i[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                c7454iArr = (C7454i[]) array;
                this.f29877e.clear();
            }
            C7145r c7145r = C7145r.f29143a;
        }
        if (c7454iArr != null) {
            for (C7454i c7454i : c7454iArr) {
                try {
                    c7454i.m1027d(enumC7421b2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f29872B.close();
        } catch (IOException unused3) {
        }
        try {
            this.f29871A.close();
        } catch (IOException unused4) {
        }
        this.f29883k.m1388n();
        this.f29884l.m1388n();
        this.f29885m.m1388n();
    }

    /* renamed from: S */
    public final boolean m1135S() {
        return this.f29875c;
    }

    /* renamed from: T */
    public final String m1134T() {
        return this.f29878f;
    }

    /* renamed from: U */
    public final int m1133U() {
        return this.f29879g;
    }

    /* renamed from: V */
    public final AbstractC7433d m1132V() {
        return this.f29876d;
    }

    /* renamed from: W */
    public final int m1131W() {
        return this.f29880h;
    }

    /* renamed from: X */
    public final C7466m m1130X() {
        return this.f29893u;
    }

    /* renamed from: Y */
    public final C7466m m1129Y() {
        return this.f29894v;
    }

    /* renamed from: Z */
    public final synchronized C7454i m1128Z(int i) {
        return this.f29877e.get(Integer.valueOf(i));
    }

    /* renamed from: a0 */
    public final Map<Integer, C7454i> m1127a0() {
        return this.f29877e;
    }

    /* renamed from: b0 */
    public final long m1125b0() {
        return this.f29898z;
    }

    /* renamed from: c0 */
    public final C7459j m1124c0() {
        return this.f29872B;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m1137Q(EnumC7421b.NO_ERROR, EnumC7421b.CANCEL, null);
    }

    /* renamed from: d0 */
    public final synchronized boolean m1122d0(long j) {
        if (this.f29881i) {
            return false;
        }
        if (this.f29890r < this.f29889q) {
            if (j >= this.f29892t) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f0 */
    public final C7454i m1120f0(List<C7423c> list, boolean z) {
        C7261l.m1863e(list, "requestHeaders");
        return m1121e0(0, list, z);
    }

    public final void flush() {
        this.f29872B.flush();
    }

    /* renamed from: g0 */
    public final void m1119g0(int i, AbstractC7588h abstractC7588h, int i2, boolean z) {
        C7261l.m1863e(abstractC7588h, "source");
        C7584f c7584f = new C7584f();
        long j = i2;
        abstractC7588h.mo511w(j);
        abstractC7588h.mo320c(c7584f, j);
        String str = this.f29878f + '[' + i + "] onData";
        this.f29884l.m1393i(new C7441f(str, true, str, true, this, i, c7584f, i2, z), 0L);
    }

    /* renamed from: h0 */
    public final void m1118h0(int i, List<C7423c> list, boolean z) {
        C7261l.m1863e(list, "requestHeaders");
        String str = this.f29878f + '[' + i + "] onHeaders";
        this.f29884l.m1393i(new C7442g(str, true, str, true, this, i, list, z), 0L);
    }

    /* renamed from: i0 */
    public final void m1117i0(int i, List<C7423c> list) {
        C7261l.m1863e(list, "requestHeaders");
        synchronized (this) {
            if (this.f29874D.contains(Integer.valueOf(i))) {
                m1101x0(i, EnumC7421b.PROTOCOL_ERROR);
                return;
            }
            this.f29874D.add(Integer.valueOf(i));
            String str = this.f29878f + '[' + i + "] onRequest";
            this.f29884l.m1393i(new C7443h(str, true, str, true, this, i, list), 0L);
        }
    }

    /* renamed from: j0 */
    public final void m1116j0(int i, EnumC7421b enumC7421b) {
        C7261l.m1863e(enumC7421b, "errorCode");
        String str = this.f29878f + '[' + i + "] onReset";
        this.f29884l.m1393i(new C7444i(str, true, str, true, this, i, enumC7421b), 0L);
    }

    /* renamed from: k0 */
    public final boolean m1115k0(int i) {
        return i != 0 && (i & 1) == 0;
    }

    /* renamed from: l0 */
    public final synchronized C7454i m1113l0(int i) {
        C7454i remove;
        remove = this.f29877e.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    /* renamed from: m0 */
    public final void m1112m0() {
        synchronized (this) {
            long j = this.f29890r;
            long j2 = this.f29889q;
            if (j < j2) {
                return;
            }
            this.f29889q = j2 + 1;
            this.f29892t = System.nanoTime() + 1000000000;
            C7145r c7145r = C7145r.f29143a;
            String str = this.f29878f + " ping";
            this.f29883k.m1393i(new C7445j(str, true, str, true, this), 0L);
        }
    }

    /* renamed from: n0 */
    public final void m1111n0(int i) {
        this.f29879g = i;
    }

    /* renamed from: o0 */
    public final void m1110o0(C7466m c7466m) {
        C7261l.m1863e(c7466m, "<set-?>");
        this.f29894v = c7466m;
    }

    /* renamed from: p0 */
    public final void m1109p0(EnumC7421b enumC7421b) {
        C7261l.m1863e(enumC7421b, "statusCode");
        synchronized (this.f29872B) {
            synchronized (this) {
                if (this.f29881i) {
                    return;
                }
                this.f29881i = true;
                int i = this.f29879g;
                C7145r c7145r = C7145r.f29143a;
                this.f29872B.m992D(i, enumC7421b, C7340b.f29553a);
            }
        }
    }

    /* renamed from: q0 */
    public final void m1108q0(boolean z, C7366e c7366e) {
        C7261l.m1863e(c7366e, "taskRunner");
        if (z) {
            this.f29872B.m982d();
            this.f29872B.m986J(this.f29893u);
            int m967c = this.f29893u.m967c();
            if (m967c != 65535) {
                this.f29872B.m985K(0, m967c - 65535);
            }
        }
        C7365d m1379i = c7366e.m1379i();
        String str = this.f29878f;
        m1379i.m1393i(new C7364c(this.f29873C, str, true, str, true), 0L);
    }

    /* renamed from: s0 */
    public final synchronized void m1106s0(long j) {
        long j2 = this.f29895w + j;
        this.f29895w = j2;
        long j3 = j2 - this.f29896x;
        if (j3 >= this.f29893u.m967c() / 2) {
            m1100y0(0, j3);
            this.f29896x += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.f29872B.m990F());
        r6 = r3;
        r8.f29897y += r6;
        r4 = p421f.C7145r.f29143a;
     */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1105t0(int i, boolean z, C7584f c7584f, long j) {
        int min;
        long j2;
        if (j == 0) {
            this.f29872B.m981l(z, i, c7584f, 0);
            return;
        }
        loop0: while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        long j3 = this.f29897y;
                        long j4 = this.f29898z;
                        if (j3 < j4) {
                            break;
                        } else if (!this.f29877e.containsKey(Integer.valueOf(i))) {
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
            this.f29872B.m981l(z && j == 0, i, c7584f, min);
        }
    }

    /* renamed from: u0 */
    public final void m1104u0(int i, boolean z, List<C7423c> list) {
        C7261l.m1863e(list, "alternating");
        this.f29872B.m991E(z, i, list);
    }

    /* renamed from: v0 */
    public final void m1103v0(boolean z, int i, int i2) {
        try {
            this.f29872B.m989G(z, i, i2);
        } catch (IOException e) {
            m1136R(e);
        }
    }

    /* renamed from: w0 */
    public final void m1102w0(int i, EnumC7421b enumC7421b) {
        C7261l.m1863e(enumC7421b, "statusCode");
        this.f29872B.m987I(i, enumC7421b);
    }

    /* renamed from: x0 */
    public final void m1101x0(int i, EnumC7421b enumC7421b) {
        C7261l.m1863e(enumC7421b, "errorCode");
        String str = this.f29878f + '[' + i + "] writeSynReset";
        this.f29883k.m1393i(new C7446k(str, true, str, true, this, i, enumC7421b), 0L);
    }

    /* renamed from: y0 */
    public final void m1100y0(int i, long j) {
        String str = this.f29878f + '[' + i + "] windowUpdate";
        this.f29883k.m1393i(new C7447l(str, true, str, true, this, i, j), 0L);
    }
}
