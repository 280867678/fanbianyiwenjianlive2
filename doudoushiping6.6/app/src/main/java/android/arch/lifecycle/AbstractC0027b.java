package android.arch.lifecycle;

import android.arch.p001a.p002a.C0002a;
import android.support.annotation.AbstractC0205ac;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0225au;
import android.support.annotation.AbstractC0226av;
import android.support.annotation.RestrictTo;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.arch.lifecycle.b */
/* loaded from: classes3.dex */
public abstract class AbstractC0027b<T> {
    @AbstractC0225au

    /* renamed from: a */
    final Runnable f69a;
    @AbstractC0225au

    /* renamed from: b */
    final Runnable f70b;

    /* renamed from: c */
    private final Executor f71c;

    /* renamed from: d */
    private final LiveData<T> f72d;

    /* renamed from: e */
    private AtomicBoolean f73e;

    /* renamed from: f */
    private AtomicBoolean f74f;

    @AbstractC0226av
    /* renamed from: c */
    protected abstract T m72532c();

    public AbstractC0027b() {
        this(C0002a.m72590c());
    }

    public AbstractC0027b(@AbstractC0208af Executor executor) {
        this.f73e = new AtomicBoolean(true);
        this.f74f = new AtomicBoolean(false);
        this.f69a = new Runnable() { // from class: android.arch.lifecycle.b.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            @AbstractC0226av
            public void run() {
                boolean z;
                do {
                    if (AbstractC0027b.this.f74f.compareAndSet(false, true)) {
                        Object obj = null;
                        z = false;
                        while (AbstractC0027b.this.f73e.compareAndSet(true, false)) {
                            try {
                                obj = AbstractC0027b.this.m72532c();
                                z = true;
                            } finally {
                                AbstractC0027b.this.f74f.set(false);
                            }
                        }
                        if (z) {
                            AbstractC0027b.this.f72d.postValue(obj);
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return;
                    }
                } while (AbstractC0027b.this.f73e.get());
            }
        };
        this.f70b = new Runnable() { // from class: android.arch.lifecycle.b.3
            @Override // java.lang.Runnable
            @AbstractC0205ac
            public void run() {
                boolean hasActiveObservers = AbstractC0027b.this.f72d.hasActiveObservers();
                if (AbstractC0027b.this.f73e.compareAndSet(false, true) && hasActiveObservers) {
                    AbstractC0027b.this.f71c.execute(AbstractC0027b.this.f69a);
                }
            }
        };
        this.f71c = executor;
        this.f72d = new LiveData<T>() { // from class: android.arch.lifecycle.b.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.arch.lifecycle.LiveData
            public void onActive() {
                AbstractC0027b.this.f71c.execute(AbstractC0027b.this.f69a);
            }
        };
    }

    @AbstractC0208af
    /* renamed from: a */
    public LiveData<T> m72536a() {
        return this.f72d;
    }

    /* renamed from: b */
    public void m72534b() {
        C0002a.m72593a().m72587c(this.f70b);
    }
}
