package com.liulishuo.filedownloader.p246c;

import android.database.sqlite.SQLiteFullException;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadProperties;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* renamed from: com.liulishuo.filedownloader.c.f */
/* loaded from: classes2.dex */
public class DownloadStatusCallback implements Handler.Callback {

    /* renamed from: e */
    private static final int f25098e = 1;

    /* renamed from: f */
    private static final int f25099f = 5;

    /* renamed from: g */
    private static final int f25100g = -1;

    /* renamed from: r */
    private static final String f25101r = "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.";

    /* renamed from: a */
    private final FileDownloadModel f25102a;

    /* renamed from: c */
    private final C4410a f25104c;

    /* renamed from: d */
    private final int f25105d;

    /* renamed from: h */
    private final int f25106h;

    /* renamed from: i */
    private final int f25107i;

    /* renamed from: j */
    private long f25108j;

    /* renamed from: k */
    private Handler f25109k;

    /* renamed from: l */
    private HandlerThread f25110l;

    /* renamed from: n */
    private volatile Thread f25112n;

    /* renamed from: m */
    private volatile boolean f25111m = false;

    /* renamed from: o */
    private volatile long f25113o = 0;

    /* renamed from: p */
    private final AtomicLong f25114p = new AtomicLong();

    /* renamed from: q */
    private final AtomicBoolean f25115q = new AtomicBoolean(false);

    /* renamed from: s */
    private final AtomicBoolean f25116s = new AtomicBoolean(false);

    /* renamed from: t */
    private final AtomicBoolean f25117t = new AtomicBoolean(true);

    /* renamed from: b */
    private final FileDownloadDatabase f25103b = CustomComponentHolder.m11647a().m11640c();

    /* JADX INFO: Access modifiers changed from: package-private */
    public DownloadStatusCallback(FileDownloadModel fileDownloadModel, int i, int i2, int i3) {
        this.f25102a = fileDownloadModel;
        this.f25106h = i2 >= 5 ? i2 : 5;
        this.f25107i = i3;
        this.f25104c = new C4410a();
        this.f25105d = i;
    }

