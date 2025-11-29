package p392d.p393a.p394n.p396b;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p397o.C6929c;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.n.b.b */
/* loaded from: classes2.dex */
final class C6924b extends AbstractC6915k {

    /* renamed from: b */
    private final Handler f28767b;

    /* renamed from: c */
    private final boolean f28768c;

    /* renamed from: d.a.n.b.b$a */
    /* loaded from: classes2.dex */
    private static final class C6925a extends AbstractC6915k.AbstractC6917b {

        /* renamed from: a */
        private final Handler f28769a;

        /* renamed from: b */
        private final boolean f28770b;

        /* renamed from: c */
        private volatile boolean f28771c;

        C6925a(Handler handler, boolean z) {
            this.f28769a = handler;
            this.f28770b = z;
        }

        @Override // p392d.p393a.AbstractC6915k.AbstractC6917b
        @SuppressLint({"NewApi"})
        /* renamed from: c */
        public AbstractC6928b mo2311c(Runnable runnable, long j, TimeUnit timeUnit) {
            Objects.requireNonNull(runnable, "run == null");
            Objects.requireNonNull(timeUnit, "unit == null");
            if (this.f28771c) {
                return C6929c.m2426a();
            }
            RunnableC6926b runnableC6926b = new RunnableC6926b(this.f28769a, C7061a.m2272r(runnable));
            Message obtain = Message.obtain(this.f28769a, runnableC6926b);
            obtain.obj = this;
            if (this.f28770b) {
                obtain.setAsynchronous(true);
            }
            this.f28769a.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            if (!this.f28771c) {
                return runnableC6926b;
            }
            this.f28769a.removeCallbacks(runnableC6926b);
            return C6929c.m2426a();
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            this.f28771c = true;
            this.f28769a.removeCallbacksAndMessages(this);
        }
    }

    /* renamed from: d.a.n.b.b$b */
    /* loaded from: classes2.dex */
    private static final class RunnableC6926b implements Runnable, AbstractC6928b {

        /* renamed from: a */
        private final Handler f28772a;

        /* renamed from: b */
        private final Runnable f28773b;

        /* renamed from: c */
        private volatile boolean f28774c;

        RunnableC6926b(Handler handler, Runnable runnable) {
            this.f28772a = handler;
            this.f28773b = runnable;
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            this.f28772a.removeCallbacks(this);
            this.f28774c = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f28773b.run();
            } catch (Throwable th) {
                C7061a.m2274p(th);
            }
        }
    }

    public C6924b(Handler handler, boolean z) {
        this.f28767b = handler;
        this.f28768c = z;
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: a */
    public AbstractC6915k.AbstractC6917b mo2317a() {
        return new C6925a(this.f28767b, this.f28768c);
    }

    @Override // p392d.p393a.AbstractC6915k
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public AbstractC6928b mo2315c(Runnable runnable, long j, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run == null");
        Objects.requireNonNull(timeUnit, "unit == null");
        RunnableC6926b runnableC6926b = new RunnableC6926b(this.f28767b, C7061a.m2272r(runnable));
        Message obtain = Message.obtain(this.f28767b, runnableC6926b);
        if (this.f28768c) {
            obtain.setAsynchronous(true);
        }
        this.f28767b.sendMessageDelayed(obtain, timeUnit.toMillis(j));
        return runnableC6926b;
    }
}
