package p006b.p045j.p046a;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p006b.p020d.C0947g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.j.a.a */
/* loaded from: classes.dex */
public class C1194a {

    /* renamed from: a */
    public static final ThreadLocal<C1194a> f5847a = new ThreadLocal<>();

    /* renamed from: e */
    private AbstractC1197c f5851e;

    /* renamed from: b */
    private final C0947g<AbstractC1196b, Long> f5848b = new C0947g<>();

    /* renamed from: c */
    final ArrayList<AbstractC1196b> f5849c = new ArrayList<>();

    /* renamed from: d */
    private final C1195a f5850d = new C1195a();

    /* renamed from: f */
    long f5852f = 0;

    /* renamed from: g */
    private boolean f5853g = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.a$a */
    /* loaded from: classes.dex */
    public class C1195a {
        C1195a() {
        }

        /* renamed from: a */
        void m22381a() {
            C1194a.this.f5852f = SystemClock.uptimeMillis();
            C1194a c1194a = C1194a.this;
            c1194a.m22386c(c1194a.f5852f);
            if (C1194a.this.f5849c.size() > 0) {
                C1194a.this.m22384e().mo22380a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1196b {
        /* renamed from: a */
        boolean mo22379a(long j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1197c {

        /* renamed from: a */
        final C1195a f5855a;

        AbstractC1197c(C1195a c1195a) {
            this.f5855a = c1195a;
        }

        /* renamed from: a */
        abstract void mo22380a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.j.a.a$d */
    /* loaded from: classes.dex */
    public static class C1198d extends AbstractC1197c {

        /* renamed from: d */
        long f5858d = -1;

        /* renamed from: b */
        private final Runnable f5856b = new RunnableC1199a();

        /* renamed from: c */
        private final Handler f5857c = new Handler(Looper.myLooper());

        /* renamed from: b.j.a.a$d$a */
        /* loaded from: classes.dex */
        class RunnableC1199a implements Runnable {
            RunnableC1199a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1198d.this.f5858d = SystemClock.uptimeMillis();
                C1198d.this.f5855a.m22381a();
            }
        }

        C1198d(C1195a c1195a) {
            super(c1195a);
        }

        @Override // p006b.p045j.p046a.C1194a.AbstractC1197c
        /* renamed from: a */
        void mo22380a() {
            this.f5857c.postDelayed(this.f5856b, Math.max(10 - (SystemClock.uptimeMillis() - this.f5858d), 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.j.a.a$e */
    /* loaded from: classes.dex */
    public static class C1200e extends AbstractC1197c {

        /* renamed from: b */
        private final Choreographer f5860b = Choreographer.getInstance();

        /* renamed from: c */
        private final Choreographer.FrameCallback f5861c = new Choreographer$FrameCallbackC1201a();

        /* renamed from: b.j.a.a$e$a */
        /* loaded from: classes.dex */
        class Choreographer$FrameCallbackC1201a implements Choreographer.FrameCallback {
            Choreographer$FrameCallbackC1201a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                C1200e.this.f5855a.m22381a();
            }
        }

        C1200e(C1195a c1195a) {
            super(c1195a);
        }

        @Override // p006b.p045j.p046a.C1194a.AbstractC1197c
        /* renamed from: a */
        void mo22380a() {
            this.f5860b.postFrameCallback(this.f5861c);
        }
    }

    C1194a() {
    }

    /* renamed from: b */
    private void m22387b() {
        if (this.f5853g) {
            for (int size = this.f5849c.size() - 1; size >= 0; size--) {
                if (this.f5849c.get(size) == null) {
                    this.f5849c.remove(size);
                }
            }
            this.f5853g = false;
        }
    }

    /* renamed from: d */
    public static C1194a m22385d() {
        ThreadLocal<C1194a> threadLocal = f5847a;
        if (threadLocal.get() == null) {
            threadLocal.set(new C1194a());
        }
        return threadLocal.get();
    }

    /* renamed from: f */
    private boolean m22383f(AbstractC1196b abstractC1196b, long j) {
        Long l = this.f5848b.get(abstractC1196b);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.f5848b.remove(abstractC1196b);
        return true;
    }

    /* renamed from: a */
    public void m22388a(AbstractC1196b abstractC1196b, long j) {
        if (this.f5849c.size() == 0) {
            m22384e().mo22380a();
        }
        if (!this.f5849c.contains(abstractC1196b)) {
            this.f5849c.add(abstractC1196b);
        }
        if (j > 0) {
            this.f5848b.put(abstractC1196b, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    /* renamed from: c */
    void m22386c(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.f5849c.size(); i++) {
            AbstractC1196b abstractC1196b = this.f5849c.get(i);
            if (abstractC1196b != null && m22383f(abstractC1196b, uptimeMillis)) {
                abstractC1196b.mo22379a(j);
            }
        }
        m22387b();
    }

    /* renamed from: e */
    AbstractC1197c m22384e() {
        if (this.f5851e == null) {
            this.f5851e = Build.VERSION.SDK_INT >= 16 ? new C1200e(this.f5850d) : new C1198d(this.f5850d);
        }
        return this.f5851e;
    }

    /* renamed from: g */
    public void m22382g(AbstractC1196b abstractC1196b) {
        this.f5848b.remove(abstractC1196b);
        int indexOf = this.f5849c.indexOf(abstractC1196b);
        if (indexOf >= 0) {
            this.f5849c.set(indexOf, null);
            this.f5853g = true;
        }
    }
}
