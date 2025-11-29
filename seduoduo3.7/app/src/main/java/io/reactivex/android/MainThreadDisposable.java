package io.reactivex.android;

import android.os.Looper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public abstract class MainThreadDisposable implements Disposable {

    /* renamed from: a */
    public final AtomicBoolean f35535a = new AtomicBoolean();

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        if (!this.f35535a.compareAndSet(false, true)) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m5654b();
        } else {
            AndroidSchedulers.m5648a().mo4751a(new Runnable() { // from class: io.reactivex.android.MainThreadDisposable.1
                @Override // java.lang.Runnable
                public void run() {
                    MainThreadDisposable.this.m5654b();
                }
            });
        }
    }

    /* renamed from: b */
    public abstract void m5654b();

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return this.f35535a.get();
    }
}
