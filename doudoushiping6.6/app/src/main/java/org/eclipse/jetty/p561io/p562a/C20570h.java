package org.eclipse.jetty.p561io.p562a;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.Locale;
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20602l;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.p561io.p562a.AbstractC20573i;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.C20946e;

/* renamed from: org.eclipse.jetty.io.a.h */
/* loaded from: classes.dex */
public class C20570h extends C20564b implements AbstractC20591d, AbstractC20602l {

    /* renamed from: g */
    public static final AbstractC20904e f63864g = C20902d.m3423e("org.eclipse.jetty.io.nio");

    /* renamed from: o */
    private static final int f63865o = -1;

    /* renamed from: p */
    private static final int f63866p = 0;

    /* renamed from: q */
    private static final int f63867q = 1;

    /* renamed from: r */
    private static final int f63868r = 2;

    /* renamed from: A */
    private boolean f63869A;

    /* renamed from: i */
    private final AbstractC20573i.C20577c f63871i;

    /* renamed from: j */
    private final AbstractC20573i f63872j;

    /* renamed from: k */
    private SelectionKey f63873k;

    /* renamed from: m */
    private int f63875m;

    /* renamed from: n */
    private volatile AbstractC20563a f63876n;

    /* renamed from: v */
    private boolean f63880v;

    /* renamed from: w */
    private boolean f63881w;

    /* renamed from: y */
    private volatile long f63883y;

    /* renamed from: z */
    private volatile boolean f63884z;

    /* renamed from: h */
    private final boolean f63870h = System.getProperty("os.name").toLowerCase(Locale.ENGLISH).contains("win");

    /* renamed from: l */
    private final Runnable f63874l = new Runnable() { // from class: org.eclipse.jetty.io.a.h.1
        @Override // java.lang.Runnable
        public void run() {
            C20570h.this.m5569J();
        }
    };

    /* renamed from: u */
    private volatile boolean f63879u = true;

    /* renamed from: s */
    private int f63877s = 0;

    /* renamed from: t */
    private boolean f63878t = false;

    /* renamed from: x */
    private boolean f63882x = true;

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: l */
    public boolean mo5465l() {
        return false;
    }

    public C20570h(SocketChannel socketChannel, AbstractC20573i.C20577c cVar, SelectionKey selectionKey, int i) throws IOException {
        super(socketChannel, i);
        this.f63872j = cVar.m5532b();
        this.f63871i = cVar;
        this.f63873k = selectionKey;
        mo5471a(true);
    }

    /* renamed from: C */
    public SelectionKey m5576C() {
        SelectionKey selectionKey;
        synchronized (this) {
            selectionKey = this.f63873k;
        }
        return selectionKey;
    }

