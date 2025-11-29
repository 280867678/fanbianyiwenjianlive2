package androidx.core.provider;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

@Deprecated
/* loaded from: classes.dex */
public class SelfDestructiveThread {

    /* renamed from: a */
    public final Object f3437a;

    /* renamed from: b */
    public HandlerThread f3438b;

    /* renamed from: c */
    public Handler f3439c;

    /* renamed from: d */
    public final int f3440d;

    /* renamed from: androidx.core.provider.SelfDestructiveThread$1 */
    /* loaded from: classes.dex */
    public class C02741 implements Handler.Callback {
        public final /* synthetic */ SelfDestructiveThread this$0;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                this.this$0.m39843a();
                return true;
            } else if (i != 1) {
                return true;
            } else {
                this.this$0.m39842a((Runnable) message.obj);
                return true;
            }
        }
    }

    /* renamed from: androidx.core.provider.SelfDestructiveThread$2 */
    /* loaded from: classes.dex */
    public class RunnableC02752 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Callable f3441a;

        /* renamed from: b */
        public final /* synthetic */ Handler f3442b;

        /* renamed from: c */
        public final /* synthetic */ ReplyCallback f3443c;

        @Override // java.lang.Runnable
        public void run() {
            final Object obj;
            try {
                obj = this.f3441a.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f3442b.post(new Runnable() { // from class: androidx.core.provider.SelfDestructiveThread.2.1
                @Override // java.lang.Runnable
                public void run() {
                    RunnableC02752.this.f3443c.m39841a(obj);
                }
            });
        }
    }

    /* renamed from: androidx.core.provider.SelfDestructiveThread$3 */
    /* loaded from: classes.dex */
    public class RunnableC02773 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f3445a;

        /* renamed from: b */
        public final /* synthetic */ Callable f3446b;

        /* renamed from: c */
        public final /* synthetic */ ReentrantLock f3447c;

        /* renamed from: d */
        public final /* synthetic */ AtomicBoolean f3448d;

        /* renamed from: e */
        public final /* synthetic */ Condition f3449e;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f3445a.set(this.f3446b.call());
            } catch (Exception unused) {
            }
            this.f3447c.lock();
            try {
                this.f3448d.set(false);
                this.f3449e.signal();
            } finally {
                this.f3447c.unlock();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface ReplyCallback<T> {
        /* renamed from: a */
        void m39841a(T t);
    }

    /* renamed from: a */
    public void m39842a(Runnable runnable) {
        runnable.run();
        synchronized (this.f3437a) {
            this.f3439c.removeMessages(0);
            this.f3439c.sendMessageDelayed(this.f3439c.obtainMessage(0), this.f3440d);
        }
    }

    /* renamed from: a */
    public void m39843a() {
        synchronized (this.f3437a) {
            if (!this.f3439c.hasMessages(1)) {
                this.f3438b.quit();
                this.f3438b = null;
                this.f3439c = null;
            }
        }
    }
}
