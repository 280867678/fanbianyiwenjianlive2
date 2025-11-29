package com.liulishuo.filedownloader.p270c;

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
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadProperties;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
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
    private static final int f27282e = 1;

    /* renamed from: f */
    private static final int f27283f = 5;

    /* renamed from: g */
    private static final int f27284g = -1;

    /* renamed from: r */
    private static final String f27285r = "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.";

    /* renamed from: a */
    private final FileDownloadModel f27286a;

    /* renamed from: c */
    private final C4799a f27288c;

    /* renamed from: d */
    private final int f27289d;

    /* renamed from: h */
    private final int f27290h;

    /* renamed from: i */
    private final int f27291i;

    /* renamed from: j */
    private long f27292j;

    /* renamed from: k */
    private Handler f27293k;

    /* renamed from: l */
    private HandlerThread f27294l;

    /* renamed from: n */
    private volatile Thread f27296n;

    /* renamed from: m */
    private volatile boolean f27295m = false;

    /* renamed from: o */
    private volatile long f27297o = 0;

    /* renamed from: p */
    private final AtomicLong f27298p = new AtomicLong();

    /* renamed from: q */
    private final AtomicBoolean f27299q = new AtomicBoolean(false);

    /* renamed from: s */
    private final AtomicBoolean f27300s = new AtomicBoolean(false);

    /* renamed from: t */
    private final AtomicBoolean f27301t = new AtomicBoolean(true);

    /* renamed from: b */
    private final FileDownloadDatabase f27287b = CustomComponentHolder.m14049a().m14042c();

    /* JADX INFO: Access modifiers changed from: package-private */
    public DownloadStatusCallback(FileDownloadModel fileDownloadModel, int i, int i2, int i3) {
        this.f27286a = fileDownloadModel;
        this.f27290h = i2 >= 5 ? i2 : 5;
        this.f27291i = i3;
        this.f27288c = new C4799a();
        this.f27289d = i;
    }

    /* renamed from: a */
    public boolean m13991a() {
        HandlerThread handlerThread = this.f27294l;
        return handlerThread != null && handlerThread.isAlive();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m13982b() {
        Handler handler = this.f27293k;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f27294l.quit();
            this.f27296n = Thread.currentThread();
            while (this.f27295m) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(100L));
            }
            this.f27296n = null;
        }
    }

    /* renamed from: c */
    public void m13978c() {
        this.f27286a.m13588a((byte) 1);
        this.f27287b.mo14078f(this.f27286a.m13589a());
        m13990a((byte) 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m13976d() {
        this.f27286a.m13588a((byte) 6);
        m13990a((byte) 6);
        this.f27287b.mo14102a(this.f27286a.m13589a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13983a(boolean z, long j, String str, String str2) throws IllegalArgumentException {
        String j2 = this.f27286a.m13569j();
        if (j2 == null || j2.equals(str)) {
            this.f27288c.m13964a(z);
            this.f27286a.m13588a((byte) 2);
            this.f27286a.m13578c(j);
            this.f27286a.m13580b(str);
            this.f27286a.m13575d(str2);
            this.f27287b.mo14098a(this.f27286a.m13589a(), j, str, str2);
            m13990a((byte) 2);
            this.f27292j = m13988a(j, this.f27291i);
            this.f27300s.compareAndSet(false, true);
            return;
        }
        throw new IllegalArgumentException(FileDownloadUtils.m13706a("callback onConnected must with precondition succeed, but the etag is changes(%s != %s)", str, j2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m13975e() {
        this.f27294l = new HandlerThread("source-status-callback");
        this.f27294l.start();
        this.f27293k = new Handler(this.f27294l.getLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13989a(long j) {
        this.f27298p.addAndGet(j);
        this.f27286a.m13581b(j);
        m13981b(SystemClock.elapsedRealtime());
        if (this.f27293k == null) {
            m13971i();
        } else if (this.f27299q.get()) {
            m13986a(this.f27293k.obtainMessage(3));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13984a(Exception exc, int i) {
        this.f27298p.set(0L);
        Handler handler = this.f27293k;
        if (handler == null) {
            m13979b(exc, i);
        } else {
            m13986a(handler.obtainMessage(5, i, 0, exc));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m13974f() {
        m13968l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13985a(Exception exc) {
        m13977c(exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m13973g() throws IOException {
        if (!m13969k()) {
            m13970j();
        }
    }

    /* renamed from: a */
    private synchronized void m13986a(Message message) {
        if (!this.f27294l.isAlive()) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, f27285r, Integer.valueOf(message.what));
            }
            return;
        }
        try {
            this.f27293k.sendMessage(message);
        } catch (IllegalStateException e) {
            if (this.f27294l.isAlive()) {
                throw e;
            } else if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, f27285r, Integer.valueOf(message.what));
            }
        }
    }

    /* renamed from: a */
    private static long m13988a(long j, long j2) {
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
    private Exception m13980b(Exception exc) {
        String e = this.f27286a.m13574e();
        if ((!this.f27286a.m13570i() && !FileDownloadProperties.m13734a().f27441f) || !(exc instanceof IOException) || !new File(e).exists()) {
            return exc;
        }
        long h = FileDownloadUtils.m13680h(e);
        if (h > 4096) {
            return exc;
        }
        long j = 0;
        File file = new File(e);
        if (!file.exists()) {
            FileDownloadLog.m13739a(this, exc, "Exception with: free space isn't enough, and the target file not exist.", new Object[0]);
        } else {
            j = file.length();
        }
        if (Build.VERSION.SDK_INT >= 9) {
            return new FileDownloadOutOfSpaceException(h, 4096L, j, exc);
        }
        return new FileDownloadOutOfSpaceException(h, 4096L, j);
    }

    /* renamed from: a */
    private void m13987a(SQLiteFullException sQLiteFullException) {
        int a = this.f27286a.m13589a();
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "the data of the task[%d] is dirty, because the SQLite full exception[%s], so remove it from the database directly.", Integer.valueOf(a), sQLiteFullException.toString());
        }
        this.f27286a.m13577c(sQLiteFullException.toString());
        this.f27286a.m13588a((byte) -1);
        this.f27287b.mo14079e(a);
        this.f27287b.mo14080d(a);
    }

    /* renamed from: h */
    private void m13972h() throws IOException {
        boolean z;
        Throwable th;
        String e = this.f27286a.m13574e();
        String d = this.f27286a.m13576d();
        File file = new File(e);
        try {
            File file2 = new File(d);
            if (file2.exists()) {
                long length = file2.length();
                if (file2.delete()) {
                    FileDownloadLog.m13736d(this, "The target file([%s], [%d]) will be replaced with the new downloaded file[%d]", d, Long.valueOf(length), Long.valueOf(file.length()));
                } else {
                    throw new IOException(FileDownloadUtils.m13706a("Can't delete the old file([%s], [%d]), so can't replace it with the new downloaded one.", d, Long.valueOf(length)));
                }
            }
            z = !file.renameTo(file2);
            if (z) {
                try {
                    throw new IOException(FileDownloadUtils.m13706a("Can't rename the  temp downloaded file(%s) to the target file(%s)", e, d));
                } catch (Throwable th2) {
                    th = th2;
                    if (z && file.exists() && !file.delete()) {
                        FileDownloadLog.m13736d(this, "delete the temp file(%s) failed, on completed downloading.", e);
                    }
                    throw th;
                }
            } else if (z && file.exists() && !file.delete()) {
                FileDownloadLog.m13736d(this, "delete the temp file(%s) failed, on completed downloading.", e);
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
            r4.f27295m = r0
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
            r4.m13979b(r1, r5)     // Catch: all -> 0x0026
            goto L_0x001a
        L_0x0017:
            r4.m13971i()     // Catch: all -> 0x0026
        L_0x001a:
            r4.f27295m = r3
            java.lang.Thread r5 = r4.f27296n
            if (r5 == 0) goto L_0x0025
            java.lang.Thread r5 = r4.f27296n
            java.util.concurrent.locks.LockSupport.unpark(r5)
        L_0x0025:
            return r0
        L_0x0026:
            r5 = move-exception
            r4.f27295m = r3
            java.lang.Thread r0 = r4.f27296n
            if (r0 == 0) goto L_0x0032
            java.lang.Thread r0 = r4.f27296n
            java.util.concurrent.locks.LockSupport.unpark(r0)
        L_0x0032:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p270c.DownloadStatusCallback.handleMessage(android.os.Message):boolean");
    }

    /* renamed from: i */
    private void m13971i() {
        if (this.f27286a.m13572g() == this.f27286a.m13571h()) {
            this.f27287b.mo14099a(this.f27286a.m13589a(), this.f27286a.m13572g());
            return;
        }
        if (this.f27300s.compareAndSet(true, false)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13738b(this, "handleProgress update model's status with progress", new Object[0]);
            }
            this.f27286a.m13588a((byte) 3);
        }
        if (this.f27299q.compareAndSet(true, false)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13738b(this, "handleProgress notify user progress status", new Object[0]);
            }
            m13990a((byte) 3);
        }
    }

    /* renamed from: j */
    private void m13970j() throws IOException {
        m13972h();
        this.f27286a.m13588a((byte) -3);
        this.f27287b.mo14086b(this.f27286a.m13589a(), this.f27286a.m13571h());
        this.f27287b.mo14080d(this.f27286a.m13589a());
        m13990a((byte) -3);
        if (FileDownloadProperties.m13734a().f27442g) {
            FileDownloadBroadcastHandler.m13450a(this.f27286a);
        }
    }

    /* renamed from: k */
    private boolean m13969k() {
        if (this.f27286a.m13570i()) {
            FileDownloadModel fileDownloadModel = this.f27286a;
            fileDownloadModel.m13578c(fileDownloadModel.m13572g());
        } else if (this.f27286a.m13572g() != this.f27286a.m13571h()) {
            m13985a(new FileDownloadGiveUpRetryException(FileDownloadUtils.m13706a("sofar[%d] not equal total[%d]", Long.valueOf(this.f27286a.m13572g()), Long.valueOf(this.f27286a.m13571h()))));
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private void m13979b(Exception exc, int i) {
        Exception b = m13980b(exc);
        this.f27288c.m13965a(b);
        this.f27288c.m13966a(this.f27289d - i);
        this.f27286a.m13588a((byte) 5);
        this.f27286a.m13577c(b.toString());
        this.f27287b.mo14095a(this.f27286a.m13589a(), b);
        m13990a((byte) 5);
    }

    /* renamed from: l */
    private void m13968l() {
        this.f27286a.m13588a((byte) -2);
        this.f27287b.mo14081c(this.f27286a.m13589a(), this.f27286a.m13572g());
        m13990a((byte) -2);
    }

    /* renamed from: c */
    private void m13977c(Exception exc) {
        Exception e = m13980b(exc);
        if (e instanceof SQLiteFullException) {
            m13987a((SQLiteFullException) e);
        } else {
            try {
                this.f27286a.m13588a((byte) -1);
                this.f27286a.m13577c(exc.toString());
                this.f27287b.mo14094a(this.f27286a.m13589a(), e, this.f27286a.m13572g());
            } catch (SQLiteFullException e2) {
                e = e2;
                m13987a((SQLiteFullException) e);
            }
        }
        this.f27288c.m13965a(e);
        m13990a((byte) -1);
    }

    /* renamed from: b */
    private void m13981b(long j) {
        boolean z;
        if (this.f27301t.compareAndSet(true, false)) {
            z = true;
        } else {
            z = this.f27292j != -1 && this.f27298p.get() >= this.f27292j && j - this.f27297o >= ((long) this.f27290h);
        }
        if (z && this.f27299q.compareAndSet(false, true)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13738b(this, "inspectNeedCallbackToUser need callback to user", new Object[0]);
            }
            this.f27297o = j;
            this.f27298p.set(0L);
        }
    }

    /* renamed from: a */
    private void m13990a(byte b) {
        if (b != -2) {
            MessageSnapshotFlow.m13611a().m13610a(MessageSnapshotTaker.m13606a(b, this.f27286a, this.f27288c));
        } else if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "High concurrent cause, Already paused and we don't need to call-back to Task in here, %d", Integer.valueOf(this.f27286a.m13589a()));
        }
    }

    /* compiled from: DownloadStatusCallback.java */
    /* renamed from: com.liulishuo.filedownloader.c.f$a */
    /* loaded from: classes2.dex */
    public static class C4799a {

        /* renamed from: a */
        private boolean f27302a;

        /* renamed from: b */
        private Exception f27303b;

        /* renamed from: c */
        private int f27304c;

        /* renamed from: a */
        void m13964a(boolean z) {
            this.f27302a = z;
        }

        /* renamed from: a */
        public boolean m13967a() {
            return this.f27302a;
        }

        /* renamed from: a */
        void m13965a(Exception exc) {
            this.f27303b = exc;
        }

        /* renamed from: a */
        void m13966a(int i) {
            this.f27304c = i;
        }

        /* renamed from: b */
        public Exception m13963b() {
            return this.f27303b;
        }

        /* renamed from: c */
        public int m13962c() {
            return this.f27304c;
        }
    }
}