    /* renamed from: D */
    public AbstractC20573i m5575D() {
        return this.f63872j;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20602l
    /* renamed from: b */
    public AbstractC20603m mo4647b() {
        return this.f63876n;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20602l
    /* renamed from: a */
    public void mo4228a(AbstractC20603m mVar) {
        AbstractC20563a aVar = this.f63876n;
        this.f63876n = (AbstractC20563a) mVar;
        if (aVar != null && aVar != this.f63876n) {
            this.f63872j.mo4542a(this, aVar);
        }
    }

    /* renamed from: E */
    public long m5574E() {
        return this.f63883y;
    }

    /* renamed from: F */
    public void m5573F() {
        synchronized (this) {
            if (this.f63873k != null && this.f63873k.isValid()) {
                if (!this.f63880v && !this.f63881w) {
                    if ((this.f63873k.readyOps() & 4) == 4 && (this.f63873k.interestOps() & 4) == 4) {
                        this.f63875m = this.f63873k.interestOps() & (-5);
                        this.f63873k.interestOps(this.f63875m);
                        this.f63879u = true;
                    }
                    if (this.f63877s >= 1) {
                        this.f63873k.interestOps(0);
                    } else {
                        mo5469d();
                        if (this.f63877s >= 1 && !this.f63871i.m5532b().m5546f()) {
                            this.f63873k.interestOps(0);
                        }
                    }
                    return;
                }
                if (this.f63880v && this.f63873k.isReadable()) {
                    this.f63880v = false;
                }
                if (this.f63881w && this.f63873k.isWritable()) {
                    this.f63881w = false;
                }
                notifyAll();
                this.f63873k.interestOps(0);
                if (this.f63877s < 1) {
                    m5577A();
                }
                return;
            }
            this.f63880v = false;
            this.f63881w = false;
            notifyAll();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: e */
    public void mo5468e() {
        synchronized (this) {
            int i = this.f63877s;
            if (i == -1 || i == 0) {
                mo5469d();
            } else if (i == 1 || i == 2) {
                this.f63877s = 2;
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: d */
    public void mo5469d() {
        synchronized (this) {
            if (this.f63877s <= 0) {
                if (this.f63878t) {
                    this.f63877s = -1;
                } else {
                    this.f63877s = 1;
                    if (!this.f63872j.mo4546a(this.f63874l)) {
                        this.f63877s = -1;
                        AbstractC20904e eVar = f63864g;
                        eVar.mo3414a("Dispatched Failed! " + this + " to " + this.f63872j, new Object[0]);
                        m5577A();
                    }
                }
            }
        }
    }

    /* renamed from: G */
    protected boolean m5572G() {
        synchronized (this) {
            if (this.f63877s != 2) {
                this.f63877s = 0;
                m5577A();
                return true;
            }
            this.f63877s = 1;
            return false;
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: a */
    public void mo5473a(C20946e.C20947a aVar) {
        m5568K().m5534a(aVar);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: a */
    public void mo5472a(C20946e.C20947a aVar, long j) {
        m5568K().m5533a(aVar, j);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: a */
    public void mo5471a(boolean z) {
        if (z) {
            this.f63883y = System.currentTimeMillis();
            this.f63884z = true;
            return;
        }
        this.f63884z = false;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: x */
    public boolean mo5464x() {
        return this.f63884z;
    }

    /* renamed from: H */
    protected void m5571H() {
        this.f63883y = System.currentTimeMillis();
    }

    /* renamed from: d */
    public void m5567d(long j) {
        if (mo5464x() && this.f63848f > 0) {
            final long j2 = j - this.f63883y;
            if (j2 > this.f63848f) {
                mo5471a(false);
                this.f63872j.mo4546a(new Runnable() { // from class: org.eclipse.jetty.io.a.h.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C20570h.this.mo5470c(j2);
                        } finally {
                            C20570h.this.mo5471a(true);
                        }
                    }
                });
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: c */
    public void mo5470c(long j) {
        try {
            synchronized (this) {
                this.f63878t = true;
            }
            if (this.f63848f > 0 && System.currentTimeMillis() - this.f63883y > this.f63848f) {
                this.f63876n.mo4539a(j);
            }
            synchronized (this) {
                this.f63878t = false;
                if (this.f63877s == -1) {
                    mo5469d();
                }
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.f63878t = false;
                if (this.f63877s == -1) {
                    mo5469d();
                }
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public int mo4648a(AbstractC20592e eVar) throws IOException {
        int a = super.mo4648a(eVar);
        if (a > 0) {
            m5571H();
        }
        return a;
    }

    @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public int mo4954a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
        int a = super.mo4954a(eVar, eVar2, eVar3);
        if (a == 0 && ((eVar != null && eVar.mo5443k()) || ((eVar2 != null && eVar2.mo5443k()) || (eVar3 != null && eVar3.mo5443k())))) {
            synchronized (this) {
                this.f63879u = false;
                if (this.f63877s < 1) {
                    m5577A();
                }
            }
        } else if (a > 0) {
            this.f63879u = true;
            m5571H();
        }
        return a;
    }

    @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: b */
    public int mo4953b(AbstractC20592e eVar) throws IOException {
        int b = super.mo4953b(eVar);
        if (b == 0 && eVar != null && eVar.mo5443k()) {
            synchronized (this) {
                this.f63879u = false;
                if (this.f63877s < 1) {
                    m5577A();
                }
            }
        } else if (b > 0) {
            this.f63879u = true;
            m5571H();
        }
        return b;
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public boolean mo5392a(long j) throws IOException {
        AbstractC20573i.C20577c cVar;
        synchronized (this) {
            if (!mo5389i()) {
                long c = this.f63871i.m5530c();
                long j2 = c + j;
                boolean x = mo5464x();
                mo5471a(true);
                this.f63880v = true;
                while (!mo5389i() && this.f63880v) {
                    try {
                        try {
                            m5577A();
                            wait(j > 0 ? j2 - c : 10000L);
                            cVar = this.f63871i;
                        } catch (InterruptedException e) {
                            f63864g.mo3407a(e);
                            cVar = this.f63871i;
                        }
                        c = cVar.m5530c();
                        if (this.f63880v && j > 0 && c >= j2) {
                            this.f63880v = false;
                            mo5471a(x);
                            return false;
                        }
                    } catch (Throwable th) {
                        this.f63871i.m5530c();
                        throw th;
                    }
                }
                this.f63880v = false;
                mo5471a(x);
                return true;
            }
            throw new EofException();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: b */
    public boolean mo5391b(long j) throws IOException {
        AbstractC20573i.C20577c cVar;
        synchronized (this) {
            if (!mo5390f()) {
                long c = this.f63871i.m5530c();
                long j2 = c + j;
                boolean x = mo5464x();
                mo5471a(true);
                this.f63881w = true;
                while (this.f63881w && !mo5390f()) {
                    try {
                        try {
                            m5577A();
                            wait(j > 0 ? j2 - c : 10000L);
                            cVar = this.f63871i;
                        } catch (InterruptedException e) {
                            f63864g.mo3407a(e);
                            cVar = this.f63871i;
                        }
                        c = cVar.m5530c();
                        if (this.f63881w && j > 0 && c >= j2) {
                            this.f63881w = false;
                            mo5471a(x);
                            return false;
                        }
                    } catch (Throwable th) {
                        this.f63871i.m5530c();
                        throw th;
                    }
                }
                this.f63881w = false;
                mo5471a(x);
                return true;
            }
            throw new EofException();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: h */
    public void mo5467h() {
        if (this.f63879u) {
            f63864g.mo3394c("Required scheduleWrite {}", this);
        }
        this.f63879u = false;
        m5577A();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20591d
    /* renamed from: k */
    public boolean mo5466k() {
        return this.f63879u;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0047 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053 A[Catch: Exception -> 0x0063, all -> 0x007f, TryCatch #0 {Exception -> 0x0063, blocks: (B:34:0x004f, B:36:0x0053, B:38:0x005b), top: B:53:0x004f, outer: #1 }] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m5577A() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.nio.channels.ByteChannel r0 = r6.m5586z()     // Catch: java.lang.Throwable -> L7f
            boolean r0 = r0.isOpen()     // Catch: java.lang.Throwable -> L7f
            r1 = -1
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L6c
            boolean r0 = r6.f63880v     // Catch: java.lang.Throwable -> L7f
            if (r0 != 0) goto L21
            int r0 = r6.f63877s     // Catch: java.lang.Throwable -> L7f
            if (r0 >= r3) goto L1f
            org.eclipse.jetty.io.a.a r0 = r6.f63876n     // Catch: java.lang.Throwable -> L7f
            boolean r0 = r0.mo4530e()     // Catch: java.lang.Throwable -> L7f
            if (r0 != 0) goto L1f
            goto L21
        L1f:
            r0 = 0
            goto L22
        L21:
            r0 = 1
        L22:
            boolean r4 = r6.f63881w     // Catch: java.lang.Throwable -> L7f
            if (r4 != 0) goto L31
            int r4 = r6.f63877s     // Catch: java.lang.Throwable -> L7f
            if (r4 >= r3) goto L2f
            boolean r4 = r6.f63879u     // Catch: java.lang.Throwable -> L7f
            if (r4 != 0) goto L2f
            goto L31
        L2f:
            r4 = 0
            goto L32
        L31:
            r4 = 1
        L32:
            java.net.Socket r5 = r6.f63845c     // Catch: java.lang.Throwable -> L7f
            boolean r5 = r5.isInputShutdown()     // Catch: java.lang.Throwable -> L7f
            if (r5 != 0) goto L3e
            if (r0 == 0) goto L3e
            r0 = 1
            goto L3f
        L3e:
            r0 = 0
        L3f:
            java.net.Socket r5 = r6.f63845c     // Catch: java.lang.Throwable -> L7f
            boolean r5 = r5.isOutputShutdown()     // Catch: java.lang.Throwable -> L7f
            if (r5 != 0) goto L4b
            if (r4 == 0) goto L4b
            r4 = 4
            goto L4c
        L4b:
            r4 = 0
        L4c:
            r0 = r0 | r4
            r6.f63875m = r0     // Catch: java.lang.Throwable -> L7f
            java.nio.channels.SelectionKey r0 = r6.f63873k     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            if (r0 == 0) goto L6c
            java.nio.channels.SelectionKey r0 = r6.f63873k     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            boolean r0 = r0.isValid()     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            if (r0 == 0) goto L6c
            java.nio.channels.SelectionKey r0 = r6.f63873k     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            int r0 = r0.interestOps()     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            r1 = r0
            goto L6c
        L63:
            r0 = move-exception
            r4 = 0
            r6.f63873k = r4     // Catch: java.lang.Throwable -> L7f
            org.eclipse.jetty.util.c.e r4 = org.eclipse.jetty.p561io.p562a.C20570h.f63864g     // Catch: java.lang.Throwable -> L7f
            r4.mo3390d(r0)     // Catch: java.lang.Throwable -> L7f
        L6c:
            int r0 = r6.f63875m     // Catch: java.lang.Throwable -> L7f
            if (r0 == r1) goto L71
            r2 = 1
        L71:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7f
            if (r2 == 0) goto L7e
            org.eclipse.jetty.io.a.i$c r0 = r6.f63871i
            r0.m5540a(r6)
            org.eclipse.jetty.io.a.i$c r0 = r6.f63871i
            r0.m5529d()
        L7e:
            return
        L7f:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.p561io.p562a.C20570h.m5577A():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public void m5570I() {
        synchronized (this) {
            if (!m5586z().isOpen()) {
                if (this.f63873k != null && this.f63873k.isValid()) {
                    this.f63873k.cancel();
                }
                if (this.f63882x) {
                    this.f63882x = false;
                    this.f63871i.m5536a(this);
                }
                this.f63873k = null;
            } else if (this.f63875m > 0) {
                if (this.f63873k != null && this.f63873k.isValid()) {
                    this.f63873k.interestOps(this.f63875m);
                }
                if (((SelectableChannel) m5586z()).isRegistered()) {
                    m5577A();
                } else {
                    try {
                        this.f63873k = ((SelectableChannel) m5586z()).register(this.f63871i.m5528e(), this.f63875m, this);
                    } catch (Exception e) {
                        f63864g.mo3390d(e);
                        if (this.f63873k != null && this.f63873k.isValid()) {
                            this.f63873k.cancel();
                        }
                        if (this.f63882x) {
                            this.f63871i.m5536a(this);
                        }
                        this.f63882x = false;
                        this.f63873k = null;
                    }
                }
            } else if (this.f63873k == null || !this.f63873k.isValid()) {
                this.f63873k = null;
            } else {
                this.f63873k.interestOps(0);
            }
        }
    }

    /* renamed from: J */
    protected void m5569J() {
        boolean z = true;
        while (z) {
            while (true) {
                try {
                    try {
                        try {
                            AbstractC20563a aVar = (AbstractC20563a) this.f63876n.mo4533c();
                            if (aVar != this.f63876n) {
                                f63864g.mo3394c("{} replaced {}", aVar, this.f63876n);
                                AbstractC20563a aVar2 = this.f63876n;
                                this.f63876n = aVar;
                                this.f63872j.mo4542a(this, aVar2);
                            } else {
                                try {
                                    break;
                                } catch (Throwable th) {
                                    if (z) {
                                        boolean G = m5572G();
                                        while (!G) {
                                            f63864g.mo3414a("SCEP.run() finally DISPATCHED", new Object[0]);
                                            G = m5572G();
                                        }
                                    }
                                    throw th;
                                }
                            }
                        } catch (EofException e) {
                            f63864g.mo3395c("EOF", e);
                            try {
                                mo4644j();
                            } catch (IOException e2) {
                                f63864g.mo3390d(e2);
                            }
                            if (!this.f63869A && mo5389i() && mo5381t()) {
                                this.f63869A = true;
                                try {
                                    this.f63876n.mo4524o();
                                } catch (Throwable th2) {
                                    f63864g.mo3415a("onInputShutdown failed", th2);
                                    try {
                                        mo4644j();
                                    } catch (IOException e3) {
                                        f63864g.mo3390d(e3);
                                    }
                                }
                                m5577A();
                            }
                        }
                    } catch (IOException e4) {
                        f63864g.mo3414a(e4.toString(), new Object[0]);
                        try {
                            mo4644j();
                        } catch (IOException e5) {
                            f63864g.mo3390d(e5);
                        }
                        if (!this.f63869A && mo5389i() && mo5381t()) {
                            this.f63869A = true;
                            try {
                                this.f63876n.mo4524o();
                            } catch (Throwable th3) {
                                f63864g.mo3415a("onInputShutdown failed", th3);
                                try {
                                    mo4644j();
                                } catch (IOException e6) {
                                    f63864g.mo3390d(e6);
                                }
                            }
                            m5577A();
                        }
                    }
                } catch (ClosedChannelException e7) {
                    f63864g.mo3390d(e7);
                    if (!this.f63869A && mo5389i() && mo5381t()) {
                        this.f63869A = true;
                        try {
                            this.f63876n.mo4524o();
                        } catch (Throwable th4) {
                            f63864g.mo3415a("onInputShutdown failed", th4);
                            try {
                                mo4644j();
                            } catch (IOException e8) {
                                f63864g.mo3390d(e8);
                            }
                        }
                        m5577A();
                    }
                }
            }
            if (!this.f63869A && mo5389i() && mo5381t()) {
                this.f63869A = true;
                try {
                    this.f63876n.mo4524o();
                } catch (Throwable th5) {
                    f63864g.mo3415a("onInputShutdown failed", th5);
                    try {
                        mo4644j();
                    } catch (IOException e9) {
                        f63864g.mo3390d(e9);
                    }
                }
                m5577A();
            }
            z = !m5572G();
        }
        if (z) {
            boolean G2 = m5572G();
            while (!G2) {
                f63864g.mo3414a("SCEP.run() finally DISPATCHED", new Object[0]);
                G2 = m5572G();
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: j */
    public void mo4644j() throws IOException {
        if (this.f63870h) {
            try {
                SelectionKey selectionKey = this.f63873k;
                if (selectionKey != null) {
                    selectionKey.cancel();
                }
            } catch (Throwable th) {
                f63864g.mo3390d(th);
            }
        }
        try {
            try {
                super.mo4644j();
            } catch (IOException e) {
                f63864g.mo3390d(e);
            }
        } finally {
            m5577A();
        }
    }

    public String toString() {
        SelectionKey selectionKey = this.f63873k;
        String str = "";
        if (selectionKey == null) {
            str = str + C16737c.f52603s;
        } else if (selectionKey.isValid()) {
            if (selectionKey.isReadable()) {
                str = str + "r";
            }
            if (selectionKey.isWritable()) {
                str = str + "w";
            }
        } else {
            str = str + "!";
        }
        return String.format("SCEP@%x{l(%s)<->r(%s),s=%d,open=%b,ishut=%b,oshut=%b,rb=%b,wb=%b,w=%b,i=%d%s}-{%s}", Integer.valueOf(hashCode()), this.f63845c.getRemoteSocketAddress(), this.f63845c.getLocalSocketAddress(), Integer.valueOf(this.f63877s), Boolean.valueOf(mo5381t()), Boolean.valueOf(mo5389i()), Boolean.valueOf(mo5390f()), Boolean.valueOf(this.f63880v), Boolean.valueOf(this.f63881w), Boolean.valueOf(this.f63879u), Integer.valueOf(this.f63875m), str, this.f63876n);
    }

    /* renamed from: K */
    public AbstractC20573i.C20577c m5568K() {
        return this.f63871i;
    }

    @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public void mo5393a(int i) throws IOException {
        this.f63848f = i;
    }
}
