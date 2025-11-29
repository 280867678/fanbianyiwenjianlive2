package p006b.p045j.p046a;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p006b.p020d.C0939g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.j.a.a */
/* loaded from: classes.dex */
public class C1186a {

    /* renamed from: a */
    public static final ThreadLocal<C1186a> f5862a = new ThreadLocal<>();

    /* renamed from: e */
    private AbstractC1189c f5866e;

    /* renamed from: b */
    private final C0939g<AbstractC1188b, Long> f5863b = new C0939g<>();

    /* renamed from: c */
    final ArrayList<AbstractC1188b> f5864c = new ArrayList<>();

    /* renamed from: d */
    private final C1187a f5865d = new C1187a();

    /* renamed from: f */
    long f5867f = 0;

    /* renamed from: g */
    private boolean f5868g = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.a$a */
    /* loaded from: classes.dex */
    public class C1187a {
        C1187a() {
        }

        /* renamed from: a */
        void m21336a() {
            C1186a.this.f5867f = SystemClock.uptimeMillis();
            C1186a c1186a = C1186a.this;
            c1186a.m21341c(c1186a.f5867f);
            if (C1186a.this.f5864c.size() > 0) {
                C1186a.this.m21339e().mo21335a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1188b {
        /* renamed from: a */
        boolean mo21334a(long j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.j.a.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1189c {

        /* renamed from: a */
        final C1187a f5870a;

        AbstractC1189c(C1187a c1187a) {
            this.f5870a = c1187a;
        }

        /* renamed from: a */
        abstract void mo21335a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.j.a.a$d */
    /* loaded from: classes.dex */
    public static class C1190d extends AbstractC1189c {

        /* renamed from: d */
        long f5873d = -1;

        /* renamed from: b */
        private final Runnable f5871b = new RunnableC1191a();

        /* renamed from: c */
        private final Handler f5872c = new Handler(Looper.myLooper());

        /* renamed from: b.j.a.a$d$a */
        /* loaded from: classes.dex */
        class RunnableC1191a implements Runnable {
            RunnableC1191a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1190d.this.f5873d = SystemClock.uptimeMillis();
                C1190d.this.f5870a.m21336a();
            }
        }

        C1190d(C1187a c1187a) {
            super(c1187a);
        }

        @Override // p006b.p045j.p046a.C1186a.AbstractC1189c
        /* renamed from: a */
        void mo21335a() {
            this.f5872c.postDelayed(this.f5871b, Math.max(10 - (SystemClock.uptimeMillis() - this.f5873d), 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.j.a.a$e */
    /* loaded from: classes.dex */
    public static class C1192e extends AbstractC1189c {

        /* renamed from: b */
        private final Choreographer f5875b = Choreographer.getInstance();

        /* renamed from: c */
        private final Choreographer.FrameCallback f5876c = new Choreographer$FrameCallbackC1193a();

        /* renamed from: b.j.a.a$e$a */
        /* loaded from: classes.dex */
        class Choreographer$FrameCallbackC1193a implements Choreographer.FrameCallback {
            Choreographer$FrameCallbackC1193a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                C1192e.this.f5870a.m21336a();
            }
        }

        C1192e(C1187a c1187a) {
            super(c1187a);
        }

        @Override // p006b.p045j.p046a.C1186a.AbstractC1189c
        /* renamed from: a */
        void mo21335a() {
            this.f5875b.postFrameCallback(this.f5876c);
        }
    }

    C1186a() {
    }

    /* renamed from: b */
    private void m21342b() {
        if (this.f5868g) {
            for (int size = this.f5864c.size() - 1; size >= 0; size--) {
                if (this.f5864c.get(size) == null) {
                    this.f5864c.remove(size);
                }
            }
            this.f5868g = false;
        }
    }

    /* renamed from: d */
    public static C1186a m21340d() {
        ThreadLocal<C1186a> threadLocal = f5862a;
        if (threadLocal.get() == null) {
            threadLocal.set(new C1186a());
        }
        return threadLocal.get();
    }

    /* renamed from: f */
    private boolean m21338f(AbstractC1188b abstractC1188b, long j) {
        Long l = this.f5863b.get(abstractC1188b);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.f5863b.remove(abstractC1188b);
        return true;
    }

    /* renamed from: a */
    public void m21343a(AbstractC1188b abstractC1188b, long j) {
        if (this.f5864c.size() == 0) {
            m21339e().mo21335a();
        }
        if (!this.f5864c.contains(abstractC1188b)) {
            this.f5864c.add(abstractC1188b);
        }
        if (j > 0) {
            this.f5863b.put(abstractC1188b, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    /* renamed from: c */
    void m21341c(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.f5864c.size(); i++) {
            AbstractC1188b abstractC1188b = this.f5864c.get(i);
            if (abstractC1188b != null && m21338f(abstractC1188b, uptimeMillis)) {
                abstractC1188b.mo21334a(j);
            }
        }
        m21342b();
    }

    /* renamed from: e */
    AbstractC1189c m21339e() {
        if (this.f5866e == null) {
            this.f5866e = Build.VERSION.SDK_INT >= 16 ? new C1192e(this.f5865d) : new C1190d(this.f5865d);
        }
        return this.f5866e;
    }

    /* renamed from: g */
    public void m21337g(AbstractC1188b abstractC1188b) {
        this.f5863b.remove(abstractC1188b);
        int indexOf = this.f5864c.indexOf(abstractC1188b);
        if (indexOf >= 0) {
            this.f5864c.set(indexOf, null);
            this.f5868g = true;
        }
    }
}
