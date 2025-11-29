package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.installations.local.AutoValue_PersistedInstallationEntry;
import com.google.firebase.installations.local.PersistedInstallation;

/* loaded from: classes2.dex */
public abstract class PersistedInstallationEntry {
    @NonNull

    /* renamed from: a */
    public static PersistedInstallationEntry f27580a = m15543a().mo15523a();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        @NonNull
        /* renamed from: a */
        public abstract Builder mo15522a(long j);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo15521a(@NonNull PersistedInstallation.RegistrationStatus registrationStatus);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo15520a(@Nullable String str);

        @NonNull
        /* renamed from: a */
        public abstract PersistedInstallationEntry mo15523a();

        @NonNull
        /* renamed from: b */
        public abstract Builder mo15519b(long j);

        @NonNull
        /* renamed from: b */
        public abstract Builder mo15518b(@NonNull String str);

        @NonNull
        /* renamed from: c */
        public abstract Builder mo15517c(@Nullable String str);

        @NonNull
        /* renamed from: d */
        public abstract Builder mo15516d(@Nullable String str);
    }

    @NonNull
    /* renamed from: a */
    public PersistedInstallationEntry m15540a(@NonNull String str, @NonNull String str2, long j, @Nullable String str3, long j2) {
        return mo15526n().mo15518b(str).mo15521a(PersistedInstallation.RegistrationStatus.REGISTERED).mo15520a(str3).mo15516d(str2).mo15522a(j2).mo15519b(j).mo15523a();
    }

    @NonNull
    /* renamed from: b */
    public PersistedInstallationEntry m15538b(@NonNull String str) {
        return mo15526n().mo15518b(str).mo15521a(PersistedInstallation.RegistrationStatus.UNREGISTERED).mo15523a();
    }

    @Nullable
    /* renamed from: b */
    public abstract String mo15539b();

    /* renamed from: c */
    public abstract long mo15537c();

    @Nullable
    /* renamed from: d */
    public abstract String mo15536d();

    @Nullable
    /* renamed from: e */
    public abstract String mo15535e();

    @Nullable
    /* renamed from: f */
    public abstract String mo15534f();

    @NonNull
    /* renamed from: g */
    public abstract PersistedInstallation.RegistrationStatus mo15533g();

    /* renamed from: h */
    public abstract long mo15532h();

    /* renamed from: i */
    public boolean m15531i() {
        return mo15533g() == PersistedInstallation.RegistrationStatus.REGISTER_ERROR;
    }

    /* renamed from: j */
    public boolean m15530j() {
        return mo15533g() == PersistedInstallation.RegistrationStatus.NOT_GENERATED || mo15533g() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    /* renamed from: k */
    public boolean m15529k() {
        return mo15533g() == PersistedInstallation.RegistrationStatus.REGISTERED;
    }

    /* renamed from: l */
    public boolean m15528l() {
        return mo15533g() == PersistedInstallation.RegistrationStatus.UNREGISTERED;
    }

    /* renamed from: m */
    public boolean m15527m() {
        return mo15533g() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    @NonNull
    /* renamed from: n */
    public abstract Builder mo15526n();

    @NonNull
    /* renamed from: o */
    public PersistedInstallationEntry m15525o() {
        return mo15526n().mo15520a((String) null).mo15523a();
    }

    @NonNull
    /* renamed from: p */
    public PersistedInstallationEntry m15524p() {
        return mo15526n().mo15521a(PersistedInstallation.RegistrationStatus.NOT_GENERATED).mo15523a();
    }

    @NonNull
    /* renamed from: a */
    public PersistedInstallationEntry m15542a(@NonNull String str) {
        return mo15526n().mo15517c(str).mo15521a(PersistedInstallation.RegistrationStatus.REGISTER_ERROR).mo15523a();
    }

    @NonNull
    /* renamed from: a */
    public PersistedInstallationEntry m15541a(@NonNull String str, long j, long j2) {
        return mo15526n().mo15520a(str).mo15522a(j).mo15519b(j2).mo15523a();
    }

    @NonNull
    /* renamed from: a */
    public static Builder m15543a() {
        return new AutoValue_PersistedInstallationEntry.Builder().mo15519b(0L).mo15521a(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION).mo15522a(0L);
    }
}
