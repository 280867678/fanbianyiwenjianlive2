package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.installations.remote.AutoValue_InstallationResponse;

/* loaded from: classes2.dex */
public abstract class InstallationResponse {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        @NonNull
        /* renamed from: a */
        public abstract Builder mo15489a(@NonNull ResponseCode responseCode);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo15488a(@NonNull TokenResult tokenResult);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo15487a(@NonNull String str);

        @NonNull
        /* renamed from: a */
        public abstract InstallationResponse mo15490a();

        @NonNull
        /* renamed from: b */
        public abstract Builder mo15486b(@NonNull String str);

        @NonNull
        /* renamed from: c */
        public abstract Builder mo15485c(@NonNull String str);
    }

    /* loaded from: classes2.dex */
    public enum ResponseCode {
        OK,
        BAD_CONFIG
    }

    @NonNull
    /* renamed from: a */
    public static Builder m15496a() {
        return new AutoValue_InstallationResponse.Builder();
    }

    @Nullable
    /* renamed from: b */
    public abstract TokenResult mo15495b();

    @Nullable
    /* renamed from: c */
    public abstract String mo15494c();

    @Nullable
    /* renamed from: d */
    public abstract String mo15493d();

    @Nullable
    /* renamed from: e */
    public abstract ResponseCode mo15492e();

    @Nullable
    /* renamed from: f */
    public abstract String mo15491f();
}
