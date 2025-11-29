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
    private static final int f5005e = 1;

    /* renamed from: f */
    private static final int f5006f = 0;
    @GuardedBy("mLock")

    /* renamed from: b */
    private HandlerThread f5008b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private Handler f5009c;

    /* renamed from: h */
    private final int f5012h;

    /* renamed from: i */
    private final int f5013i;

    /* renamed from: j */
    private final String f5014j;

    /* renamed from: a */
    private final Object f5007a = new Object();

    /* renamed from: g */
    private Handler.Callback f5011g = new Handler.Callback() { // from class: androidx.core.provider.b.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    SelfDestructiveThread.this.m39213c();
                    return true;
                case 1:
                    SelfDestructiveThread.this.m39218a((Runnable) message.obj);
                    return true;
                default:
                    return true;
            }
        }
    };
    @GuardedBy("mLock")

    /* renamed from: d */
    private int f5010d = 0;

    /* compiled from: SelfDestructiveThread.java */
    /* renamed from: androidx.core.provider.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0563a<T> {
        /* renamed from: a */
        void mo39212a(T t);
    }

    public SelfDestructiveThread(String str, int i, int i2) {
        this.f5014j = str;
        this.f5013i = i;
        this.f5012h = i2;
    }

    @VisibleForTesting
    /* renamed from: a */
    public boolean m39219a() {
        boolean z;
        synchronized (this.f5007a) {
            z = this.f5008b != null;
        }
        return z;
    }

    @VisibleForTesting
    /* renamed from: b */
    public int m39215b() {
        int i;
        synchronized (this.f5007a) {
            i = this.f5010d;
        }
        return i;
    }

    /* renamed from: b */
    private void m39214b(Runnable runnable) {
        synchronized (this.f5007a) {
            if (this.f5008b == null) {
                this.f5008b = new HandlerThread(this.f5014j, this.f5013i);
                this.f5008b.start();
                this.f5009c = new Handler(this.f5008b.getLooper(), this.f5011g);
                this.f5010d++;
            }
            this.f5009c.removeMessages(0);
            this.f5009c.sendMessage(this.f5009c.obtainMessage(1, runnable));
        }
    }

    /* renamed from: a */
    public <T> void m39216a(final Callable<T> callable, final AbstractC0563a<T> aVar) {
        final Handler handler = new Handler();
        m39214b(new Runnable() { // from class: androidx.core.provider.b.2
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
                        aVar.mo39212a(obj);
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public <T> T m39217a(final Callable<T> callable, int i) throws InterruptedException {
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition newCondition = reentrantLock.newCondition();
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        m39214b(new Runnable() { // from class: androidx.core.provider.b.3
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
    void m39218a(Runnable runnable) {
        runnable.run();
        synchronized (this.f5007a) {
            this.f5009c.removeMessages(0);
            this.f5009c.sendMessageDelayed(this.f5009c.obtainMessage(0), this.f5012h);
        }
    }

    /* renamed from: c */
    void m39213c() {
        synchronized (this.f5007a) {
            if (!this.f5009c.hasMessages(1)) {
                this.f5008b.quit();
                this.f5008b = null;
                this.f5009c = null;
            }
        }
    }
}
