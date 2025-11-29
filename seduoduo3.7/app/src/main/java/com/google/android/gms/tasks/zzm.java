package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzm<TResult> implements zzq<TResult> {

    /* renamed from: a */
    public final Executor f22087a;

    /* renamed from: b */
    public final Object f22088b = new Object();

    /* renamed from: c */
    public OnSuccessListener<? super TResult> f22089c;

    public zzm(@NonNull Executor executor, @NonNull OnSuccessListener<? super TResult> onSuccessListener) {
        this.f22087a = executor;
        this.f22089c = onSuccessListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    /* renamed from: a */
    public final void mo21857a(@NonNull Task<TResult> task) {
        if (task.mo21837e()) {
            synchronized (this.f22088b) {
                if (this.f22089c != null) {
                    this.f22087a.execute(new zzn(this, task));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void cancel() {
        synchronized (this.f22088b) {
            this.f22089c = null;
        }
    }
}
