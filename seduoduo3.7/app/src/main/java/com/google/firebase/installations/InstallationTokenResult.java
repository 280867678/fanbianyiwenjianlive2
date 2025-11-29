package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.firebase.installations.AutoValue_InstallationTokenResult;

/* compiled from: com.google.firebase:firebase-installations-interop@@16.0.0 */
/* loaded from: classes2.dex */
public abstract class InstallationTokenResult {

    /* compiled from: com.google.firebase:firebase-installations-interop@@16.0.0 */
    /* loaded from: classes2.dex */
    public static abstract class Builder {
        @NonNull
        /* renamed from: a */
        public abstract Builder mo15567a(long j);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo15566a(@NonNull String str);

        @NonNull
        /* renamed from: a */
        public abstract InstallationTokenResult mo15568a();

        @NonNull
        /* renamed from: b */
        public abstract Builder mo15565b(long j);
    }

    @NonNull
    /* renamed from: a */
    public static Builder m15572a() {
        return new AutoValue_InstallationTokenResult.Builder();
    }

    @NonNull
    /* renamed from: b */
    public abstract String mo15571b();

    @NonNull
    /* renamed from: c */
    public abstract long mo15570c();

    @NonNull
    /* renamed from: d */
    public abstract long mo15569d();
}
