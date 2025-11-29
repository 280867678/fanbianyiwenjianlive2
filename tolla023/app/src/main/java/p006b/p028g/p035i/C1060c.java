package p006b.p028g.p035i;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: b.g.i.c */
/* loaded from: classes.dex */
public class C1060c {

    /* renamed from: b */
    private HandlerThread f5558b;

    /* renamed from: c */
    private Handler f5559c;

    /* renamed from: f */
    private final int f5562f;

    /* renamed from: g */
    private final int f5563g;

    /* renamed from: h */
    private final String f5564h;

    /* renamed from: a */
    private final Object f5557a = new Object();

    /* renamed from: e */
    private Handler.Callback f5561e = new C1061a();

    /* renamed from: d */
    private int f5560d = 0;

    /* renamed from: b.g.i.c$a */
    /* loaded from: classes.dex */
    class C1061a implements Handler.Callback {
        C1061a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                C1060c.this.m22954a();
                return true;
            } else if (i != 1) {
                return true;
            } else {
                C1060c.this.m22953b((Runnable) message.obj);
                return true;
            }
        }
    }

    /* renamed from: b.g.i.c$b */
    /* loaded from: classes.dex */
    class RunnableC1062b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Callable f5566a;

        /* renamed from: b */
        final /* synthetic */ Handler f5567b;

        /* renamed from: c */
        final /* synthetic */ AbstractC1065d f5568c;

        /* renamed from: b.g.i.c$b$a */
        /* loaded from: classes.dex */
        class RunnableC1063a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Object f5570a;

            RunnableC1063a(Object obj) {
                this.f5570a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC1062b.this.f5568c.mo22949a(this.f5570a);
            }
        }

        RunnableC1062b(Callable callable, Handler handler, AbstractC1065d abstractC1065d) {
            this.f5566a = callable;
            this.f5567b = handler;
            this.f5568c = abstractC1065d;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f5566a.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f5567b.post(new RunnableC1063a(obj));
        }
    }

    /* renamed from: b.g.i.c$c */
    /* loaded from: classes.dex */
    class RunnableC1064c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AtomicReference f5572a;

        /* renamed from: b */
        final /* synthetic */ Callable f5573b;

        /* renamed from: c */
        final /* synthetic */ ReentrantLock f5574c;

        /* renamed from: d */
        final /* synthetic */ AtomicBoolean f5575d;

        /* renamed from: e */
        final /* synthetic */ Condition f5576e;

        RunnableC1064c(AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f5572a = atomicReference;
            this.f5573b = callable;
            this.f5574c = reentrantLock;
            this.f5575d = atomicBoolean;
            this.f5576e = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5572a.set(this.f5573b.call());
            } catch (Exception unused) {
            }
            this.f5574c.lock();
            try {
                this.f5575d.set(false);
                this.f5576e.signal();
            } finally {
                this.f5574c.unlock();
            }
        }
    }

    /* renamed from: b.g.i.c$d */
    /* loaded from: classes.dex */
    public interface AbstractC1065d<T> {
        /* renamed from: a */
        void mo22949a(T t);
    }

    public C1060c(String str, int i, int i2) {
        this.f5564h = str;
        this.f5563g = i;
        this.f5562f = i2;
    }

    /* renamed from: c */
    private void m22952c(Runnable runnable) {
        synchronized (this.f5557a) {
            if (this.f5558b == null) {
                HandlerThread handlerThread = new HandlerThread(this.f5564h, this.f5563g);
                this.f5558b = handlerThread;
                handlerThread.start();
                this.f5559c = new Handler(this.f5558b.getLooper(), this.f5561e);
                this.f5560d++;
            }
            this.f5559c.removeMessages(0);
            Handler handler = this.f5559c;
            handler.sendMessage(handler.obtainMessage(1, runnable));
        }
    }

    /* renamed from: a */
    void m22954a() {
        synchronized (this.f5557a) {
            if (this.f5559c.hasMessages(1)) {
                return;
            }
            this.f5558b.quit();
            this.f5558b = null;
            this.f5559c = null;
        }
    }

    /* renamed from: b */
    void m22953b(Runnable runnable) {
        runnable.run();
        synchronized (this.f5557a) {
            this.f5559c.removeMessages(0);
            Handler handler = this.f5559c;
            handler.sendMessageDelayed(handler.obtainMessage(0), this.f5562f);
        }
    }

    /* renamed from: d */
    public <T> void m22951d(Callable<T> callable, AbstractC1065d<T> abstractC1065d) {
        m22952c(new RunnableC1062b(callable, new Handler(), abstractC1065d));
    }

    /* renamed from: e */
    public <T> T m22950e(Callable<T> callable, int i) {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        m22952c(new RunnableC1064c(atomicReference, callable, reentrantLock, atomicBoolean, newCondition));
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                return (T) atomicReference.get();
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            do {
                try {
                    nanos = newCondition.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                }
                if (!atomicBoolean.get()) {
                    return (T) atomicReference.get();
                }
            } while (nanos > 0);
            throw new InterruptedException("timeout");
        } finally {
            reentrantLock.unlock();
        }
    }
}
