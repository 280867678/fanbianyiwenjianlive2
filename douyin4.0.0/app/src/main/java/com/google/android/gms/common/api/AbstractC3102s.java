package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.internal.C3010ce;

/* renamed from: com.google.android.gms.common.api.s */
/* loaded from: classes.dex */
public abstract class AbstractC3102s<R extends AbstractC3099p, S extends AbstractC3099p> {
    @NonNull
    /* renamed from: a */
    public Status m21904a(@NonNull Status status) {
        return status;
    }

    @Nullable
    @WorkerThread
    /* renamed from: a */
    public abstract AbstractC3090k<S> m21903a(@NonNull R r);

    @NonNull
    /* renamed from: b */
    public final AbstractC3090k<S> m21902b(@NonNull Status status) {
        return new C3010ce(status);
    }
}
