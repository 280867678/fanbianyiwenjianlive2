package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzg<TResult> implements zzq<TResult> {

    /* renamed from: a */
    public final Executor f22073a;

    /* renamed from: b */
    public final Object f22074b = new Object();

    /* renamed from: c */
    public OnCanceledListener f22075c;

    public zzg(@NonNull Executor executor, @NonNull OnCanceledListener onCanceledListener) {
        this.f22073a = executor;
        this.f22075c = onCanceledListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    /* renamed from: a */
    public final void mo21857a(@NonNull Task task) {
        if (task.mo21839c()) {
            synchronized (this.f22074b) {
                if (this.f22075c != null) {
                    this.f22073a.execute(new zzh(this));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void cancel() {
        synchronized (this.f22074b) {
            this.f22075c = null;
        }
    }
}
