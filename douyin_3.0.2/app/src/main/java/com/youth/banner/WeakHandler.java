package com.youth.banner;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.youth.banner.e */
/* loaded from: classes2.dex */
public class WeakHandler {
    @VisibleForTesting

    /* renamed from: a */
    final C5910a f31664a;

    /* renamed from: b */
    private final Handler.Callback f31665b;

    /* renamed from: c */
    private final HandlerC5911b f31666c;

    /* renamed from: d */
    private Lock f31667d;

    public WeakHandler() {
        this.f31667d = new ReentrantLock();
        this.f31664a = new C5910a(this.f31667d, null);
        this.f31665b = null;
        this.f31666c = new HandlerC5911b();
    }

    public WeakHandler(@Nullable Handler.Callback callback) {
        this.f31667d = new ReentrantLock();
        this.f31664a = new C5910a(this.f31667d, null);
        this.f31665b = callback;
        this.f31666c = new HandlerC5911b(new WeakReference(callback));
    }

    public WeakHandler(@NonNull Looper looper) {
        this.f31667d = new ReentrantLock();
        this.f31664a = new C5910a(this.f31667d, null);
        this.f31665b = null;
        this.f31666c = new HandlerC5911b(looper);
    }

    public WeakHandler(@NonNull Looper looper, @NonNull Handler.Callback callback) {
        this.f31667d = new ReentrantLock();
        this.f31664a = new C5910a(this.f31667d, null);
        this.f31665b = callback;
        this.f31666c = new HandlerC5911b(looper, new WeakReference(callback));
    }

    /* renamed from: a */
    public final boolean m4032a(@NonNull Runnable runnable) {
        return this.f31666c.post(m4019d(runnable));
    }

    /* renamed from: a */
    public final boolean m4031a(@NonNull Runnable runnable, long j) {
        return this.f31666c.postAtTime(m4019d(runnable), j);
    }

    /* renamed from: a */
    public final boolean m4029a(Runnable runnable, Object obj, long j) {
        return this.f31666c.postAtTime(m4019d(runnable), obj, j);
    }

    /* renamed from: b */
    public final boolean m4022b(Runnable runnable, long j) {
        return this.f31666c.postDelayed(m4019d(runnable), j);
    }

    /* renamed from: b */
    public final boolean m4023b(Runnable runnable) {
        return this.f31666c.postAtFrontOfQueue(m4019d(runnable));
    }

    /* renamed from: c */
    public final void m4020c(Runnable runnable) {
        RunnableC5912c a = this.f31664a.m4016a(runnable);
        if (a != null) {
            this.f31666c.removeCallbacks(a);
        }
    }

    /* renamed from: a */
    public final void m4030a(Runnable runnable, Object obj) {
        RunnableC5912c a = this.f31664a.m4016a(runnable);
        if (a != null) {
            this.f31666c.removeCallbacks(a, obj);
        }
    }

    /* renamed from: a */
    public final boolean m4035a(Message message) {
        return this.f31666c.sendMessage(message);
    }

    /* renamed from: a */
    public final boolean m4038a(int i) {
        return this.f31666c.sendEmptyMessage(i);
    }

    /* renamed from: a */
    public final boolean m4037a(int i, long j) {
        return this.f31666c.sendEmptyMessageDelayed(i, j);
    }

    /* renamed from: b */
    public final boolean m4027b(int i, long j) {
        return this.f31666c.sendEmptyMessageAtTime(i, j);
    }

    /* renamed from: a */
    public final boolean m4034a(Message message, long j) {
        return this.f31666c.sendMessageDelayed(message, j);
    }

    /* renamed from: b */
    public boolean m4024b(Message message, long j) {
        return this.f31666c.sendMessageAtTime(message, j);
    }

    /* renamed from: b */
    public final boolean m4025b(Message message) {
        return this.f31666c.sendMessageAtFrontOfQueue(message);
    }

    /* renamed from: b */
    public final void m4028b(int i) {
        this.f31666c.removeMessages(i);
    }

    /* renamed from: a */
    public final void m4036a(int i, Object obj) {
        this.f31666c.removeMessages(i, obj);
    }

    /* renamed from: a */
    public final void m4033a(Object obj) {
        this.f31666c.removeCallbacksAndMessages(obj);
    }

