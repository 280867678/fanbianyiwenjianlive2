package p448h.p449i0.p456i;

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
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7239p;
import p423f.p437x.p439c.C7240q;
import p448h.p449i0.C7313b;
import p448h.p449i0.p452e.AbstractC7335a;
import p448h.p449i0.p452e.C7337c;
import p448h.p449i0.p452e.C7338d;
import p448h.p449i0.p452e.C7339e;
import p448h.p449i0.p456i.C7423h;
import p448h.p449i0.p458k.C7462h;
import p462i.AbstractC7560g;
import p462i.AbstractC7561h;
import p462i.C7557f;
import p462i.C7562i;

/* renamed from: h.i0.i.f */
/* loaded from: classes2.dex */
public final class C7402f implements Closeable {

    /* renamed from: a */
    private static final C7439m f27020a;

    /* renamed from: b */
    public static final C7405c f27021b = new C7405c(null);

    /* renamed from: A */
    private final Socket f27022A;

    /* renamed from: B */
    private final C7432j f27023B;

    /* renamed from: C */
    private final C7409e f27024C;

    /* renamed from: D */
    private final Set<Integer> f27025D;

    /* renamed from: c */
    private final boolean f27026c;

    /* renamed from: d */
    private final AbstractC7406d f27027d;

    /* renamed from: e */
    private final Map<Integer, C7427i> f27028e = new LinkedHashMap();

    /* renamed from: f */
    private final String f27029f;

    /* renamed from: g */
    private int f27030g;

    /* renamed from: h */
    private int f27031h;

    /* renamed from: i */
    private boolean f27032i;

    /* renamed from: j */
    private final C7339e f27033j;

    /* renamed from: k */
    private final C7338d f27034k;

    /* renamed from: l */
    private final C7338d f27035l;

    /* renamed from: m */
    private final C7338d f27036m;

    /* renamed from: n */
    private final AbstractC7436l f27037n;

    /* renamed from: o */
    private long f27038o;

    /* renamed from: p */
    private long f27039p;

    /* renamed from: q */
    private long f27040q;

    /* renamed from: r */
    private long f27041r;

    /* renamed from: s */
    private long f27042s;

    /* renamed from: t */
    private long f27043t;

    /* renamed from: u */
    private final C7439m f27044u;

    /* renamed from: v */
    private C7439m f27045v;

    /* renamed from: w */
    private long f27046w;

    /* renamed from: x */
    private long f27047x;

    /* renamed from: y */
    private long f27048y;

    /* renamed from: z */
    private long f27049z;

    /* renamed from: h.i0.i.f$a */
    /* loaded from: classes2.dex */
    public static final class C7403a extends AbstractC7335a {

        /* renamed from: e */
        final /* synthetic */ String f27050e;

        /* renamed from: f */
        final /* synthetic */ C7402f f27051f;

        /* renamed from: g */
        final /* synthetic */ long f27052g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7403a(String str, String str2, C7402f c7402f, long j) {
            super(str2, false, 2, null);
            this.f27050e = str;
            this.f27051f = c7402f;
            this.f27052g = j;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            boolean z;
            synchronized (this.f27051f) {
                if (this.f27051f.f27039p < this.f27051f.f27038o) {
                    z = true;
                } else {
                    this.f27051f.f27038o++;
                    z = false;
                }
            }
            C7402f c7402f = this.f27051f;
            if (z) {
                c7402f.m31425R(null);
                return -1L;
            }
            c7402f.mo25603v0(false, 1, 0);
            return this.f27052g;
        }
    }

    /* renamed from: h.i0.i.f$b */
    /* loaded from: classes2.dex */
    public static final class C7404b {

        /* renamed from: a */
        public Socket f27053a;

        /* renamed from: b */
        public String f27054b;

        /* renamed from: c */
        public AbstractC7561h f27055c;

        /* renamed from: d */
        public AbstractC7560g f27056d;

        /* renamed from: e */
        private AbstractC7406d f27057e = AbstractC7406d.f27062a;

        /* renamed from: f */
        private AbstractC7436l f27058f = AbstractC7436l.f27192a;

        /* renamed from: g */
        private int f27059g;

        /* renamed from: h */
        private boolean f27060h;

        /* renamed from: i */
        private final C7339e f27061i;

        public C7404b(boolean z, C7339e c7339e) {
            C7234l.m30617e(c7339e, "taskRunner");
            this.f27060h = z;
            this.f27061i = c7339e;
        }

        /* renamed from: a */
        public final C7402f mo25607a() {
            return new C7402f(this);
        }

        /* renamed from: b */
        public final boolean mo25608b() {
            return this.f27060h;
        }

        /* renamed from: c */
        public final String mo25609c() {
            String str = this.f27054b;
            if (str == null) {
                C7234l.m30629q("connectionName");
            }
            return str;
        }

        /* renamed from: d */
        public final AbstractC7406d mo25610d() {
            return this.f27057e;
        }

        /* renamed from: e */
        public final int mo25611e() {
            return this.f27059g;
        }

        /* renamed from: f */
        public final AbstractC7436l mo25612f() {
            return this.f27058f;
        }

        /* renamed from: g */
        public final AbstractC7560g mo25613g() {
            AbstractC7560g abstractC7560g = this.f27056d;
            if (abstractC7560g == null) {
                C7234l.m30629q("sink");
            }
            return abstractC7560g;
        }

        /* renamed from: h */
        public final Socket mo25614h() {
            Socket socket = this.f27053a;
            if (socket == null) {
                C7234l.m30629q("socket");
            }
            return socket;
        }

        /* renamed from: i */
        public final AbstractC7561h mo25615i() {
            AbstractC7561h abstractC7561h = this.f27055c;
            if (abstractC7561h == null) {
                C7234l.m30629q("source");
            }
            return abstractC7561h;
        }