    /* renamed from: a */
    public boolean m11589a() {
        HandlerThread handlerThread = this.f25110l;
        return handlerThread != null && handlerThread.isAlive();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m11580b() {
        Handler handler = this.f25109k;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f25110l.quit();
            this.f25112n = Thread.currentThread();
            while (this.f25111m) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(100L));
            }
            this.f25112n = null;
        }
    }

    /* renamed from: c */
    public void m11576c() {
        this.f25102a.m11186a((byte) 1);
        this.f25103b.mo11676f(this.f25102a.m11187a());
        m11588a((byte) 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m11574d() {
        this.f25102a.m11186a((byte) 6);
        m11588a((byte) 6);
        this.f25103b.mo11700a(this.f25102a.m11187a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11581a(boolean z, long j, String str, String str2) throws IllegalArgumentException {
        String j2 = this.f25102a.m11167j();
        if (j2 == null || j2.equals(str)) {
            this.f25104c.m11562a(z);
            this.f25102a.m11186a((byte) 2);
            this.f25102a.m11176c(j);
            this.f25102a.m11178b(str);
            this.f25102a.m11173d(str2);
            this.f25103b.mo11696a(this.f25102a.m11187a(), j, str, str2);
            m11588a((byte) 2);
            this.f25108j = m11586a(j, this.f25107i);
            this.f25116s.compareAndSet(false, true);
            return;
        }
        throw new IllegalArgumentException(FileDownloadUtils.m11304a("callback onConnected must with precondition succeed, but the etag is changes(%s != %s)", str, j2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m11573e() {
        this.f25110l = new HandlerThread("source-status-callback");
        this.f25110l.start();
        this.f25109k = new Handler(this.f25110l.getLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11587a(long j) {
        this.f25114p.addAndGet(j);
        this.f25102a.m11179b(j);
        m11579b(SystemClock.elapsedRealtime());
        if (this.f25109k == null) {
            m11569i();
        } else if (this.f25115q.get()) {
            m11584a(this.f25109k.obtainMessage(3));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11582a(Exception exc, int i) {
        this.f25114p.set(0L);
        Handler handler = this.f25109k;
        if (handler == null) {
            m11577b(exc, i);
        } else {
            m11584a(handler.obtainMessage(5, i, 0, exc));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m11572f() {
        m11566l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11583a(Exception exc) {
        m11575c(exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m11571g() throws IOException {
        if (!m11567k()) {
            m11568j();
        }
    }

    /* renamed from: a */
    private synchronized void m11584a(Message message) {
        if (!this.f25110l.isAlive()) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, f25101r, Integer.valueOf(message.what));
            }
            return;
        }
        try {
            this.f25109k.sendMessage(message);
        } catch (IllegalStateException e) {
            if (this.f25110l.isAlive()) {
                throw e;
            } else if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, f25101r, Integer.valueOf(message.what));
            }
        }
    }

    /* renamed from: a */
    private static long m11586a(long j, long j2) {
        if (j2 <= 0) {
            return -1L;
        }
        if (j == -1) {
            return 1L;
        }
        long j3 = j / j2;
        if (j3 <= 0) {
            return 1L;
        }
        return j3;
    }

    /* renamed from: b */
    private Exception m11578b(Exception exc) {
        String e = this.f25102a.m11172e();
        if ((!this.f25102a.m11168i() && !FileDownloadProperties.m11332a().f25257f) || !(exc instanceof IOException) || !new File(e).exists()) {
            return exc;
        }
        long h = FileDownloadUtils.m11278h(e);
        if (h > 4096) {
            return exc;
        }
        long j = 0;
        File file = new File(e);
        if (!file.exists()) {
            FileDownloadLog.m11337a(this, exc, "Exception with: free space isn't enough, and the target file not exist.", new Object[0]);
        } else {
            j = file.length();
        }
        if (Build.VERSION.SDK_INT >= 9) {
            return new FileDownloadOutOfSpaceException(h, 4096L, j, exc);
        }
        return new FileDownloadOutOfSpaceException(h, 4096L, j);
    }

    /* renamed from: a */
    private void m11585a(SQLiteFullException sQLiteFullException) {
        int a = this.f25102a.m11187a();
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "the data of the task[%d] is dirty, because the SQLite full exception[%s], so remove it from the database directly.", Integer.valueOf(a), sQLiteFullException.toString());
        }
        this.f25102a.m11175c(sQLiteFullException.toString());
        this.f25102a.m11186a((byte) -1);
        this.f25103b.mo11677e(a);
        this.f25103b.mo11678d(a);
    }

    /* renamed from: h */
    private void m11570h() throws IOException {
        boolean z;
        Throwable th;
        String e = this.f25102a.m11172e();
        String d = this.f25102a.m11174d();
        File file = new File(e);
        try {
            File file2 = new File(d);
            if (file2.exists()) {
                long length = file2.length();
                if (file2.delete()) {
                    FileDownloadLog.m11334d(this, "The target file([%s], [%d]) will be replaced with the new downloaded file[%d]", d, Long.valueOf(length), Long.valueOf(file.length()));
                } else {
                    throw new IOException(FileDownloadUtils.m11304a("Can't delete the old file([%s], [%d]), so can't replace it with the new downloaded one.", d, Long.valueOf(length)));
                }
            }
            z = !file.renameTo(file2);
            if (z) {
                try {
                    throw new IOException(FileDownloadUtils.m11304a("Can't rename the  temp downloaded file(%s) to the target file(%s)", e, d));
                } catch (Throwable th2) {
                    th = th2;
                    if (z && file.exists() && !file.delete()) {
                        FileDownloadLog.m11334d(this, "delete the temp file(%s) failed, on completed downloading.", e);
                    }
                    throw th;
                }
            } else if (z && file.exists() && !file.delete()) {
                FileDownloadLog.m11334d(this, "delete the temp file(%s) failed, on completed downloading.", e);
            }
        } catch (Throwable th3) {
            th = th3;
            z = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[DONT_GENERATE] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleMessage(android.os.Message r5) {
        /*
            r4 = this;
            r0 = 1
            r4.f25111m = r0
            int r1 = r5.what
            r2 = 3
            r3 = 0
            if (r1 == r2) goto L_0x0017
            r2 = 5
            if (r1 == r2) goto L_0x000d
            goto L_0x001a
        L_0x000d:
            java.lang.Object r1 = r5.obj     // Catch: all -> 0x0026
            java.lang.Exception r1 = (java.lang.Exception) r1     // Catch: all -> 0x0026
            int r5 = r5.arg1     // Catch: all -> 0x0026
            r4.m11577b(r1, r5)     // Catch: all -> 0x0026
            goto L_0x001a
        L_0x0017:
            r4.m11569i()     // Catch: all -> 0x0026
        L_0x001a:
            r4.f25111m = r3
            java.lang.Thread r5 = r4.f25112n
            if (r5 == 0) goto L_0x0025
            java.lang.Thread r5 = r4.f25112n
            java.util.concurrent.locks.LockSupport.unpark(r5)
        L_0x0025:
            return r0
        L_0x0026:
            r5 = move-exception
            r4.f25111m = r3
            java.lang.Thread r0 = r4.f25112n
            if (r0 == 0) goto L_0x0032
            java.lang.Thread r0 = r4.f25112n
            java.util.concurrent.locks.LockSupport.unpark(r0)
        L_0x0032:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p246c.DownloadStatusCallback.handleMessage(android.os.Message):boolean");
    }

    /* renamed from: i */
    private void m11569i() {
        if (this.f25102a.m11170g() == this.f25102a.m11169h()) {
            this.f25103b.mo11697a(this.f25102a.m11187a(), this.f25102a.m11170g());
            return;
        }
        if (this.f25116s.compareAndSet(true, false)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11336b(this, "handleProgress update model's status with progress", new Object[0]);
            }
            this.f25102a.m11186a((byte) 3);
        }
        if (this.f25115q.compareAndSet(true, false)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11336b(this, "handleProgress notify user progress status", new Object[0]);
            }
            m11588a((byte) 3);
        }
    }

    /* renamed from: j */
    private void m11568j() throws IOException {
        m11570h();
        this.f25102a.m11186a((byte) -3);
        this.f25103b.mo11684b(this.f25102a.m11187a(), this.f25102a.m11169h());
        this.f25103b.mo11678d(this.f25102a.m11187a());
        m11588a((byte) -3);
        if (FileDownloadProperties.m11332a().f25258g) {
            FileDownloadBroadcastHandler.m11048a(this.f25102a);
        }
    }

    /* renamed from: k */
    private boolean m11567k() {
        if (this.f25102a.m11168i()) {
            FileDownloadModel fileDownloadModel = this.f25102a;
            fileDownloadModel.m11176c(fileDownloadModel.m11170g());
        } else if (this.f25102a.m11170g() != this.f25102a.m11169h()) {
            m11583a(new FileDownloadGiveUpRetryException(FileDownloadUtils.m11304a("sofar[%d] not equal total[%d]", Long.valueOf(this.f25102a.m11170g()), Long.valueOf(this.f25102a.m11169h()))));
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private void m11577b(Exception exc, int i) {
        Exception b = m11578b(exc);
        this.f25104c.m11563a(b);
        this.f25104c.m11564a(this.f25105d - i);
        this.f25102a.m11186a((byte) 5);
        this.f25102a.m11175c(b.toString());
        this.f25103b.mo11693a(this.f25102a.m11187a(), b);
        m11588a((byte) 5);
    }

    /* renamed from: l */
    private void m11566l() {
        this.f25102a.m11186a((byte) -2);
        this.f25103b.mo11679c(this.f25102a.m11187a(), this.f25102a.m11170g());
        m11588a((byte) -2);
    }

    /* renamed from: c */
    private void m11575c(Exception exc) {
        Exception e = m11578b(exc);
        if (e instanceof SQLiteFullException) {
            m11585a((SQLiteFullException) e);
        } else {
            try {
                this.f25102a.m11186a((byte) -1);
                this.f25102a.m11175c(exc.toString());
                this.f25103b.mo11692a(this.f25102a.m11187a(), e, this.f25102a.m11170g());
            } catch (SQLiteFullException e2) {
                e = e2;
                m11585a((SQLiteFullException) e);
            }
        }
        this.f25104c.m11563a(e);
        m11588a((byte) -1);
    }

    /* renamed from: b */
    private void m11579b(long j) {
        boolean z;
        if (this.f25117t.compareAndSet(true, false)) {
            z = true;
        } else {
            z = this.f25108j != -1 && this.f25114p.get() >= this.f25108j && j - this.f25113o >= ((long) this.f25106h);
        }
        if (z && this.f25115q.compareAndSet(false, true)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11336b(this, "inspectNeedCallbackToUser need callback to user", new Object[0]);
            }
            this.f25113o = j;
            this.f25114p.set(0L);
        }
    }

    /* renamed from: a */
    private void m11588a(byte b) {
        if (b != -2) {
            MessageSnapshotFlow.m11209a().m11208a(MessageSnapshotTaker.m11204a(b, this.f25102a, this.f25104c));
        } else if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "High concurrent cause, Already paused and we don't need to call-back to Task in here, %d", Integer.valueOf(this.f25102a.m11187a()));
        }
    }

    /* compiled from: DownloadStatusCallback.java */
    /* renamed from: com.liulishuo.filedownloader.c.f$a */
    /* loaded from: classes2.dex */
    public static class C4410a {

        /* renamed from: a */
        private boolean f25118a;

        /* renamed from: b */
        private Exception f25119b;

        /* renamed from: c */
        private int f25120c;

        /* renamed from: a */
        void m11562a(boolean z) {
            this.f25118a = z;
        }

        /* renamed from: a */
        public boolean m11565a() {
            return this.f25118a;
        }

        /* renamed from: a */
        void m11563a(Exception exc) {
            this.f25119b = exc;
        }

        /* renamed from: a */
        void m11564a(int i) {
            this.f25120c = i;
        }

        /* renamed from: b */
        public Exception m11561b() {
            return this.f25119b;
        }

        /* renamed from: c */
        public int m11560c() {
            return this.f25120c;
        }
    }
}
