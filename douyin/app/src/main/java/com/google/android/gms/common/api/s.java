package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.internal.e2;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
public abstract class s<R extends p, S extends p> {
    @NonNull
    public final k<S> a(@NonNull Status status) {
        return new e2(status);
    }

    @Nullable
    @WorkerThread
    public abstract k<S> a(@NonNull R r);

    @NonNull
    public Status b(@NonNull Status status) {
        return status;
    }
}
