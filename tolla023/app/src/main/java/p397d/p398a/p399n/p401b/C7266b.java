package p397d.p398a.p399n.p401b;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p402o.C7271c;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.n.b.b */
/* loaded from: classes2.dex */
final class C7266b extends AbstractC7257k {

    /* renamed from: b */
    private final Handler f29525b;

    /* renamed from: c */
    private final boolean f29526c;

    /* renamed from: d.a.n.b.b$a */
    /* loaded from: classes2.dex */
    private static final class C7267a extends AbstractC7257k.AbstractC7259b {

        /* renamed from: a */
        private final Handler f29527a;

        /* renamed from: b */
        private final boolean f29528b;

        /* renamed from: c */
        private volatile boolean f29529c;

        C7267a(Handler handler, boolean z) {
            this.f29527a = handler;
            this.f29528b = z;
        }

        @Override // p397d.p398a.AbstractC7257k.AbstractC7259b
        @SuppressLint({"NewApi"})
        /* renamed from: c */
        public AbstractC7270b mo2440c(Runnable runnable, long j, TimeUnit timeUnit) {
            Objects.requireNonNull(runnable, "run == null");
            Objects.requireNonNull(timeUnit, "unit == null");
            if (this.f29529c) {
                return C7271c.m2555a();
            }
            RunnableC7268b runnableC7268b = new RunnableC7268b(this.f29527a, C7403a.m2401r(runnable));
            Message obtain = Message.obtain(this.f29527a, runnableC7268b);
            obtain.obj = this;
            if (this.f29528b) {
                obtain.setAsynchronous(true);
            }
            this.f29527a.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            if (!this.f29529c) {
                return runnableC7268b;
            }
            this.f29527a.removeCallbacks(runnableC7268b);
            return C7271c.m2555a();
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            this.f29529c = true;
            this.f29527a.removeCallbacksAndMessages(this);
        }
    }

    /* renamed from: d.a.n.b.b$b */
    /* loaded from: classes2.dex */
    private static final class RunnableC7268b implements Runnable, AbstractC7270b {

        /* renamed from: a */
        private final Handler f29530a;

        /* renamed from: b */
        private final Runnable f29531b;

        /* renamed from: c */
        private volatile boolean f29532c;

        RunnableC7268b(Handler handler, Runnable runnable) {
            this.f29530a = handler;
            this.f29531b = runnable;
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            this.f29530a.removeCallbacks(this);
            this.f29532c = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f29531b.run();
            } catch (Throwable th) {
                C7403a.m2403p(th);
            }
        }
    }

    public C7266b(Handler handler, boolean z) {
        this.f29525b = handler;
        this.f29526c = z;
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: a */
    public AbstractC7257k.AbstractC7259b mo2446a() {
        return new C7267a(this.f29525b, this.f29526c);
    }

    @Override // p397d.p398a.AbstractC7257k
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public AbstractC7270b mo2444c(Runnable runnable, long j, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run == null");
        Objects.requireNonNull(timeUnit, "unit == null");
        RunnableC7268b runnableC7268b = new RunnableC7268b(this.f29525b, C7403a.m2401r(runnable));
        Message obtain = Message.obtain(this.f29525b, runnableC7268b);
        if (this.f29526c) {
            obtain.setAsynchronous(true);
        }
        this.f29525b.sendMessageDelayed(obtain, timeUnit.toMillis(j));
        return runnableC7268b;
    }
}
