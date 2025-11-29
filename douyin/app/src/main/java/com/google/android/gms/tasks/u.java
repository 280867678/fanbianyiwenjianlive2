package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
final class u<TResult> implements e0<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6746a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f6747b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private d f6748c;

    public u(@NonNull Executor executor, @NonNull d dVar) {
        this.f6746a = executor;
        this.f6748c = dVar;
    }

    @Override // com.google.android.gms.tasks.e0
    public final void a(@NonNull k kVar) {
        if (kVar.c()) {
            synchronized (this.f6747b) {
                if (this.f6748c != null) {
                    this.f6746a.execute(new v(this));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.e0
    public final void cancel() {
        synchronized (this.f6747b) {
            this.f6748c = null;
        }
    }
}
