package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsReaderView;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class Loader implements LoaderErrorThrower {

    /* renamed from: a */
    public static final LoadErrorAction f19229a = m25934a(false, -9223372036854775807L);

    /* renamed from: b */
    public static final LoadErrorAction f19230b = m25934a(true, -9223372036854775807L);

    /* renamed from: c */
    public static final LoadErrorAction f19231c = new LoadErrorAction(2, -9223372036854775807L);

    /* renamed from: d */
    public static final LoadErrorAction f19232d = new LoadErrorAction(3, -9223372036854775807L);

    /* renamed from: e */
    public final ExecutorService f19233e;
    @Nullable

    /* renamed from: f */
    public LoadTask<? extends Loadable> f19234f;
    @Nullable

    /* renamed from: g */
    public IOException f19235g;

    /* loaded from: classes.dex */
    public interface Callback<T extends Loadable> {
        /* renamed from: a */
        LoadErrorAction mo25428a(T t, long j, long j2, IOException iOException, int i);

        /* renamed from: a */
        void mo25429a(T t, long j, long j2);

        /* renamed from: a */
        void mo25427a(T t, long j, long j2, boolean z);
    }

    /* loaded from: classes.dex */
    public static final class LoadErrorAction {

        /* renamed from: a */
        public final int f19236a;

        /* renamed from: b */
        public final long f19237b;

        public LoadErrorAction(int i, long j) {
            this.f19236a = i;
            this.f19237b = j;
        }

        /* renamed from: a */
        public boolean m25927a() {
            int i = this.f19236a;
            return i == 0 || i == 1;
        }
    }

    /* loaded from: classes.dex */
    public interface Loadable {
        /* renamed from: a */
        void mo25426a() throws IOException;

        /* renamed from: b */
        void mo25425b();
    }

    /* loaded from: classes.dex */
    public interface ReleaseCallback {
        /* renamed from: h */
        void mo25918h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ReleaseTask implements Runnable {

        /* renamed from: a */
        public final ReleaseCallback f19247a;

        public ReleaseTask(ReleaseCallback releaseCallback) {
            this.f19247a = releaseCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19247a.mo25918h();
        }
    }

    /* loaded from: classes.dex */
    public static final class UnexpectedLoaderException extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public UnexpectedLoaderException(java.lang.Throwable r5) {
            /*
                r4 = this;
                java.lang.Class r0 = r5.getClass()
                java.lang.String r0 = r0.getSimpleName()
                java.lang.String r1 = r5.getMessage()
                java.lang.String r2 = java.lang.String.valueOf(r0)
                int r2 = r2.length()
                int r2 = r2 + 13
                java.lang.String r3 = java.lang.String.valueOf(r1)
                int r3 = r3.length()
                int r2 = r2 + r3
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>(r2)
                java.lang.String r2 = "Unexpected "
                r3.append(r2)
                r3.append(r0)
                java.lang.String r0 = ": "
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = r3.toString()
                r4.<init>(r0, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.Loader.UnexpectedLoaderException.<init>(java.lang.Throwable):void");
        }
    }

    public Loader(String str) {
        String valueOf = String.valueOf(str);
        this.f19233e = Util.m25268f(valueOf.length() != 0 ? "ExoPlayer:Loader:".concat(valueOf) : new String("ExoPlayer:Loader:"));
    }

    /* renamed from: c */
    public void m25931c() {
        this.f19235g = null;
    }

    /* renamed from: d */
    public boolean m25930d() {
        return this.f19235g != null;
    }

    /* renamed from: e */
    public boolean m25929e() {
        return this.f19234f != null;
    }

    /* renamed from: f */
    public void m25928f() {
        m25938a((ReleaseCallback) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public final class LoadTask<T extends Loadable> extends Handler implements Runnable {

        /* renamed from: a */
        public final int f19238a;

        /* renamed from: b */
        public final T f19239b;

        /* renamed from: c */
        public final long f19240c;
        @Nullable

        /* renamed from: d */
        public Callback<T> f19241d;
        @Nullable

        /* renamed from: e */
        public IOException f19242e;

        /* renamed from: f */
        public int f19243f;
        @Nullable

        /* renamed from: g */
        public Thread f19244g;

        /* renamed from: h */
        public boolean f19245h;

        /* renamed from: i */
        public volatile boolean f19246i;

        public LoadTask(Looper looper, T t, Callback<T> callback, int i, long j) {
            super(looper);
            this.f19239b = t;
            this.f19241d = callback;
            this.f19238a = i;
            this.f19240c = j;
        }

        /* renamed from: a */
        public void m25923a(int i) throws IOException {
            IOException iOException = this.f19242e;
            if (iOException != null && this.f19243f > i) {
                throw iOException;
            }
        }

        /* renamed from: b */
        public final void m25920b() {
            Loader.this.f19234f = null;
        }

        /* renamed from: c */
        public final long m25919c() {
            return Math.min((this.f19243f - 1) * 1000, (int) TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j;
            if (!this.f19246i) {
                int i = message.what;
                if (i == 0) {
                    m25924a();
                } else if (i != 3) {
                    m25920b();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j2 = elapsedRealtime - this.f19240c;
                    Callback<T> callback = this.f19241d;
                    Assertions.m25717a(callback);
                    Callback<T> callback2 = callback;
                    if (this.f19245h) {
                        callback2.mo25427a(this.f19239b, elapsedRealtime, j2, false);
                        return;
                    }
                    int i2 = message.what;
                    if (i2 == 1) {
                        try {
                            callback2.mo25429a(this.f19239b, elapsedRealtime, j2);
                        } catch (RuntimeException e) {
                            Log.m25599a("LoadTask", "Unexpected exception handling load completed", e);
                            Loader.this.f19235g = new UnexpectedLoaderException(e);
                        }
                    } else if (i2 == 2) {
                        this.f19242e = (IOException) message.obj;
                        this.f19243f++;
                        LoadErrorAction a = callback2.mo25428a(this.f19239b, elapsedRealtime, j2, this.f19242e, this.f19243f);
                        if (a.f19236a == 3) {
                            Loader.this.f19235g = this.f19242e;
                        } else if (a.f19236a != 2) {
                            if (a.f19236a == 1) {
                                this.f19243f = 1;
                            }
                            if (a.f19237b != -9223372036854775807L) {
                                j = a.f19237b;
                            } else {
                                j = m25919c();
                            }
                            m25922a(j);
                        }
                    }
                } else {
                    throw ((Error) message.obj);
                }
            }
        }

        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = !this.f19245h;
                    this.f19244g = Thread.currentThread();
                }
                if (z) {
                    String valueOf = String.valueOf(this.f19239b.getClass().getSimpleName());
                    TraceUtil.m25372a(valueOf.length() != 0 ? "load:".concat(valueOf) : new String("load:"));
                    try {
                        this.f19239b.mo25426a();
                        TraceUtil.m25373a();
                    } catch (Throwable th) {
                        TraceUtil.m25373a();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f19244g = null;
                    Thread.interrupted();
                }
                if (!this.f19246i) {
                    sendEmptyMessage(1);
                }
            } catch (IOException e) {
                if (!this.f19246i) {
                    obtainMessage(2, e).sendToTarget();
                }
            } catch (OutOfMemoryError e2) {
                if (!this.f19246i) {
                    Log.m25599a("LoadTask", "OutOfMemory error loading stream", e2);
                    obtainMessage(2, new UnexpectedLoaderException(e2)).sendToTarget();
                }
            } catch (Error e3) {
                if (!this.f19246i) {
                    Log.m25599a("LoadTask", "Unexpected error loading stream", e3);
                    obtainMessage(3, e3).sendToTarget();
                }
                throw e3;
            } catch (Exception e4) {
                if (!this.f19246i) {
                    Log.m25599a("LoadTask", "Unexpected exception loading stream", e4);
                    obtainMessage(2, new UnexpectedLoaderException(e4)).sendToTarget();
                }
            }
        }

        /* renamed from: a */
        public void m25922a(long j) {
            Assertions.m25710b(Loader.this.f19234f == null);
            Loader.this.f19234f = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                m25924a();
            }
        }

        /* renamed from: a */
        public void m25921a(boolean z) {
            this.f19246i = z;
            this.f19242e = null;
            if (hasMessages(0)) {
                this.f19245h = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f19245h = true;
                    this.f19239b.mo25425b();
                    Thread thread = this.f19244g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                m25920b();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Callback<T> callback = this.f19241d;
                Assertions.m25717a(callback);
                callback.mo25427a(this.f19239b, elapsedRealtime, elapsedRealtime - this.f19240c, true);
                this.f19241d = null;
            }
        }

        /* renamed from: a */
        public final void m25924a() {
            this.f19242e = null;
            ExecutorService executorService = Loader.this.f19233e;
            LoadTask loadTask = Loader.this.f19234f;
            Assertions.m25717a(loadTask);
            executorService.execute(loadTask);
        }
    }

    /* renamed from: b */
    public void m25933b() {
        LoadTask<? extends Loadable> loadTask = this.f19234f;
        Assertions.m25712b(loadTask);
        loadTask.m25921a(false);
    }

    /* renamed from: a */
    public static LoadErrorAction m25934a(boolean z, long j) {
        return new LoadErrorAction(z ? 1 : 0, j);
    }

    /* renamed from: a */
    public <T extends Loadable> long m25939a(T t, Callback<T> callback, int i) {
        Looper myLooper = Looper.myLooper();
        Assertions.m25712b(myLooper);
        this.f19235g = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new LoadTask(myLooper, t, callback, i, elapsedRealtime).m25922a(0L);
        return elapsedRealtime;
    }

    /* renamed from: a */
    public void m25938a(@Nullable ReleaseCallback releaseCallback) {
        LoadTask<? extends Loadable> loadTask = this.f19234f;
        if (loadTask != null) {
            loadTask.m25921a(true);
        }
        if (releaseCallback != null) {
            this.f19233e.execute(new ReleaseTask(releaseCallback));
        }
        this.f19233e.shutdown();
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    /* renamed from: a */
    public void mo25917a() throws IOException {
        m25940a(Integer.MIN_VALUE);
    }

    /* renamed from: a */
    public void m25940a(int i) throws IOException {
        IOException iOException = this.f19235g;
        if (iOException == null) {
            LoadTask<? extends Loadable> loadTask = this.f19234f;
            if (loadTask != null) {
                if (i == Integer.MIN_VALUE) {
                    i = loadTask.f19238a;
                }
                loadTask.m25923a(i);
                return;
            }
            return;
        }
        throw iOException;
    }
}
