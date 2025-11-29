package com.liulishuo.filedownloader.j0;

import android.database.sqlite.SQLiteFullException;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.message.c;
import com.liulishuo.filedownloader.message.d;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* compiled from: DownloadStatusCallback.java */
/* loaded from: classes2.dex */
public class f implements Handler.Callback {
    private static final int E0 = 1;
    private static final int F0 = 5;
    private static final int G0 = -1;
    private static final String H0 = "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.";
    private final FileDownloadModel o0;
    private final a q0;
    private final int r0;
    private final int s0;
    private final int t0;
    private long u0;
    private Handler v0;
    private HandlerThread w0;
    private volatile Thread y0;
    private volatile boolean x0 = false;
    private volatile long z0 = 0;
    private final AtomicLong A0 = new AtomicLong();
    private final AtomicBoolean B0 = new AtomicBoolean(false);
    private final AtomicBoolean C0 = new AtomicBoolean(false);
    private final AtomicBoolean D0 = new AtomicBoolean(true);
    private final com.liulishuo.filedownloader.i0.a p0 = c.i().a();

    /* compiled from: DownloadStatusCallback.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f7913a;

        /* renamed from: b  reason: collision with root package name */
        private Exception f7914b;

        /* renamed from: c  reason: collision with root package name */
        private int f7915c;

        void a(boolean z) {
            this.f7913a = z;
        }

        public int b() {
            return this.f7915c;
        }

        public boolean c() {
            return this.f7913a;
        }

        void a(Exception exc) {
            this.f7914b = exc;
        }

        void a(int i) {
            this.f7915c = i;
        }

