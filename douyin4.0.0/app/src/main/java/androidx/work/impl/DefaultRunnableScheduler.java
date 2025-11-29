package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.p033os.HandlerCompat;
import androidx.work.RunnableScheduler;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a */
/* loaded from: classes.dex */
public class DefaultRunnableScheduler implements RunnableScheduler {

    /* renamed from: a */
    private final Handler f9507a;

    public DefaultRunnableScheduler() {
        this.f9507a = HandlerCompat.m39294a(Looper.getMainLooper());
    }

    @VisibleForTesting
    public DefaultRunnableScheduler(@NonNull Handler handler) {
        this.f9507a = handler;
    }

    @NonNull
    /* renamed from: a */
    public Handler m34832a() {
        return this.f9507a;
    }

    @Override // androidx.work.RunnableScheduler
    /* renamed from: a */
    public void mo34400a(long j, @NonNull Runnable runnable) {
        this.f9507a.postDelayed(runnable, j);
    }

    @Override // androidx.work.RunnableScheduler
    /* renamed from: a */
    public void mo34399a(@NonNull Runnable runnable) {
        this.f9507a.removeCallbacks(runnable);
    }
}
