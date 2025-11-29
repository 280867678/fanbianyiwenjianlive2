package io.reactivex.p464a.p466b;

import android.os.Handler;
import android.os.Message;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.a.b.b */
/* loaded from: classes.dex */
final class C17733b extends AbstractC17743ah {

    /* renamed from: b */
    private final Handler f56371b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17733b(Handler handler) {
        this.f56371b = handler;
    }

    @Override // io.reactivex.AbstractC17743ah
    /* renamed from: a */
    public AbstractC17789b mo16609a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        } else if (timeUnit != null) {
            RunnableC17735b bVar = new RunnableC17735b(this.f56371b, C17793a.m17091a(runnable));
            this.f56371b.postDelayed(bVar, timeUnit.toMillis(j));
            return bVar;
        } else {
            throw new NullPointerException("unit == null");
        }
    }

    @Override // io.reactivex.AbstractC17743ah
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        return new C17734a(this.f56371b);
    }

    /* renamed from: io.reactivex.a.b.b$a */
    /* loaded from: classes.dex */
    private static final class C17734a extends AbstractC17743ah.AbstractC17746c {

        /* renamed from: a */
        private final Handler f56372a;

        /* renamed from: b */
        private volatile boolean f56373b;

        C17734a(Handler handler) {
            this.f56372a = handler;
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        /* renamed from: a */
        public AbstractC17789b mo16603a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            } else if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            } else if (this.f56373b) {
                return C17790c.m17122b();
            } else {
                RunnableC17735b bVar = new RunnableC17735b(this.f56372a, C17793a.m17091a(runnable));
                Message obtain = Message.obtain(this.f56372a, bVar);
                obtain.obj = this;
                this.f56372a.sendMessageDelayed(obtain, timeUnit.toMillis(j));
                if (!this.f56373b) {
                    return bVar;
                }
                this.f56372a.removeCallbacks(bVar);
                return C17790c.m17122b();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56373b = true;
            this.f56372a.removeCallbacksAndMessages(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56373b;
        }
    }

    /* renamed from: io.reactivex.a.b.b$b */
    /* loaded from: classes.dex */
    private static final class RunnableC17735b implements AbstractC17789b, Runnable {

        /* renamed from: a */
        private final Handler f56374a;

        /* renamed from: b */
        private final Runnable f56375b;

        /* renamed from: c */
        private volatile boolean f56376c;

        RunnableC17735b(Handler handler, Runnable runnable) {
            this.f56374a = handler;
            this.f56375b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f56375b.run();
            } catch (Throwable th) {
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56376c = true;
            this.f56374a.removeCallbacks(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56376c;
        }
    }
}
