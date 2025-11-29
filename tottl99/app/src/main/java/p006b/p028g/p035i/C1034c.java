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
public class C1034c {

    /* renamed from: b */
    private HandlerThread f5567b;

    /* renamed from: c */
    private Handler f5568c;

    /* renamed from: f */
    private final int f5571f;

    /* renamed from: g */
    private final int f5572g;

    /* renamed from: h */
    private final String f5573h;

    /* renamed from: a */
    private final Object f5566a = new Object();

    /* renamed from: e */
    private Handler.Callback f5570e = new C1035a();

    /* renamed from: d */
    private int f5569d = 0;

    /* renamed from: b.g.i.c$a */
    /* loaded from: classes.dex */
    class C1035a implements Handler.Callback {
        C1035a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                C1034c.this.mo5862a();
                return true;
            } else if (i != 1) {
                return true;
            } else {
                C1034c.this.mo5863b((Runnable) message.obj);
                return true;
            }
        }
    }

    /* renamed from: b.g.i.c$b */
    /* loaded from: classes.dex */
    class RunnableC1036b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Callable f5575a;

        /* renamed from: b */
        final /* synthetic */ Handler f5576b;

        /* renamed from: c */
        final /* synthetic */ AbstractC1039d f5577c;

        /* renamed from: b.g.i.c$b$a */
        /* loaded from: classes.dex */
        class RunnableC1037a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Object f5579a;

            RunnableC1037a(Object obj) {
                this.f5579a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC1036b.this.f5577c.mo5850a(this.f5579a);
            }
        }

        RunnableC1036b(Callable callable, Handler handler, AbstractC1039d abstractC1039d) {
            this.f5575a = callable;
            this.f5576b = handler;
            this.f5577c = abstractC1039d;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f5575a.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f5576b.post(new RunnableC1037a(obj));
        }
    }

    /* renamed from: b.g.i.c$c */
    /* loaded from: classes.dex */
    class RunnableC1038c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AtomicReference f5581a;

        /* renamed from: b */
        final /* synthetic */ Callable f5582b;

        /* renamed from: c */
        final /* synthetic */ ReentrantLock f5583c;

        /* renamed from: d */
        final /* synthetic */ AtomicBoolean f5584d;

        /* renamed from: e */
        final /* synthetic */ Condition f5585e;

        RunnableC1038c(AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f5581a = atomicReference;
            this.f5582b = callable;
            this.f5583c = reentrantLock;
            this.f5584d = atomicBoolean;
            this.f5585e = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5581a.set(this.f5582b.call());
            } catch (Exception unused) {
            }
            this.f5583c.lock();
            try {
                this.f5584d.set(false);
                this.f5585e.signal();
            } finally {
                this.f5583c.unlock();
            }
        }
    }

    /* renamed from: b.g.i.c$d */
    /* loaded from: classes.dex */
    public interface AbstractC1039d<T> {
        /* renamed from: a */
        void mo5850a(T t);
    }

    public C1034c(String str, int i, int i2) {
        this.f5573h = str;
        this.f5572g = i;
        this.f5571f = i2;
    }

    /* renamed from: c */
    private void m5896c(Runnable runnable) {
        synchronized (this.f5566a) {
            if (this.f5567b == null) {
                HandlerThread handlerThread = new HandlerThread(this.f5573h, this.f5572g);
                this.f5567b = handlerThread;
                handlerThread.start();
                this.f5568c = new Handler(this.f5567b.getLooper(), this.f5570e);
                this.f5569d++;
            }
            this.f5568c.removeMessages(0);
            Handler handler = this.f5568c;
            handler.sendMessage(handler.obtainMessage(1, runnable));
        }
    }

    /* renamed from: a */
    void mo5862a() {
        synchronized (this.f5566a) {
            if (this.f5568c.hasMessages(1)) {
                return;
            }
            this.f5567b.quit();
            this.f5567b = null;
            this.f5568c = null;
        }
    }

    /* renamed from: b */
    void mo5863b(Runnable runnable) {
        runnable.run();
        synchronized (this.f5566a) {
            this.f5568c.removeMessages(0);
            Handler handler = this.f5568c;
            handler.sendMessageDelayed(handler.obtainMessage(0), this.f5571f);
        }
    }

    /* renamed from: d */
    public <T> void mo5864d(Callable<T> callable, AbstractC1039d<T> abstractC1039d) {
        m5896c(new RunnableC1036b(callable, new Handler(), abstractC1039d));
    }

    /* renamed from: e */
    public <T> T mo5865e(Callable<T> callable, int i) {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        m5896c(new RunnableC1038c(atomicReference, callable, reentrantLock, atomicBoolean, newCondition));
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
