package io.reactivex.p464a;

import android.os.Looper;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.reactivex.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC17726a implements AbstractC17789b {
    private final AtomicBoolean unsubscribed = new AtomicBoolean();

    protected abstract void onDispose();

    public static void verifyMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName());
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return this.unsubscribed.get();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        if (!this.unsubscribed.compareAndSet(false, true)) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            onDispose();
        } else {
            C17730a.m17310a().mo16610a(new Runnable() { // from class: io.reactivex.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC17726a.this.onDispose();
                }
            });
        }
    }
}
