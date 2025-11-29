package com.liulishuo.filedownloader.p246c;

import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadHttpException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p244a.FileDownloadConnection;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p246c.ConnectTask;
import com.liulishuo.filedownloader.p246c.ConnectionProfile;
import com.liulishuo.filedownloader.p246c.DownloadRunnable;
import com.liulishuo.filedownloader.p249f.FileDownloadOutputStream;
import com.liulishuo.filedownloader.p250g.FileDownloadExecutors;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadProperties;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.liulishuo.filedownloader.c.d */
/* loaded from: classes2.dex */
public class DownloadLaunchRunnable implements ProcessCallback, Runnable {

    /* renamed from: k */
    private static final int f25047k = 416;

    /* renamed from: l */
    private static final int f25048l = -1;

    /* renamed from: r */
    private static final ThreadPoolExecutor f25049r = FileDownloadExecutors.m11351a("ConnectionBlock");

    /* renamed from: A */
    private long f25050A;

    /* renamed from: B */
    private long f25051B;

    /* renamed from: C */
    private long f25052C;

    /* renamed from: D */
    private long f25053D;

    /* renamed from: a */
    int f25054a;

    /* renamed from: b */
    private final DownloadStatusCallback f25055b;

    /* renamed from: c */
    private final int f25056c;

    /* renamed from: d */
    private final FileDownloadModel f25057d;

    /* renamed from: e */
    private final FileDownloadHeader f25058e;

    /* renamed from: f */
    private final boolean f25059f;

    /* renamed from: g */
    private final boolean f25060g;

    /* renamed from: h */
    private final FileDownloadDatabase f25061h;

    /* renamed from: i */
    private final IThreadPoolMonitor f25062i;

    /* renamed from: j */
    private boolean f25063j;

    /* renamed from: m */
    private boolean f25064m;

    /* renamed from: n */
    private final boolean f25065n;

    /* renamed from: o */
    private final ArrayList<DownloadRunnable> f25066o;

    /* renamed from: p */
    private DownloadRunnable f25067p;

    /* renamed from: q */
    private boolean f25068q;

    /* renamed from: s */
    private boolean f25069s;

    /* renamed from: t */
    private boolean f25070t;

    /* renamed from: u */
    private boolean f25071u;

    /* renamed from: v */
    private final AtomicBoolean f25072v;

    /* renamed from: w */
    private volatile boolean f25073w;

    /* renamed from: x */
    private volatile boolean f25074x;

    /* renamed from: y */
    private volatile Exception f25075y;

    /* renamed from: z */
    private String f25076z;

    /* renamed from: i */
    private int m11615i() {
        return 5;
    }

    private DownloadLaunchRunnable(FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, IThreadPoolMonitor adVar, int i, int i2, boolean z, boolean z2, int i3) {
        this.f25056c = 5;
        this.f25064m = false;
        this.f25066o = new ArrayList<>(5);
        this.f25050A = 0L;
        this.f25051B = 0L;
        this.f25052C = 0L;
        this.f25053D = 0L;
        this.f25072v = new AtomicBoolean(true);
        this.f25073w = false;
        this.f25063j = false;
        this.f25057d = fileDownloadModel;
        this.f25058e = fileDownloadHeader;
        this.f25059f = z;
        this.f25060g = z2;
        this.f25061h = CustomComponentHolder.m11647a().m11640c();
        this.f25065n = CustomComponentHolder.m11647a().m11637f();
        this.f25062i = adVar;
        this.f25054a = i3;
        this.f25055b = new DownloadStatusCallback(fileDownloadModel, i3, i, i2);
    }

    private DownloadLaunchRunnable(DownloadStatusCallback fVar, FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, IThreadPoolMonitor adVar, int i, int i2, boolean z, boolean z2, int i3) {
        this.f25056c = 5;
        this.f25064m = false;
        this.f25066o = new ArrayList<>(5);
        this.f25050A = 0L;
        this.f25051B = 0L;
        this.f25052C = 0L;
        this.f25053D = 0L;
        this.f25072v = new AtomicBoolean(true);
        this.f25073w = false;
        this.f25063j = false;
        this.f25057d = fileDownloadModel;
        this.f25058e = fileDownloadHeader;
        this.f25059f = z;
        this.f25060g = z2;
        this.f25061h = CustomComponentHolder.m11647a().m11640c();
        this.f25065n = CustomComponentHolder.m11647a().m11637f();
        this.f25062i = adVar;
        this.f25054a = i3;
        this.f25055b = fVar;
    }

