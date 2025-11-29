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

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.provider.b */
/* loaded from: classes.dex */
public class SelfDestructiveThread {

    /* renamed from: e */
    private static final int f3625e = 1;

    /* renamed from: f */
    private static final int f3626f = 0;
    @GuardedBy("mLock")

    /* renamed from: b */
    private HandlerThread f3628b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private Handler f3629c;

    /* renamed from: h */
    private final int f3632h;

    /* renamed from: i */
    private final int f3633i;

    /* renamed from: j */
    private final String f3634j;

    /* renamed from: a */
    private final Object f3627a = new Object();

    /* renamed from: g */
    private Handler.Callback f3631g = new Handler.Callback() { // from class: androidx.core.provider.b.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    SelfDestructiveThread.this.m35445c();
                    return true;
                case 1:
                    SelfDestructiveThread.this.m35450a((Runnable) message.obj);
                    return true;
                default:
                    return true;
            }
        }
    };
    @GuardedBy("mLock")

    /* renamed from: d */
    private int f3630d = 0;

    /* compiled from: SelfDestructiveThread.java */
    /* renamed from: androidx.core.provider.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0443a<T> {
        /* renamed from: a */
        void mo35444a(T t);
    }

    public SelfDestructiveThread(String str, int i, int i2) {
        this.f3634j = str;
        this.f3633i = i;
        this.f3632h = i2;
    }

    @VisibleForTesting
    /* renamed from: a */
    public boolean m35451a() {
        boolean z;
        synchronized (this.f3627a) {
            z = this.f3628b != null;
        }
        return z;
    }

    @VisibleForTesting
    /* renamed from: b */
    public int m35447b() {
        int i;
        synchronized (this.f3627a) {
            i = this.f3630d;
        }
        return i;
    }

    /* renamed from: b */
    private void m35446b(Runnable runnable) {
        synchronized (this.f3627a) {
            if (this.f3628b == null) {
                this.f3628b = new HandlerThread(this.f3634j, this.f3633i);
                this.f3628b.start();
                this.f3629c = new Handler(this.f3628b.getLooper(), this.f3631g);
                this.f3630d++;
            }
            this.f3629c.removeMessages(0);
            this.f3629c.sendMessage(this.f3629c.obtainMessage(1, runnable));
        }
    }

    /* renamed from: a */
    public <T> void m35448a(final Callable<T> callable, final AbstractC0443a<T> aVar) {
        final Handler handler = new Handler();
        m35446b(new Runnable() { // from class: androidx.core.provider.b.2
            @Override // java.lang.Runnable
            public void run() {
                final Object obj;
                try {
                    obj = callable.call();
                } catch (Exception unused) {
                    obj = null;
                }
                handler.post(new Runnable() { // from class: androidx.core.provider.b.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        aVar.mo35444a(obj);
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public <T> T m35449a(final Callable<T> callable, int i) throws InterruptedException {
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition newCondition = reentrantLock.newCondition();
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        m35446b(new Runnable() { // from class: androidx.core.provider.b.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    atomicReference.set(callable.call());
                } catch (Exception unused) {
                }
                reentrantLock.lock();
                try {
                    atomicBoolean.set(false);
                    newCondition.signal();
                } finally {
                    reentrantLock.unlock();
                }
            }
        });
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

    /* renamed from: a */
    void m35450a(Runnable runnable) {
        runnable.run();
        synchronized (this.f3627a) {
            this.f3629c.removeMessages(0);
            this.f3629c.sendMessageDelayed(this.f3629c.obtainMessage(0), this.f3632h);
        }
    }

    /* renamed from: c */
    void m35445c() {
        synchronized (this.f3627a) {
            if (!this.f3629c.hasMessages(1)) {
                this.f3628b.quit();
                this.f3628b = null;
                this.f3629c = null;
            }
        }
    }
}
