package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.internal.C2647ce;

/* renamed from: com.google.android.gms.common.api.s */
/* loaded from: classes.dex */
public abstract class AbstractC2739s<R extends AbstractC2736p, S extends AbstractC2736p> {
    @NonNull
    /* renamed from: a */
    public Status m19319a(@NonNull Status status) {
        return status;
    }

    @Nullable
    @WorkerThread
    /* renamed from: a */
    public abstract AbstractC2727k<S> m19318a(@NonNull R r);

    @NonNull
    /* renamed from: b */
    public final AbstractC2727k<S> m19317b(@NonNull Status status) {
        return new C2647ce(status);
    }
}