        /* renamed from: j */
        public final C7339e mo25616j() {
            return this.f27061i;
        }

        /* renamed from: k */
        public final C7404b mo25617k(AbstractC7406d abstractC7406d) {
            C7234l.m30617e(abstractC7406d, "listener");
            this.f27057e = abstractC7406d;
            return this;
        }

        /* renamed from: l */
        public final C7404b mo25618l(int i) {
            this.f27059g = i;
            return this;
        }

        /* renamed from: m */
        public final C7404b mo25619m(Socket socket, String str, AbstractC7561h abstractC7561h, AbstractC7560g abstractC7560g) {
            StringBuilder sb;
            C7234l.m30617e(socket, "socket");
            C7234l.m30617e(str, "peerName");
            C7234l.m30617e(abstractC7561h, "source");
            C7234l.m30617e(abstractC7560g, "sink");
            this.f27053a = socket;
            if (this.f27060h) {
                sb = new StringBuilder();
                sb.append(C7313b.f26712i);
                sb.append(' ');
            } else {
                sb = new StringBuilder();
                sb.append("MockWebServer ");
            }
            sb.append(str);
            this.f27054b = sb.toString();
            this.f27055c = abstractC7561h;
            this.f27056d = abstractC7560g;
            return this;
        }
    }

    /* renamed from: h.i0.i.f$c */
    /* loaded from: classes2.dex */
    public static final class C7405c {
        private C7405c() {
        }

        public /* synthetic */ C7405c(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7439m mo25620a() {
            return C7402f.f27020a;
        }
    }

    /* renamed from: h.i0.i.f$d */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7406d {

        /* renamed from: b */
        public static final C7408b f27063b = new C7408b(null);

        /* renamed from: a */
        public static final AbstractC7406d f27062a = new C7407a();

        /* renamed from: h.i0.i.f$d$a */
        /* loaded from: classes2.dex */
        public static final class C7407a extends AbstractC7406d {
            C7407a() {
            }

            @Override // p448h.p449i0.p456i.C7402f.AbstractC7406d
            /* renamed from: b */
            public void mo25477b(C7427i c7427i) {
                C7234l.m30617e(c7427i, "stream");
                c7427i.mo25654d(EnumC7394b.REFUSED_STREAM, null);
            }
        }

        /* renamed from: h.i0.i.f$d$b */
        /* loaded from: classes2.dex */
        public static final class C7408b {
            private C7408b() {
            }

            public /* synthetic */ C7408b(C7229g c7229g) {
                this();
            }
        }

        /* renamed from: a */
        public void mo25476a(C7402f c7402f, C7439m c7439m) {
            C7234l.m30617e(c7402f, "connection");
            C7234l.m30617e(c7439m, "settings");
        }

        /* renamed from: b */
        public abstract void mo25477b(C7427i c7427i);
    }

    /* renamed from: h.i0.i.f$e */
    /* loaded from: classes2.dex */
    public final class C7409e implements C7423h.AbstractC7426c, AbstractC7198a<C7118r> {

        /* renamed from: a */
        private final C7423h f27064a;

        /* renamed from: b */
        final /* synthetic */ C7402f f27065b;

        /* renamed from: h.i0.i.f$e$a */
        /* loaded from: classes2.dex */
        public static final class C7410a extends AbstractC7335a {

            /* renamed from: e */
            final /* synthetic */ String f27066e;

            /* renamed from: f */
            final /* synthetic */ boolean f27067f;

            /* renamed from: g */
            final /* synthetic */ C7409e f27068g;

            /* renamed from: h */
            final /* synthetic */ C7240q f27069h;

            /* renamed from: i */
            final /* synthetic */ boolean f27070i;

            /* renamed from: j */
            final /* synthetic */ C7439m f27071j;

            /* renamed from: k */
            final /* synthetic */ C7239p f27072k;

            /* renamed from: l */
            final /* synthetic */ C7240q f27073l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7410a(String str, boolean z, String str2, boolean z2, C7409e c7409e, C7240q c7240q, boolean z3, C7439m c7439m, C7239p c7239p, C7240q c7240q2) {
                super(str2, z2);
                this.f27066e = str;
                this.f27067f = z;
                this.f27068g = c7409e;
                this.f27069h = c7240q;
                this.f27070i = z3;
                this.f27071j = c7439m;
                this.f27072k = c7239p;
                this.f27073l = c7240q2;
            }

            @Override // p448h.p449i0.p452e.AbstractC7335a
            /* renamed from: f */
            public long mo25381f() {
                this.f27068g.f27065b.mo25577V().mo25476a(this.f27068g.f27065b, (C7439m) this.f27069h.f26353a);
                return -1L;
            }
        }

        /* renamed from: h.i0.i.f$e$b */
        /* loaded from: classes2.dex */
        public static final class C7411b extends AbstractC7335a {

            /* renamed from: e */
            final /* synthetic */ String f27074e;

            /* renamed from: f */
            final /* synthetic */ boolean f27075f;

            /* renamed from: g */
            final /* synthetic */ C7427i f27076g;

            /* renamed from: h */
            final /* synthetic */ C7409e f27077h;

            /* renamed from: i */
            final /* synthetic */ C7427i f27078i;

            /* renamed from: j */
            final /* synthetic */ int f27079j;

            /* renamed from: k */
            final /* synthetic */ List f27080k;

            /* renamed from: l */
            final /* synthetic */ boolean f27081l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7411b(String str, boolean z, String str2, boolean z2, C7427i c7427i, C7409e c7409e, C7427i c7427i2, int i, List list, boolean z3) {
                super(str2, z2);
                this.f27074e = str;
                this.f27075f = z;
                this.f27076g = c7427i;
                this.f27077h = c7409e;
                this.f27078i = c7427i2;
                this.f27079j = i;
                this.f27080k = list;
                this.f27081l = z3;
            }

