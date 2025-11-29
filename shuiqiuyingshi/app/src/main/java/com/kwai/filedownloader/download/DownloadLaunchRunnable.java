package com.kwai.filedownloader.download;

import android.os.Process;
import com.kwad.sdk.crash.utils.g;
import com.kwai.filedownloader.download.ConnectTask;
import com.kwai.filedownloader.download.c;
import com.kwai.filedownloader.download.e;
import com.kwai.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwai.filedownloader.exception.FileDownloadHttpException;
import com.kwai.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.kwai.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.kwai.filedownloader.y;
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

/* loaded from: classes6.dex */
public final class DownloadLaunchRunnable implements f, Runnable {
    private static final ThreadPoolExecutor o = com.kwai.filedownloader.e.b.a("ConnectionBlock");
    private long A;

    /* renamed from: a  reason: collision with root package name */
    int f3860a;

    /* renamed from: b  reason: collision with root package name */
    private final d f3861b;
    private final int c;
    private final com.kwai.filedownloader.c.c d;
    private final com.kwai.filedownloader.c.b e;
    private final boolean f;
    private final boolean g;
    private final com.kwai.filedownloader.a.a h;
    private final y i;
    private boolean j;
    private final boolean k;
    private final ArrayList<c> l;
    private e m;
    private boolean n;
    private boolean p;
    private boolean q;
    private boolean r;
    private final AtomicBoolean s;
    private volatile boolean t;
    private volatile boolean u;
    private volatile Exception v;
    private String w;
    private long x;
    private long y;
    private long z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public class DiscardSafely extends Throwable {
        private static final long serialVersionUID = 4243896780616180062L;

        DiscardSafely() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public class RetryDirectly extends Throwable {
        private static final long serialVersionUID = -4127585119566978768L;

        RetryDirectly() {
        }
    }

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private com.kwai.filedownloader.c.c f3862a;

        /* renamed from: b  reason: collision with root package name */
        private com.kwai.filedownloader.c.b f3863b;
        private y c;
        private Integer d;
        private Integer e;
        private Boolean f;
        private Boolean g;
        private Integer h;

        public final a a(com.kwai.filedownloader.c.b bVar) {
            this.f3863b = bVar;
            return this;
        }

        public final a a(com.kwai.filedownloader.c.c cVar) {
            this.f3862a = cVar;
            return this;
        }

        public final a a(y yVar) {
            this.c = yVar;
            return this;
        }

        public final a a(Boolean bool) {
            this.f = bool;
            return this;
        }

        public final a a(Integer num) {
            this.d = num;
            return this;
        }

        public final DownloadLaunchRunnable a() {
            if (this.f3862a == null || this.c == null || this.d == null || this.e == null || this.f == null || this.g == null || this.h == null) {
                throw new IllegalArgumentException();
            }
            return new DownloadLaunchRunnable(this.f3862a, this.f3863b, this.c, this.d.intValue(), this.e.intValue(), this.f.booleanValue(), this.g.booleanValue(), this.h.intValue(), (byte) 0);
        }

        public final a b(Boolean bool) {
            this.g = bool;
            return this;
        }

        public final a b(Integer num) {
            this.e = num;
            return this;
        }

        public final a c(Integer num) {
            this.h = num;
            return this;
        }
    }

    private DownloadLaunchRunnable(com.kwai.filedownloader.c.c cVar, com.kwai.filedownloader.c.b bVar, y yVar, int i, int i2, boolean z, boolean z2, int i3) {
        this.c = 5;
        this.l = new ArrayList<>(5);
        this.x = 0L;
        this.y = 0L;
        this.z = 0L;
        this.A = 0L;
        this.s = new AtomicBoolean(true);
        this.t = false;
        this.j = false;
        this.d = cVar;
        this.e = bVar;
        this.f = z;
        this.g = z2;
        this.h = b.a().c();
        this.k = b.a().e();
        this.i = yVar;
        this.f3860a = i3;
        this.f3861b = new d(cVar, i3, i, i2);
    }

