package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzi<TResult> implements zzq<TResult> {

    /* renamed from: a */
    public final Executor f22077a;

    /* renamed from: b */
    public final Object f22078b;

    /* renamed from: c */
    public OnCompleteListener<TResult> f22079c;

    @Override // com.google.android.gms.tasks.zzq
    /* renamed from: a */
    public final void mo21857a(@NonNull Task<TResult> task) {
        synchronized (this.f22078b) {
            if (this.f22079c != null) {
                this.f22077a.execute(new zzj(this, task));
            }
        }
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void cancel() {
        synchronized (this.f22078b) {
            this.f22079c = null;
        }
    }
}
