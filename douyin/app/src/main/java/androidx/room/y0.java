package androidx.room;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.room.c2.f;
import b.k.a.c;
import b.k.a.d;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: AutoCloser.java */
/* loaded from: classes.dex */
final class y0 {
    final long e;
    @NonNull
    final Executor f;
    @Nullable
    @GuardedBy("mLock")
    c i;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private d f1933a = null;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Handler f1934b = new Handler(Looper.getMainLooper());
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    Runnable f1935c = null;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final Object f1936d = new Object();
    @GuardedBy("mLock")
    int g = 0;
    @GuardedBy("mLock")
    long h = SystemClock.uptimeMillis();
    private boolean j = false;
    private final Runnable k = new a();
    @NonNull
    final Runnable l = new b();

    /* compiled from: AutoCloser.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y0 y0Var = y0.this;
            y0Var.f.execute(y0Var.l);
        }
    }

    /* compiled from: AutoCloser.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (y0.this.f1936d) {
                if (SystemClock.uptimeMillis() - y0.this.h >= y0.this.e) {
                    if (y0.this.g == 0) {
                        if (y0.this.f1935c != null) {
                            y0.this.f1935c.run();
                            if (y0.this.i != null && y0.this.i.isOpen()) {
                                try {
                                    y0.this.i.close();
                                } catch (IOException e) {
                                    f.a((Exception) e);
                                }
                                y0.this.i = null;
                            }
                            return;
                        }
                        throw new IllegalStateException("mOnAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0(long j, @NonNull TimeUnit timeUnit, @NonNull Executor executor) {
        this.e = timeUnit.toMillis(j);
        this.f = executor;
    }

    public void a(@NonNull d dVar) {
        if (this.f1933a != null) {
            Log.e("ROOM", "AutoCloser initialized multiple times. Please file a bug against room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
        } else {
            this.f1933a = dVar;
        }
    }

    public void b() {
        synchronized (this.f1936d) {
            if (this.g > 0) {
                this.g--;
                if (this.g == 0) {
                    if (this.i != null) {
                        this.f1934b.postDelayed(this.k, this.e);
                    } else {
                        return;
                    }
                }
                return;
            }
            throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
        }
    }

    @Nullable
    public c c() {
        c cVar;
        synchronized (this.f1936d) {
            cVar = this.i;
        }
        return cVar;
    }

    @VisibleForTesting
    public int d() {
        int i;
        synchronized (this.f1936d) {
            i = this.g;
        }
        return i;
    }

    @NonNull
    public c e() {
        synchronized (this.f1936d) {
            this.f1934b.removeCallbacks(this.k);
            this.g++;
            if (this.j) {
                throw new IllegalStateException("Attempting to open already closed database.");
            } else if (this.i != null && this.i.isOpen()) {
                return this.i;
            } else if (this.f1933a != null) {
                this.i = this.f1933a.A();
                return this.i;
            } else {
                throw new IllegalStateException("AutoCloser has not been initialized. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
            }
        }
    }

    public boolean f() {
        return !this.j;
    }

    @Nullable
    public <V> V a(@NonNull b.a.a.d.a<c, V> aVar) {
        try {
            return aVar.a(e());
        } finally {
            b();
        }
    }

    public void a() throws IOException {
        synchronized (this.f1936d) {
            this.j = true;
            if (this.i != null) {
                this.i.close();
            }
            this.i = null;
        }
    }

    public void a(Runnable runnable) {
        this.f1935c = runnable;
    }
}
