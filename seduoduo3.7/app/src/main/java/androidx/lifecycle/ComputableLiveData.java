package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.arch.core.executor.ArchTaskExecutor;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class ComputableLiveData<T> {

    /* renamed from: a */
    public final Executor f4599a;

    /* renamed from: b */
    public final LiveData<T> f4600b;

    /* renamed from: c */
    public final AtomicBoolean f4601c;

    /* renamed from: d */
    public final AtomicBoolean f4602d;
    @VisibleForTesting

    /* renamed from: e */
    public final Runnable f4603e;
    @VisibleForTesting

    /* renamed from: f */
    public final Runnable f4604f;

    public ComputableLiveData() {
        this(ArchTaskExecutor.m41566b());
    }

    @WorkerThread
    /* renamed from: a */
    public abstract T m38256a();

    public ComputableLiveData(@NonNull Executor executor) {
        this.f4601c = new AtomicBoolean(true);
        this.f4602d = new AtomicBoolean(false);
        this.f4603e = new Runnable() { // from class: androidx.lifecycle.ComputableLiveData.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            @WorkerThread
            public void run() {
                boolean z;
                do {
                    if (ComputableLiveData.this.f4602d.compareAndSet(false, true)) {
                        Object obj = null;
                        z = false;
                        while (ComputableLiveData.this.f4601c.compareAndSet(true, false)) {
                            try {
                                obj = ComputableLiveData.this.m38256a();
                                z = true;
                            } finally {
                                ComputableLiveData.this.f4602d.set(false);
                            }
                        }
                        if (z) {
                            ComputableLiveData.this.f4600b.mo38205a((LiveData<T>) obj);
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return;
                    }
                } while (ComputableLiveData.this.f4601c.get());
            }
        };
        this.f4604f = new Runnable() { // from class: androidx.lifecycle.ComputableLiveData.3
            @Override // java.lang.Runnable
            @MainThread
            public void run() {
                boolean c = ComputableLiveData.this.f4600b.m38214c();
                if (ComputableLiveData.this.f4601c.compareAndSet(false, true) && c) {
                    ComputableLiveData computableLiveData = ComputableLiveData.this;
                    computableLiveData.f4599a.execute(computableLiveData.f4603e);
                }
            }
        };
        this.f4599a = executor;
        this.f4600b = new LiveData<T>() { // from class: androidx.lifecycle.ComputableLiveData.1
            @Override // androidx.lifecycle.LiveData
            /* renamed from: d */
            public void mo36842d() {
                ComputableLiveData computableLiveData = ComputableLiveData.this;
                computableLiveData.f4599a.execute(computableLiveData.f4603e);
            }
        };
    }
}
