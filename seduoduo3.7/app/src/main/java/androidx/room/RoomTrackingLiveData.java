package androidx.room;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.LiveData;
import androidx.room.InvalidationTracker;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class RoomTrackingLiveData<T> extends LiveData<T> {

    /* renamed from: l */
    public final RoomDatabase f5688l;

    /* renamed from: m */
    public final boolean f5689m;

    /* renamed from: n */
    public final Callable<T> f5690n;

    /* renamed from: o */
    public final InvalidationLiveDataContainer f5691o;

    /* renamed from: p */
    public final InvalidationTracker.Observer f5692p;

    /* renamed from: q */
    public final AtomicBoolean f5693q;

    /* renamed from: r */
    public final AtomicBoolean f5694r;

    /* renamed from: s */
    public final AtomicBoolean f5695s;

    /* renamed from: t */
    public final Runnable f5696t;

    /* renamed from: u */
    public final Runnable f5697u;

    /* renamed from: androidx.room.RoomTrackingLiveData$1 */
    /* loaded from: classes.dex */
    public class RunnableC05881 implements Runnable {
        public final /* synthetic */ RoomTrackingLiveData this$0;

        @Override // java.lang.Runnable
        @WorkerThread
        public void run() {
            boolean z;
            if (this.this$0.f5695s.compareAndSet(false, true)) {
                this.this$0.f5688l.m36873e().m36916b(this.this$0.f5692p);
            }
            do {
                if (this.this$0.f5694r.compareAndSet(false, true)) {
                    T t = null;
                    z = false;
                    while (this.this$0.f5693q.compareAndSet(true, false)) {
                        try {
                            try {
                                t = this.this$0.f5690n.call();
                                z = true;
                            } catch (Exception e) {
                                throw new RuntimeException("Exception while computing database live data.", e);
                            }
                        } finally {
                            this.this$0.f5694r.set(false);
                        }
                    }
                    if (z) {
                        this.this$0.mo38205a((RoomTrackingLiveData) t);
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    return;
                }
            } while (this.this$0.f5693q.get());
        }
    }

    /* renamed from: androidx.room.RoomTrackingLiveData$2 */
    /* loaded from: classes.dex */
    public class RunnableC05892 implements Runnable {
        public final /* synthetic */ RoomTrackingLiveData this$0;

        @Override // java.lang.Runnable
        @MainThread
        public void run() {
            boolean c = this.this$0.m38214c();
            if (this.this$0.f5693q.compareAndSet(false, true) && c) {
                this.this$0.m36840f().execute(this.this$0.f5696t);
            }
        }
    }

    /* renamed from: androidx.room.RoomTrackingLiveData$3 */
    /* loaded from: classes.dex */
    public class C05903 extends InvalidationTracker.Observer {
        public final /* synthetic */ RoomTrackingLiveData this$0;

        @Override // androidx.room.InvalidationTracker.Observer
        /* renamed from: a */
        public void mo36830a(@NonNull Set<String> set) {
            ArchTaskExecutor.m41565c().m41561b(this.this$0.f5697u);
        }
    }

    @Override // androidx.lifecycle.LiveData
    /* renamed from: d */
    public void mo36842d() {
        super.mo36842d();
        this.f5691o.m36927a(this);
        m36840f().execute(this.f5696t);
    }

    @Override // androidx.lifecycle.LiveData
    /* renamed from: e */
    public void mo36841e() {
        super.mo36841e();
        this.f5691o.m36926b(this);
    }

    /* renamed from: f */
    public Executor m36840f() {
        if (this.f5689m) {
            return this.f5688l.m36870i();
        }
        return this.f5688l.m36871g();
    }
}
