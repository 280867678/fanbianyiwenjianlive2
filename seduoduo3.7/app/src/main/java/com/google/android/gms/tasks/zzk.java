package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzk<TResult> implements zzq<TResult> {

    /* renamed from: a */
    public final Executor f22082a;

    /* renamed from: b */
    public final Object f22083b = new Object();

    /* renamed from: c */
    public OnFailureListener f22084c;

    public zzk(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener) {
        this.f22082a = executor;
        this.f22084c = onFailureListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    /* renamed from: a */
    public final void mo21857a(@NonNull Task<TResult> task) {
        if (!task.mo21837e() && !task.mo21839c()) {
            synchronized (this.f22083b) {
                if (this.f22084c != null) {
                    this.f22082a.execute(new zzl(this, task));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void cancel() {
        synchronized (this.f22083b) {
            this.f22084c = null;
        }
    }
}