        public Exception a() {
            return this.f7914b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(FileDownloadModel fileDownloadModel, int i, int i2, int i3) {
        this.o0 = fileDownloadModel;
        this.s0 = i2 >= 5 ? i2 : 5;
        this.t0 = i3;
        this.q0 = new a();
        this.r0 = i;
    }

    private void h() throws IOException {
        l();
        this.o0.a((byte) -3);
        this.p0.a(this.o0.h(), this.o0.n());
        this.p0.b(this.o0.h());
        a((byte) -3);
        if (com.liulishuo.filedownloader.n0.f.a().g) {
            com.liulishuo.filedownloader.services.f.a(this.o0);
        }
    }

    private void i() {
        this.o0.a((byte) -2);
        this.p0.c(this.o0.h(), this.o0.j());
        a((byte) -2);
    }

    private void j() {
        if (this.o0.j() == this.o0.n()) {
            this.p0.b(this.o0.h(), this.o0.j());
            return;
        }
        if (this.C0.compareAndSet(true, false)) {
            if (e.f7971a) {
                e.c(this, "handleProgress update model's status with progress", new Object[0]);
            }
            this.o0.a((byte) 3);
        }
        if (this.B0.compareAndSet(true, false)) {
            if (e.f7971a) {
                e.c(this, "handleProgress notify user progress status", new Object[0]);
            }
            a((byte) 3);
        }
    }

    private boolean k() {
        if (this.o0.p()) {
            FileDownloadModel fileDownloadModel = this.o0;
            fileDownloadModel.c(fileDownloadModel.j());
        } else if (this.o0.j() != this.o0.n()) {
            a(new FileDownloadGiveUpRetryException(h.a("sofar[%d] not equal total[%d]", Long.valueOf(this.o0.j()), Long.valueOf(this.o0.n()))));
            return true;
        }
        return false;
    }

    private void l() throws IOException {
        boolean z;
        Throwable th;
        String m = this.o0.m();
        String l = this.o0.l();
        File file = new File(m);
        try {
            File file2 = new File(l);
            if (file2.exists()) {
                long length = file2.length();
                if (file2.delete()) {
                    e.e(this, "The target file([%s], [%d]) will be replaced with the new downloaded file[%d]", l, Long.valueOf(length), Long.valueOf(file.length()));
                } else {
                    throw new IOException(h.a("Can't delete the old file([%s], [%d]), so can't replace it with the new downloaded one.", l, Long.valueOf(length)));
                }
            }
            z = !file.renameTo(file2);
            if (z) {
                try {
                    throw new IOException(h.a("Can't rename the  temp downloaded file(%s) to the target file(%s)", m, l));
                } catch (Throwable th2) {
                    th = th2;
                    if (z && file.exists() && !file.delete()) {
                        e.e(this, "delete the temp file(%s) failed, on completed downloading.", m);
                    }
                    throw th;
                }
            } else if (z && file.exists() && !file.delete()) {
                e.e(this, "delete the temp file(%s) failed, on completed downloading.", m);
            }
        } catch (Throwable th3) {
            th = th3;
            z = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        Handler handler = this.v0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.w0.quit();
            this.y0 = Thread.currentThread();
            while (this.x0) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(100L));
            }
            this.y0 = null;
        }
    }

    public boolean b() {
        HandlerThread handlerThread = this.w0;
        return handlerThread != null && handlerThread.isAlive();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() throws IOException {
        if (!k()) {
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        this.w0 = new HandlerThread("source-status-callback");
        this.w0.start();
        this.v0 = new Handler(this.w0.getLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        i();
    }

    public void f() {
        this.o0.a((byte) 1);
        this.p0.a(this.o0.h());
        a((byte) 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        this.o0.a((byte) 6);
        a((byte) 6);
        this.p0.c(this.o0.h());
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
            r4.x0 = r0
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
            r4.b(r1, r5)     // Catch: all -> 0x0026
            goto L_0x001a
        L_0x0017:
            r4.j()     // Catch: all -> 0x0026
        L_0x001a:
            r4.x0 = r3
            java.lang.Thread r5 = r4.y0
            if (r5 == 0) goto L_0x0025
            java.lang.Thread r5 = r4.y0
            java.util.concurrent.locks.LockSupport.unpark(r5)
        L_0x0025:
            return r0
        L_0x0026:
            r5 = move-exception
            r4.x0 = r3
            java.lang.Thread r0 = r4.y0
            if (r0 == 0) goto L_0x0032
            java.lang.Thread r0 = r4.y0
            java.util.concurrent.locks.LockSupport.unpark(r0)
        L_0x0032:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.j0.f.handleMessage(android.os.Message):boolean");
    }

    private Exception b(Exception exc) {
        String m = this.o0.m();
        if ((!this.o0.p() && !com.liulishuo.filedownloader.n0.f.a().f) || !(exc instanceof IOException) || !new File(m).exists()) {
            return exc;
        }
        long i = h.i(m);
        if (i > 4096) {
            return exc;
        }
        long j = 0;
        File file = new File(m);
        if (!file.exists()) {
            e.a(this, exc, "Exception with: free space isn't enough, and the target file not exist.", new Object[0]);
        } else {
            j = file.length();
        }
        if (Build.VERSION.SDK_INT >= 9) {
            return new FileDownloadOutOfSpaceException(i, 4096L, j, exc);
        }
        return new FileDownloadOutOfSpaceException(i, 4096L, j);
    }

    private void c(Exception exc) {
        Exception exc2;
        Exception b2 = b(exc);
        if (b2 instanceof SQLiteFullException) {
            a((SQLiteFullException) b2);
            exc2 = b2;
        } else {
            try {
                this.o0.a((byte) -1);
                this.o0.b(exc.toString());
                this.p0.a(this.o0.h(), b2, this.o0.j());
                exc2 = b2;
            } catch (SQLiteFullException 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v1 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:222)
                	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:349)
                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:312)
                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:79)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:267)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:260)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:369)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:304)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:270)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.util.ArrayList.forEach(ArrayList.java:1257)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                */
            /*
                this = this;
                java.lang.Exception r0 = r5.b(r6)
                boolean r1 = r0 instanceof android.database.sqlite.SQLiteFullException
                r2 = -1
                if (r1 == 0) goto L_0x0010
                r6 = r0
                android.database.sqlite.SQLiteFullException r6 = (android.database.sqlite.SQLiteFullException) r6
                r5.a(r6)
                goto L_0x0035
            L_0x0010:
                com.liulishuo.filedownloader.model.FileDownloadModel r1 = r5.o0     // Catch: SQLiteFullException -> 0x0030
                r1.a(r2)     // Catch: SQLiteFullException -> 0x0030
                com.liulishuo.filedownloader.model.FileDownloadModel r1 = r5.o0     // Catch: SQLiteFullException -> 0x0030
                java.lang.String r6 = r6.toString()     // Catch: SQLiteFullException -> 0x0030
                r1.b(r6)     // Catch: SQLiteFullException -> 0x0030
                com.liulishuo.filedownloader.i0.a r6 = r5.p0     // Catch: SQLiteFullException -> 0x0030
                com.liulishuo.filedownloader.model.FileDownloadModel r1 = r5.o0     // Catch: SQLiteFullException -> 0x0030
                int r1 = r1.h()     // Catch: SQLiteFullException -> 0x0030
                com.liulishuo.filedownloader.model.FileDownloadModel r3 = r5.o0     // Catch: SQLiteFullException -> 0x0030
                long r3 = r3.j()     // Catch: SQLiteFullException -> 0x0030
                r6.a(r1, r0, r3)     // Catch: SQLiteFullException -> 0x0030
                goto L_0x0035
            L_0x0030:
                r6 = move-exception
                r0 = r6
                r5.a(r0)
            L_0x0035:
                com.liulishuo.filedownloader.j0.f$a r6 = r5.q0
                r6.a(r0)
                r5.a(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.j0.f.c(java.lang.Exception):void");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(boolean z, long j, String str, String str2) throws IllegalArgumentException {
            String e = this.o0.e();
            if (e == null || e.equals(str)) {
                this.q0.a(z);
                this.o0.a((byte) 2);
                this.o0.c(j);
                this.o0.a(str);
                this.o0.c(str2);
                this.p0.a(this.o0.h(), j, str, str2);
                a((byte) 2);
                this.u0 = a(j, this.t0);
                this.C0.compareAndSet(false, true);
                return;
            }
            throw new IllegalArgumentException(h.a("callback onConnected must with precondition succeed, but the etag is changes(%s != %s)", str, e));
        }

        private void b(Exception exc, int i) {
            Exception b2 = b(exc);
            this.q0.a(b2);
            this.q0.a(this.r0 - i);
            this.o0.a((byte) 5);
            this.o0.b(b2.toString());
            this.p0.a(this.o0.h(), b2);
            a((byte) 5);
        }

        private void b(long j) {
            boolean z;
            if (!this.D0.compareAndSet(true, false)) {
                long j2 = j - this.z0;
                if (this.u0 == -1 || this.A0.get() < this.u0 || j2 < this.s0) {
                    z = false;
                    if (z && this.B0.compareAndSet(false, true)) {
                        if (e.f7971a) {
                            e.c(this, "inspectNeedCallbackToUser need callback to user", new Object[0]);
                        }
                        this.z0 = j;
                        this.A0.set(0L);
                        return;
                    }
                }
            }
            z = true;
            if (z) {
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(long j) {
            this.A0.addAndGet(j);
            this.o0.a(j);
            b(SystemClock.elapsedRealtime());
            if (this.v0 == null) {
                j();
            } else if (this.B0.get()) {
                a(this.v0.obtainMessage(3));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(Exception exc, int i) {
            this.A0.set(0L);
            Handler handler = this.v0;
            if (handler == null) {
                b(exc, i);
            } else {
                a(handler.obtainMessage(5, i, 0, exc));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(Exception exc) {
            c(exc);
        }

        private synchronized void a(Message message) {
            if (!this.w0.isAlive()) {
                if (e.f7971a) {
                    e.a(this, H0, Integer.valueOf(message.what));
                }
                return;
            }
            try {
                this.v0.sendMessage(message);
            } catch (IllegalStateException e) {
                if (this.w0.isAlive()) {
                    throw e;
                } else if (e.f7971a) {
                    e.a(this, H0, Integer.valueOf(message.what));
                }
            }
        }

        private static long a(long j, long j2) {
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

        private void a(SQLiteFullException sQLiteFullException) {
            int h = this.o0.h();
            if (e.f7971a) {
                e.a(this, "the data of the task[%d] is dirty, because the SQLite full exception[%s], so remove it from the database directly.", Integer.valueOf(h), sQLiteFullException.toString());
            }
            this.o0.b(sQLiteFullException.toString());
            this.o0.a((byte) -1);
            this.p0.remove(h);
            this.p0.b(h);
        }

        private void a(byte b2) {
            if (b2 != -2) {
                c.a().a(d.a(b2, this.o0, this.q0));
            } else if (e.f7971a) {
                e.a(this, "High concurrent cause, Already paused and we don't need to call-back to Task in here, %d", Integer.valueOf(this.o0.h()));
            }
        }
    }
