package com.liulishuo.okdownload.p380a.p385e;

import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p381a.DownloadStore;
import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import com.liulishuo.okdownload.p380a.p384d.CallbackDispatcher;
import com.liulishuo.okdownload.p380a.p386f.InterruptException;
import com.liulishuo.okdownload.p380a.p387g.MultiPointOutputStream;
import com.liulishuo.okdownload.p380a.p388h.AbstractC3641c;
import com.liulishuo.okdownload.p380a.p388h.BreakpointInterceptor;
import com.liulishuo.okdownload.p380a.p388h.FetchDataInterceptor;
import com.liulishuo.okdownload.p380a.p388h.RetryInterceptor;
import com.liulishuo.okdownload.p380a.p388h.p389a.C3640a;
import com.liulishuo.okdownload.p380a.p388h.p389a.HeaderInterceptor;
import com.zhihu.matisse.filter.Filter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.liulishuo.okdownload.a.e.f */
/* loaded from: classes.dex */
public class DownloadChain implements Runnable {

    /* renamed from: h */
    private static final ExecutorService f16838h = new ThreadPoolExecutor(0, (int) Filter.MAX, 60, TimeUnit.SECONDS, new SynchronousQueue(), C3609c.m7264a("OkDownload Cancel Block", false));

    /* renamed from: e */
    long f16843e;

    /* renamed from: f */
    volatile Thread f16844f;

    /* renamed from: i */
    private final int f16846i;

    /* renamed from: j */
    private final DownloadTask f16847j;

    /* renamed from: k */
    private final BreakpointInfo f16848k;

    /* renamed from: l */
    private final DownloadCache f16849l;

    /* renamed from: m */
    private long f16850m;

    /* renamed from: n */
    private volatile DownloadConnection f16851n;

    /* renamed from: p */
    private final DownloadStore f16853p;

    /* renamed from: a */
    final List<AbstractC3641c.AbstractC3642a> f16839a = new ArrayList();

    /* renamed from: b */
    final List<AbstractC3641c.AbstractC3643b> f16840b = new ArrayList();

    /* renamed from: c */
    int f16841c = 0;

    /* renamed from: d */
    int f16842d = 0;

    /* renamed from: g */
    final AtomicBoolean f16845g = new AtomicBoolean(false);

    /* renamed from: q */
    private final Runnable f16854q = new Runnable() { // from class: com.liulishuo.okdownload.a.e.f.1
        @Override // java.lang.Runnable
        public void run() {
            DownloadChain.this.m7136k();
        }
    };

    /* renamed from: o */
    private final CallbackDispatcher f16852o = OkDownload.m7017j().m7025b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static DownloadChain m7148a(int i, DownloadTask cVar, BreakpointInfo bVar, DownloadCache dVar, DownloadStore eVar) {
        return new DownloadChain(i, cVar, bVar, dVar, eVar);
    }

    private DownloadChain(int i, DownloadTask cVar, BreakpointInfo bVar, DownloadCache dVar, DownloadStore eVar) {
        this.f16846i = i;
        this.f16847j = cVar;
        this.f16849l = dVar;
        this.f16848k = bVar;
        this.f16853p = eVar;
    }

    /* renamed from: a */
    public long m7149a() {
        return this.f16850m;
    }

    /* renamed from: a */
    public void m7147a(long j) {
        this.f16850m = j;
    }

    /* renamed from: b */
    public DownloadTask m7146b() {
        return this.f16847j;
    }

    /* renamed from: c */
    public BreakpointInfo m7144c() {
        return this.f16848k;
    }

    /* renamed from: d */
    public int m7143d() {
        return this.f16846i;
    }

    /* renamed from: e */
    public DownloadCache m7142e() {
        return this.f16849l;
    }

    /* renamed from: f */
    public MultiPointOutputStream m7141f() {
        return this.f16849l.m7186a();
    }

