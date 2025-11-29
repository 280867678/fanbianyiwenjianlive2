package android.support.p025v4.p031d;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.pili.pldroid.player.AVOptions;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: android.support.v4.d.c */
/* loaded from: classes.dex */
public class SelfDestructiveThread {

    /* renamed from: b */
    private HandlerThread f1982b;

    /* renamed from: c */
    private Handler f1983c;

    /* renamed from: f */
    private final int f1986f;

    /* renamed from: g */
    private final int f1987g;

    /* renamed from: h */
    private final String f1988h;

    /* renamed from: a */
    private final Object f1981a = new Object();

    /* renamed from: e */
    private Handler.Callback f1985e = new Handler.Callback() { // from class: android.support.v4.d.c.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    SelfDestructiveThread.this.m24355a();
                    return true;
                case 1:
                    SelfDestructiveThread.this.m24354a((Runnable) message.obj);
                    return true;
                default:
                    return true;
            }
        }
    };

    /* renamed from: d */
    private int f1984d = 0;

    /* compiled from: SelfDestructiveThread.java */
    /* renamed from: android.support.v4.d.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC0341a<T> {
        /* renamed from: a */
        void mo24350a(T t);
    }

    public SelfDestructiveThread(String str, int i, int i2) {
        this.f1988h = str;
        this.f1987g = i;
        this.f1986f = i2;
    }

    /* renamed from: b */
    private void m24351b(Runnable runnable) {
        synchronized (this.f1981a) {
            if (this.f1982b == null) {
                this.f1982b = new HandlerThread(this.f1988h, this.f1987g);
                this.f1982b.start();
                this.f1983c = new Handler(this.f1982b.getLooper(), this.f1985e);
                this.f1984d++;
            }
            this.f1983c.removeMessages(0);
            this.f1983c.sendMessage(this.f1983c.obtainMessage(1, runnable));
        }
    }

    /* renamed from: a */
    public <T> void m24352a(final Callable<T> callable, final AbstractC0341a<T> aVar) {
        final Handler handler = new Handler();
        m24351b(new Runnable() { // from class: android.support.v4.d.c.2
            @Override // java.lang.Runnable
            public void run() {
                final Object obj;
                try {
                    obj = callable.call();
                } catch (Exception unused) {
                    obj = null;
                }
                handler.post(new Runnable() { // from class: android.support.v4.d.c.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        aVar.mo24350a(obj);
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public <T> T m24353a(final Callable<T> callable, int i) throws InterruptedException {
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition newCondition = reentrantLock.newCondition();
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        m24351b(new Runnable() { // from class: android.support.v4.d.c.3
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
            throw new InterruptedException(AVOptions.KEY_PREPARE_TIMEOUT);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: a */
    void m24354a(Runnable runnable) {
        runnable.run();
        synchronized (this.f1981a) {
            this.f1983c.removeMessages(0);
            this.f1983c.sendMessageDelayed(this.f1983c.obtainMessage(0), this.f1986f);
        }
    }

    /* renamed from: a */
    void m24355a() {
        synchronized (this.f1981a) {
            if (!this.f1983c.hasMessages(1)) {
                this.f1982b.quit();
                this.f1982b = null;
                this.f1983c = null;
            }
        }
    }
}
