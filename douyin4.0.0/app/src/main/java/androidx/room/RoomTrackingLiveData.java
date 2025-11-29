package androidx.room;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.p004a.p005a.p006a.ArchTaskExecutor;
import androidx.room.InvalidationTracker;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.room.n */
/* loaded from: classes.dex */
public class RoomTrackingLiveData<T> extends LiveData<T> {

    /* renamed from: a */
    final RoomDatabase f8288a;

    /* renamed from: g */
    final boolean f8289g;

    /* renamed from: h */
    final Callable<T> f8290h;

    /* renamed from: i */
    final InvalidationTracker.AbstractC1072b f8291i;

    /* renamed from: j */
    final AtomicBoolean f8292j = new AtomicBoolean(true);

    /* renamed from: k */
    final AtomicBoolean f8293k = new AtomicBoolean(false);

    /* renamed from: l */
    final AtomicBoolean f8294l = new AtomicBoolean(false);

    /* renamed from: m */
    final Runnable f8295m = new Runnable() { // from class: androidx.room.n.1
        @Override // java.lang.Runnable
        @WorkerThread
        public void run() {
            boolean z;
            if (RoomTrackingLiveData.this.f8294l.compareAndSet(false, true)) {
                RoomTrackingLiveData.this.f8288a.getInvalidationTracker().m35913b(RoomTrackingLiveData.this.f8291i);
            }
            do {
                if (RoomTrackingLiveData.this.f8293k.compareAndSet(false, true)) {
                    T t = null;
                    z = false;
                    while (RoomTrackingLiveData.this.f8292j.compareAndSet(true, false)) {
                        try {
                            try {
                                t = RoomTrackingLiveData.this.f8290h.call();
                                z = true;
                            } catch (Exception e) {
                                throw new RuntimeException("Exception while computing database live data.", e);
                            }
                        } finally {
                            RoomTrackingLiveData.this.f8293k.set(false);
                        }
                    }
                    if (z) {
                        RoomTrackingLiveData.this.mo37125a((RoomTrackingLiveData) t);
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    return;
                }
            } while (RoomTrackingLiveData.this.f8292j.get());
        }
    };

    /* renamed from: n */
    final Runnable f8296n = new Runnable() { // from class: androidx.room.n.2
        @Override // java.lang.Runnable
        @MainThread
        public void run() {
            boolean f = RoomTrackingLiveData.this.m37190f();
            if (RoomTrackingLiveData.this.f8292j.compareAndSet(false, true) && f) {
                RoomTrackingLiveData.this.m35865g().execute(RoomTrackingLiveData.this.f8295m);
            }
        }
    };

    /* renamed from: o */
    private final InvalidationLiveDataContainer f8297o;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"RestrictedApi"})
    public RoomTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer fVar, boolean z, Callable<T> callable, String[] strArr) {
        this.f8288a = roomDatabase;
        this.f8289g = z;
        this.f8290h = callable;
        this.f8297o = fVar;
        this.f8291i = new InvalidationTracker.AbstractC1072b(strArr) { // from class: androidx.room.n.3
            @Override // androidx.room.InvalidationTracker.AbstractC1072b
            public void onInvalidated(@NonNull Set<String> set) {
                ArchTaskExecutor.m43877a().m43870c(RoomTrackingLiveData.this.f8296n);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    /* renamed from: a */
    public void mo35868a() {
        super.mo35868a();
        this.f8297o.m35928a(this);
        m35865g().execute(this.f8295m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    /* renamed from: d */
    public void mo35866d() {
        super.mo35866d();
        this.f8297o.m35926b(this);
    }

    /* renamed from: g */
    Executor m35865g() {
        if (this.f8289g) {
            return this.f8288a.getTransactionExecutor();
        }
        return this.f8288a.getQueryExecutor();
    }
}