    /* renamed from: g */
    public synchronized DownloadConnection m7140g() throws IOException {
        if (!this.f16849l.m7171j()) {
            if (this.f16851n == null) {
                String b = this.f16849l.m7183b();
                if (b == null) {
                    b = this.f16848k.m7303i();
                }
                C3609c.m7258b("DownloadChain", "create connection on url: " + b);
                this.f16851n = OkDownload.m7017j().m7023d().mo7237a(b);
            }
        } else {
            throw InterruptException.f16865a;
        }
        return this.f16851n;
    }

    /* renamed from: b */
    public void m7145b(long j) {
        this.f16843e += j;
    }

    /* renamed from: h */
    public void m7139h() {
        if (this.f16843e != 0) {
            this.f16852o.m7236a().fetchProgress(this.f16847j, this.f16846i, this.f16843e);
            this.f16843e = 0L;
        }
    }

    /* renamed from: i */
    void m7138i() throws IOException {
        CallbackDispatcher b = OkDownload.m7017j().m7025b();
        RetryInterceptor dVar = new RetryInterceptor();
        BreakpointInterceptor aVar = new BreakpointInterceptor();
        this.f16839a.add(dVar);
        this.f16839a.add(aVar);
        this.f16839a.add(new HeaderInterceptor());
        this.f16839a.add(new C3640a());
        this.f16841c = 0;
        DownloadConnection.AbstractC3613a l = m7135l();
        if (!this.f16849l.m7171j()) {
            b.m7236a().fetchStart(this.f16847j, this.f16846i, m7149a());
            FetchDataInterceptor bVar = new FetchDataInterceptor(this.f16846i, l.mo7244e(), m7141f(), this.f16847j);
            this.f16840b.add(dVar);
            this.f16840b.add(aVar);
            this.f16840b.add(bVar);
            this.f16842d = 0;
            b.m7236a().fetchEnd(this.f16847j, this.f16846i, m7134m());
            return;
        }
        throw InterruptException.f16865a;
    }

    /* renamed from: j */
    public void m7137j() {
        this.f16841c = 1;
        m7136k();
    }

    /* renamed from: k */
    public synchronized void m7136k() {
        if (this.f16851n != null) {
            this.f16851n.mo7249b();
            C3609c.m7258b("DownloadChain", "release connection " + this.f16851n + " task[" + this.f16847j.mo7037c() + "] block[" + this.f16846i + "]");
        }
        this.f16851n = null;
    }

    /* renamed from: l */
    public DownloadConnection.AbstractC3613a m7135l() throws IOException {
        if (!this.f16849l.m7171j()) {
            List<AbstractC3641c.AbstractC3642a> list = this.f16839a;
            int i = this.f16841c;
            this.f16841c = i + 1;
            return list.get(i).mo7073a(this);
        }
        throw InterruptException.f16865a;
    }

    /* renamed from: m */
    public long m7134m() throws IOException {
        if (!this.f16849l.m7171j()) {
            List<AbstractC3641c.AbstractC3643b> list = this.f16840b;
            int i = this.f16842d;
            this.f16842d = i + 1;
            return list.get(i).mo7072b(this);
        }
        throw InterruptException.f16865a;
    }

    /* renamed from: n */
    public long m7133n() throws IOException {
        if (this.f16842d == this.f16840b.size()) {
            this.f16842d--;
        }
        return m7134m();
    }

    /* renamed from: o */
    boolean m7132o() {
        return this.f16845g.get();
    }

    /* renamed from: p */
    public DownloadStore m7131p() {
        return this.f16853p;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!m7132o()) {
            this.f16844f = Thread.currentThread();
            try {
                m7138i();
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.f16845g.set(true);
                m7130q();
                throw th;
            }
            this.f16845g.set(true);
            m7130q();
            return;
        }
        throw new IllegalAccessError("The chain has been finished!");
    }

    /* renamed from: q */
    void m7130q() {
        f16838h.execute(this.f16854q);
    }
}
