package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class y<TResult> implements e0<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6752a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f6753b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private f f6754c;

    public y(@NonNull Executor executor, @NonNull f fVar) {
        this.f6752a = executor;
        this.f6754c = fVar;
    }

    @Override // com.google.android.gms.tasks.e0
    public final void a(@NonNull k<TResult> kVar) {
        if (!kVar.e() && !kVar.c()) {
            synchronized (this.f6753b) {
                if (this.f6754c != null) {
                    this.f6752a.execute(new z(this, kVar));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.e0
    public final void cancel() {
        synchronized (this.f6753b) {
            this.f6754c = null;
        }
    }
}
