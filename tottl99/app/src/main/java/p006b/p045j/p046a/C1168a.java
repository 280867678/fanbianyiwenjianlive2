package p006b.p045j.p046a;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p006b.p020d.C0921g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.j.a.a */
/* loaded from: classes.dex */
public class C1168a {

    /* renamed from: a */
    public static final ThreadLocal<C1168a> f5856a = new ThreadLocal<>();

    /* renamed from: e */
    private AbstractC1171c f5860e;

    /* renamed from: b */
    private final C0921g<AbstractC1170b, Long> f5857b = new C0921g<>();

    /* renamed from: c */
    final ArrayList<AbstractC1170b> f5858c = new ArrayList<>();

    /* renamed from: d */
    private final C1169a f5859d = new C1169a();

    /* renamed from: f */
    long f5861f = 0;

    /* renamed from: g */
    private boolean f5862g = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.a$a */
    /* loaded from: classes.dex */
    public class C1169a {
        C1169a() {
        }

        /* renamed from: a */
        void mo6202a() {
            C1168a.this.f5861f = SystemClock.uptimeMillis();
            C1168a c1168a = C1168a.this;
            c1168a.mo6199c(c1168a.f5861f);
            if (C1168a.this.f5858c.size() > 0) {
                C1168a.this.mo6200e().mo6204a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1170b {
        /* renamed from: a */
        boolean mo6203a(long j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1171c {

        /* renamed from: a */
        final C1169a f5864a;

        AbstractC1171c(C1169a c1169a) {
            this.f5864a = c1169a;
        }

        /* renamed from: a */
        abstract void mo6204a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.j.a.a$d */
    /* loaded from: classes.dex */
    public static class C1172d extends AbstractC1171c {

        /* renamed from: d */
        long f5867d = -1;

        /* renamed from: b */
        private final Runnable f5865b = new RunnableC1173a();

        /* renamed from: c */
        private final Handler f5866c = new Handler(Looper.myLooper());

        /* renamed from: b.j.a.a$d$a */
        /* loaded from: classes.dex */
        class RunnableC1173a implements Runnable {
            RunnableC1173a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1172d.this.f5867d = SystemClock.uptimeMillis();
                C1172d.this.f5864a.mo6202a();
            }
        }

        C1172d(C1169a c1169a) {
            super(c1169a);
        }

        @Override // p006b.p045j.p046a.C1168a.AbstractC1171c
        /* renamed from: a */
        void mo6204a() {
            this.f5866c.postDelayed(this.f5865b, Math.max(10 - (SystemClock.uptimeMillis() - this.f5867d), 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.j.a.a$e */
    /* loaded from: classes.dex */
    public static class C1174e extends AbstractC1171c {

        /* renamed from: b */
        private final Choreographer f5869b = Choreographer.getInstance();

        /* renamed from: c */
        private final Choreographer.FrameCallback f5870c = new Choreographer$FrameCallbackC1175a();

        /* renamed from: b.j.a.a$e$a */
        /* loaded from: classes.dex */
        class Choreographer$FrameCallbackC1175a implements Choreographer.FrameCallback {
            Choreographer$FrameCallbackC1175a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                C1174e.this.f5864a.mo6202a();
            }
        }

        C1174e(C1169a c1169a) {
            super(c1169a);
        }

        @Override // p006b.p045j.p046a.C1168a.AbstractC1171c
        /* renamed from: a */
        void mo6204a() {
            this.f5869b.postFrameCallback(this.f5870c);
        }
    }

    C1168a() {
    }

    /* renamed from: b */
    private void m6539b() {
        if (this.f5862g) {
            for (int size = this.f5858c.size() - 1; size >= 0; size--) {
                if (this.f5858c.get(size) == null) {
                    this.f5858c.remove(size);
                }
            }
            this.f5862g = false;
        }
    }

    /* renamed from: d */
    public static C1168a m6540d() {
        ThreadLocal<C1168a> threadLocal = f5856a;
        if (threadLocal.get() == null) {
            threadLocal.set(new C1168a());
        }
        return threadLocal.get();
    }

    /* renamed from: f */
    private boolean m6541f(AbstractC1170b abstractC1170b, long j) {
        Long l = this.f5857b.get(abstractC1170b);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.f5857b.remove(abstractC1170b);
        return true;
    }

    /* renamed from: a */
    public void mo6198a(AbstractC1170b abstractC1170b, long j) {
        if (this.f5858c.size() == 0) {
            mo6200e().mo6204a();
        }
        if (!this.f5858c.contains(abstractC1170b)) {
            this.f5858c.add(abstractC1170b);
        }
        if (j > 0) {
            this.f5857b.put(abstractC1170b, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    /* renamed from: c */
    void mo6199c(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.f5858c.size(); i++) {
            AbstractC1170b abstractC1170b = this.f5858c.get(i);
            if (abstractC1170b != null && m6541f(abstractC1170b, uptimeMillis)) {
                abstractC1170b.mo6203a(j);
            }
        }
        m6539b();
    }

    /* renamed from: e */
    AbstractC1171c mo6200e() {
        if (this.f5860e == null) {
            this.f5860e = Build.VERSION.SDK_INT >= 16 ? new C1174e(this.f5859d) : new C1172d(this.f5859d);
        }
        return this.f5860e;
    }

    /* renamed from: g */
    public void mo6201g(AbstractC1170b abstractC1170b) {
        this.f5857b.remove(abstractC1170b);
        int indexOf = this.f5858c.indexOf(abstractC1170b);
        if (indexOf >= 0) {
            this.f5858c.set(indexOf, null);
            this.f5862g = true;
        }
    }
}
