package p448h.p449i0.p455h;

import com.arialyy.aria.core.inf.IOptionConstant;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7503o;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7523v;
import p448h.C7526w;
import p448h.p449i0.C7313b;
import p448h.p449i0.p453f.C7354f;
import p448h.p449i0.p454g.AbstractC7372d;
import p448h.p449i0.p454g.C7374e;
import p448h.p449i0.p454g.C7378i;
import p448h.p449i0.p454g.C7381k;
import p462i.AbstractC7543b0;
import p462i.AbstractC7560g;
import p462i.AbstractC7561h;
import p462i.AbstractC7583z;
import p462i.C7545c0;
import p462i.C7557f;
import p462i.C7566l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.i0.h.b */
/* loaded from: classes2.dex */
public final class C7385b implements AbstractC7372d {

    /* renamed from: b */
    public static final C7389d f26959b = new C7389d(null);

    /* renamed from: c */
    private int f26960c;

    /* renamed from: d */
    private final C7383a f26961d;

    /* renamed from: e */
    private C7523v f26962e;

    /* renamed from: f */
    private final C7265a0 f26963f;

    /* renamed from: g */
    private final C7354f f26964g;

    /* renamed from: h */
    private final AbstractC7561h f26965h;

    /* renamed from: i */
    private final AbstractC7560g f26966i;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$a */
    /* loaded from: classes2.dex */
    public abstract class AbstractC7386a implements AbstractC7543b0 {

        /* renamed from: a */
        private final C7566l f26967a;

        /* renamed from: b */
        private boolean f26968b;

        public AbstractC7386a() {
            this.f26967a = new C7566l(C7385b.this.f26965h.mo25334f());
        }

        /* renamed from: b */
        protected final boolean mo25548b() {
            return this.f26968b;
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: c */
        public long mo25333c(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "sink");
            try {
                return C7385b.this.f26965h.mo25333c(c7557f, j);
            } catch (IOException e) {
                C7385b.this.mo25521e().mo25493y();
                mo25549d();
                throw e;
            }
        }

