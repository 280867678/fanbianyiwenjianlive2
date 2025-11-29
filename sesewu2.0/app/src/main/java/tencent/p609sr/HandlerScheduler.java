package tencent.p609sr;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5237j;
import tencent.p640tr.Disposable;
import tencent.p733wr.EmptyDisposable;

/* renamed from: tencent.sr.b */
/* loaded from: classes.dex */
public final class HandlerScheduler extends AbstractC5237j {

    /* renamed from: a */
    public final Handler f20407a;

    /* compiled from: HandlerScheduler.java */
    /* renamed from: tencent.sr.b$a */
    /* loaded from: classes.dex */
    public static final class C5381a extends AbstractC5237j.AbstractC5239b {

        /* renamed from: a */
        public final Handler f20408a;

        /* renamed from: b */
        public final boolean f20409b;

        /* renamed from: c */
        public volatile boolean f20410c;

        public C5381a(Handler handler, boolean z) {
            this.f20408a = handler;
            this.f20409b = z;
        }

        @Override // tencent.p578rr.AbstractC5237j.AbstractC5239b
        @SuppressLint({"NewApi"})
        /* renamed from: c */
        public Disposable mo3433c(Runnable runnable, long j, TimeUnit timeUnit) {
            EmptyDisposable cVar = EmptyDisposable.INSTANCE;
            Objects.requireNonNull(runnable, "run == null");
            Objects.requireNonNull(timeUnit, "unit == null");
            if (this.f20410c) {
                return cVar;
            }
            Handler handler = this.f20408a;
            RunnableC5382b bVar = new RunnableC5382b(handler, runnable);
            Message obtain = Message.obtain(handler, bVar);
            obtain.obj = this;
            if (this.f20409b) {
                obtain.setAsynchronous(true);
            }
            this.f20408a.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            if (!this.f20410c) {
                return bVar;
            }
            this.f20408a.removeCallbacks(bVar);
            return cVar;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            this.f20410c = true;
            this.f20408a.removeCallbacksAndMessages(this);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f20410c;
        }
    }

    /* compiled from: HandlerScheduler.java */
    /* renamed from: tencent.sr.b$b */
    /* loaded from: classes.dex */
    public static final class RunnableC5382b implements Runnable, Disposable {

        /* renamed from: a */
        public final Handler f20411a;

        /* renamed from: b */
        public final Runnable f20412b;

        /* renamed from: c */
        public volatile boolean f20413c;

        public RunnableC5382b(Handler handler, Runnable runnable) {
            this.f20411a = handler;
            this.f20412b = runnable;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            this.f20411a.removeCallbacks(this);
            this.f20413c = true;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f20413c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20412b.run();
            } catch (Throwable th) {
                RxJavaPlugins.m7678m(th);
            }
        }
    }

    public HandlerScheduler(Handler handler, boolean z) {
        this.f20407a = handler;
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: a */
    public AbstractC5237j.AbstractC5239b mo3435a() {
        return new C5381a(this.f20407a, false);
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: c */
    public Disposable mo3434c(Runnable runnable, long j, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run == null");
        Objects.requireNonNull(timeUnit, "unit == null");
        Handler handler = this.f20407a;
        RunnableC5382b bVar = new RunnableC5382b(handler, runnable);
        handler.postDelayed(bVar, timeUnit.toMillis(j));
        return bVar;
    }
}