    /* renamed from: c */
    public final boolean m4021c(int i) {
        return this.f31666c.hasMessages(i);
    }

    /* renamed from: b */
    public final boolean m4026b(int i, Object obj) {
        return this.f31666c.hasMessages(i, obj);
    }

    /* renamed from: a */
    public final Looper m4039a() {
        return this.f31666c.getLooper();
    }

    /* renamed from: d */
    private RunnableC5912c m4019d(@NonNull Runnable runnable) {
        if (runnable != null) {
            C5910a aVar = new C5910a(this.f31667d, runnable);
            this.f31664a.m4017a(aVar);
            return aVar.f31671d;
        }
        throw new NullPointerException("Runnable can't be null");
    }

    /* compiled from: WeakHandler.java */
    /* renamed from: com.youth.banner.e$b */
    /* loaded from: classes2.dex */
    private static class HandlerC5911b extends Handler {

        /* renamed from: a */
        private final WeakReference<Handler.Callback> f31673a;

        HandlerC5911b() {
            this.f31673a = null;
        }

        HandlerC5911b(WeakReference<Handler.Callback> weakReference) {
            this.f31673a = weakReference;
        }

        HandlerC5911b(Looper looper) {
            super(looper);
            this.f31673a = null;
        }

        HandlerC5911b(Looper looper, WeakReference<Handler.Callback> weakReference) {
            super(looper);
            this.f31673a = weakReference;
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            Handler.Callback callback;
            WeakReference<Handler.Callback> weakReference = this.f31673a;
            if (weakReference != null && (callback = weakReference.get()) != null) {
                callback.handleMessage(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WeakHandler.java */
    /* renamed from: com.youth.banner.e$c */
    /* loaded from: classes2.dex */
    public static class RunnableC5912c implements Runnable {

        /* renamed from: a */
        private final WeakReference<Runnable> f31674a;

        /* renamed from: b */
        private final WeakReference<C5910a> f31675b;

        RunnableC5912c(WeakReference<Runnable> weakReference, WeakReference<C5910a> weakReference2) {
            this.f31674a = weakReference;
            this.f31675b = weakReference2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f31674a.get();
            C5910a aVar = this.f31675b.get();
            if (aVar != null) {
                aVar.m4018a();
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WeakHandler.java */
    /* renamed from: com.youth.banner.e$a */
    /* loaded from: classes2.dex */
    public static class C5910a {
        @Nullable

        /* renamed from: a */
        C5910a f31668a;
        @Nullable

        /* renamed from: b */
        C5910a f31669b;
        @NonNull

        /* renamed from: c */
        final Runnable f31670c;
        @NonNull

        /* renamed from: d */
        final RunnableC5912c f31671d;
        @NonNull

        /* renamed from: e */
        Lock f31672e;

        public C5910a(@NonNull Lock lock, @NonNull Runnable runnable) {
            this.f31670c = runnable;
            this.f31672e = lock;
            this.f31671d = new RunnableC5912c(new WeakReference(runnable), new WeakReference(this));
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: a */
        public RunnableC5912c m4018a() {
            this.f31672e.lock();
            try {
                if (this.f31669b != null) {
                    this.f31669b.f31668a = this.f31668a;
                }
                if (this.f31668a != null) {
                    this.f31668a.f31669b = this.f31669b;
                }
                this.f31669b = null;
                this.f31668a = null;
                this.f31672e.unlock();
                return this.f31671d;
            } catch (Throwable th) {
                this.f31672e.unlock();
                throw th;
            }
        }

        /* renamed from: a */
        public void m4017a(@NonNull C5910a aVar) {
            this.f31672e.lock();
            try {
                if (this.f31668a != null) {
                    this.f31668a.f31669b = aVar;
                }
                aVar.f31668a = this.f31668a;
                this.f31668a = aVar;
                aVar.f31669b = this;
            } finally {
                this.f31672e.unlock();
            }
        }

        @Nullable
        /* renamed from: a */
        public RunnableC5912c m4016a(Runnable runnable) {
            this.f31672e.lock();
            try {
                for (C5910a aVar = this.f31668a; aVar != null; aVar = aVar.f31668a) {
                    if (aVar.f31670c == runnable) {
                        return aVar.m4018a();
                    }
                }
                this.f31672e.unlock();
                return null;
            } finally {
                this.f31672e.unlock();
            }
        }
    }
}