    /* synthetic */ DownloadLaunchRunnable(com.kwai.filedownloader.c.c cVar, com.kwai.filedownloader.c.b bVar, y yVar, int i, int i2, boolean z, boolean z2, int i3, byte b2) {
        this(cVar, bVar, yVar, i, i2, z, z2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.kwai.filedownloader.download.a a(List<com.kwai.filedownloader.c.a> list) {
        long g;
        long j;
        int m = this.d.m();
        String e = this.d.e();
        String d = this.d.d();
        boolean z = false;
        boolean z2 = m > 1;
        if ((!z2 || this.k) && com.kwai.filedownloader.e.f.a(this.d.a(), this.d)) {
            if (!this.k) {
                g = new File(e).length();
            } else if (!z2) {
                g = this.d.g();
            } else if (m == list.size()) {
                g = com.kwai.filedownloader.c.a.a(list);
            }
            j = g;
            this.d.a(j);
            if (j > 0) {
                z = true;
            }
            this.p = z;
            if (!z) {
                this.h.d(this.d.a());
                com.kwai.filedownloader.e.f.b(d, e);
            }
            return new com.kwai.filedownloader.download.a(0L, j, 0L, this.d.h() - j);
        }
        j = 0;
        this.d.a(j);
        if (j > 0) {
        }
        this.p = z;
        if (!z) {
        }
        return new com.kwai.filedownloader.download.a(0L, j, 0L, this.d.h() - j);
    }

    private void a(int i, List<com.kwai.filedownloader.c.a> list) {
        if (i <= 1 || list.size() != i) {
            throw new IllegalArgumentException();
        }
        a(list, this.d.h());
    }

    private void a(long j, int i) {
        long j2 = j / i;
        int a2 = this.d.a();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j3 = 0;
        while (i2 < i) {
            long j4 = i2 == i + (-1) ? 0L : (j3 + j2) - 1;
            com.kwai.filedownloader.c.a aVar = new com.kwai.filedownloader.c.a();
            aVar.a(a2);
            aVar.b(i2);
            aVar.a(j3);
            aVar.b(j3);
            aVar.c(j4);
            arrayList.add(aVar);
            this.h.a(aVar);
            j3 += j2;
            i2++;
        }
        this.d.b(i);
        this.h.a(a2, i);
        a(arrayList, j);
    }

    private void a(long j, String str) {
        com.kwai.filedownloader.d.a aVar = null;
        if (j != -1) {
            try {
                aVar = com.kwai.filedownloader.e.f.h(this.d.e());
                long length = new File(str).length();
                long j2 = j - length;
                long a2 = g.a(str);
                if (a2 < j2) {
                    throw new FileDownloadOutOfSpaceException(a2, j2, length);
                }
                if (!com.kwai.filedownloader.e.e.a().f) {
                    aVar.b(j);
                }
            } finally {
                if (0 != 0) {
                    aVar.close();
                }
            }
        }
    }

    private void a(com.kwai.filedownloader.download.a aVar, com.kwai.filedownloader.kwai.b bVar) {
        if (!this.q) {
            this.d.a(0L);
            aVar = new com.kwai.filedownloader.download.a(0L, 0L, aVar.c, aVar.d);
        }
        e.a aVar2 = new e.a();
        aVar2.a(this).b(this.d.a()).a(-1).a(this.g).a(bVar).a(aVar).a(this.d.e());
        this.d.b(1);
        this.h.a(this.d.a(), 1);
        this.m = aVar2.a();
        if (!this.t) {
            this.m.b();
            return;
        }
        this.d.a((byte) -2);
        this.m.a();
    }

    private void a(List<com.kwai.filedownloader.c.a> list, long j) {
        int a2 = this.d.a();
        String j2 = this.d.j();
        String str = this.w;
        if (str == null) {
            str = this.d.b();
        }
        String e = this.d.e();
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", Integer.valueOf(list.size()), Integer.valueOf(a2), Long.valueOf(j));
        }
        boolean z = this.p;
        long j3 = 0;
        long j4 = 0;
        for (com.kwai.filedownloader.c.a aVar : list) {
            long d = aVar.e() == j3 ? j - aVar.d() : (aVar.e() - aVar.d()) + 1;
            j4 += aVar.d() - aVar.c();
            if (d != j3) {
                c a3 = new c.a().a(a2).a(Integer.valueOf(aVar.b())).a(this).a(str).b(z ? j2 : null).a(this.e).a(this.g).a(new com.kwai.filedownloader.download.a(aVar.c(), aVar.d(), aVar.e(), d)).c(e).a();
                if (com.kwai.filedownloader.e.d.f3885a) {
                    com.kwai.filedownloader.e.d.c(this, "enable multiple connection: %s", aVar);
                }
                this.l.add(a3);
            } else if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "pass connection[%d-%d], because it has been completed", Integer.valueOf(aVar.a()), Integer.valueOf(aVar.b()));
            }
            j3 = 0;
        }
        if (j4 != this.d.g()) {
            com.kwai.filedownloader.e.d.d(this, "correct the sofar[%d] from connection table[%d]", Long.valueOf(this.d.g()), Long.valueOf(j4));
            this.d.a(j4);
        }
        ArrayList arrayList = new ArrayList(this.l.size());
        Iterator<c> it = this.l.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (this.t) {
                next.a();
            } else {
                arrayList.add(Executors.callable(next));
            }
        }
        if (this.t) {
            this.d.a((byte) -2);
            return;
        }
        List<Future> invokeAll = o.invokeAll(arrayList);
        if (!com.kwai.filedownloader.e.d.f3885a) {
            return;
        }
        for (Future future : invokeAll) {
            com.kwai.filedownloader.e.d.c(this, "finish sub-task for [%d] %B %B", Integer.valueOf(a2), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled()));
        }
    }

    private void a(Map<String, List<String>> map, ConnectTask connectTask, com.kwai.filedownloader.kwai.b bVar) {
        int a2 = this.d.a();
        int e = bVar.e();
        this.q = e == 206 || e == 1;
        boolean z = e == 200 || e == 201 || e == 0;
        String j = this.d.j();
        String a3 = com.kwai.filedownloader.e.f.a(a2, bVar);
        if (!(e == 412 || (j != null && !j.equals(a3) && (z || this.q)) || ((e == 201 && connectTask.b()) || (e == 416 && this.d.g() > 0)))) {
            this.w = connectTask.c();
            if (!this.q && !z) {
                throw new FileDownloadHttpException(e, map, bVar.c());
            }
            long b2 = com.kwai.filedownloader.e.f.b(a2, bVar);
            String a4 = this.d.k() ? com.kwai.filedownloader.e.f.a(bVar, this.d.b()) : null;
            boolean z2 = b2 == -1;
            this.r = z2;
            this.f3861b.a(this.p && this.q, !z2 ? this.d.g() + b2 : b2, a3, a4);
            return;
        }
        if (this.p) {
            com.kwai.filedownloader.e.d.d(this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response requestHttpCode is %d", Integer.valueOf(a2), j, a3, Integer.valueOf(e));
        }
        this.h.d(this.d.a());
        com.kwai.filedownloader.e.f.b(this.d.d(), this.d.e());
        this.p = false;
        if (j != 0 && j.equals(a3)) {
            com.kwai.filedownloader.e.d.d(this, "the old etag[%s] is the same to the new etag[%s], but the response status requestHttpCode is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!", j, a3, Integer.valueOf(e), Integer.valueOf(a2));
            a3 = null;
        }
        this.d.a(0L);
        this.d.c(0L);
        this.d.b(a3);
        this.d.n();
        this.h.a(a2, this.d.j(), this.d.g(), this.d.h(), this.d.m());
        throw new RetryDirectly();
    }

    private boolean g() {
        return (!this.p || this.d.m() > 1) && this.q && this.k && !this.r;
    }

    private void h() {
        if (!this.g || com.kwai.filedownloader.e.f.g("android.permission.ACCESS_NETWORK_STATE")) {
            if (this.g && com.kwai.filedownloader.e.f.a()) {
                throw new FileDownloadNetworkPolicyException();
            }
            return;
        }
        throw new FileDownloadGiveUpRetryException(com.kwai.filedownloader.e.f.a("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", Integer.valueOf(this.d.a()), "android.permission.ACCESS_NETWORK_STATE"));
    }

    private void i() {
        int a2 = this.d.a();
        if (this.d.k()) {
            String d = this.d.d();
            int a3 = com.kwai.filedownloader.e.f.a(this.d.b(), d);
            if (com.kwai.filedownloader.e.c.a(a2, d, this.f, false)) {
                this.h.e(a2);
                this.h.d(a2);
                throw new DiscardSafely();
            }
            com.kwai.filedownloader.c.c b2 = this.h.b(a3);
            if (b2 != null) {
                if (com.kwai.filedownloader.e.c.a(a2, b2, this.i, false)) {
                    this.h.e(a2);
                    this.h.d(a2);
                    throw new DiscardSafely();
                }
                List<com.kwai.filedownloader.c.a> c = this.h.c(a3);
                this.h.e(a3);
                this.h.d(a3);
                com.kwai.filedownloader.e.f.i(this.d.d());
                if (com.kwai.filedownloader.e.f.a(a3, b2)) {
                    this.d.a(b2.g());
                    this.d.c(b2.h());
                    this.d.b(b2.j());
                    this.d.b(b2.m());
                    this.h.a(this.d);
                    if (c != null) {
                        for (com.kwai.filedownloader.c.a aVar : c) {
                            aVar.a(a2);
                            this.h.a(aVar);
                        }
                    }
                    throw new RetryDirectly();
                }
            }
            if (!com.kwai.filedownloader.e.c.a(a2, this.d.g(), this.d.e(), d, this.i)) {
                return;
            }
            this.h.e(a2);
            this.h.d(a2);
            throw new DiscardSafely();
        }
    }

    public final void a() {
        this.t = true;
        e eVar = this.m;
        if (eVar != null) {
            eVar.a();
        }
        Iterator it = ((ArrayList) this.l.clone()).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    @Override // com.kwai.filedownloader.download.f
    public final void a(long j) {
        if (this.t) {
            return;
        }
        this.f3861b.a(j);
    }

    @Override // com.kwai.filedownloader.download.f
    public final void a(c cVar, long j, long j2) {
        if (this.t) {
            if (!com.kwai.filedownloader.e.d.f3885a) {
                return;
            }
            com.kwai.filedownloader.e.d.c(this, "the task[%d] has already been paused, so pass the completed callback", Integer.valueOf(this.d.a()));
            return;
        }
        int i = cVar == null ? -1 : cVar.f3869a;
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "the connection has been completed(%d): [%d, %d)  %d", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.d.h()));
        }
        if (!this.n) {
            synchronized (this.l) {
                this.l.remove(cVar);
            }
        } else if (j == 0 || j2 == this.d.h()) {
        } else {
            com.kwai.filedownloader.e.d.a(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(this.d.h()), Integer.valueOf(this.d.a()));
        }
    }

    @Override // com.kwai.filedownloader.download.f
    public final void a(Exception exc, long j) {
        if (this.t) {
            if (!com.kwai.filedownloader.e.d.f3885a) {
                return;
            }
            com.kwai.filedownloader.e.d.c(this, "the task[%d] has already been paused, so pass the retry callback", Integer.valueOf(this.d.a()));
            return;
        }
        int i = this.f3860a;
        int i2 = i - 1;
        this.f3860a = i2;
        if (i < 0) {
            com.kwai.filedownloader.e.d.a(this, "valid retry times is less than 0(%d) for download task(%d)", Integer.valueOf(i2), Integer.valueOf(this.d.a()));
        }
        this.f3861b.a(exc, this.f3860a, j);
    }

    @Override // com.kwai.filedownloader.download.f
    public final boolean a(Exception exc) {
        if (exc instanceof FileDownloadHttpException) {
            int code = ((FileDownloadHttpException) exc).getCode();
            if (this.n && code == 416 && !this.j) {
                com.kwai.filedownloader.e.f.b(this.d.d(), this.d.e());
                this.j = true;
                return true;
            }
        }
        return this.f3860a > 0 && !(exc instanceof FileDownloadGiveUpRetryException);
    }

    public final void b() {
        if (this.d.m() > 1) {
            List<com.kwai.filedownloader.c.a> c = this.h.c(this.d.a());
            if (this.d.m() == c.size()) {
                this.d.a(com.kwai.filedownloader.c.a.a(c));
            } else {
                this.d.a(0L);
                this.h.d(this.d.a());
            }
        }
        this.f3861b.c();
    }

    @Override // com.kwai.filedownloader.download.f
    public final void b(Exception exc) {
        this.u = true;
        this.v = exc;
        if (this.t) {
            if (!com.kwai.filedownloader.e.d.f3885a) {
                return;
            }
            com.kwai.filedownloader.e.d.c(this, "the task[%d] has already been paused, so pass the error callback", Integer.valueOf(this.d.a()));
            return;
        }
        Iterator it = ((ArrayList) this.l.clone()).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    @Override // com.kwai.filedownloader.download.f
    public final void c() {
        this.h.a(this.d.a(), this.d.g());
    }

    public final int d() {
        return this.d.a();
    }

    public final boolean e() {
        return this.s.get() || this.f3861b.a();
    }

    public final String f() {
        return this.d.e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x016d, code lost:
        r17 = r14;
        r10 = com.kwai.filedownloader.download.b.a().a(r19.d.a(), r19.d.b(), r19.d.c(), r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x018d, code lost:
        r17 = r14;
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x009f, code lost:
        if (com.kwai.filedownloader.e.d.f3885a == false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x00a1, code lost:
        com.kwai.filedownloader.e.d.c(r19, "High concurrent cause, start runnable but already paused %d", java.lang.Integer.valueOf(r19.d.a()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x00b2, code lost:
        r19.f3861b.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x00b9, code lost:
        if (r19.t == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x00be, code lost:
        if (r19.u == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x00c1, code lost:
        r19.f3861b.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x00c7, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x00c8, code lost:
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0120, code lost:
        if (r19.t == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0122, code lost:
        r19.d.a((byte) -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0127, code lost:
        if (r9 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0129, code lost:
        r9.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x012c, code lost:
        r19.f3861b.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0133, code lost:
        if (r19.t == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0139, code lost:
        if (r19.u == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x013d, code lost:
        r19.f3861b.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0144, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0145, code lost:
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0148, code lost:
        i();
        r14 = r19.d.h();
        a(r14, r19.d.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x015e, code lost:
        if (g() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0162, code lost:
        if (r19.p == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0164, code lost:
        r10 = r19.d.m();
        r17 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0190, code lost:
        if (r10 <= 0) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0194, code lost:
        if (r19.t == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0196, code lost:
        r19.d.a((byte) -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x019b, code lost:
        if (r9 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x019d, code lost:
        r9.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a0, code lost:
        r19.f3861b.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a7, code lost:
        if (r19.t == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01ad, code lost:
        if (r19.u == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01b1, code lost:
        r19.f3861b.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01b8, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b9, code lost:
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01bc, code lost:
        if (r10 != 1) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01be, code lost:
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01c1, code lost:
        r19.n = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01c3, code lost:
        if (r11 == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01c5, code lost:
        a(r8.e(), r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01e7, code lost:
        if (r9 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01e9, code lost:
        r9.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01cd, code lost:
        if (r9 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01cf, code lost:
        r9.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d4, code lost:
        r19.f3861b.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01db, code lost:
        if (r19.p == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01dd, code lost:
        a(r10, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e6, code lost:
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e1, code lost:
        a(r17, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d3, code lost:
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c0, code lost:
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ff, code lost:
        throw new java.lang.IllegalAccessException(com.kwai.filedownloader.e.f.a("invalid connection count %d, the connection count must be larger than 0", r9));
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025a A[Catch: all -> 0x0217, TryCatch #23 {all -> 0x0217, blocks: (B:37:0x00cf, B:91:0x01d4, B:93:0x01dd, B:95:0x01e1, B:125:0x0254, B:127:0x025a, B:133:0x0262, B:115:0x021a), top: B:124:0x0254 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x026d A[Catch: all -> 0x028d, TryCatch #20 {all -> 0x028d, blocks: (B:3:0x0005, B:6:0x0014, B:8:0x001c, B:10:0x0020, B:26:0x0032, B:27:0x0090, B:29:0x0094, B:31:0x0099, B:159:0x009d, B:161:0x00a1, B:33:0x00ca, B:43:0x0129, B:63:0x019d, B:79:0x01e9, B:139:0x026d, B:140:0x0270, B:104:0x0229, B:118:0x0222, B:135:0x0267), top: B:2:0x0005 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        IOException iOException;
        Exception exc;
        Throwable th;
        ConnectTask a2;
        com.kwai.filedownloader.kwai.b a3;
        try {
            Process.setThreadPriority(10);
            if (this.d.f() != 1) {
                if (this.d.f() != -2) {
                    b(new RuntimeException(com.kwai.filedownloader.e.f.a("Task[%d] can't start the download runnable, because its status is %d not %d", Integer.valueOf(this.d.a()), Byte.valueOf(this.d.f()), (byte) 1)));
                } else if (com.kwai.filedownloader.e.d.f3885a) {
                    com.kwai.filedownloader.e.d.c(this, "High concurrent cause, start runnable but already paused %d", Integer.valueOf(this.d.a()));
                }
                this.f3861b.b();
                if (!this.t) {
                    if (!this.u) {
                        try {
                            this.f3861b.g();
                        } catch (IOException e) {
                            iOException = e;
                            this.f3861b.a(iOException);
                            this.s.set(false);
                        }
                    }
                    this.f3861b.a(this.v);
                }
                this.f3861b.f();
            } else {
                if (!this.t) {
                    this.f3861b.d();
                }
                while (true) {
                    if (!this.t) {
                        if (this.h == null) {
                            break;
                        }
                        com.kwai.filedownloader.kwai.b bVar = null;
                        try {
                            h();
                            List<com.kwai.filedownloader.c.a> c = this.h.c(this.d.a());
                            a2 = new ConnectTask.a().a(this.d.a()).a(this.d.b()).b(this.d.j()).a(this.e).a(a(c)).a();
                            a3 = a2.a();
                        } catch (DiscardSafely unused) {
                        } catch (RetryDirectly unused2) {
                        } catch (FileDownloadGiveUpRetryException e2) {
                            e = e2;
                            exc = e;
                            try {
                                if (a(exc)) {
                                    b(exc);
                                    if (bVar != null) {
                                        bVar.f();
                                    }
                                    this.f3861b.b();
                                    if (!this.t) {
                                        if (!this.u) {
                                            try {
                                                this.f3861b.g();
                                            } catch (IOException e3) {
                                                iOException = e3;
                                                this.f3861b.a(iOException);
                                                this.s.set(false);
                                            }
                                            this.s.set(false);
                                        }
                                        this.f3861b.a(this.v);
                                        this.s.set(false);
                                    }
                                    this.f3861b.f();
                                    this.s.set(false);
                                }
                                a(exc, 0L);
                                if (bVar != null) {
                                    bVar.f();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (bVar != null) {
                                    bVar.f();
                                }
                                throw th;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            exc = e;
                            if (a(exc)) {
                            }
                        } catch (IllegalAccessException e5) {
                            e = e5;
                            exc = e;
                            if (a(exc)) {
                            }
                        } catch (IllegalArgumentException e6) {
                            e = e6;
                            exc = e;
                            if (a(exc)) {
                            }
                        } catch (InterruptedException e7) {
                            e = e7;
                            exc = e;
                            if (a(exc)) {
                            }
                        } catch (NullPointerException e8) {
                            e = e8;
                            exc = e;
                            if (a(exc)) {
                            }
                        }
                        try {
                            a(a2.d(), a2, a3);
                            break;
                        } catch (DiscardSafely unused3) {
                            bVar = a3;
                            if (bVar != null) {
                                bVar.f();
                            }
                            this.f3861b.b();
                            if (!this.t) {
                                if (!this.u) {
                                    try {
                                        this.f3861b.g();
                                    } catch (IOException e9) {
                                        iOException = e9;
                                        this.f3861b.a(iOException);
                                        this.s.set(false);
                                    }
                                    this.s.set(false);
                                }
                                this.f3861b.a(this.v);
                                this.s.set(false);
                            }
                            this.f3861b.f();
                            this.s.set(false);
                        } catch (RetryDirectly unused4) {
                            bVar = a3;
                            this.d.a((byte) 5);
                            if (bVar != null) {
                                bVar.f();
                            }
                        } catch (FileDownloadGiveUpRetryException e10) {
                            e = e10;
                            exc = e;
                            bVar = a3;
                            if (a(exc)) {
                            }
                        } catch (IOException e11) {
                            e = e11;
                            exc = e;
                            bVar = a3;
                            if (a(exc)) {
                            }
                        } catch (IllegalAccessException e12) {
                            e = e12;
                            exc = e;
                            bVar = a3;
                            if (a(exc)) {
                            }
                        } catch (IllegalArgumentException e13) {
                            e = e13;
                            exc = e;
                            bVar = a3;
                            if (a(exc)) {
                            }
                        } catch (InterruptedException e14) {
                            e = e14;
                            exc = e;
                            bVar = a3;
                            if (a(exc)) {
                            }
                        } catch (NullPointerException e15) {
                            e = e15;
                            exc = e;
                            bVar = a3;
                            if (a(exc)) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bVar = a3;
                            if (bVar != null) {
                            }
                            throw th;
                        }
                    } else {
                        break;
                    }
                }
                this.f3861b.a(this.v);
            }
            this.s.set(false);
        } catch (Throwable th4) {
            this.f3861b.b();
            if (this.t) {
                this.f3861b.f();
            } else if (this.u) {
                this.f3861b.a(this.v);
            } else {
                try {
                    this.f3861b.g();
                } catch (IOException e16) {
                    this.f3861b.a(e16);
                }
            }
            this.s.set(false);
            throw th4;
        }
    }
}
