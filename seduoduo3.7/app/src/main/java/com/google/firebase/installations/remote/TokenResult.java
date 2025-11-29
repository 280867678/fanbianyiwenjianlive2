package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.installations.remote.AutoValue_TokenResult;

/* loaded from: classes2.dex */
public abstract class TokenResult {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        @NonNull
        /* renamed from: a */
        public abstract Builder mo15479a(long j);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo15478a(@NonNull ResponseCode responseCode);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo15477a(@NonNull String str);

        @NonNull
        /* renamed from: a */
        public abstract TokenResult mo15480a();
    }

    /* loaded from: classes2.dex */
    public enum ResponseCode {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    @NonNull
    /* renamed from: a */
    public static Builder m15484a() {
        return new AutoValue_TokenResult.Builder().mo15479a(0L);
    }

    @Nullable
    /* renamed from: b */
    public abstract ResponseCode mo15483b();

    @Nullable
    /* renamed from: c */
    public abstract String mo15482c();

    @NonNull
    /* renamed from: d */
    public abstract long mo15481d();
}
