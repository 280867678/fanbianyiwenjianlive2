package io1.reactivex.android.schedulers;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.disposables.Disposables;

/* renamed from: f.a.x.c.b */
/* loaded from: classes2.dex */
public final class HandlerScheduler extends AbstractC6211s {

    /* renamed from: c */
    public final Handler f20853c;

    /* renamed from: d */
    public final boolean f20854d;

    /* compiled from: HandlerScheduler.java */
    /* renamed from: f.a.x.c.b$a */
    /* loaded from: classes2.dex */
    public static final class C6219a extends AbstractC6211s.AbstractC6214c {

        /* renamed from: b */
        public final Handler f20855b;

        /* renamed from: c */
        public final boolean f20856c;

        /* renamed from: d */
        public volatile boolean f20857d;

        public C6219a(Handler handler, boolean z) {
            this.f20855b = handler;
            this.f20856c = z;
        }

        @Override // p481f.p482a.AbstractC6211s.AbstractC6214c
        @SuppressLint({"NewApi"})
        /* renamed from: a */
        public Disposable mo450a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            } else if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            } else if (this.f20857d) {
                return Disposables.m444a();
            } else {
                RunnableC6220b bVar = new RunnableC6220b(this.f20855b, RxJavaPlugins.m590a(runnable));
                Message obtain = Message.obtain(this.f20855b, bVar);
                obtain.obj = this;
                if (this.f20856c) {
                    obtain.setAsynchronous(true);
                }
                this.f20855b.sendMessageDelayed(obtain, timeUnit.toMillis(j));
                if (!this.f20857d) {
                    return bVar;
                }
                this.f20855b.removeCallbacks(bVar);
                return Disposables.m444a();
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20857d = true;
            this.f20855b.removeCallbacksAndMessages(this);
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20857d;
        }
    }

    /* compiled from: HandlerScheduler.java */
    /* renamed from: f.a.x.c.b$b */
    /* loaded from: classes2.dex */
    public static final class RunnableC6220b implements Runnable, Disposable {

        /* renamed from: b */
        public final Handler f20858b;

        /* renamed from: c */
        public final Runnable f20859c;

        /* renamed from: d */
        public volatile boolean f20860d;

        public RunnableC6220b(Handler handler, Runnable runnable) {
            this.f20858b = handler;
            this.f20859c = runnable;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20858b.removeCallbacks(this);
            this.f20860d = true;
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20860d;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20859c.run();
            } catch (Throwable th) {
                RxJavaPlugins.m586b(th);
            }
        }
    }

    public HandlerScheduler(Handler handler, boolean z) {
        this.f20853c = handler;
        this.f20854d = z;
    }

    @Override // p481f.p482a.AbstractC6211s
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public Disposable mo451a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        } else if (timeUnit != null) {
            RunnableC6220b bVar = new RunnableC6220b(this.f20853c, RxJavaPlugins.m590a(runnable));
            Message obtain = Message.obtain(this.f20853c, bVar);
            if (this.f20854d) {
                obtain.setAsynchronous(true);
            }
            this.f20853c.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            return bVar;
        } else {
            throw new NullPointerException("unit == null");
        }
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public AbstractC6211s.AbstractC6214c mo452a() {
        return new C6219a(this.f20853c, this.f20854d);
    }
}
