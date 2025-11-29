package com.kwai.filedownloader.download;

import android.database.sqlite.SQLiteFullException;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.kwad.sdk.crash.utils.g;
import com.kwai.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwai.filedownloader.exception.FileDownloadOutOfSpaceException;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes6.dex */
public final class d implements Handler.Callback {

    /* renamed from: a */
    private final com.kwai.filedownloader.c.c f3873a;
    private final a c;
    private final int d;
    private final int e;
    private final int f;
    private long g;
    private Handler h;
    private HandlerThread i;
    private volatile Thread k;
    private volatile boolean n;
    private volatile boolean j = false;
    private volatile long l = 0;
    private final AtomicLong m = new AtomicLong();
    private boolean o = true;

    /* renamed from: b */
    private final com.kwai.filedownloader.a.a f3874b = b.a().c();

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private boolean f3875a;

        /* renamed from: b */
        private Exception f3876b;
        private int c;

        final void a(int i) {
            this.c = i;
        }

        final void a(Exception exc) {
            this.f3876b = exc;
        }

        final void a(boolean z) {
            this.f3875a = z;
        }

        public final boolean a() {
            return this.f3875a;
        }

        public final Exception b() {
            return this.f3876b;
        }

        public final int c() {
            return this.c;
        }
    }

    public d(com.kwai.filedownloader.c.c cVar, int i, int i2, int i3) {
        this.f3873a = cVar;
        this.e = i2 < 5 ? 5 : i2;
        this.f = i3;
        this.c = new a();
        this.d = i;
    }

    private static long a(long j, long j2) {
        if (j2 <= 0) {
            return -1L;
        }
        if (j == -1) {
            return 1L;
        }
        long j3 = j / (j2 + 1);
        if (j3 > 0) {
            return j3;
        }
        return 1L;
    }

    private void a(byte b2) {
        if (b2 != -2) {
            com.kwai.filedownloader.message.e.a().a(com.kwai.filedownloader.message.f.a(b2, this.f3873a, this.c));
        } else if (!com.kwai.filedownloader.e.d.f3885a) {
        } else {
            com.kwai.filedownloader.e.d.c(this, "High concurrent cause, Already paused and we don't need to call-back to Task in here, %d", Integer.valueOf(this.f3873a.a()));
        }
    }

    private void a(long j, boolean z) {
        if (this.f3873a.g() == this.f3873a.h()) {
            this.f3874b.a(this.f3873a.a(), this.f3873a.g());
            return;
        }
        if (this.n) {
            this.n = false;
            this.f3873a.a((byte) 3);
        }
        if (!z) {
            return;
        }
        this.l = j;
        a((byte) 3);
        this.m.set(0L);
    }

    private void a(SQLiteFullException sQLiteFullException) {
        int a2 = this.f3873a.a();
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "the data of the task[%d] is dirty, because the SQLite full exception[%s], so remove it from the database directly.", Integer.valueOf(a2), sQLiteFullException.toString());
        }
        this.f3873a.c(sQLiteFullException.toString());
        this.f3873a.a((byte) -1);
        this.f3874b.e(a2);
        this.f3874b.d(a2);
    }

    private synchronized void a(Message message) {
        if (!this.i.isAlive()) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
            }
            return;
        }
        try {
            this.h.sendMessage(message);
        } catch (IllegalStateException e) {
            if (this.i.isAlive()) {
                throw e;
            }
            if (!com.kwai.filedownloader.e.d.f3885a) {
                return;
            }
            com.kwai.filedownloader.e.d.c(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
        }
    }

    private void a(Exception exc, int i) {
        Exception b2 = b(exc);
        this.c.a(b2);
        this.c.a(this.d - i);
        this.f3873a.a((byte) 5);
        this.f3873a.c(b2.toString());
        this.f3874b.a(this.f3873a.a(), b2);
        a((byte) 5);
    }

    private Exception b(Exception exc) {
        long length;
        String e = this.f3873a.e();
        if ((this.f3873a.i() || com.kwai.filedownloader.e.e.a().f) && (exc instanceof IOException) && new File(e).exists()) {
            long a2 = g.a(e);
            if (a2 > 4096) {
                return exc;
            }
            File file = new File(e);
            if (!file.exists()) {
                com.kwai.filedownloader.e.d.a(this, exc, "Exception with: free space isn't enough, and the target file not exist.", new Object[0]);
                length = 0;
            } else {
                length = file.length();
            }
            return Build.VERSION.SDK_INT >= 9 ? new FileDownloadOutOfSpaceException(a2, 4096L, length, exc) : new FileDownloadOutOfSpaceException(a2, 4096L, length);
        }
        return exc;
    }

    private boolean b(long j) {
        if (!this.o) {
            return this.g != -1 && this.m.get() >= this.g && j - this.l >= ((long) this.e);
        }
        this.o = false;
        return true;
    }

    private void c(Exception exc) {
        Exception b2 = b(exc);
        if (!(b2 instanceof SQLiteFullException)) {
            try {
                this.f3873a.a((byte) -1);
                this.f3873a.c(exc.toString());
                this.f3874b.a(this.f3873a.a(), b2, this.f3873a.g());
            } catch (SQLiteFullException e) {
                b2 = e;
            }
            this.c.a(b2);
            a((byte) -1);
        }
        a((SQLiteFullException) b2);
        this.c.a(b2);
        a((byte) -1);
    }

    private void h() {
        String e = this.f3873a.e();
        String d = this.f3873a.d();
        File file = new File(e);
        try {
            File file2 = new File(d);
            if (file2.exists()) {
                long length = file2.length();
                if (!file2.delete()) {
                    throw new IOException(com.kwai.filedownloader.e.f.a("Can't delete the old file([%s], [%d]), so can't replace it with the new downloaded one.", d, Long.valueOf(length)));
                }
                com.kwai.filedownloader.e.d.d(this, "The target file([%s], [%d]) will be replaced with the new downloaded file[%d]", d, Long.valueOf(length), Long.valueOf(file.length()));
            }
            if (!file.renameTo(file2)) {
                throw new IOException(com.kwai.filedownloader.e.f.a("Can't rename the  temp downloaded file(%s) to the target file(%s)", e, d));
            }
            if (!file.exists() || file.delete()) {
                return;
            }
            com.kwai.filedownloader.e.d.d(this, "delete the temp file(%s) failed, on completed downloading.", e);
        } catch (Throwable th) {
            if (file.exists() && !file.delete()) {
                com.kwai.filedownloader.e.d.d(this, "delete the temp file(%s) failed, on completed downloading.", e);
            }
            throw th;
        }
    }

    private void i() {
        h();
        this.f3873a.a((byte) -3);
        this.f3874b.b(this.f3873a.a(), this.f3873a.h());
        this.f3874b.d(this.f3873a.a());
        a((byte) -3);
        if (com.kwai.filedownloader.e.e.a().g) {
            com.kwai.filedownloader.services.f.a(this.f3873a);
        }
    }

    private boolean j() {
        if (this.f3873a.i()) {
            com.kwai.filedownloader.c.c cVar = this.f3873a;
            cVar.c(cVar.g());
        } else if (this.f3873a.g() != this.f3873a.h()) {
            a(new FileDownloadGiveUpRetryException(com.kwai.filedownloader.e.f.a("sofar[%d] not equal total[%d]", Long.valueOf(this.f3873a.g()), Long.valueOf(this.f3873a.h()))));
            return true;
        }
        return false;
    }

    private void k() {
        this.f3873a.a((byte) -2);
        this.f3874b.c(this.f3873a.a(), this.f3873a.g());
        a((byte) -2);
    }

    public final void a(long j) {
        this.m.addAndGet(j);
        this.f3873a.b(j);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean b2 = b(elapsedRealtime);
        Handler handler = this.h;
        if (handler == null) {
            a(elapsedRealtime, b2);
        } else if (!b2) {
        } else {
            a(handler.obtainMessage(3));
        }
    }

    public final void a(Exception exc) {
        c(exc);
    }

    public final void a(Exception exc, int i, long j) {
        this.m.set(0L);
        this.f3873a.b(-j);
        Handler handler = this.h;
        if (handler == null) {
            a(exc, i);
        } else {
            a(handler.obtainMessage(5, i, 0, exc));
        }
    }

    public final void a(boolean z, long j, String str, String str2) {
        String j2 = this.f3873a.j();
        if (j2 == null || j2.equals(str)) {
            this.c.a(z);
            this.f3873a.a((byte) 2);
            this.f3873a.c(j);
            this.f3873a.b(str);
            this.f3873a.d(str2);
            this.f3874b.a(this.f3873a.a(), j, str, str2);
            a((byte) 2);
            this.g = a(j, this.f);
            this.n = true;
            return;
        }
        throw new IllegalArgumentException(com.kwai.filedownloader.e.f.a("callback onConnected must with precondition succeed, but the etag is changes(%s != %s)", str, j2));
    }

    public final boolean a() {
        HandlerThread handlerThread = this.i;
        return handlerThread != null && handlerThread.isAlive();
    }

    public final void b() {
        Handler handler = this.h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.i.quit();
            this.k = Thread.currentThread();
            while (this.j) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(100L));
            }
            this.k = null;
        }
    }

    public final void c() {
        this.f3873a.a((byte) 1);
        this.f3874b.f(this.f3873a.a());
        a((byte) 1);
    }

    public final void d() {
        this.f3873a.a((byte) 6);
        a((byte) 6);
        this.f3874b.a(this.f3873a.a());
    }

    public final void e() {
        HandlerThread handlerThread = new HandlerThread("source-status-callback", 10);
        this.i = handlerThread;
        handlerThread.start();
        this.h = new Handler(this.i.getLooper(), this);
    }

    public final void f() {
        k();
    }

    public final void g() {
        if (j()) {
            return;
        }
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024 A[DONT_GENERATE] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        this.j = true;
        int i = message.what;
        try {
            if (i != 3) {
                if (i == 5) {
                    a((Exception) message.obj, message.arg1);
                }
                return true;
            }
            a(SystemClock.elapsedRealtime(), true);
            return true;
        } finally {
            this.j = false;
            if (this.k != null) {
                LockSupport.unpark(this.k);
            }
        }
    }
}
