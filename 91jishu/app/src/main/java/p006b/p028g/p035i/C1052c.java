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
public class C1052c {

    /* renamed from: b */
    private HandlerThread f5573b;

    /* renamed from: c */
    private Handler f5574c;

    /* renamed from: f */
    private final int f5577f;

    /* renamed from: g */
    private final int f5578g;

    /* renamed from: h */
    private final String f5579h;

    /* renamed from: a */
    private final Object f5572a = new Object();

    /* renamed from: e */
    private Handler.Callback f5576e = new C1053a();

    /* renamed from: d */
    private int f5575d = 0;

    /* renamed from: b.g.i.c$a */
    /* loaded from: classes.dex */
    class C1053a implements Handler.Callback {
        C1053a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                C1052c.this.m21909a();
                return true;
            } else if (i != 1) {
                return true;
            } else {
                C1052c.this.m21908b((Runnable) message.obj);
                return true;
            }
        }
    }

    /* renamed from: b.g.i.c$b */
    /* loaded from: classes.dex */
    class RunnableC1054b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Callable f5581a;

        /* renamed from: b */
        final /* synthetic */ Handler f5582b;

        /* renamed from: c */
        final /* synthetic */ AbstractC1057d f5583c;

        /* renamed from: b.g.i.c$b$a */
        /* loaded from: classes.dex */
        class RunnableC1055a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Object f5585a;

            RunnableC1055a(Object obj) {
                this.f5585a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC1054b.this.f5583c.mo21904a(this.f5585a);
            }
        }

        RunnableC1054b(Callable callable, Handler handler, AbstractC1057d abstractC1057d) {
            this.f5581a = callable;
            this.f5582b = handler;
            this.f5583c = abstractC1057d;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f5581a.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f5582b.post(new RunnableC1055a(obj));
        }
    }

    /* renamed from: b.g.i.c$c */
    /* loaded from: classes.dex */
    class RunnableC1056c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AtomicReference f5587a;

        /* renamed from: b */
        final /* synthetic */ Callable f5588b;

        /* renamed from: c */
        final /* synthetic */ ReentrantLock f5589c;

        /* renamed from: d */
        final /* synthetic */ AtomicBoolean f5590d;

        /* renamed from: e */
        final /* synthetic */ Condition f5591e;

        RunnableC1056c(AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f5587a = atomicReference;
            this.f5588b = callable;
            this.f5589c = reentrantLock;
            this.f5590d = atomicBoolean;
            this.f5591e = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5587a.set(this.f5588b.call());
            } catch (Exception unused) {
            }
            this.f5589c.lock();
            try {
                this.f5590d.set(false);
                this.f5591e.signal();
            } finally {
                this.f5589c.unlock();
            }
        }
    }

    /* renamed from: b.g.i.c$d */
    /* loaded from: classes.dex */
    public interface AbstractC1057d<T> {
        /* renamed from: a */
        void mo21904a(T t);
    }

    public C1052c(String str, int i, int i2) {
        this.f5579h = str;
        this.f5578g = i;
        this.f5577f = i2;
    }

    /* renamed from: c */
    private void m21907c(Runnable runnable) {
        synchronized (this.f5572a) {
            if (this.f5573b == null) {
                HandlerThread handlerThread = new HandlerThread(this.f5579h, this.f5578g);
                this.f5573b = handlerThread;
                handlerThread.start();
                this.f5574c = new Handler(this.f5573b.getLooper(), this.f5576e);
                this.f5575d++;
            }
            this.f5574c.removeMessages(0);
            Handler handler = this.f5574c;
            handler.sendMessage(handler.obtainMessage(1, runnable));
        }
    }

    /* renamed from: a */
    void m21909a() {
        synchronized (this.f5572a) {
            if (this.f5574c.hasMessages(1)) {
                return;
            }
            this.f5573b.quit();
            this.f5573b = null;
            this.f5574c = null;
        }
    }

    /* renamed from: b */
    void m21908b(Runnable runnable) {
        runnable.run();
        synchronized (this.f5572a) {
            this.f5574c.removeMessages(0);
            Handler handler = this.f5574c;
            handler.sendMessageDelayed(handler.obtainMessage(0), this.f5577f);
        }
    }

    /* renamed from: d */
    public <T> void m21906d(Callable<T> callable, AbstractC1057d<T> abstractC1057d) {
        m21907c(new RunnableC1054b(callable, new Handler(), abstractC1057d));
    }

    /* renamed from: e */
    public <T> T m21905e(Callable<T> callable, int i) {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        m21907c(new RunnableC1056c(atomicReference, callable, reentrantLock, atomicBoolean, newCondition));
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
