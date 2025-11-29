package io1.reactivex.android;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.x.a */
/* loaded from: classes2.dex */
public abstract class MainThreadDisposable implements Disposable {
    public final AtomicBoolean unsubscribed = new AtomicBoolean();

    /* compiled from: MainThreadDisposable.java */
    /* renamed from: f.a.x.a$a */
    /* loaded from: classes2.dex */
    public class RunnableC6216a implements Runnable {
        public RunnableC6216a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainThreadDisposable.this.onDispose();
        }
    }

    public static void verifyMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName());
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public final void dispose() {
        if (!this.unsubscribed.compareAndSet(false, true)) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            onDispose();
        } else {
            AndroidSchedulers.m453a().mo467a(new RunnableC6216a());
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public final boolean isDisposed() {
        return this.unsubscribed.get();
    }

    public abstract void onDispose();
}
