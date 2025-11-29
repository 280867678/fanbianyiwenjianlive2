package a.b.v.j;

import a.b.a.o0;
import a.b.a.t;
import a.b.a.w0;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: SelfDestructiveThread.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class f {

    /* renamed from: i  reason: collision with root package name */
    private static final int f475i = 1;

    /* renamed from: j  reason: collision with root package name */
    private static final int f476j = 0;
    @t("mLock")

    /* renamed from: b  reason: collision with root package name */
    private HandlerThread f478b;
    @t("mLock")

    /* renamed from: c  reason: collision with root package name */
    private Handler f479c;

    /* renamed from: f  reason: collision with root package name */
    private final int f482f;

    /* renamed from: g  reason: collision with root package name */
    private final int f483g;

    /* renamed from: h  reason: collision with root package name */
    private final String f484h;

    /* renamed from: a  reason: collision with root package name */
    private final Object f477a = new Object();

    /* renamed from: e  reason: collision with root package name */
    private Handler.Callback f481e = new a();
    @t("mLock")

    /* renamed from: d  reason: collision with root package name */
    private int f480d = 0;

    /* compiled from: SelfDestructiveThread.java */
    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 0) {
                f.this.c();
                return true;
            } else if (i2 != 1) {
                return true;
            } else {
                f.this.a((Runnable) message.obj);
                return true;
            }
        }
    }

    /* compiled from: SelfDestructiveThread.java */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Callable f486a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Handler f487b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f488c;

        /* compiled from: SelfDestructiveThread.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Object f490a;

            a(Object obj) {
                this.f490a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f488c.a(this.f490a);
            }
        }

        b(Callable callable, Handler handler, d dVar) {
            this.f486a = callable;
            this.f487b = handler;
            this.f488c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f486a.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f487b.post(new a(obj));
        }
    }

    /* compiled from: SelfDestructiveThread.java */
    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AtomicReference f492a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Callable f493b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ReentrantLock f494c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f495d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Condition f496e;

        c(AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f492a = atomicReference;
            this.f493b = callable;
            this.f494c = reentrantLock;
            this.f495d = atomicBoolean;
            this.f496e = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f492a.set(this.f493b.call());
            } catch (Exception unused) {
            }
            this.f494c.lock();
            try {
                this.f495d.set(false);
                this.f496e.signal();
            } finally {
                this.f494c.unlock();
            }
        }
    }

    /* compiled from: SelfDestructiveThread.java */
    /* loaded from: classes.dex */
    public interface d<T> {
        void a(T t);
    }

    public f(String str, int i2, int i3) {
        this.f484h = str;
        this.f483g = i2;
        this.f482f = i3;
    }

    @w0
    public int a() {
        int i2;
        synchronized (this.f477a) {
            i2 = this.f480d;
        }
        return i2;
    }

    @w0
    public boolean b() {
        boolean z;
        synchronized (this.f477a) {
            z = this.f478b != null;
        }
        return z;
    }

    void c() {
        synchronized (this.f477a) {
            if (!this.f479c.hasMessages(1)) {
                this.f478b.quit();
                this.f478b = null;
                this.f479c = null;
            }
        }
    }

    private void b(Runnable runnable) {
        synchronized (this.f477a) {
            if (this.f478b == null) {
                this.f478b = new HandlerThread(this.f484h, this.f483g);
                this.f478b.start();
                this.f479c = new Handler(this.f478b.getLooper(), this.f481e);
                this.f480d++;
            }
            this.f479c.removeMessages(0);
            this.f479c.sendMessage(this.f479c.obtainMessage(1, runnable));
        }
    }

    public <T> void a(Callable<T> callable, d<T> dVar) {
        b(new b(callable, new Handler(), dVar));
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
        synchronized (this.f477a) {
            this.f479c.removeMessages(0);
            this.f479c.sendMessageDelayed(this.f479c.obtainMessage(0), this.f482f);
        }
    }
}
