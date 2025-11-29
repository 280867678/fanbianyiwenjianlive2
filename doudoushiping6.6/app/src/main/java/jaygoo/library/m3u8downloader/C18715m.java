package jaygoo.library.m3u8downloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0225au;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: jaygoo.library.m3u8downloader.m */
/* loaded from: classes.dex */
public class C18715m {
    @AbstractC0225au

    /* renamed from: a */
    final C18716a f59521a;

    /* renamed from: b */
    private final Handler.Callback f59522b;

    /* renamed from: c */
    private final HandlerC18717b f59523c;

    /* renamed from: d */
    private Lock f59524d;

    public C18715m() {
        this.f59524d = new ReentrantLock();
        this.f59521a = new C18716a(this.f59524d, null);
        this.f59522b = null;
        this.f59523c = new HandlerC18717b();
    }

    public C18715m(@AbstractC0209ag Handler.Callback callback) {
        this.f59524d = new ReentrantLock();
        this.f59521a = new C18716a(this.f59524d, null);
        this.f59522b = callback;
        this.f59523c = new HandlerC18717b(new WeakReference(callback));
    }

    public C18715m(@AbstractC0208af Looper looper) {
        this.f59524d = new ReentrantLock();
        this.f59521a = new C18716a(this.f59524d, null);
        this.f59522b = null;
        this.f59523c = new HandlerC18717b(looper);
    }

    public C18715m(@AbstractC0208af Looper looper, @AbstractC0208af Handler.Callback callback) {
        this.f59524d = new ReentrantLock();
        this.f59521a = new C18716a(this.f59524d, null);
        this.f59522b = callback;
        this.f59523c = new HandlerC18717b(looper, new WeakReference(callback));
    }

    /* renamed from: a */
    public final boolean m14726a(@AbstractC0208af Runnable runnable) {
        return this.f59523c.post(m14713d(runnable));
    }

    /* renamed from: a */
    public final boolean m14725a(@AbstractC0208af Runnable runnable, long j) {
        return this.f59523c.postAtTime(m14713d(runnable), j);
    }

    /* renamed from: a */
    public final boolean m14723a(Runnable runnable, Object obj, long j) {
        return this.f59523c.postAtTime(m14713d(runnable), obj, j);
    }

    /* renamed from: b */
    public final boolean m14716b(Runnable runnable, long j) {
        return this.f59523c.postDelayed(m14713d(runnable), j);
    }

    /* renamed from: b */
    public final boolean m14717b(Runnable runnable) {
        return this.f59523c.postAtFrontOfQueue(m14713d(runnable));
    }

    /* renamed from: c */
    public final void m14714c(Runnable runnable) {
        RunnableC18718c a = this.f59521a.m14711a(runnable);
        if (a != null) {
            this.f59523c.removeCallbacks(a);
        }
    }

    /* renamed from: a */
    public final void m14724a(Runnable runnable, Object obj) {
        RunnableC18718c a = this.f59521a.m14711a(runnable);
        if (a != null) {
            this.f59523c.removeCallbacks(a, obj);
        }
    }

    /* renamed from: a */
    public final boolean m14729a(Message message) {
        return this.f59523c.sendMessage(message);
    }

    /* renamed from: a */
    public final boolean m14732a(int i) {
        return this.f59523c.sendEmptyMessage(i);
    }

    /* renamed from: a */
    public final boolean m14731a(int i, long j) {
        return this.f59523c.sendEmptyMessageDelayed(i, j);
    }

    /* renamed from: b */
    public final boolean m14721b(int i, long j) {
        return this.f59523c.sendEmptyMessageAtTime(i, j);
    }

    /* renamed from: a */
    public final boolean m14728a(Message message, long j) {
        return this.f59523c.sendMessageDelayed(message, j);
    }

    /* renamed from: b */
    public boolean m14718b(Message message, long j) {
        return this.f59523c.sendMessageAtTime(message, j);
    }

    /* renamed from: b */
    public final boolean m14719b(Message message) {
        return this.f59523c.sendMessageAtFrontOfQueue(message);
    }

    /* renamed from: b */
    public final void m14722b(int i) {
        this.f59523c.removeMessages(i);
    }

    /* renamed from: a */
    public final void m14730a(int i, Object obj) {
        this.f59523c.removeMessages(i, obj);
    }

    /* renamed from: a */
    public final void m14727a(Object obj) {
        this.f59523c.removeCallbacksAndMessages(obj);
    }