            @Override // p448h.p449i0.p452e.AbstractC7335a
            /* renamed from: f */
            public long mo25381f() {
                try {
                    this.f27077h.f27065b.mo25577V().mo25477b(this.f27076g);
                    return -1L;
                } catch (IOException e) {
                    C7462h mo25766g = C7462h.f27232c.mo25766g();
                    mo25766g.mo25762k("Http2Connection.Listener failure for " + this.f27077h.f27065b.mo25575T(), 4, e);
                    try {
                        this.f27076g.mo25654d(EnumC7394b.PROTOCOL_ERROR, e);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* renamed from: h.i0.i.f$e$c */
        /* loaded from: classes2.dex */
        public static final class C7412c extends AbstractC7335a {

            /* renamed from: e */
            final /* synthetic */ String f27082e;

            /* renamed from: f */
            final /* synthetic */ boolean f27083f;

            /* renamed from: g */
            final /* synthetic */ C7409e f27084g;

            /* renamed from: h */
            final /* synthetic */ int f27085h;

            /* renamed from: i */
            final /* synthetic */ int f27086i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7412c(String str, boolean z, String str2, boolean z2, C7409e c7409e, int i, int i2) {
                super(str2, z2);
                this.f27082e = str;
                this.f27083f = z;
                this.f27084g = c7409e;
                this.f27085h = i;
                this.f27086i = i2;
            }

            @Override // p448h.p449i0.p452e.AbstractC7335a
            /* renamed from: f */
            public long mo25381f() {
                this.f27084g.f27065b.mo25603v0(true, this.f27085h, this.f27086i);
                return -1L;
            }
        }

        /* renamed from: h.i0.i.f$e$d */
        /* loaded from: classes2.dex */
        public static final class C7413d extends AbstractC7335a {

            /* renamed from: e */
            final /* synthetic */ String f27087e;

            /* renamed from: f */
            final /* synthetic */ boolean f27088f;

            /* renamed from: g */
            final /* synthetic */ C7409e f27089g;

            /* renamed from: h */
            final /* synthetic */ boolean f27090h;

            /* renamed from: i */
            final /* synthetic */ C7439m f27091i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7413d(String str, boolean z, String str2, boolean z2, C7409e c7409e, boolean z3, C7439m c7439m) {
                super(str2, z2);
                this.f27087e = str;
                this.f27088f = z;
                this.f27089g = c7409e;
                this.f27090h = z3;
                this.f27091i = c7439m;
            }

            @Override // p448h.p449i0.p452e.AbstractC7335a
            /* renamed from: f */
            public long mo25381f() {
                this.f27089g.mo25631l(this.f27090h, this.f27091i);
                return -1L;
            }
        }

        public C7409e(C7402f c7402f, C7423h c7423h) {
            C7234l.m30617e(c7423h, "reader");
            this.f27065b = c7402f;
            this.f27064a = c7423h;
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: a */
        public void mo25621a() {
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7118r mo21221b() {
            mo25632m();
            return C7118r.f26294a;
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: c */
        public void mo25622c(boolean z, C7439m c7439m) {
            C7234l.m30617e(c7439m, "settings");
            String str = this.f27065b.mo25575T() + " applyAndAckSettings";
            this.f27065b.f27034k.mo25400i(new C7413d(str, true, str, true, this, z, c7439m), 0L);
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: d */
        public void mo25623d(boolean z, int i, int i2, List<C7396c> list) {
            C7234l.m30617e(list, "headerBlock");
            if (this.f27065b.mo25593k0(i)) {
                this.f27065b.mo25590h0(i, list, z);
                return;
            }
            synchronized (this.f27065b) {
                C7427i mo25581Z = this.f27065b.mo25581Z(i);
                if (mo25581Z != null) {
                    C7118r c7118r = C7118r.f26294a;
                    mo25581Z.mo25673x(C7313b.m30988L(list), z);
                } else if (this.f27065b.f27032i) {
                } else {
                    if (i <= this.f27065b.mo25576U()) {
                        return;
                    }
                    if (i % 2 == this.f27065b.mo25578W() % 2) {
                        return;
                    }
                    C7427i c7427i = new C7427i(i, this.f27065b, false, z, C7313b.m30988L(list));
                    this.f27065b.mo25596n0(i);
                    this.f27065b.mo25582a0().put(Integer.valueOf(i), c7427i);
                    String str = this.f27065b.mo25575T() + '[' + i + "] onStream";
                    this.f27065b.f27033j.mo25410i().mo25400i(new C7411b(str, true, str, true, c7427i, this, mo25581Z, i, list, z), 0L);
                }
            }
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: e */
        public void mo25624e(int i, long j) {
            Object obj;
            if (i == 0) {
                Object obj2 = this.f27065b;
                synchronized (obj2) {
                    C7402f c7402f = this.f27065b;
                    c7402f.f27049z = c7402f.mo25583b0() + j;
                    C7402f c7402f2 = this.f27065b;
                    if (c7402f2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                    }
                    c7402f2.notifyAll();
                    C7118r c7118r = C7118r.f26294a;
                    obj = obj2;
                }
            } else {
                C7427i mo25581Z = this.f27065b.mo25581Z(i);
                if (mo25581Z == null) {
                    return;
                }
                synchronized (mo25581Z) {
                    mo25581Z.mo25651a(j);
                    C7118r c7118r2 = C7118r.f26294a;
                    obj = mo25581Z;
                }
            }
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: f */
        public void mo25625f(boolean z, int i, AbstractC7561h abstractC7561h, int i2) {
            C7234l.m30617e(abstractC7561h, "source");
            if (this.f27065b.mo25593k0(i)) {
                this.f27065b.mo25589g0(i, abstractC7561h, i2, z);
                return;
            }
            C7427i mo25581Z = this.f27065b.mo25581Z(i);
            if (mo25581Z == null) {
                this.f27065b.mo25605x0(i, EnumC7394b.PROTOCOL_ERROR);
                long j = i2;
                this.f27065b.mo25600s0(j);
                abstractC7561h.skip(j);
                return;
            }
            mo25581Z.mo25672w(abstractC7561h, i2);
            if (!z) {
                return;
            }
            mo25581Z.mo25673x(C7313b.f26705b, true);
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: g */
        public void mo25626g(boolean z, int i, int i2) {
            if (!z) {
                String str = this.f27065b.mo25575T() + " ping";
                this.f27065b.f27034k.mo25400i(new C7412c(str, true, str, true, this, i, i2), 0L);
                return;
            }
            synchronized (this.f27065b) {
                if (i == 1) {
                    this.f27065b.f27039p++;
                } else if (i != 2) {
                    if (i == 3) {
                        this.f27065b.f27042s++;
                        C7402f c7402f = this.f27065b;
                        if (c7402f == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                        }
                        c7402f.notifyAll();
                    }
                    C7118r c7118r = C7118r.f26294a;
                } else {
                    this.f27065b.f27041r++;
                }
            }
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: h */
        public void mo25627h(int i, int i2, int i3, boolean z) {
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: i */
        public void mo25628i(int i, EnumC7394b enumC7394b) {
            C7234l.m30617e(enumC7394b, "errorCode");
            if (this.f27065b.mo25593k0(i)) {
                this.f27065b.mo25592j0(i, enumC7394b);
                return;
            }
            C7427i mo25594l0 = this.f27065b.mo25594l0(i);
            if (mo25594l0 == null) {
                return;
            }
            mo25594l0.mo25674y(enumC7394b);
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: j */
        public void mo25629j(int i, int i2, List<C7396c> list) {
            C7234l.m30617e(list, "requestHeaders");
            this.f27065b.mo25591i0(i2, list);
        }

        @Override // p448h.p449i0.p456i.C7423h.AbstractC7426c
        /* renamed from: k */
        public void mo25630k(int i, EnumC7394b enumC7394b, C7562i c7562i) {
            int i2;
            C7427i[] c7427iArr;
            C7234l.m30617e(enumC7394b, "errorCode");
            C7234l.m30617e(c7562i, "debugData");
            c7562i.mo26073s();
            synchronized (this.f27065b) {
                Object[] array = this.f27065b.mo25582a0().values().toArray(new C7427i[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                c7427iArr = (C7427i[]) array;
                this.f27065b.f27032i = true;
                C7118r c7118r = C7118r.f26294a;
            }
            for (C7427i c7427i : c7427iArr) {
                if (c7427i.mo25659j() > i && c7427i.mo25669t()) {
                    c7427i.mo25674y(EnumC7394b.REFUSED_STREAM);
                    this.f27065b.mo25594l0(c7427i.mo25659j());
                }
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(8:(2:15|(10:17|18|19|20|21|22|23|24|25|26)(2:51|52))|20|21|22|23|24|25|26) */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d8, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
            r21.f27065b.m31425R(r0);
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void mo25631l(boolean z, C7439m c7439m) {
            C7402f c7402f;
            T t;
            T t2;
            C7234l.m30617e(c7439m, "settings");
            C7239p c7239p = new C7239p();
            C7240q c7240q = new C7240q();
            C7240q c7240q2 = new C7240q();
            synchronized (this.f27065b.mo25584c0()) {
                C7402f c7402f2 = this.f27065b;
                synchronized (c7402f2) {
                    try {
                        C7439m mo25580Y = this.f27065b.mo25580Y();
                        if (z) {
                            t = c7439m;
                        } else {
                            C7439m c7439m2 = new C7439m();
                            c7439m2.mo25716g(mo25580Y);
                            c7439m2.mo25716g(c7439m);
                            C7118r c7118r = C7118r.f26294a;
                            t = c7439m2;
                        }
                        c7240q2.f26353a = t;
                        long mo25712c = ((C7439m) t).mo25712c() - mo25580Y.mo25712c();
                        c7239p.f26352a = mo25712c;
                        try {
                            if (mo25712c != 0 && !this.f27065b.mo25582a0().isEmpty()) {
                                Object[] array = this.f27065b.mo25582a0().values().toArray(new C7427i[0]);
                                if (array == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                                }
                                t2 = (C7427i[]) array;
                                c7240q.f26353a = t2;
                                this.f27065b.mo25597o0((C7439m) c7240q2.f26353a);
                                String str = this.f27065b.mo25575T() + " onSettings";
                                c7402f = c7402f2;
                                this.f27065b.f27036m.mo25400i(new C7410a(str, true, str, true, this, c7240q2, z, c7439m, c7239p, c7240q), 0L);
                                C7118r c7118r2 = C7118r.f26294a;
                                this.f27065b.mo25584c0().mo25695b((C7439m) c7240q2.f26353a);
                                C7118r c7118r3 = C7118r.f26294a;
                            }
                            this.f27065b.f27036m.mo25400i(new C7410a(str, true, str, true, this, c7240q2, z, c7439m, c7239p, c7240q), 0L);
                            C7118r c7118r22 = C7118r.f26294a;
                            this.f27065b.mo25584c0().mo25695b((C7439m) c7240q2.f26353a);
                            C7118r c7118r32 = C7118r.f26294a;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                        t2 = 0;
                        c7240q.f26353a = t2;
                        this.f27065b.mo25597o0((C7439m) c7240q2.f26353a);
                        String str2 = this.f27065b.mo25575T() + " onSettings";
                        c7402f = c7402f2;
                    } catch (Throwable th2) {
                        th = th2;
                        c7402f = c7402f2;
                    }
                }
            }
            T t3 = c7240q.f26353a;
            if (((C7427i[]) t3) != null) {
                C7427i[] c7427iArr = (C7427i[]) t3;
                C7234l.m30615c(c7427iArr);
                for (C7427i c7427i : c7427iArr) {
                    synchronized (c7427i) {
                        c7427i.mo25651a(c7239p.f26352a);
                        C7118r c7118r4 = C7118r.f26294a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [h.i0.i.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [h.i0.i.h, java.io.Closeable] */
        /* renamed from: m */
        public void mo25632m() {
            EnumC7394b enumC7394b;
            EnumC7394b enumC7394b2 = EnumC7394b.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.f27064a.mo25637l(this);
                    while (this.f27064a.mo25636d(false, this)) {
                    }
                    EnumC7394b enumC7394b3 = EnumC7394b.NO_ERROR;
                    try {
                        this.f27065b.mo25573Q(enumC7394b3, EnumC7394b.CANCEL, null);
                        enumC7394b = enumC7394b3;
                    } catch (IOException e2) {
                        e = e2;
                        EnumC7394b enumC7394b4 = EnumC7394b.PROTOCOL_ERROR;
                        C7402f c7402f = this.f27065b;
                        c7402f.mo25573Q(enumC7394b4, enumC7394b4, e);
                        enumC7394b = c7402f;
                        enumC7394b2 = this.f27064a;
                        C7313b.m31008j(enumC7394b2);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f27065b.mo25573Q(enumC7394b, enumC7394b2, e);
                    C7313b.m31008j(this.f27064a);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                enumC7394b = enumC7394b2;
                this.f27065b.mo25573Q(enumC7394b, enumC7394b2, e);
                C7313b.m31008j(this.f27064a);
                throw th;
            }
            enumC7394b2 = this.f27064a;
            C7313b.m31008j(enumC7394b2);
        }
    }

    /* renamed from: h.i0.i.f$f */
    /* loaded from: classes2.dex */
    public static final class C7414f extends AbstractC7335a {

        /* renamed from: e */
        final /* synthetic */ String f27092e;

        /* renamed from: f */
        final /* synthetic */ boolean f27093f;

        /* renamed from: g */
        final /* synthetic */ C7402f f27094g;

        /* renamed from: h */
        final /* synthetic */ int f27095h;

        /* renamed from: i */
        final /* synthetic */ C7557f f27096i;

        /* renamed from: j */
        final /* synthetic */ int f27097j;

        /* renamed from: k */
        final /* synthetic */ boolean f27098k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7414f(String str, boolean z, String str2, boolean z2, C7402f c7402f, int i, C7557f c7557f, int i2, boolean z3) {
            super(str2, z2);
            this.f27092e = str;
            this.f27093f = z;
            this.f27094g = c7402f;
            this.f27095h = i;
            this.f27096i = c7557f;
            this.f27097j = i2;
            this.f27098k = z3;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            try {
                boolean mo25709d = this.f27094g.f27037n.mo25709d(this.f27095h, this.f27096i, this.f27097j, this.f27098k);
                if (mo25709d) {
                    this.f27094g.mo25584c0().mo25692I(this.f27095h, EnumC7394b.CANCEL);
                }
                if (!mo25709d && !this.f27098k) {
                    return -1L;
                }
                synchronized (this.f27094g) {
                    this.f27094g.f27025D.remove(Integer.valueOf(this.f27095h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* renamed from: h.i0.i.f$g */
    /* loaded from: classes2.dex */
    public static final class C7415g extends AbstractC7335a {

        /* renamed from: e */
        final /* synthetic */ String f27099e;

        /* renamed from: f */
        final /* synthetic */ boolean f27100f;

        /* renamed from: g */
        final /* synthetic */ C7402f f27101g;

        /* renamed from: h */
        final /* synthetic */ int f27102h;

        /* renamed from: i */
        final /* synthetic */ List f27103i;

        /* renamed from: j */
        final /* synthetic */ boolean f27104j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7415g(String str, boolean z, String str2, boolean z2, C7402f c7402f, int i, List list, boolean z3) {
            super(str2, z2);
            this.f27099e = str;
            this.f27100f = z;
            this.f27101g = c7402f;
            this.f27102h = i;
            this.f27103i = list;
            this.f27104j = z3;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            boolean mo25707b = this.f27101g.f27037n.mo25707b(this.f27102h, this.f27103i, this.f27104j);
            if (mo25707b) {
                try {
                    this.f27101g.mo25584c0().mo25692I(this.f27102h, EnumC7394b.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (mo25707b || this.f27104j) {
                synchronized (this.f27101g) {
                    this.f27101g.f27025D.remove(Integer.valueOf(this.f27102h));
                }
                return -1L;
            }
            return -1L;
        }
    }

    /* renamed from: h.i0.i.f$h */
    /* loaded from: classes2.dex */
    public static final class C7416h extends AbstractC7335a {

        /* renamed from: e */
        final /* synthetic */ String f27105e;

        /* renamed from: f */
        final /* synthetic */ boolean f27106f;

        /* renamed from: g */
        final /* synthetic */ C7402f f27107g;

        /* renamed from: h */
        final /* synthetic */ int f27108h;

        /* renamed from: i */
        final /* synthetic */ List f27109i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7416h(String str, boolean z, String str2, boolean z2, C7402f c7402f, int i, List list) {
            super(str2, z2);
            this.f27105e = str;
            this.f27106f = z;
            this.f27107g = c7402f;
            this.f27108h = i;
            this.f27109i = list;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            if (this.f27107g.f27037n.mo25706a(this.f27108h, this.f27109i)) {
                try {
                    this.f27107g.mo25584c0().mo25692I(this.f27108h, EnumC7394b.CANCEL);
                    synchronized (this.f27107g) {
                        this.f27107g.f27025D.remove(Integer.valueOf(this.f27108h));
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
    public static final class C7417i extends AbstractC7335a {

        /* renamed from: e */
        final /* synthetic */ String f27110e;

        /* renamed from: f */
        final /* synthetic */ boolean f27111f;

        /* renamed from: g */
        final /* synthetic */ C7402f f27112g;

        /* renamed from: h */
        final /* synthetic */ int f27113h;

        /* renamed from: i */
        final /* synthetic */ EnumC7394b f27114i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7417i(String str, boolean z, String str2, boolean z2, C7402f c7402f, int i, EnumC7394b enumC7394b) {
            super(str2, z2);
            this.f27110e = str;
            this.f27111f = z;
            this.f27112g = c7402f;
            this.f27113h = i;
            this.f27114i = enumC7394b;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            this.f27112g.f27037n.mo25708c(this.f27113h, this.f27114i);
            synchronized (this.f27112g) {
                this.f27112g.f27025D.remove(Integer.valueOf(this.f27113h));
                C7118r c7118r = C7118r.f26294a;
            }
            return -1L;
        }
    }

    /* renamed from: h.i0.i.f$j */
    /* loaded from: classes2.dex */
    public static final class C7418j extends AbstractC7335a {

        /* renamed from: e */
        final /* synthetic */ String f27115e;

        /* renamed from: f */
        final /* synthetic */ boolean f27116f;

        /* renamed from: g */
        final /* synthetic */ C7402f f27117g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7418j(String str, boolean z, String str2, boolean z2, C7402f c7402f) {
            super(str2, z2);
            this.f27115e = str;
            this.f27116f = z;
            this.f27117g = c7402f;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            this.f27117g.mo25603v0(false, 2, 0);
            return -1L;
        }
    }

    /* renamed from: h.i0.i.f$k */
    /* loaded from: classes2.dex */
    public static final class C7419k extends AbstractC7335a {

        /* renamed from: e */
        final /* synthetic */ String f27118e;

        /* renamed from: f */
        final /* synthetic */ boolean f27119f;

        /* renamed from: g */
        final /* synthetic */ C7402f f27120g;

        /* renamed from: h */
        final /* synthetic */ int f27121h;

        /* renamed from: i */
        final /* synthetic */ EnumC7394b f27122i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7419k(String str, boolean z, String str2, boolean z2, C7402f c7402f, int i, EnumC7394b enumC7394b) {
            super(str2, z2);
            this.f27118e = str;
            this.f27119f = z;
            this.f27120g = c7402f;
            this.f27121h = i;
            this.f27122i = enumC7394b;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            try {
                this.f27120g.mo25604w0(this.f27121h, this.f27122i);
                return -1L;
            } catch (IOException e) {
                this.f27120g.m31425R(e);
                return -1L;
            }
        }
    }

    /* renamed from: h.i0.i.f$l */
    /* loaded from: classes2.dex */
    public static final class C7420l extends AbstractC7335a {

        /* renamed from: e */
        final /* synthetic */ String f27123e;

        /* renamed from: f */
        final /* synthetic */ boolean f27124f;

        /* renamed from: g */
        final /* synthetic */ C7402f f27125g;

        /* renamed from: h */
        final /* synthetic */ int f27126h;

        /* renamed from: i */
        final /* synthetic */ long f27127i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7420l(String str, boolean z, String str2, boolean z2, C7402f c7402f, int i, long j) {
            super(str2, z2);
            this.f27123e = str;
            this.f27124f = z;
            this.f27125g = c7402f;
            this.f27126h = i;
            this.f27127i = j;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            try {
                this.f27125g.mo25584c0().mo25694K(this.f27126h, this.f27127i);
                return -1L;
            } catch (IOException e) {
                this.f27125g.m31425R(e);
                return -1L;
            }
        }
    }

    static {
        C7439m c7439m = new C7439m();
        c7439m.mo25717h(7, 65535);
        c7439m.mo25717h(5, 16384);
        f27020a = c7439m;
    }

    public C7402f(C7404b c7404b) {
        C7439m c7439m;
        C7234l.m30617e(c7404b, "builder");
        boolean mo25608b = c7404b.mo25608b();
        this.f27026c = mo25608b;
        this.f27027d = c7404b.mo25610d();
        String mo25609c = c7404b.mo25609c();
        this.f27029f = mo25609c;
        this.f27031h = c7404b.mo25608b() ? 3 : 2;
        C7339e mo25616j = c7404b.mo25616j();
        this.f27033j = mo25616j;
        C7338d mo25410i = mo25616j.mo25410i();
        this.f27034k = mo25410i;
        this.f27035l = mo25616j.mo25410i();
        this.f27036m = mo25616j.mo25410i();
        this.f27037n = c7404b.mo25612f();
        C7439m c7439m2 = new C7439m();
        if (c7404b.mo25608b()) {
            c7439m2.mo25717h(7, 16777216);
        }
        C7118r c7118r = C7118r.f26294a;
        this.f27044u = c7439m2;
        this.f27045v = f27020a;
        this.f27049z = c7439m.mo25712c();
        this.f27022A = c7404b.mo25614h();
        this.f27023B = new C7432j(c7404b.mo25613g(), mo25608b);
        this.f27024C = new C7409e(this, new C7423h(c7404b.mo25615i(), mo25608b));
        this.f27025D = new LinkedHashSet();
        if (c7404b.mo25611e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(c7404b.mo25611e());
            String str = mo25609c + " ping";
            mo25410i.mo25400i(new C7403a(str, str, this, nanos), nanos);
        }
    }

    /* renamed from: R */
    public final void m31425R(IOException iOException) {
        EnumC7394b enumC7394b = EnumC7394b.PROTOCOL_ERROR;
        mo25573Q(enumC7394b, enumC7394b, iOException);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048 A[Catch: all -> 0x0081, TryCatch #1 {, blocks: (B:4:0x0006, B:22:0x0053, B:24:0x0056, B:30:0x005c, B:32:0x0061, B:33:0x006f, B:34:0x007a, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002a, B:14:0x0032, B:18:0x0042, B:20:0x0048, B:21:0x0051, B:36:0x007b, B:37:0x0080), top: B:3:0x0006 }] */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C7427i m31428e0(int i, List<C7396c> list, boolean z) {
        int i2;
        C7427i c7427i;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.f27023B) {
            synchronized (this) {
                if (this.f27031h > 1073741823) {
                    mo25598p0(EnumC7394b.REFUSED_STREAM);
                }
                if (this.f27032i) {
                    throw new C7393a();
                }
                i2 = this.f27031h;
                this.f27031h = i2 + 2;
                c7427i = new C7427i(i2, this, z3, false, null);
                if (z && this.f27048y < this.f27049z && c7427i.mo25667r() < c7427i.mo25666q()) {
                    z2 = false;
                    if (c7427i.mo25670u()) {
                        this.f27028e.put(Integer.valueOf(i2), c7427i);
                    }
                    C7118r c7118r = C7118r.f26294a;
                }
                z2 = true;
                if (c7427i.mo25670u()) {
                }
                C7118r c7118r2 = C7118r.f26294a;
            }
            if (i == 0) {
                this.f27023B.mo25688E(z3, i2, list);
            } else if (!(true ^ this.f27026c)) {
                throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());
            } else {
                this.f27023B.mo25691H(i, i2, list);
            }
        }
        if (z2) {
            this.f27023B.flush();
        }
        return c7427i;
    }

    /* renamed from: r0 */
    public static /* synthetic */ void m31430r0(C7402f c7402f, boolean z, C7339e c7339e, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            c7339e = C7339e.f26813a;
        }
        c7402f.mo25599q0(z, c7339e);
    }

    /* renamed from: Q */
    public final void mo25573Q(EnumC7394b enumC7394b, EnumC7394b enumC7394b2, IOException iOException) {
        int i;
        C7234l.m30617e(enumC7394b, "connectionCode");
        C7234l.m30617e(enumC7394b2, "streamCode");
        if (C7313b.f26711h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        try {
            mo25598p0(enumC7394b);
        } catch (IOException unused) {
        }
        C7427i[] c7427iArr = null;
        synchronized (this) {
            if (!this.f27028e.isEmpty()) {
                Object[] array = this.f27028e.values().toArray(new C7427i[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                c7427iArr = (C7427i[]) array;
                this.f27028e.clear();
            }
            C7118r c7118r = C7118r.f26294a;
        }
        if (c7427iArr != null) {
            for (C7427i c7427i : c7427iArr) {
                try {
                    c7427i.mo25654d(enumC7394b2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f27023B.close();
        } catch (IOException unused3) {
        }
        try {
            this.f27022A.close();
        } catch (IOException unused4) {
        }
        this.f27034k.mo25404n();
        this.f27035l.mo25404n();
        this.f27036m.mo25404n();
    }

    /* renamed from: S */
    public final boolean mo25574S() {
        return this.f27026c;
    }

    /* renamed from: T */
    public final String mo25575T() {
        return this.f27029f;
    }

    /* renamed from: U */
    public final int mo25576U() {
        return this.f27030g;
    }

    /* renamed from: V */
    public final AbstractC7406d mo25577V() {
        return this.f27027d;
    }

    /* renamed from: W */
    public final int mo25578W() {
        return this.f27031h;
    }

    /* renamed from: X */
    public final C7439m mo25579X() {
        return this.f27044u;
    }

    /* renamed from: Y */
    public final C7439m mo25580Y() {
        return this.f27045v;
    }

    /* renamed from: Z */
    public final synchronized C7427i mo25581Z(int i) {
        return this.f27028e.get(Integer.valueOf(i));
    }

    /* renamed from: a0 */
    public final Map<Integer, C7427i> mo25582a0() {
        return this.f27028e;
    }

    /* renamed from: b0 */
    public final long mo25583b0() {
        return this.f27049z;
    }

    /* renamed from: c0 */
    public final C7432j mo25584c0() {
        return this.f27023B;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        mo25573Q(EnumC7394b.NO_ERROR, EnumC7394b.CANCEL, null);
    }

    /* renamed from: d0 */
    public final synchronized boolean mo25586d0(long j) {
        if (this.f27032i) {
            return false;
        }
        if (this.f27041r < this.f27040q) {
            if (j >= this.f27043t) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f0 */
    public final C7427i mo25587f0(List<C7396c> list, boolean z) {
        C7234l.m30617e(list, "requestHeaders");
        return m31428e0(0, list, z);
    }

    public final void flush() {
        this.f27023B.flush();
    }

    /* renamed from: g0 */
    public final void mo25589g0(int i, AbstractC7561h abstractC7561h, int i2, boolean z) {
        C7234l.m30617e(abstractC7561h, "source");
        C7557f c7557f = new C7557f();
        long j = i2;
        abstractC7561h.mo26032w(j);
        abstractC7561h.mo25333c(c7557f, j);
        String str = this.f27029f + '[' + i + "] onData";
        this.f27035l.mo25400i(new C7414f(str, true, str, true, this, i, c7557f, i2, z), 0L);
    }

    /* renamed from: h0 */
    public final void mo25590h0(int i, List<C7396c> list, boolean z) {
        C7234l.m30617e(list, "requestHeaders");
        String str = this.f27029f + '[' + i + "] onHeaders";
        this.f27035l.mo25400i(new C7415g(str, true, str, true, this, i, list, z), 0L);
    }

    /* renamed from: i0 */
    public final void mo25591i0(int i, List<C7396c> list) {
        C7234l.m30617e(list, "requestHeaders");
        synchronized (this) {
            if (this.f27025D.contains(Integer.valueOf(i))) {
                mo25605x0(i, EnumC7394b.PROTOCOL_ERROR);
                return;
            }
            this.f27025D.add(Integer.valueOf(i));
            String str = this.f27029f + '[' + i + "] onRequest";
            this.f27035l.mo25400i(new C7416h(str, true, str, true, this, i, list), 0L);
        }
    }

    /* renamed from: j0 */
    public final void mo25592j0(int i, EnumC7394b enumC7394b) {
        C7234l.m30617e(enumC7394b, "errorCode");
        String str = this.f27029f + '[' + i + "] onReset";
        this.f27035l.mo25400i(new C7417i(str, true, str, true, this, i, enumC7394b), 0L);
    }

    /* renamed from: k0 */
    public final boolean mo25593k0(int i) {
        return i != 0 && (i & 1) == 0;
    }

    /* renamed from: l0 */
    public final synchronized C7427i mo25594l0(int i) {
        C7427i remove;
        remove = this.f27028e.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    /* renamed from: m0 */
    public final void mo25595m0() {
        synchronized (this) {
            long j = this.f27041r;
            long j2 = this.f27040q;
            if (j < j2) {
                return;
            }
            this.f27040q = j2 + 1;
            this.f27043t = System.nanoTime() + 1000000000;
            C7118r c7118r = C7118r.f26294a;
            String str = this.f27029f + " ping";
            this.f27034k.mo25400i(new C7418j(str, true, str, true, this), 0L);
        }
    }

    /* renamed from: n0 */
    public final void mo25596n0(int i) {
        this.f27030g = i;
    }

    /* renamed from: o0 */
    public final void mo25597o0(C7439m c7439m) {
        C7234l.m30617e(c7439m, "<set-?>");
        this.f27045v = c7439m;
    }

    /* renamed from: p0 */
    public final void mo25598p0(EnumC7394b enumC7394b) {
        C7234l.m30617e(enumC7394b, "statusCode");
        synchronized (this.f27023B) {
            synchronized (this) {
                if (this.f27032i) {
                    return;
                }
                this.f27032i = true;
                int i = this.f27030g;
                C7118r c7118r = C7118r.f26294a;
                this.f27023B.mo25687D(i, enumC7394b, C7313b.f26704a);
            }
        }
    }

    /* renamed from: q0 */
    public final void mo25599q0(boolean z, C7339e c7339e) {
        C7234l.m30617e(c7339e, "taskRunner");
        if (z) {
            this.f27023B.mo25697d();
            this.f27023B.mo25693J(this.f27044u);
            int mo25712c = this.f27044u.mo25712c();
            if (mo25712c != 65535) {
                this.f27023B.mo25694K(0, mo25712c - 65535);
            }
        }
        C7338d mo25410i = c7339e.mo25410i();
        String str = this.f27029f;
        mo25410i.mo25400i(new C7337c(this.f27024C, str, true, str, true), 0L);
    }

    /* renamed from: s0 */
    public final synchronized void mo25600s0(long j) {
        long j2 = this.f27046w + j;
        this.f27046w = j2;
        long j3 = j2 - this.f27047x;
        if (j3 >= this.f27044u.mo25712c() / 2) {
            mo25606y0(0, j3);
            this.f27047x += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.f27023B.mo25689F());
        r6 = r3;
        r8.f27048y += r6;
        r4 = p423f.C7118r.f26294a;
     */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo25601t0(int i, boolean z, C7557f c7557f, long j) {
        int min;
        long j2;
        if (j == 0) {
            this.f27023B.mo25699l(z, i, c7557f, 0);
            return;
        }
        loop0: while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        long j3 = this.f27048y;
                        long j4 = this.f27049z;
                        if (j3 < j4) {
                            break;
                        } else if (!this.f27028e.containsKey(Integer.valueOf(i))) {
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
            this.f27023B.mo25699l(z && j == 0, i, c7557f, min);
        }
    }

    /* renamed from: u0 */
    public final void mo25602u0(int i, boolean z, List<C7396c> list) {
        C7234l.m30617e(list, "alternating");
        this.f27023B.mo25688E(z, i, list);
    }

    /* renamed from: v0 */
    public final void mo25603v0(boolean z, int i, int i2) {
        try {
            this.f27023B.mo25690G(z, i, i2);
        } catch (IOException e) {
            m31425R(e);
        }
    }

    /* renamed from: w0 */
    public final void mo25604w0(int i, EnumC7394b enumC7394b) {
        C7234l.m30617e(enumC7394b, "statusCode");
        this.f27023B.mo25692I(i, enumC7394b);
    }

    /* renamed from: x0 */
    public final void mo25605x0(int i, EnumC7394b enumC7394b) {
        C7234l.m30617e(enumC7394b, "errorCode");
        String str = this.f27029f + '[' + i + "] writeSynReset";
        this.f27034k.mo25400i(new C7419k(str, true, str, true, this, i, enumC7394b), 0L);
    }

    /* renamed from: y0 */
    public final void mo25606y0(int i, long j) {
        String str = this.f27029f + '[' + i + "] windowUpdate";
        this.f27034k.mo25400i(new C7420l(str, true, str, true, this, i, j), 0L);
    }
}
