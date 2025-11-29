package f.a.x.c;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import f.a.s;
import f.a.y.c;
import java.util.concurrent.TimeUnit;

/* compiled from: HandlerScheduler.java */
/* loaded from: classes2.dex */
public final class b extends s {

    /* renamed from: c  reason: collision with root package name */
    public final Handler f14573c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f14574d;

    /* compiled from: HandlerScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a extends s.c {

        /* renamed from: b  reason: collision with root package name */
        public final Handler f14575b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f14576c;

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f14577d;

        public a(Handler handler, boolean z) {
            this.f14575b = handler;
            this.f14576c = z;
        }

        @Override // f.a.s.c
        @SuppressLint({"NewApi"})
        public f.a.y.b a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            } else if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            } else if (this.f14577d) {
                return c.a();
            } else {
                RunnableC0182b bVar = new RunnableC0182b(this.f14575b, f.a.e0.a.a(runnable));
                Message obtain = Message.obtain(this.f14575b, bVar);
                obtain.obj = this;
                if (this.f14576c) {
                    obtain.setAsynchronous(true);
                }
                this.f14575b.sendMessageDelayed(obtain, timeUnit.toMillis(j));
                if (!this.f14577d) {
                    return bVar;
                }
                this.f14575b.removeCallbacks(bVar);
                return c.a();
            }
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14577d = true;
            this.f14575b.removeCallbacksAndMessages(this);
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14577d;
        }
    }

    /* compiled from: HandlerScheduler.java */
    /* renamed from: f.a.x.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class RunnableC0182b implements Runnable, f.a.y.b {

        /* renamed from: b  reason: collision with root package name */
        public final Handler f14578b;

        /* renamed from: c  reason: collision with root package name */
        public final Runnable f14579c;

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f14580d;

        public RunnableC0182b(Handler handler, Runnable runnable) {
            this.f14578b = handler;
            this.f14579c = runnable;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14578b.removeCallbacks(this);
            this.f14580d = true;
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14580d;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f14579c.run();
            } catch (Throwable th) {
                f.a.e0.a.b(th);
            }
        }
    }

    public b(Handler handler, boolean z) {
        this.f14573c = handler;
        this.f14574d = z;
    }

    @Override // f.a.s
    @SuppressLint({"NewApi"})
    public f.a.y.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        } else if (timeUnit != null) {
            RunnableC0182b bVar = new RunnableC0182b(this.f14573c, f.a.e0.a.a(runnable));
            Message obtain = Message.obtain(this.f14573c, bVar);
            if (this.f14574d) {
                obtain.setAsynchronous(true);
            }
            this.f14573c.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            return bVar;
        } else {
            throw new NullPointerException("unit == null");
        }
    }

    @Override // f.a.s
    public s.c a() {
        return new a(this.f14573c, this.f14574d);
    }
}
