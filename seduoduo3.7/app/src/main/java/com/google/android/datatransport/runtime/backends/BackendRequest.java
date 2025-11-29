package com.google.android.datatransport.runtime.backends;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.backends.AutoValue_BackendRequest;

/* loaded from: classes.dex */
public abstract class BackendRequest {

    /* loaded from: classes.dex */
    public static abstract class Builder {
        /* renamed from: a */
        public abstract Builder mo31021a(Iterable<EventInternal> iterable);

        /* renamed from: a */
        public abstract Builder mo31020a(@Nullable byte[] bArr);

        /* renamed from: a */
        public abstract BackendRequest mo31022a();
    }

    /* renamed from: a */
    public static Builder m31025a() {
        return new AutoValue_BackendRequest.Builder();
    }

    /* renamed from: b */
    public abstract Iterable<EventInternal> mo31024b();

    @Nullable
    /* renamed from: c */
    public abstract byte[] mo31023c();
}