    /* renamed from: a */
    static DownloadLaunchRunnable m11627a(DownloadStatusCallback fVar, FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, IThreadPoolMonitor adVar, int i, int i2, boolean z, boolean z2, int i3) {
        return new DownloadLaunchRunnable(fVar, fileDownloadModel, fileDownloadHeader, adVar, i, i2, z, z2, i3);
    }

    /* renamed from: a */
    public void m11631a() {
        this.f25073w = true;
        DownloadRunnable eVar = this.f25067p;
        if (eVar != null) {
            eVar.m11603a();
        }
        Iterator it = ((ArrayList) this.f25066o.clone()).iterator();
        while (it.hasNext()) {
            DownloadRunnable eVar2 = (DownloadRunnable) it.next();
            if (eVar2 != null) {
                eVar2.m11603a();
            }
        }
    }

    /* renamed from: b */
    public void m11623b() {
        m11626a(this.f25061h.mo11680c(this.f25057d.m11187a()));
        this.f25055b.m11576c();
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0227 A[Catch: all -> 0x025c, TryCatch #14 {all -> 0x025c, blocks: (B:3:0x0003, B:5:0x0010, B:7:0x0018, B:9:0x001c, B:10:0x0030, B:22:0x008d, B:24:0x0091, B:25:0x0096, B:27:0x009a, B:29:0x009e, B:41:0x00de, B:43:0x00fa, B:55:0x012c, B:70:0x0174, B:72:0x0178, B:87:0x01af, B:89:0x01b5, B:90:0x01ba, B:92:0x01c3, B:93:0x01c8, B:94:0x01cc, B:95:0x01df, B:96:0x01e0, B:114:0x0221, B:116:0x0227, B:117:0x022c), top: B:155:0x0003, inners: #14, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x022c A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p246c.DownloadLaunchRunnable.run():void");
    }

    /* renamed from: b */
    private int m11622b(long j) {
        if (!m11616h()) {
            return 1;
        }
        if (this.f25069s) {
            return this.f25057d.m11163n();
        }
        return CustomComponentHolder.m11647a().m11646a(this.f25057d.m11187a(), this.f25057d.m11181b(), this.f25057d.m11177c(), j);
    }

    /* renamed from: g */
    private void m11617g() throws IOException, C4407c, IllegalAccessException, FileDownloadSecurityException {
        ConnectionProfile bVar;
        FileDownloadConnection bVar2 = null;
        try {
            if (this.f25064m) {
                bVar = ConnectionProfile.C4402a.m11648b();
            } else {
                bVar = ConnectionProfile.C4402a.m11652a();
            }
            ConnectTask a = new ConnectTask.C4399a().m11658a(this.f25057d.m11187a()).m11655a(this.f25057d.m11181b()).m11654b(this.f25057d.m11167j()).m11656a(this.f25058e).m11657a(bVar).m11659a();
            bVar2 = a.m11669a();
            m11624a(a.m11661d(), a, bVar2);
        } finally {
            if (bVar2 != null) {
                bVar2.mo6377f();
            }
        }
    }

    /* renamed from: h */
    private boolean m11616h() {
        return (!this.f25069s || this.f25057d.m11163n() > 1) && this.f25070t && this.f25065n && !this.f25071u;
    }

    /* renamed from: a */
    void m11626a(List<ConnectionModel> list) {
        long j;
        int n = this.f25057d.m11163n();
        String e = this.f25057d.m11172e();
        String d = this.f25057d.m11174d();
        boolean z = false;
        boolean z2 = n > 1;
        if (this.f25064m) {
            j = 0;
        } else if (z2 && !this.f25065n) {
            j = 0;
        } else if (!FileDownloadUtils.m11316a(this.f25057d.m11187a(), this.f25057d)) {
            j = 0;
        } else if (!this.f25065n) {
            j = new File(e).length();
        } else if (z2) {
            j = n != list.size() ? 0L : ConnectionModel.m11142a(list);
        } else {
            j = this.f25057d.m11170g();
        }
        this.f25057d.m11184a(j);
        if (j > 0) {
            z = true;
        }
        this.f25069s = z;
        if (!this.f25069s) {
            this.f25061h.mo11678d(this.f25057d.m11187a());
            FileDownloadUtils.m11290c(d, e);
        }
    }

    /* renamed from: a */
    private void m11624a(Map<String, List<String>> map, ConnectTask aVar, FileDownloadConnection bVar) throws IOException, C4407c, IllegalArgumentException, FileDownloadSecurityException {
        boolean z;
        int a = this.f25057d.m11187a();
        int e = bVar.mo6378e();
        this.f25070t = FileDownloadUtils.m11300b(e, bVar);
        boolean z2 = e == 200 || e == 201 || e == 0;
        long a2 = FileDownloadUtils.m11310a(bVar);
        String j = this.f25057d.m11167j();
        String a3 = FileDownloadUtils.m11317a(a, bVar);
        if (e == 412) {
            z = true;
        } else if (j != 0 && !j.equals(a3) && (z2 || this.f25070t)) {
            z = true;
        } else if (e != 201 || !aVar.m11665b()) {
            if (e == f25047k) {
                if (this.f25070t && a2 >= 0) {
                    FileDownloadLog.m11334d(this, "get 416 but the Content-Range is returned, no need to retry", new Object[0]);
                } else if (this.f25057d.m11170g() > 0) {
                    FileDownloadLog.m11334d(this, "get 416, precondition failed and just retry", new Object[0]);
                    z = true;
                } else if (!this.f25064m) {
                    this.f25064m = true;
                    FileDownloadLog.m11334d(this, "get 416, precondition failed and need to retry with discarding range", new Object[0]);
                    z = true;
                }
            }
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (this.f25069s) {
                FileDownloadLog.m11334d(this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response code is %d", Integer.valueOf(a), j, a3, Integer.valueOf(e));
            }
            this.f25061h.mo11678d(this.f25057d.m11187a());
            FileDownloadUtils.m11290c(this.f25057d.m11174d(), this.f25057d.m11172e());
            this.f25069s = false;
            if (j != null && j.equals(a3)) {
                FileDownloadLog.m11334d(this, "the old etag[%s] is the same to the new etag[%s], but the response status code is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!", j, a3, Integer.valueOf(e), Integer.valueOf(a));
                a3 = null;
            }
            this.f25057d.m11184a(0L);
            this.f25057d.m11176c(0L);
            this.f25057d.m11178b(a3);
            this.f25057d.m11162o();
            this.f25061h.mo11694a(a, this.f25057d.m11167j(), this.f25057d.m11170g(), this.f25057d.m11169h(), this.f25057d.m11163n());
            throw new C4407c();
        }
        this.f25076z = aVar.m11663c();
        if (this.f25070t || z2) {
            String a4 = this.f25057d.m11165l() ? FileDownloadUtils.m11309a(bVar, this.f25057d.m11181b()) : null;
            this.f25071u = a2 == -1;
            this.f25055b.m11581a(this.f25069s && this.f25070t, a2, a3, a4);
            return;
        }
        throw new FileDownloadHttpException(e, map, bVar.mo6380c());
    }

    /* renamed from: c */
    private void m11621c(long j) throws IOException, IllegalAccessException {
        ConnectionProfile bVar;
        if (!this.f25070t) {
            this.f25057d.m11184a(0L);
            bVar = ConnectionProfile.C4402a.m11651a(j);
        } else {
            bVar = ConnectionProfile.C4402a.m11650a(this.f25057d.m11170g(), this.f25057d.m11170g(), j - this.f25057d.m11170g());
        }
        this.f25067p = new DownloadRunnable.C4409a().m11599a(this.f25057d.m11187a()).m11594a((Integer) (-1)).m11596a(this).m11593a(this.f25057d.m11181b()).m11591b(this.f25057d.m11167j()).m11595a(this.f25058e).m11592a(this.f25060g).m11597a(bVar).m11590c(this.f25057d.m11172e()).m11600a();
        this.f25057d.m11180b(1);
        this.f25061h.mo11699a(this.f25057d.m11187a(), 1);
        if (this.f25073w) {
            this.f25057d.m11186a((byte) -2);
            this.f25067p.m11603a();
            return;
        }
        this.f25067p.run();
    }

    /* renamed from: a */
    private void m11630a(int i, List<ConnectionModel> list) throws InterruptedException {
        if (i <= 1 || list.size() != i) {
            throw new IllegalArgumentException();
        }
        m11625a(list, this.f25057d.m11169h());
    }

    /* renamed from: a */
    private void m11629a(long j, int i) throws InterruptedException {
        long j2 = j / i;
        int a = this.f25057d.m11187a();
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (i2 < i) {
            long j4 = i2 == i + (-1) ? -1L : (j3 + j2) - 1;
            ConnectionModel aVar = new ConnectionModel();
            aVar.m11144a(a);
            aVar.m11140b(i2);
            aVar.m11143a(j3);
            aVar.m11139b(j3);
            aVar.m11137c(j4);
            arrayList.add(aVar);
            this.f25061h.mo11687a(aVar);
            j3 += j2;
            i2++;
        }
        this.f25057d.m11180b(i);
        this.f25061h.mo11699a(a, i);
        m11625a(arrayList, j);
    }

    /* renamed from: a */
    private void m11625a(List<ConnectionModel> list, long j) throws InterruptedException {
        long j2;
        int a = this.f25057d.m11187a();
        String str = this.f25057d.m11167j();
        String str2 = this.f25076z;
        if (str2 == null) {
            str2 = this.f25057d.m11181b();
        }
        String e = this.f25057d.m11172e();
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", Integer.valueOf(list.size()), Integer.valueOf(a), Long.valueOf(j));
        }
        boolean z = this.f25069s;
        long j3 = 0;
        long j4 = 0;
        for (ConnectionModel aVar : list) {
            if (aVar.m11135e() == -1) {
                j2 = j - aVar.m11136d();
            } else {
                j2 = (aVar.m11135e() - aVar.m11136d()) + 1;
            }
            j4 += aVar.m11136d() - aVar.m11138c();
            if (j2 != j3) {
                DownloadRunnable.C4409a aVar2 = new DownloadRunnable.C4409a();
                ConnectionProfile a2 = ConnectionProfile.C4402a.m11649a(aVar.m11138c(), aVar.m11136d(), aVar.m11135e(), j2);
                DownloadRunnable.C4409a a3 = aVar2.m11599a(a).m11594a(Integer.valueOf(aVar.m11141b())).m11596a(this).m11593a(str2);
                if (!z) {
                    str = null;
                }
                DownloadRunnable a4 = a3.m11591b(str).m11595a(this.f25058e).m11592a(this.f25060g).m11597a(a2).m11590c(e).m11600a();
                if (FileDownloadLog.f25240a) {
                    FileDownloadLog.m11335c(this, "enable multiple connection: %s", aVar);
                }
                if (a4 != null) {
                    this.f25066o.add(a4);
                } else {
                    throw new IllegalArgumentException("the download runnable must not be null!");
                }
            } else if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "pass connection[%d-%d], because it has been completed", Integer.valueOf(aVar.m11145a()), Integer.valueOf(aVar.m11141b()));
            }
            j3 = 0;
        }
        if (j4 != this.f25057d.m11170g()) {
            FileDownloadLog.m11334d(this, "correct the sofar[%d] from connection table[%d]", Long.valueOf(this.f25057d.m11170g()), Long.valueOf(j4));
            this.f25057d.m11184a(j4);
        }
        ArrayList arrayList = new ArrayList(this.f25066o.size());
        Iterator<DownloadRunnable> it = this.f25066o.iterator();
        while (it.hasNext()) {
            DownloadRunnable next = it.next();
            if (this.f25073w) {
                next.m11603a();
            } else {
                arrayList.add(Executors.callable(next));
            }
        }
        if (this.f25073w) {
            this.f25057d.m11186a((byte) -2);
            return;
        }
        List<Future> invokeAll = f25049r.invokeAll(arrayList);
        if (FileDownloadLog.f25240a) {
            for (Future future : invokeAll) {
                FileDownloadLog.m11335c(this, "finish sub-task for [%d] %B %B", Integer.valueOf(a), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled()));
            }
        }
    }

    /* renamed from: a */
    private void m11628a(long j, String str) throws IOException, IllegalAccessException {
        FileDownloadOutputStream aVar = null;
        if (j != -1) {
            try {
                aVar = FileDownloadUtils.m11270p(this.f25057d.m11172e());
                long length = new File(str).length();
                long j2 = j - length;
                long h = FileDownloadUtils.m11278h(str);
                if (h < j2) {
                    throw new FileDownloadOutOfSpaceException(h, j2, length);
                } else if (!FileDownloadProperties.m11332a().f25257f) {
                    aVar.mo11370b(j);
                }
            } finally {
                if (0 != 0) {
                    aVar.mo11371b();
                }
            }
        }
    }

    @Override // com.liulishuo.filedownloader.p246c.ProcessCallback
    /* renamed from: a */
    public void mo11546a(long j) {
        if (!this.f25073w) {
            this.f25055b.m11587a(j);
        }
    }

    @Override // com.liulishuo.filedownloader.p246c.ProcessCallback
    /* renamed from: a */
    public void mo11545a(DownloadRunnable eVar, long j, long j2) {
        if (!this.f25073w) {
            int i = eVar.f25085a;
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "the connection has been completed(%d): [%d, %d)  %d", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.f25057d.m11169h()));
            }
            if (!this.f25068q) {
                synchronized (this.f25066o) {
                    this.f25066o.remove(eVar);
                }
            } else if (j != 0 && j2 != this.f25057d.m11169h()) {
                FileDownloadLog.m11338a(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.f25057d.m11169h()), Integer.valueOf(this.f25057d.m11187a()));
            }
        } else if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "the task[%d] has already been paused, so pass the completed callback", Integer.valueOf(this.f25057d.m11187a()));
        }
    }

    @Override // com.liulishuo.filedownloader.p246c.ProcessCallback
    /* renamed from: a */
    public boolean mo11544a(Exception exc) {
        if (exc instanceof FileDownloadHttpException) {
            int code = ((FileDownloadHttpException) exc).getCode();
            if (this.f25068q && code == f25047k && !this.f25063j) {
                FileDownloadUtils.m11290c(this.f25057d.m11174d(), this.f25057d.m11172e());
                this.f25063j = true;
                return true;
            }
        }
        return this.f25054a > 0 && !(exc instanceof FileDownloadGiveUpRetryException);
    }

    @Override // com.liulishuo.filedownloader.p246c.ProcessCallback
    /* renamed from: b */
    public void mo11543b(Exception exc) {
        this.f25074x = true;
        this.f25075y = exc;
        if (!this.f25073w) {
            Iterator it = ((ArrayList) this.f25066o.clone()).iterator();
            while (it.hasNext()) {
                DownloadRunnable eVar = (DownloadRunnable) it.next();
                if (eVar != null) {
                    eVar.m11602b();
                }
            }
        } else if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "the task[%d] has already been paused, so pass the error callback", Integer.valueOf(this.f25057d.m11187a()));
        }
    }

    @Override // com.liulishuo.filedownloader.p246c.ProcessCallback
    /* renamed from: c */
    public void mo11541c(Exception exc) {
        if (!this.f25073w) {
            int i = this.f25054a;
            this.f25054a = i - 1;
            if (i < 0) {
                FileDownloadLog.m11338a(this, "valid retry times is less than 0(%d) for download task(%d)", Integer.valueOf(this.f25054a), Integer.valueOf(this.f25057d.m11187a()));
            }
            this.f25055b.m11582a(exc, this.f25054a);
        } else if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "the task[%d] has already been paused, so pass the retry callback", Integer.valueOf(this.f25057d.m11187a()));
        }
    }

    @Override // com.liulishuo.filedownloader.p246c.ProcessCallback
    /* renamed from: c */
    public void mo11542c() {
        this.f25061h.mo11697a(this.f25057d.m11187a(), this.f25057d.m11170g());
    }

    /* renamed from: j */
    private void m11614j() throws FileDownloadGiveUpRetryException {
        if (this.f25060g && !FileDownloadUtils.m11273m("android.permission.ACCESS_NETWORK_STATE")) {
            throw new FileDownloadGiveUpRetryException(FileDownloadUtils.m11304a("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", Integer.valueOf(this.f25057d.m11187a()), "android.permission.ACCESS_NETWORK_STATE"));
        } else if (this.f25060g && FileDownloadUtils.m11285e()) {
            throw new FileDownloadNetworkPolicyException();
        }
    }

    /* renamed from: k */
    private void m11613k() throws C4407c, C4406b {
        int a = this.f25057d.m11187a();
        if (this.f25057d.m11165l()) {
            String d = this.f25057d.m11174d();
            int b = FileDownloadUtils.m11296b(this.f25057d.m11181b(), d);
            if (!FileDownloadHelper.m11347a(a, d, this.f25059f, false)) {
                FileDownloadModel b2 = this.f25061h.mo11685b(b);
                if (b2 != null) {
                    if (!FileDownloadHelper.m11348a(a, b2, this.f25062i, false)) {
                        List<ConnectionModel> c = this.f25061h.mo11680c(b);
                        this.f25061h.mo11677e(b);
                        this.f25061h.mo11678d(b);
                        FileDownloadUtils.m11268r(this.f25057d.m11174d());
                        if (FileDownloadUtils.m11316a(b, b2)) {
                            this.f25057d.m11184a(b2.m11170g());
                            this.f25057d.m11176c(b2.m11169h());
                            this.f25057d.m11178b(b2.m11167j());
                            this.f25057d.m11180b(b2.m11163n());
                            this.f25061h.mo11682b(this.f25057d);
                            if (c != null) {
                                for (ConnectionModel aVar : c) {
                                    aVar.m11144a(a);
                                    this.f25061h.mo11687a(aVar);
                                }
                            }
                            throw new C4407c();
                        }
                    } else {
                        this.f25061h.mo11677e(a);
                        this.f25061h.mo11678d(a);
                        throw new C4406b();
                    }
                }
                if (FileDownloadHelper.m11349a(a, this.f25057d.m11170g(), this.f25057d.m11172e(), d, this.f25062i)) {
                    this.f25061h.mo11677e(a);
                    this.f25061h.mo11678d(a);
                    throw new C4406b();
                }
                return;
            }
            this.f25061h.mo11677e(a);
            this.f25061h.mo11678d(a);
            throw new C4406b();
        }
    }

    /* renamed from: d */
    public int m11620d() {
        return this.f25057d.m11187a();
    }

    /* renamed from: e */
    public boolean m11619e() {
        return this.f25072v.get() || this.f25055b.m11589a();
    }

    /* renamed from: f */
    public String m11618f() {
        return this.f25057d.m11172e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadLaunchRunnable.java */
    /* renamed from: com.liulishuo.filedownloader.c.d$c */
    /* loaded from: classes2.dex */
    public class C4407c extends Throwable {
        C4407c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadLaunchRunnable.java */
    /* renamed from: com.liulishuo.filedownloader.c.d$b */
    /* loaded from: classes2.dex */
    public class C4406b extends Throwable {
        C4406b() {
        }
    }

    /* compiled from: DownloadLaunchRunnable.java */
    /* renamed from: com.liulishuo.filedownloader.c.d$a */
    /* loaded from: classes2.dex */
    public static class C4405a {

        /* renamed from: a */
        private FileDownloadModel f25077a;

        /* renamed from: b */
        private FileDownloadHeader f25078b;

        /* renamed from: c */
        private IThreadPoolMonitor f25079c;

        /* renamed from: d */
        private Integer f25080d;

        /* renamed from: e */
        private Integer f25081e;

        /* renamed from: f */
        private Boolean f25082f;

        /* renamed from: g */
        private Boolean f25083g;

        /* renamed from: h */
        private Integer f25084h;

        /* renamed from: a */
        public C4405a m11609a(FileDownloadModel fileDownloadModel) {
            this.f25077a = fileDownloadModel;
            return this;
        }

        /* renamed from: a */
        public C4405a m11610a(FileDownloadHeader fileDownloadHeader) {
            this.f25078b = fileDownloadHeader;
            return this;
        }

        /* renamed from: a */
        public C4405a m11611a(IThreadPoolMonitor adVar) {
            this.f25079c = adVar;
            return this;
        }

        /* renamed from: a */
        public C4405a m11607a(Integer num) {
            this.f25080d = num;
            return this;
        }

        /* renamed from: b */
        public C4405a m11605b(Integer num) {
            this.f25081e = num;
            return this;
        }

        /* renamed from: a */
        public C4405a m11608a(Boolean bool) {
            this.f25082f = bool;
            return this;
        }

        /* renamed from: b */
        public C4405a m11606b(Boolean bool) {
            this.f25083g = bool;
            return this;
        }

        /* renamed from: c */
        public C4405a m11604c(Integer num) {
            this.f25084h = num;
            return this;
        }

        /* renamed from: a */
        public DownloadLaunchRunnable m11612a() {
            IThreadPoolMonitor adVar;
            Integer num;
            FileDownloadModel fileDownloadModel = this.f25077a;
            if (fileDownloadModel != null && (adVar = this.f25079c) != null && (num = this.f25080d) != null && this.f25081e != null && this.f25082f != null && this.f25083g != null && this.f25084h != null) {
                return new DownloadLaunchRunnable(fileDownloadModel, this.f25078b, adVar, num.intValue(), this.f25081e.intValue(), this.f25082f.booleanValue(), this.f25083g.booleanValue(), this.f25084h.intValue());
            }
            throw new IllegalArgumentException();
        }
    }
}