        /* renamed from: d */
        public final void mo25549d() {
            if (C7385b.this.f26960c == 6) {
                return;
            }
            if (C7385b.this.f26960c == 5) {
                C7385b.this.m31344r(this.f26967a);
                C7385b.this.f26960c = 6;
                return;
            }
            throw new IllegalStateException("state: " + C7385b.this.f26960c);
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: f */
        public C7545c0 mo25334f() {
            return this.f26967a;
        }

        /* renamed from: l */
        protected final void mo25550l(boolean z) {
            this.f26968b = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$b */
    /* loaded from: classes2.dex */
    public final class C7387b implements AbstractC7583z {

        /* renamed from: a */
        private final C7566l f26970a;

        /* renamed from: b */
        private boolean f26971b;

        public C7387b() {
            this.f26970a = new C7566l(C7385b.this.f26966i.mo25551f());
        }

        @Override // p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f26971b) {
                return;
            }
            this.f26971b = true;
            C7385b.this.f26966i.mo26015m("0\r\n\r\n");
            C7385b.this.m31344r(this.f26970a);
            C7385b.this.f26960c = 3;
        }

        @Override // p462i.AbstractC7583z
        /* renamed from: f */
        public C7545c0 mo25551f() {
            return this.f26970a;
        }

        @Override // p462i.AbstractC7583z, java.io.Flushable
        public synchronized void flush() {
            if (this.f26971b) {
                return;
            }
            C7385b.this.f26966i.flush();
        }

        @Override // p462i.AbstractC7583z
        /* renamed from: o */
        public void mo25384o(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "source");
            if (!this.f26971b) {
                if (j == 0) {
                    return;
                }
                C7385b.this.f26966i.mo26020q(j);
                C7385b.this.f26966i.mo26015m("\r\n");
                C7385b.this.f26966i.mo25384o(c7557f, j);
                C7385b.this.f26966i.mo26015m("\r\n");
                return;
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$c */
    /* loaded from: classes2.dex */
    public final class C7388c extends AbstractC7386a {

        /* renamed from: d */
        private long f26973d = -1;

        /* renamed from: e */
        private boolean f26974e = true;

        /* renamed from: f */
        private final C7526w f26975f;

        /* renamed from: g */
        final /* synthetic */ C7385b f26976g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7388c(C7385b c7385b, C7526w c7526w) {
            super();
            C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            this.f26976g = c7385b;
            this.f26975f = c7526w;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
            if (r1 != false) goto L15;
         */
        /* renamed from: B */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m31369B() {
            CharSequence m30372r0;
            boolean m30328z;
            if (this.f26973d != -1) {
                this.f26976g.f26965h.mo26026s();
            }
            try {
                this.f26973d = this.f26976g.f26965h.mo26040y();
                String mo26026s = this.f26976g.f26965h.mo26026s();
                if (mo26026s == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                m30372r0 = C7096q.m30372r0(mo26026s);
                String obj = m30372r0.toString();
                if (this.f26973d >= 0) {
                    if (obj.length() > 0) {
                        m30328z = C7095p.m30328z(obj, ";", false, 2, null);
                    }
                    if (this.f26973d != 0) {
                        return;
                    }
                    this.f26974e = false;
                    C7385b c7385b = this.f26976g;
                    c7385b.f26962e = c7385b.f26961d.mo25544a();
                    C7265a0 c7265a0 = this.f26976g.f26963f;
                    C7234l.m30615c(c7265a0);
                    AbstractC7503o mo25097n = c7265a0.mo25097n();
                    C7526w c7526w = this.f26975f;
                    C7523v c7523v = this.f26976g.f26962e;
                    C7234l.m30615c(c7523v);
                    C7374e.m31303f(mo25097n, c7526w, c7523v);
                    mo25549d();
                    return;
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f26973d + obj + '\"');
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // p448h.p449i0.p455h.C7385b.AbstractC7386a, p462i.AbstractC7543b0
        /* renamed from: c */
        public long mo25333c(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(true ^ mo25548b())) {
                throw new IllegalStateException("closed".toString());
            } else {
                if (!this.f26974e) {
                    return -1L;
                }
                long j2 = this.f26973d;
                if (j2 == 0 || j2 == -1) {
                    m31369B();
                    if (!this.f26974e) {
                        return -1L;
                    }
                }
                long mo25333c = super.mo25333c(c7557f, Math.min(j, this.f26973d));
                if (mo25333c != -1) {
                    this.f26973d -= mo25333c;
                    return mo25333c;
                }
                this.f26976g.mo25521e().mo25493y();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                mo25549d();
                throw protocolException;
            }
        }

        @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (mo25548b()) {
                return;
            }
            if (this.f26974e && !C7313b.m31014p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f26976g.mo25521e().mo25493y();
                mo25549d();
            }
            mo25550l(true);
        }
    }

    /* renamed from: h.i0.h.b$d */
    /* loaded from: classes2.dex */
    public static final class C7389d {
        private C7389d() {
        }

        public /* synthetic */ C7389d(C7229g c7229g) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$e */
    /* loaded from: classes2.dex */
    public final class C7390e extends AbstractC7386a {

        /* renamed from: d */
        private long f26977d;

        public C7390e(long j) {
            super();
            this.f26977d = j;
            if (j == 0) {
                mo25549d();
            }
        }

        @Override // p448h.p449i0.p455h.C7385b.AbstractC7386a, p462i.AbstractC7543b0
        /* renamed from: c */
        public long mo25333c(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(true ^ mo25548b())) {
                throw new IllegalStateException("closed".toString());
            } else {
                long j2 = this.f26977d;
                if (j2 == 0) {
                    return -1L;
                }
                long mo25333c = super.mo25333c(c7557f, Math.min(j2, j));
                if (mo25333c == -1) {
                    C7385b.this.mo25521e().mo25493y();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    mo25549d();
                    throw protocolException;
                }
                long j3 = this.f26977d - mo25333c;
                this.f26977d = j3;
                if (j3 == 0) {
                    mo25549d();
                }
                return mo25333c;
            }
        }

        @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (mo25548b()) {
                return;
            }
            if (this.f26977d != 0 && !C7313b.m31014p(this, 100, TimeUnit.MILLISECONDS)) {
                C7385b.this.mo25521e().mo25493y();
                mo25549d();
            }
            mo25550l(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$f */
    /* loaded from: classes2.dex */
    public final class C7391f implements AbstractC7583z {

        /* renamed from: a */
        private final C7566l f26979a;

        /* renamed from: b */
        private boolean f26980b;

        public C7391f() {
            this.f26979a = new C7566l(C7385b.this.f26966i.mo25551f());
        }

        @Override // p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f26980b) {
                return;
            }
            this.f26980b = true;
            C7385b.this.m31344r(this.f26979a);
            C7385b.this.f26960c = 3;
        }

        @Override // p462i.AbstractC7583z
        /* renamed from: f */
        public C7545c0 mo25551f() {
            return this.f26979a;
        }

        @Override // p462i.AbstractC7583z, java.io.Flushable
        public void flush() {
            if (this.f26980b) {
                return;
            }
            C7385b.this.f26966i.flush();
        }

        @Override // p462i.AbstractC7583z
        /* renamed from: o */
        public void mo25384o(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "source");
            if (!this.f26980b) {
                C7313b.m31007i(c7557f.mo25987X(), 0L, j);
                C7385b.this.f26966i.mo25384o(c7557f, j);
                return;
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.i0.h.b$g */
    /* loaded from: classes2.dex */
    public final class C7392g extends AbstractC7386a {

        /* renamed from: d */
        private boolean f26982d;

        public C7392g() {
            super();
        }

        @Override // p448h.p449i0.p455h.C7385b.AbstractC7386a, p462i.AbstractC7543b0
        /* renamed from: c */
        public long mo25333c(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            } else if (!(!mo25548b())) {
                throw new IllegalStateException("closed".toString());
            } else {
                if (this.f26982d) {
                    return -1L;
                }
                long mo25333c = super.mo25333c(c7557f, j);
                if (mo25333c != -1) {
                    return mo25333c;
                }
                this.f26982d = true;
                mo25549d();
                return -1L;
            }
        }

        @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (mo25548b()) {
                return;
            }
            if (!this.f26982d) {
                mo25549d();
            }
            mo25550l(true);
        }
    }

    public C7385b(C7265a0 c7265a0, C7354f c7354f, AbstractC7561h abstractC7561h, AbstractC7560g abstractC7560g) {
        C7234l.m30617e(c7354f, "connection");
        C7234l.m30617e(abstractC7561h, "source");
        C7234l.m30617e(abstractC7560g, "sink");
        this.f26963f = c7265a0;
        this.f26964g = c7354f;
        this.f26965h = abstractC7561h;
        this.f26966i = abstractC7560g;
        this.f26961d = new C7383a(abstractC7561h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m31344r(C7566l c7566l) {
        C7545c0 mo26087i = c7566l.mo26087i();
        c7566l.mo26088j(C7545c0.f27381a);
        mo26087i.mo25950a();
        mo26087i.mo25951b();
    }

    /* renamed from: s */
    private final boolean m31345s(C7281c0 c7281c0) {
        boolean m30315m;
        m30315m = C7095p.m30315m("chunked", c7281c0.mo25186d("Transfer-Encoding"), true);
        return m30315m;
    }

    /* renamed from: t */
    private final boolean m31346t(C7293e0 c7293e0) {
        boolean m30315m;
        m30315m = C7095p.m30315m("chunked", C7293e0.m30890H(c7293e0, "Transfer-Encoding", null, 2, null), true);
        return m30315m;
    }

    /* renamed from: u */
    private final AbstractC7583z m31347u() {
        boolean z = true;
        if (this.f26960c != 1) {
            z = false;
        }
        if (z) {
            this.f26960c = 2;
            return new C7387b();
        }
        throw new IllegalStateException(("state: " + this.f26960c).toString());
    }

    /* renamed from: v */
    private final AbstractC7543b0 m31348v(C7526w c7526w) {
        if (this.f26960c == 4) {
            this.f26960c = 5;
            return new C7388c(this, c7526w);
        }
        throw new IllegalStateException(("state: " + this.f26960c).toString());
    }

    /* renamed from: w */
    private final AbstractC7543b0 m31349w(long j) {
        if (this.f26960c == 4) {
            this.f26960c = 5;
            return new C7390e(j);
        }
        throw new IllegalStateException(("state: " + this.f26960c).toString());
    }

    /* renamed from: x */
    private final AbstractC7583z m31350x() {
        boolean z = true;
        if (this.f26960c != 1) {
            z = false;
        }
        if (z) {
            this.f26960c = 2;
            return new C7391f();
        }
        throw new IllegalStateException(("state: " + this.f26960c).toString());
    }

    /* renamed from: y */
    private final AbstractC7543b0 m31351y() {
        if (this.f26960c == 4) {
            this.f26960c = 5;
            mo25521e().mo25493y();
            return new C7392g();
        }
        throw new IllegalStateException(("state: " + this.f26960c).toString());
    }

    /* renamed from: A */
    public final void mo25546A(C7523v c7523v, String str) {
        C7234l.m30617e(c7523v, IOptionConstant.headers);
        C7234l.m30617e(str, "requestLine");
        if (!(this.f26960c == 0)) {
            throw new IllegalStateException(("state: " + this.f26960c).toString());
        }
        this.f26966i.mo26015m(str).mo26015m("\r\n");
        int size = c7523v.size();
        for (int i = 0; i < size; i++) {
            this.f26966i.mo26015m(c7523v.mo25865c(i)).mo26015m(": ").mo26015m(c7523v.mo25868f(i)).mo26015m("\r\n");
        }
        this.f26966i.mo26015m("\r\n");
        this.f26960c = 1;
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: a */
    public void mo25516a() {
        this.f26966i.flush();
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: b */
    public void mo25517b(C7281c0 c7281c0) {
        C7234l.m30617e(c7281c0, "request");
        C7378i c7378i = C7378i.f26949a;
        Proxy.Type type = mo25521e().mo25494z().mo25311b().type();
        C7234l.m30616d(type, "connection.route().proxy.type()");
        mo25546A(c7281c0.mo25188f(), c7378i.mo25540a(c7281c0, type));
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: c */
    public AbstractC7543b0 mo25518c(C7293e0 c7293e0) {
        long m31017s;
        C7234l.m30617e(c7293e0, "response");
        if (!C7374e.m31299b(c7293e0)) {
            m31017s = 0;
        } else if (m31346t(c7293e0)) {
            return m31348v(c7293e0.mo25251Q().mo25193k());
        } else {
            m31017s = C7313b.m31017s(c7293e0);
            if (m31017s == -1) {
                return m31351y();
            }
        }
        return m31349w(m31017s);
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    public void cancel() {
        mo25521e().mo25478d();
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: d */
    public C7293e0.C7294a mo25520d(boolean z) {
        int i = this.f26960c;
        boolean z2 = true;
        if (i != 1 && i != 3) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException(("state: " + this.f26960c).toString());
        }
        try {
            C7381k mo25543a = C7381k.f26952a.mo25543a(this.f26961d.mo25545b());
            C7293e0.C7294a mo25266k = new C7293e0.C7294a().mo25271p(mo25543a.f26953b).mo25262g(mo25543a.f26954c).mo25268m(mo25543a.f26955d).mo25266k(this.f26961d.mo25544a());
            if (z && mo25543a.f26954c == 100) {
                return null;
            }
            if (mo25543a.f26954c == 100) {
                this.f26960c = 3;
                return mo25266k;
            }
            this.f26960c = 4;
            return mo25266k;
        } catch (EOFException e) {
            String mo25900p = mo25521e().mo25494z().mo25310a().mo25075l().mo25900p();
            throw new IOException("unexpected end of stream on " + mo25900p, e);
        }
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: e */
    public C7354f mo25521e() {
        return this.f26964g;
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: f */
    public void mo25522f() {
        this.f26966i.flush();
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: g */
    public long mo25523g(C7293e0 c7293e0) {
        C7234l.m30617e(c7293e0, "response");
        if (!C7374e.m31299b(c7293e0)) {
            return 0L;
        }
        if (!m31346t(c7293e0)) {
            return C7313b.m31017s(c7293e0);
        }
        return -1L;
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: h */
    public AbstractC7583z mo25524h(C7281c0 c7281c0, long j) {
        C7234l.m30617e(c7281c0, "request");
        if (c7281c0.mo25183a() == null || !c7281c0.mo25183a().mo25222f()) {
            if (m31345s(c7281c0)) {
                return m31347u();
            }
            if (j == -1) {
                throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
            }
            return m31350x();
        }
        throw new ProtocolException("Duplex connections are not supported for HTTP/1");
    }

    /* renamed from: z */
    public final void mo25547z(C7293e0 c7293e0) {
        C7234l.m30617e(c7293e0, "response");
        long m31017s = C7313b.m31017s(c7293e0);
        if (m31017s == -1) {
            return;
        }
        AbstractC7543b0 m31349w = m31349w(m31017s);
        C7313b.m30985I(m31349w, SubsamplingScaleImageView.TILE_SIZE_AUTO, TimeUnit.MILLISECONDS);
        m31349w.close();
    }
}
