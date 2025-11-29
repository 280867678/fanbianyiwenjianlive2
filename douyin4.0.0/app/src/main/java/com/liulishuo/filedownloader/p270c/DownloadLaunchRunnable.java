package com.liulishuo.filedownloader.p270c;

import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadHttpException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p268a.FileDownloadConnection;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p270c.ConnectTask;
import com.liulishuo.filedownloader.p270c.ConnectionProfile;
import com.liulishuo.filedownloader.p270c.DownloadRunnable;
import com.liulishuo.filedownloader.p273f.FileDownloadOutputStream;
import com.liulishuo.filedownloader.p274g.FileDownloadExecutors;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadProperties;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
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
    private static final int f27231k = 416;

    /* renamed from: l */
    private static final int f27232l = -1;

    /* renamed from: r */
    private static final ThreadPoolExecutor f27233r = FileDownloadExecutors.m13753a("ConnectionBlock");

    /* renamed from: A */
    private long f27234A;

    /* renamed from: B */
    private long f27235B;

    /* renamed from: C */
    private long f27236C;

    /* renamed from: D */
    private long f27237D;

    /* renamed from: a */
    int f27238a;

    /* renamed from: b */
    private final DownloadStatusCallback f27239b;

    /* renamed from: c */
    private final int f27240c;

    /* renamed from: d */
    private final FileDownloadModel f27241d;

    /* renamed from: e */
    private final FileDownloadHeader f27242e;

    /* renamed from: f */
    private final boolean f27243f;

    /* renamed from: g */
    private final boolean f27244g;

    /* renamed from: h */
    private final FileDownloadDatabase f27245h;

    /* renamed from: i */
    private final IThreadPoolMonitor f27246i;

    /* renamed from: j */
    private boolean f27247j;

    /* renamed from: m */
    private boolean f27248m;

    /* renamed from: n */
    private final boolean f27249n;

    /* renamed from: o */
    private final ArrayList<DownloadRunnable> f27250o;

    /* renamed from: p */
    private DownloadRunnable f27251p;

    /* renamed from: q */
    private boolean f27252q;

    /* renamed from: s */
    private boolean f27253s;

    /* renamed from: t */
    private boolean f27254t;

    /* renamed from: u */
    private boolean f27255u;

    /* renamed from: v */
    private final AtomicBoolean f27256v;

    /* renamed from: w */
    private volatile boolean f27257w;

    /* renamed from: x */
    private volatile boolean f27258x;

    /* renamed from: y */
    private volatile Exception f27259y;

    /* renamed from: z */
    private String f27260z;

    /* renamed from: i */
    private int m14017i() {
        return 5;
    }

    private DownloadLaunchRunnable(FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, IThreadPoolMonitor adVar, int i, int i2, boolean z, boolean z2, int i3) {
        this.f27240c = 5;
        this.f27248m = false;
        this.f27250o = new ArrayList<>(5);
        this.f27234A = 0L;
        this.f27235B = 0L;
        this.f27236C = 0L;
        this.f27237D = 0L;
        this.f27256v = new AtomicBoolean(true);
        this.f27257w = false;
        this.f27247j = false;
        this.f27241d = fileDownloadModel;
        this.f27242e = fileDownloadHeader;
        this.f27243f = z;
        this.f27244g = z2;
        this.f27245h = CustomComponentHolder.m14049a().m14042c();
        this.f27249n = CustomComponentHolder.m14049a().m14039f();
        this.f27246i = adVar;
        this.f27238a = i3;
        this.f27239b = new DownloadStatusCallback(fileDownloadModel, i3, i, i2);
    }

    private DownloadLaunchRunnable(DownloadStatusCallback fVar, FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, IThreadPoolMonitor adVar, int i, int i2, boolean z, boolean z2, int i3) {
        this.f27240c = 5;
        this.f27248m = false;
        this.f27250o = new ArrayList<>(5);
        this.f27234A = 0L;
        this.f27235B = 0L;
        this.f27236C = 0L;
        this.f27237D = 0L;
        this.f27256v = new AtomicBoolean(true);
        this.f27257w = false;
        this.f27247j = false;
        this.f27241d = fileDownloadModel;
        this.f27242e = fileDownloadHeader;
        this.f27243f = z;
        this.f27244g = z2;
        this.f27245h = CustomComponentHolder.m14049a().m14042c();
        this.f27249n = CustomComponentHolder.m14049a().m14039f();
        this.f27246i = adVar;
        this.f27238a = i3;
        this.f27239b = fVar;
    }

    /* renamed from: a */
    static DownloadLaunchRunnable m14029a(DownloadStatusCallback fVar, FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, IThreadPoolMonitor adVar, int i, int i2, boolean z, boolean z2, int i3) {
        return new DownloadLaunchRunnable(fVar, fileDownloadModel, fileDownloadHeader, adVar, i, i2, z, z2, i3);
    }

    /* renamed from: a */
    public void m14033a() {
        this.f27257w = true;
        DownloadRunnable eVar = this.f27251p;
        if (eVar != null) {
            eVar.m14005a();
        }
        Iterator it = ((ArrayList) this.f27250o.clone()).iterator();
        while (it.hasNext()) {
            DownloadRunnable eVar2 = (DownloadRunnable) it.next();
            if (eVar2 != null) {
                eVar2.m14005a();
            }
        }
    }

    /* renamed from: b */
    public void m14025b() {
        m14028a(this.f27245h.mo14082c(this.f27241d.m13589a()));
        this.f27239b.m13978c();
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
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p270c.DownloadLaunchRunnable.run():void");
    }

    /* renamed from: b */
    private int m14024b(long j) {
        if (!m14018h()) {
            return 1;
        }
        if (this.f27253s) {
            return this.f27241d.m13565n();
        }
        return CustomComponentHolder.m14049a().m14048a(this.f27241d.m13589a(), this.f27241d.m13583b(), this.f27241d.m13579c(), j);
    }

    /* renamed from: g */
    private void m14019g() throws IOException, C4796c, IllegalAccessException, FileDownloadSecurityException {
        ConnectionProfile bVar;
        FileDownloadConnection bVar2 = null;
        try {
            if (this.f27248m) {
                bVar = ConnectionProfile.C4791a.m14050b();
            } else {
                bVar = ConnectionProfile.C4791a.m14054a();
            }
            ConnectTask a = new ConnectTask.C4788a().m14060a(this.f27241d.m13589a()).m14057a(this.f27241d.m13583b()).m14056b(this.f27241d.m13569j()).m14058a(this.f27242e).m14059a(bVar).m14061a();
            bVar2 = a.m14071a();
            m14026a(a.m14063d(), a, bVar2);
        } finally {
            if (bVar2 != null) {
                bVar2.mo6414f();
            }
        }
    }

    /* renamed from: h */
    private boolean m14018h() {
        return (!this.f27253s || this.f27241d.m13565n() > 1) && this.f27254t && this.f27249n && !this.f27255u;
    }

    /* renamed from: a */
    void m14028a(List<ConnectionModel> list) {
        long j;
        int n = this.f27241d.m13565n();
        String e = this.f27241d.m13574e();
        String d = this.f27241d.m13576d();
        boolean z = false;
        boolean z2 = n > 1;
        if (this.f27248m) {
            j = 0;
        } else if (z2 && !this.f27249n) {
            j = 0;
        } else if (!FileDownloadUtils.m13718a(this.f27241d.m13589a(), this.f27241d)) {
            j = 0;
        } else if (!this.f27249n) {
            j = new File(e).length();
        } else if (z2) {
            j = n != list.size() ? 0L : ConnectionModel.m13544a(list);
        } else {
            j = this.f27241d.m13572g();
        }
        this.f27241d.m13586a(j);
        if (j > 0) {
            z = true;
        }
        this.f27253s = z;
        if (!this.f27253s) {
            this.f27245h.mo14080d(this.f27241d.m13589a());
            FileDownloadUtils.m13692c(d, e);
        }
    }

    /* renamed from: a */
    private void m14026a(Map<String, List<String>> map, ConnectTask aVar, FileDownloadConnection bVar) throws IOException, C4796c, IllegalArgumentException, FileDownloadSecurityException {
        boolean z;
        int a = this.f27241d.m13589a();
        int e = bVar.mo6415e();
        this.f27254t = FileDownloadUtils.m13702b(e, bVar);
        boolean z2 = e == 200 || e == 201 || e == 0;
        long a2 = FileDownloadUtils.m13712a(bVar);
        String j = this.f27241d.m13569j();
        String a3 = FileDownloadUtils.m13719a(a, bVar);
        if (e == 412) {
            z = true;
        } else if (j != 0 && !j.equals(a3) && (z2 || this.f27254t)) {
            z = true;
        } else if (e != 201 || !aVar.m14067b()) {
            if (e == f27231k) {
                if (this.f27254t && a2 >= 0) {
                    FileDownloadLog.m13736d(this, "get 416 but the Content-Range is returned, no need to retry", new Object[0]);
                } else if (this.f27241d.m13572g() > 0) {
                    FileDownloadLog.m13736d(this, "get 416, precondition failed and just retry", new Object[0]);
                    z = true;
                } else if (!this.f27248m) {
                    this.f27248m = true;
                    FileDownloadLog.m13736d(this, "get 416, precondition failed and need to retry with discarding range", new Object[0]);
                    z = true;
                }
            }
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (this.f27253s) {
                FileDownloadLog.m13736d(this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response code is %d", Integer.valueOf(a), j, a3, Integer.valueOf(e));
            }
            this.f27245h.mo14080d(this.f27241d.m13589a());
            FileDownloadUtils.m13692c(this.f27241d.m13576d(), this.f27241d.m13574e());
            this.f27253s = false;
            if (j != null && j.equals(a3)) {
                FileDownloadLog.m13736d(this, "the old etag[%s] is the same to the new etag[%s], but the response status code is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!", j, a3, Integer.valueOf(e), Integer.valueOf(a));
                a3 = null;
            }
            this.f27241d.m13586a(0L);
            this.f27241d.m13578c(0L);
            this.f27241d.m13580b(a3);
            this.f27241d.m13564o();
            this.f27245h.mo14096a(a, this.f27241d.m13569j(), this.f27241d.m13572g(), this.f27241d.m13571h(), this.f27241d.m13565n());
            throw new C4796c();
        }
        this.f27260z = aVar.m14065c();
        if (this.f27254t || z2) {
            String a4 = this.f27241d.m13567l() ? FileDownloadUtils.m13711a(bVar, this.f27241d.m13583b()) : null;
            this.f27255u = a2 == -1;
            this.f27239b.m13983a(this.f27253s && this.f27254t, a2, a3, a4);
            return;
        }
        throw new FileDownloadHttpException(e, map, bVar.mo6417c());
    }

    /* renamed from: c */
    private void m14023c(long j) throws IOException, IllegalAccessException {
        ConnectionProfile bVar;
        if (!this.f27254t) {
            this.f27241d.m13586a(0L);
            bVar = ConnectionProfile.C4791a.m14053a(j);
        } else {
            bVar = ConnectionProfile.C4791a.m14052a(this.f27241d.m13572g(), this.f27241d.m13572g(), j - this.f27241d.m13572g());
        }
        this.f27251p = new DownloadRunnable.C4798a().m14001a(this.f27241d.m13589a()).m13996a((Integer) (-1)).m13998a(this).m13995a(this.f27241d.m13583b()).m13993b(this.f27241d.m13569j()).m13997a(this.f27242e).m13994a(this.f27244g).m13999a(bVar).m13992c(this.f27241d.m13574e()).m14002a();
        this.f27241d.m13582b(1);
        this.f27245h.mo14101a(this.f27241d.m13589a(), 1);
        if (this.f27257w) {
            this.f27241d.m13588a((byte) -2);
            this.f27251p.m14005a();
            return;
        }
        this.f27251p.run();
    }

    /* renamed from: a */
    private void m14032a(int i, List<ConnectionModel> list) throws InterruptedException {
        if (i <= 1 || list.size() != i) {
            throw new IllegalArgumentException();
        }
        m14027a(list, this.f27241d.m13571h());
    }

    /* renamed from: a */
    private void m14031a(long j, int i) throws InterruptedException {
        long j2 = j / i;
        int a = this.f27241d.m13589a();
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (i2 < i) {
            long j4 = i2 == i + (-1) ? -1L : (j3 + j2) - 1;
            ConnectionModel aVar = new ConnectionModel();
            aVar.m13546a(a);
            aVar.m13542b(i2);
            aVar.m13545a(j3);
            aVar.m13541b(j3);
            aVar.m13539c(j4);
            arrayList.add(aVar);
            this.f27245h.mo14089a(aVar);
            j3 += j2;
            i2++;
        }
        this.f27241d.m13582b(i);
        this.f27245h.mo14101a(a, i);
        m14027a(arrayList, j);
    }

    /* renamed from: a */
    private void m14027a(List<ConnectionModel> list, long j) throws InterruptedException {
        long j2;
        int a = this.f27241d.m13589a();
        String str = this.f27241d.m13569j();
        String str2 = this.f27260z;
        if (str2 == null) {
            str2 = this.f27241d.m13583b();
        }
        String e = this.f27241d.m13574e();
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", Integer.valueOf(list.size()), Integer.valueOf(a), Long.valueOf(j));
        }
        boolean z = this.f27253s;
        long j3 = 0;
        long j4 = 0;
        for (ConnectionModel aVar : list) {
            if (aVar.m13537e() == -1) {
                j2 = j - aVar.m13538d();
            } else {
                j2 = (aVar.m13537e() - aVar.m13538d()) + 1;
            }
            j4 += aVar.m13538d() - aVar.m13540c();
            if (j2 != j3) {
                DownloadRunnable.C4798a aVar2 = new DownloadRunnable.C4798a();
                ConnectionProfile a2 = ConnectionProfile.C4791a.m14051a(aVar.m13540c(), aVar.m13538d(), aVar.m13537e(), j2);
                DownloadRunnable.C4798a a3 = aVar2.m14001a(a).m13996a(Integer.valueOf(aVar.m13543b())).m13998a(this).m13995a(str2);
                if (!z) {
                    str = null;
                }
                DownloadRunnable a4 = a3.m13993b(str).m13997a(this.f27242e).m13994a(this.f27244g).m13999a(a2).m13992c(e).m14002a();
                if (FileDownloadLog.f27424a) {
                    FileDownloadLog.m13737c(this, "enable multiple connection: %s", aVar);
                }
                if (a4 != null) {
                    this.f27250o.add(a4);
                } else {
                    throw new IllegalArgumentException("the download runnable must not be null!");
                }
            } else if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "pass connection[%d-%d], because it has been completed", Integer.valueOf(aVar.m13547a()), Integer.valueOf(aVar.m13543b()));
            }
            j3 = 0;
        }
        if (j4 != this.f27241d.m13572g()) {
            FileDownloadLog.m13736d(this, "correct the sofar[%d] from connection table[%d]", Long.valueOf(this.f27241d.m13572g()), Long.valueOf(j4));
            this.f27241d.m13586a(j4);
        }
        ArrayList arrayList = new ArrayList(this.f27250o.size());
        Iterator<DownloadRunnable> it = this.f27250o.iterator();
        while (it.hasNext()) {
            DownloadRunnable next = it.next();
            if (this.f27257w) {
                next.m14005a();
            } else {
                arrayList.add(Executors.callable(next));
            }
        }
        if (this.f27257w) {
            this.f27241d.m13588a((byte) -2);
            return;
        }
        List<Future> invokeAll = f27233r.invokeAll(arrayList);
        if (FileDownloadLog.f27424a) {
            for (Future future : invokeAll) {
                FileDownloadLog.m13737c(this, "finish sub-task for [%d] %B %B", Integer.valueOf(a), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled()));
            }
        }
    }

    /* renamed from: a */
    private void m14030a(long j, String str) throws IOException, IllegalAccessException {
        FileDownloadOutputStream aVar = null;
        if (j != -1) {
            try {
                aVar = FileDownloadUtils.m13672p(this.f27241d.m13574e());
                long length = new File(str).length();
                long j2 = j - length;
                long h = FileDownloadUtils.m13680h(str);
                if (h < j2) {
                    throw new FileDownloadOutOfSpaceException(h, j2, length);
                } else if (!FileDownloadProperties.m13734a().f27441f) {
                    aVar.mo13772b(j);
                }
            } finally {
                if (0 != 0) {
                    aVar.mo13773b();
                }
            }
        }
    }

    @Override // com.liulishuo.filedownloader.p270c.ProcessCallback
    /* renamed from: a */
    public void mo13948a(long j) {
        if (!this.f27257w) {
            this.f27239b.m13989a(j);
        }
    }

    @Override // com.liulishuo.filedownloader.p270c.ProcessCallback
    /* renamed from: a */
    public void mo13947a(DownloadRunnable eVar, long j, long j2) {
        if (!this.f27257w) {
            int i = eVar.f27269a;
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "the connection has been completed(%d): [%d, %d)  %d", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.f27241d.m13571h()));
            }
            if (!this.f27252q) {
                synchronized (this.f27250o) {
                    this.f27250o.remove(eVar);
                }
            } else if (j != 0 && j2 != this.f27241d.m13571h()) {
                FileDownloadLog.m13740a(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.f27241d.m13571h()), Integer.valueOf(this.f27241d.m13589a()));
            }
        } else if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "the task[%d] has already been paused, so pass the completed callback", Integer.valueOf(this.f27241d.m13589a()));
        }
    }

    @Override // com.liulishuo.filedownloader.p270c.ProcessCallback
    /* renamed from: a */
    public boolean mo13946a(Exception exc) {
        if (exc instanceof FileDownloadHttpException) {
            int code = ((FileDownloadHttpException) exc).getCode();
            if (this.f27252q && code == f27231k && !this.f27247j) {
                FileDownloadUtils.m13692c(this.f27241d.m13576d(), this.f27241d.m13574e());
                this.f27247j = true;
                return true;
            }
        }
        return this.f27238a > 0 && !(exc instanceof FileDownloadGiveUpRetryException);
    }

    @Override // com.liulishuo.filedownloader.p270c.ProcessCallback
    /* renamed from: b */
    public void mo13945b(Exception exc) {
        this.f27258x = true;
        this.f27259y = exc;
        if (!this.f27257w) {
            Iterator it = ((ArrayList) this.f27250o.clone()).iterator();
            while (it.hasNext()) {
                DownloadRunnable eVar = (DownloadRunnable) it.next();
                if (eVar != null) {
                    eVar.m14004b();
                }
            }
        } else if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "the task[%d] has already been paused, so pass the error callback", Integer.valueOf(this.f27241d.m13589a()));
        }
    }

    @Override // com.liulishuo.filedownloader.p270c.ProcessCallback
    /* renamed from: c */
    public void mo13943c(Exception exc) {
        if (!this.f27257w) {
            int i = this.f27238a;
            this.f27238a = i - 1;
            if (i < 0) {
                FileDownloadLog.m13740a(this, "valid retry times is less than 0(%d) for download task(%d)", Integer.valueOf(this.f27238a), Integer.valueOf(this.f27241d.m13589a()));
            }
            this.f27239b.m13984a(exc, this.f27238a);
        } else if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "the task[%d] has already been paused, so pass the retry callback", Integer.valueOf(this.f27241d.m13589a()));
        }
    }

    @Override // com.liulishuo.filedownloader.p270c.ProcessCallback
    /* renamed from: c */
    public void mo13944c() {
        this.f27245h.mo14099a(this.f27241d.m13589a(), this.f27241d.m13572g());
    }

    /* renamed from: j */
    private void m14016j() throws FileDownloadGiveUpRetryException {
        if (this.f27244g && !FileDownloadUtils.m13675m("android.permission.ACCESS_NETWORK_STATE")) {
            throw new FileDownloadGiveUpRetryException(FileDownloadUtils.m13706a("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", Integer.valueOf(this.f27241d.m13589a()), "android.permission.ACCESS_NETWORK_STATE"));
        } else if (this.f27244g && FileDownloadUtils.m13687e()) {
            throw new FileDownloadNetworkPolicyException();
        }
    }

    /* renamed from: k */
    private void m14015k() throws C4796c, C4795b {
        int a = this.f27241d.m13589a();
        if (this.f27241d.m13567l()) {
            String d = this.f27241d.m13576d();
            int b = FileDownloadUtils.m13698b(this.f27241d.m13583b(), d);
            if (!FileDownloadHelper.m13749a(a, d, this.f27243f, false)) {
                FileDownloadModel b2 = this.f27245h.mo14087b(b);
                if (b2 != null) {
                    if (!FileDownloadHelper.m13750a(a, b2, this.f27246i, false)) {
                        List<ConnectionModel> c = this.f27245h.mo14082c(b);
                        this.f27245h.mo14079e(b);
                        this.f27245h.mo14080d(b);
                        FileDownloadUtils.m13670r(this.f27241d.m13576d());
                        if (FileDownloadUtils.m13718a(b, b2)) {
                            this.f27241d.m13586a(b2.m13572g());
                            this.f27241d.m13578c(b2.m13571h());
                            this.f27241d.m13580b(b2.m13569j());
                            this.f27241d.m13582b(b2.m13565n());
                            this.f27245h.mo14084b(this.f27241d);
                            if (c != null) {
                                for (ConnectionModel aVar : c) {
                                    aVar.m13546a(a);
                                    this.f27245h.mo14089a(aVar);
                                }
                            }
                            throw new C4796c();
                        }
                    } else {
                        this.f27245h.mo14079e(a);
                        this.f27245h.mo14080d(a);
                        throw new C4795b();
                    }
                }
                if (FileDownloadHelper.m13751a(a, this.f27241d.m13572g(), this.f27241d.m13574e(), d, this.f27246i)) {
                    this.f27245h.mo14079e(a);
                    this.f27245h.mo14080d(a);
                    throw new C4795b();
                }
                return;
            }
            this.f27245h.mo14079e(a);
            this.f27245h.mo14080d(a);
            throw new C4795b();
        }
    }

    /* renamed from: d */
    public int m14022d() {
        return this.f27241d.m13589a();
    }

    /* renamed from: e */
    public boolean m14021e() {
        return this.f27256v.get() || this.f27239b.m13991a();
    }

    /* renamed from: f */
    public String m14020f() {
        return this.f27241d.m13574e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadLaunchRunnable.java */
    /* renamed from: com.liulishuo.filedownloader.c.d$c */
    /* loaded from: classes2.dex */
    public class C4796c extends Throwable {
        C4796c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadLaunchRunnable.java */
    /* renamed from: com.liulishuo.filedownloader.c.d$b */
    /* loaded from: classes2.dex */
    public class C4795b extends Throwable {
        C4795b() {
        }
    }

    /* compiled from: DownloadLaunchRunnable.java */
    /* renamed from: com.liulishuo.filedownloader.c.d$a */
    /* loaded from: classes2.dex */
    public static class C4794a {

        /* renamed from: a */
        private FileDownloadModel f27261a;

        /* renamed from: b */
        private FileDownloadHeader f27262b;

        /* renamed from: c */
        private IThreadPoolMonitor f27263c;

        /* renamed from: d */
        private Integer f27264d;

        /* renamed from: e */
        private Integer f27265e;

        /* renamed from: f */
        private Boolean f27266f;

        /* renamed from: g */
        private Boolean f27267g;

        /* renamed from: h */
        private Integer f27268h;

        /* renamed from: a */
        public C4794a m14011a(FileDownloadModel fileDownloadModel) {
            this.f27261a = fileDownloadModel;
            return this;
        }

        /* renamed from: a */
        public C4794a m14012a(FileDownloadHeader fileDownloadHeader) {
            this.f27262b = fileDownloadHeader;
            return this;
        }

        /* renamed from: a */
        public C4794a m14013a(IThreadPoolMonitor adVar) {
            this.f27263c = adVar;
            return this;
        }

        /* renamed from: a */
        public C4794a m14009a(Integer num) {
            this.f27264d = num;
            return this;
        }

        /* renamed from: b */
        public C4794a m14007b(Integer num) {
            this.f27265e = num;
            return this;
        }

        /* renamed from: a */
        public C4794a m14010a(Boolean bool) {
            this.f27266f = bool;
            return this;
        }

        /* renamed from: b */
        public C4794a m14008b(Boolean bool) {
            this.f27267g = bool;
            return this;
        }

        /* renamed from: c */
        public C4794a m14006c(Integer num) {
            this.f27268h = num;
            return this;
        }

        /* renamed from: a */
        public DownloadLaunchRunnable m14014a() {
            IThreadPoolMonitor adVar;
            Integer num;
            FileDownloadModel fileDownloadModel = this.f27261a;
            if (fileDownloadModel != null && (adVar = this.f27263c) != null && (num = this.f27264d) != null && this.f27265e != null && this.f27266f != null && this.f27267g != null && this.f27268h != null) {
                return new DownloadLaunchRunnable(fileDownloadModel, this.f27262b, adVar, num.intValue(), this.f27265e.intValue(), this.f27266f.booleanValue(), this.f27267g.booleanValue(), this.f27268h.intValue());
            }
            throw new IllegalArgumentException();
        }
    }
}
