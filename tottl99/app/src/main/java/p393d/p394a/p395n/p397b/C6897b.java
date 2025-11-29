package p393d.p394a.p395n.p397b;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p398o.C6902c;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.n.b.b */
/* loaded from: classes2.dex */
final class C6897b extends AbstractC6888k {

    /* renamed from: b */
    private final Handler f25918b;

    /* renamed from: c */
    private final boolean f25919c;

    /* renamed from: d.a.n.b.b$a */
    /* loaded from: classes2.dex */
    private static final class C6898a extends AbstractC6888k.AbstractC6890b {

        /* renamed from: a */
        private final Handler f25920a;

        /* renamed from: b */
        private final boolean f25921b;

        /* renamed from: c */
        private volatile boolean f25922c;

        C6898a(Handler handler, boolean z) {
            this.f25920a = handler;
            this.f25921b = z;
        }

        @Override // p393d.p394a.AbstractC6888k.AbstractC6890b
        @SuppressLint({"NewApi"})
        /* renamed from: c */
        public AbstractC6901b mo24621c(Runnable runnable, long j, TimeUnit timeUnit) {
            Objects.requireNonNull(runnable, "run == null");
            Objects.requireNonNull(timeUnit, "unit == null");
            if (this.f25922c) {
                return C6902c.m29940a();
            }
            RunnableC6899b runnableC6899b = new RunnableC6899b(this.f25920a, C7034a.m30181r(runnable));
            Message obtain = Message.obtain(this.f25920a, runnableC6899b);
            obtain.obj = this;
            if (this.f25921b) {
                obtain.setAsynchronous(true);
            }
            this.f25920a.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            if (!this.f25922c) {
                return runnableC6899b;
            }
            this.f25920a.removeCallbacks(runnableC6899b);
            return C6902c.m29940a();
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            this.f25922c = true;
            this.f25920a.removeCallbacksAndMessages(this);
        }
    }

    /* renamed from: d.a.n.b.b$b */
    /* loaded from: classes2.dex */
    private static final class RunnableC6899b implements Runnable, AbstractC6901b {

        /* renamed from: a */
        private final Handler f25923a;

        /* renamed from: b */
        private final Runnable f25924b;

        /* renamed from: c */
        private volatile boolean f25925c;

        RunnableC6899b(Handler handler, Runnable runnable) {
            this.f25923a = handler;
            this.f25924b = runnable;
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            this.f25923a.removeCallbacks(this);
            this.f25925c = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f25924b.run();
            } catch (Throwable th) {
                C7034a.m30179p(th);
            }
        }
    }

    public C6897b(Handler handler, boolean z) {
        this.f25918b = handler;
        this.f25919c = z;
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: a */
    public AbstractC6888k.AbstractC6890b mo24614a() {
        return new C6898a(this.f25918b, this.f25919c);
    }

    @Override // p393d.p394a.AbstractC6888k
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public AbstractC6901b mo24616c(Runnable runnable, long j, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run == null");
        Objects.requireNonNull(timeUnit, "unit == null");
        RunnableC6899b runnableC6899b = new RunnableC6899b(this.f25918b, C7034a.m30181r(runnable));
        Message obtain = Message.obtain(this.f25918b, runnableC6899b);
        if (this.f25919c) {
            obtain.setAsynchronous(true);
        }
        this.f25918b.sendMessageDelayed(obtain, timeUnit.toMillis(j));
        return runnableC6899b;
    }
}
