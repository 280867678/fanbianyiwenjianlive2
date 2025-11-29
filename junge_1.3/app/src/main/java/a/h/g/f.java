package a.h.g;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class f {

    /* renamed from: b  reason: collision with root package name */
    public HandlerThread f847b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f848c;

    /* renamed from: a  reason: collision with root package name */
    public final Object f846a = new Object();

    /* renamed from: e  reason: collision with root package name */
    public Handler.Callback f850e = new a();

    /* renamed from: d  reason: collision with root package name */
    public int f849d = 0;

    /* loaded from: classes.dex */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                f fVar = f.this;
                synchronized (fVar.f846a) {
                    if (!fVar.f848c.hasMessages(1)) {
                        fVar.f847b.quit();
                        fVar.f847b = null;
                        fVar.f848c = null;
                    }
                }
                return true;
            } else if (i != 1) {
                return true;
            } else {
                f fVar2 = f.this;
                fVar2.getClass();
                ((Runnable) message.obj).run();
                synchronized (fVar2.f846a) {
                    fVar2.f848c.removeMessages(0);
                    Handler handler = fVar2.f848c;
                    handler.sendMessageDelayed(handler.obtainMessage(0), 10000);
                }
                return true;
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ AtomicReference f852b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Callable f853c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ ReentrantLock f854d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f855e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ Condition f856f;

        public b(f fVar, AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f852b = atomicReference;
            this.f853c = callable;
            this.f854d = reentrantLock;
            this.f855e = atomicBoolean;
            this.f856f = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f852b.set(this.f853c.call());
            } catch (Exception unused) {
            }
            this.f854d.lock();
            try {
                this.f855e.set(false);
                this.f856f.signal();
            } finally {
                this.f854d.unlock();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c<T> {
        void a(T t);
    }

    public f(String str, int i, int i2) {
    }

    public final void a(Runnable runnable) {
        synchronized (this.f846a) {
            if (this.f847b == null) {
                HandlerThread handlerThread = new HandlerThread("fonts", 10);
                this.f847b = handlerThread;
                handlerThread.start();
                this.f848c = new Handler(this.f847b.getLooper(), this.f850e);
                this.f849d++;
            }
            this.f848c.removeMessages(0);
            Handler handler = this.f848c;
            handler.sendMessage(handler.obtainMessage(1, runnable));
        }
    }

    public <T> T b(Callable<T> callable, int i) {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        a(new b(this, atomicReference, callable, reentrantLock, atomicBoolean, newCondition));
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