    /* renamed from: c */
    public final boolean m14715c(int i) {
        return this.f59523c.hasMessages(i);
    }

    /* renamed from: b */
    public final boolean m14720b(int i, Object obj) {
        return this.f59523c.hasMessages(i, obj);
    }

    /* renamed from: a */
    public final Looper m14733a() {
        return this.f59523c.getLooper();
    }

    /* renamed from: d */
    private RunnableC18718c m14713d(@AbstractC0208af Runnable runnable) {
        if (runnable != null) {
            C18716a aVar = new C18716a(this.f59524d, runnable);
            this.f59521a.m14710a(aVar);
            return aVar.f59528d;
        }
        throw new NullPointerException("Runnable can't be null");
    }

    /* renamed from: jaygoo.library.m3u8downloader.m$b */
    /* loaded from: classes.dex */
    private static class HandlerC18717b extends Handler {

        /* renamed from: a */
        private final WeakReference<Handler.Callback> f59530a;

        HandlerC18717b() {
            this.f59530a = null;
        }

        HandlerC18717b(WeakReference<Handler.Callback> weakReference) {
            this.f59530a = weakReference;
        }

        HandlerC18717b(Looper looper) {
            super(looper);
            this.f59530a = null;
        }

        HandlerC18717b(Looper looper, WeakReference<Handler.Callback> weakReference) {
            super(looper);
            this.f59530a = weakReference;
        }

        @Override // android.os.Handler
        public void handleMessage(@AbstractC0208af Message message) {
            Handler.Callback callback;
            WeakReference<Handler.Callback> weakReference = this.f59530a;
            if (weakReference != null && (callback = weakReference.get()) != null) {
                callback.handleMessage(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: jaygoo.library.m3u8downloader.m$c */
    /* loaded from: classes.dex */
    public static class RunnableC18718c implements Runnable {

        /* renamed from: a */
        private final WeakReference<Runnable> f59531a;

        /* renamed from: b */
        private final WeakReference<C18716a> f59532b;

        RunnableC18718c(WeakReference<Runnable> weakReference, WeakReference<C18716a> weakReference2) {
            this.f59531a = weakReference;
            this.f59532b = weakReference2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f59531a.get();
            C18716a aVar = this.f59532b.get();
            if (aVar != null) {
                aVar.m14712a();
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: jaygoo.library.m3u8downloader.m$a */
    /* loaded from: classes.dex */
    public static class C18716a {
        @AbstractC0209ag

        /* renamed from: a */
        C18716a f59525a;
        @AbstractC0209ag

        /* renamed from: b */
        C18716a f59526b;
        @AbstractC0208af

        /* renamed from: c */
        final Runnable f59527c;
        @AbstractC0208af

        /* renamed from: d */
        final RunnableC18718c f59528d;
        @AbstractC0208af

        /* renamed from: e */
        Lock f59529e;

        public C18716a(@AbstractC0208af Lock lock, @AbstractC0208af Runnable runnable) {
            this.f59527c = runnable;
            this.f59529e = lock;
            this.f59528d = new RunnableC18718c(new WeakReference(runnable), new WeakReference(this));
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: a */
        public RunnableC18718c m14712a() {
            this.f59529e.lock();
            try {
                if (this.f59526b != null) {
                    this.f59526b.f59525a = this.f59525a;
                }
                if (this.f59525a != null) {
                    this.f59525a.f59526b = this.f59526b;
                }
                this.f59526b = null;
                this.f59525a = null;
                this.f59529e.unlock();
                return this.f59528d;
            } catch (Throwable th) {
                this.f59529e.unlock();
                throw th;
            }
        }

        /* renamed from: a */
        public void m14710a(@AbstractC0208af C18716a aVar) {
            this.f59529e.lock();
            try {
                if (this.f59525a != null) {
                    this.f59525a.f59526b = aVar;
                }
                aVar.f59525a = this.f59525a;
                this.f59525a = aVar;
                aVar.f59526b = this;
            } finally {
                this.f59529e.unlock();
            }
        }

        @AbstractC0209ag
        /* renamed from: a */
        public RunnableC18718c m14711a(Runnable runnable) {
            this.f59529e.lock();
            try {
                for (C18716a aVar = this.f59525a; aVar != null; aVar = aVar.f59525a) {
                    if (aVar.f59527c == runnable) {
                        return aVar.m14712a();
                    }
                }
                this.f59529e.unlock();
                return null;
            } finally {
                this.f59529e.unlock();
            }
        }
    }
}
