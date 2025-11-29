package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.e;
import androidx.work.o;

/* compiled from: DefaultRunnableScheduler.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class a implements o {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f2200a;

    public a() {
        this.f2200a = e.a(Looper.getMainLooper());
    }

    @NonNull
    public Handler a() {
        return this.f2200a;
    }

    @Override // androidx.work.o
    public void a(long j, @NonNull Runnable runnable) {
        this.f2200a.postDelayed(runnable, j);
    }

    @VisibleForTesting
    public a(@NonNull Handler handler) {
        this.f2200a = handler;
    }

    @Override // androidx.work.o
    public void a(@NonNull Runnable runnable) {
        this.f2200a.removeCallbacks(runnable);
    }
}
