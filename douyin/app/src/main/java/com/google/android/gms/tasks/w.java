package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class w<TResult> implements e0<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6749a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f6750b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private e<TResult> f6751c;

    public w(@NonNull Executor executor, @NonNull e<TResult> eVar) {
        this.f6749a = executor;
        this.f6751c = eVar;
    }

    @Override // com.google.android.gms.tasks.e0
    public final void a(@NonNull k<TResult> kVar) {
        synchronized (this.f6750b) {
            if (this.f6751c != null) {
                this.f6749a.execute(new x(this, kVar));
            }
        }
    }

    @Override // com.google.android.gms.tasks.e0
    public final void cancel() {
        synchronized (this.f6750b) {
            this.f6751c = null;
        }
    }
}
