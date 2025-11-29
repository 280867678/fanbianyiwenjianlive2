package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

public final class zza<TResult, TContinuationResult> implements zzk<TResult> {
    private final Executor zzkev;
    private final Continuation<TResult, TContinuationResult> zzkty;
    private final zzn<TContinuationResult> zzktz;

    public zza(Executor executor, Continuation<TResult, TContinuationResult> continuation, zzn<TContinuationResult> zzn) {
        this.zzkev = executor;
        this.zzkty = continuation;
        this.zzktz = zzn;
    }

    @Override // com.google.android.gms.tasks.zzk
    public final void cancel() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.zzk
    public final void onComplete(Task<TResult> task) {
        this.zzkev.execute(new zzb(this, task));
    }
}
