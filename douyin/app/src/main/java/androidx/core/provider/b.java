package androidx.core.provider;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: SelfDestructiveThread.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class b {
    private static final int i = 1;
    private static final int j = 0;
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private HandlerThread f1043b;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private Handler f1044c;
    private final int f;
    private final int g;
    private final String h;

    /* renamed from: a  reason: collision with root package name */
    private final Object f1042a = new Object();
    private Handler.Callback e = new a();
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private int f1045d = 0;

    /* compiled from: SelfDestructiveThread.java */
    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                b.this.c();
                return true;
            } else if (i != 1) {
                return true;
            } else {
                b.this.a((Runnable) message.obj);
                return true;
            }
        }
    }

    /* compiled from: SelfDestructiveThread.java */
    /* renamed from: androidx.core.provider.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0027b implements Runnable {
        final /* synthetic */ Callable o0;
        final /* synthetic */ Handler p0;
        final /* synthetic */ d q0;

        /* compiled from: SelfDestructiveThread.java */
        /* renamed from: androidx.core.provider.b$b$a */
        /* loaded from: classes.dex */
        class a implements Runnable {
            final /* synthetic */ Object o0;

            a(Object obj) {
                this.o0 = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027b.this.q0.a(this.o0);
            }
        }

        RunnableC0027b(Callable callable, Handler handler, d dVar) {
            this.o0 = callable;
            this.p0 = handler;
            this.q0 = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.o0.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.p0.post(new a(obj));
        }
    }

    /* compiled from: SelfDestructiveThread.java */
    /* loaded from: classes.dex */
    class c implements Runnable {
        final /* synthetic */ AtomicReference o0;
        final /* synthetic */ Callable p0;
        final /* synthetic */ ReentrantLock q0;
        final /* synthetic */ AtomicBoolean r0;
        final /* synthetic */ Condition s0;

        c(AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.o0 = atomicReference;
            this.p0 = callable;
            this.q0 = reentrantLock;
            this.r0 = atomicBoolean;
            this.s0 = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.o0.set(this.p0.call());
            } catch (Exception unused) {
            }
            this.q0.lock();
            try {
                this.r0.set(false);
                this.s0.signal();
            } finally {
                this.q0.unlock();
            }
        }
    }

    /* compiled from: SelfDestructiveThread.java */
    /* loaded from: classes.dex */
    public interface d<T> {
        void a(T t);
    }

    public b(String str, int i2, int i3) {
        this.h = str;
        this.g = i2;
        this.f = i3;
    }

    @VisibleForTesting
    public int a() {
        int i2;
        synchronized (this.f1042a) {
            i2 = this.f1045d;
        }
        return i2;
    }

    @VisibleForTesting
    public boolean b() {
        boolean z;
        synchronized (this.f1042a) {
            z = this.f1043b != null;
        }
        return z;
    }

    void c() {
        synchronized (this.f1042a) {
            if (!this.f1044c.hasMessages(1)) {
                this.f1043b.quit();
                this.f1043b = null;
                this.f1044c = null;
            }
        }
    }

    private void b(Runnable runnable) {
        synchronized (this.f1042a) {
            if (this.f1043b == null) {
                this.f1043b = new HandlerThread(this.h, this.g);
                this.f1043b.start();
                this.f1044c = new Handler(this.f1043b.getLooper(), this.e);
                this.f1045d++;
            }
            this.f1044c.removeMessages(0);
            this.f1044c.sendMessage(this.f1044c.obtainMessage(1, runnable));
        }
    }

    public <T> void a(Callable<T> callable, d<T> dVar) {
        b(new RunnableC0027b(callable, new Handler(), dVar));
    }

    public <T> T a(Callable<T> callable, int i2) throws InterruptedException {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        b(new c(atomicReference, callable, reentrantLock, atomicBoolean, newCondition));
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                return (T) atomicReference.get();
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i2);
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

    void a(Runnable runnable) {
        runnable.run();
        synchronized (this.f1042a) {
            this.f1044c.removeMessages(0);
            this.f1044c.sendMessageDelayed(this.f1044c.obtainMessage(0), this.f);
        }
    }
}
