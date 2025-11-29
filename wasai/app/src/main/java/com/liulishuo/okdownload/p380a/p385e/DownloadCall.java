package com.liulishuo.okdownload.p380a.p385e;

import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.AbstractRunnableC3608b;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BlockInfo;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p381a.DownloadStore;
import com.liulishuo.okdownload.p380a.p382b.EndCause;
import com.liulishuo.okdownload.p380a.p382b.ResumeFailedCause;
import com.zhihu.matisse.filter.Filter;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.liulishuo.okdownload.a.e.e */
/* loaded from: classes.dex */
public class DownloadCall extends AbstractRunnableC3608b implements Comparable<DownloadCall> {

    /* renamed from: g */
    private static final ExecutorService f16829g = new ThreadPoolExecutor(0, (int) Filter.MAX, 60, TimeUnit.SECONDS, new SynchronousQueue(), C3609c.m7264a("OkDownload Block", false));

    /* renamed from: b */
    public final DownloadTask f16830b;

    /* renamed from: c */
    public final boolean f16831c;

    /* renamed from: d */
    volatile DownloadCache f16832d;

    /* renamed from: e */
    volatile boolean f16833e;

    /* renamed from: f */
    volatile boolean f16834f;

    /* renamed from: h */
    private final ArrayList<DownloadChain> f16835h;

    /* renamed from: i */
    private volatile Thread f16836i;

    /* renamed from: j */
    private final DownloadStore f16837j;

    @Override // com.liulishuo.okdownload.p380a.AbstractRunnableC3608b
    /* renamed from: a */
    protected void mo7159a(InterruptedException interruptedException) {
    }

    private DownloadCall(DownloadTask cVar, boolean z, DownloadStore eVar) {
        this(cVar, z, new ArrayList(), eVar);
    }

    DownloadCall(DownloadTask cVar, boolean z, ArrayList<DownloadChain> arrayList, DownloadStore eVar) {
        super("download call: " + cVar.mo7037c());
        this.f16830b = cVar;
        this.f16831c = z;
        this.f16835h = arrayList;
        this.f16837j = eVar;
    }

    /* renamed from: a */
    public static DownloadCall m7160a(DownloadTask cVar, boolean z, DownloadStore eVar) {
        return new DownloadCall(cVar, z, eVar);
    }

    /* renamed from: c */
    public boolean m7155c() {
        return this.f16833e;
    }

    /* renamed from: d */
    public boolean m7153d() {
        return this.f16834f;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x014d A[LOOP:0: B:3:0x0013->B:34:0x014d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0162 A[EDGE_INSN: B:68:0x0162->B:41:0x0162 ?: BREAK  , SYNTHETIC] */
    @Override // com.liulishuo.okdownload.p380a.AbstractRunnableC3608b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo7169a() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.p380a.p385e.DownloadCall.mo7169a():void");
    }

    /* renamed from: g */
    private void m7150g() {
        this.f16837j.mo7286d(this.f16830b.mo7037c());
        OkDownload.m7017j().m7025b().m7236a().taskStart(this.f16830b);
    }

    /* renamed from: a */
    private void m7164a(DownloadCache dVar, EndCause aVar, Exception exc) {
        if (aVar != EndCause.CANCELED) {
            synchronized (this) {
                if (!this.f16833e) {
                    this.f16834f = true;
                    this.f16837j.mo7288a(this.f16830b.mo7037c(), aVar, exc);
                    if (aVar == EndCause.COMPLETED) {
                        this.f16837j.mo7283g(this.f16830b.mo7037c());
                        OkDownload.m7017j().m7021f().m7079a(dVar.m7186a(), this.f16830b);
                    }
                    OkDownload.m7017j().m7025b().m7236a().taskEnd(this.f16830b, aVar, exc);
                    return;
                }
                return;
            }
        }
        throw new IllegalAccessError("can't recognize cancelled on here");
    }

    /* renamed from: a */
    DownloadCache m7168a(BreakpointInfo bVar) {
        return new DownloadCache(OkDownload.m7017j().m7021f().m7077a(this.f16830b, bVar, this.f16837j));
    }

    /* renamed from: e */
    int m7152e() {
        return this.f16830b.m7041x();
    }

    /* renamed from: a */
    void m7165a(DownloadCache dVar, BreakpointInfo bVar) throws InterruptedException {
        int e = bVar.m7307e();
        ArrayList arrayList = new ArrayList(bVar.m7307e());
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < e; i++) {
            BlockInfo a = bVar.m7316a(i);
            if (!C3609c.m7277a(a.m7324a(), a.m7321c())) {
                C3609c.m7272a(a);
                DownloadChain a2 = DownloadChain.m7148a(i, this.f16830b, bVar, dVar, this.f16837j);
                arrayList.add(a2);
                arrayList2.add(Integer.valueOf(a2.m7143d()));
            }
        }
        if (!this.f16833e) {
            dVar.m7186a().m7096a(arrayList2);
            m7158a(arrayList);
        }
    }

    @Override // com.liulishuo.okdownload.p380a.AbstractRunnableC3608b
    /* renamed from: b */
    protected void mo7157b() {
        OkDownload.m7017j().m7027a().m7227a(this);
        C3609c.m7258b("DownloadCall", "call is finished " + this.f16830b.mo7037c());
    }

    /* renamed from: a */
    void m7158a(List<DownloadChain> list) throws InterruptedException {
        ArrayList arrayList = new ArrayList(list.size());
        try {
            for (DownloadChain fVar : list) {
                arrayList.add(m7162a(fVar));
            }
            this.f16835h.addAll(list);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Future future = (Future) it2.next();
                if (!future.isDone()) {
                    try {
                        future.get();
                    } catch (CancellationException | ExecutionException unused) {
                    }
                }
            }
        } finally {
            this.f16835h.removeAll(list);
        }
    }

    /* renamed from: a */
    BreakpointLocalCheck m7167a(BreakpointInfo bVar, long j) {
        return new BreakpointLocalCheck(this.f16830b, bVar, j);
    }

    /* renamed from: b */
    BreakpointRemoteCheck m7156b(BreakpointInfo bVar) {
        return new BreakpointRemoteCheck(this.f16830b, bVar);
    }

    /* renamed from: c */
    void m7154c(BreakpointInfo bVar) {
        DownloadTask.C3646c.m7030a(this.f16830b, bVar);
    }

    /* renamed from: a */
    void m7166a(BreakpointInfo bVar, BreakpointRemoteCheck bVar2, ResumeFailedCause bVar3) {
        C3609c.m7269a(this.f16830b, bVar, bVar2.m7205d(), bVar2.m7206c());
        OkDownload.m7017j().m7025b().m7236a().downloadFromBeginning(this.f16830b, bVar, bVar3);
    }

    /* renamed from: a */
    Future<?> m7162a(DownloadChain fVar) {
        return f16829g.submit(fVar);
    }

    /* renamed from: a */
    public boolean m7161a(DownloadTask cVar) {
        return this.f16830b.equals(cVar);
    }

    /* renamed from: f */
    public File m7151f() {
        return this.f16830b.m7052m();
    }

    @SuppressFBWarnings(justification = "This special case is just for task priority", value = {"Eq"})
    /* renamed from: a */
    public int compareTo(DownloadCall eVar) {
        return eVar.m7152e() - m7152e();
    }
}
