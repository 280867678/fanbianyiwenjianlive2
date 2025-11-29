package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* loaded from: classes2.dex */
public final class AutoValue_PersistedInstallationEntry extends PersistedInstallationEntry {

    /* renamed from: b */
    public final String f27555b;

    /* renamed from: c */
    public final PersistedInstallation.RegistrationStatus f27556c;

    /* renamed from: d */
    public final String f27557d;

    /* renamed from: e */
    public final String f27558e;

    /* renamed from: f */
    public final long f27559f;

    /* renamed from: g */
    public final long f27560g;

    /* renamed from: h */
    public final String f27561h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends PersistedInstallationEntry.Builder {

        /* renamed from: a */
        public String f27562a;

        /* renamed from: b */
        public PersistedInstallation.RegistrationStatus f27563b;

        /* renamed from: c */
        public String f27564c;

        /* renamed from: d */
        public String f27565d;

        /* renamed from: e */
        public Long f27566e;

        /* renamed from: f */
        public Long f27567f;

        /* renamed from: g */
        public String f27568g;

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* renamed from: a */
        public PersistedInstallationEntry.Builder mo15521a(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus != null) {
                this.f27563b = registrationStatus;
                return this;
            }
            throw new NullPointerException("Null registrationStatus");
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* renamed from: b */
        public PersistedInstallationEntry.Builder mo15518b(String str) {
            this.f27562a = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* renamed from: c */
        public PersistedInstallationEntry.Builder mo15517c(@Nullable String str) {
            this.f27568g = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* renamed from: d */
        public PersistedInstallationEntry.Builder mo15516d(@Nullable String str) {
            this.f27565d = str;
            return this;
        }

        public Builder() {
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* renamed from: b */
        public PersistedInstallationEntry.Builder mo15519b(long j) {
            this.f27567f = Long.valueOf(j);
            return this;
        }

        public Builder(PersistedInstallationEntry persistedInstallationEntry) {
            this.f27562a = persistedInstallationEntry.mo15536d();
            this.f27563b = persistedInstallationEntry.mo15533g();
            this.f27564c = persistedInstallationEntry.mo15539b();
            this.f27565d = persistedInstallationEntry.mo15534f();
            this.f27566e = Long.valueOf(persistedInstallationEntry.mo15537c());
            this.f27567f = Long.valueOf(persistedInstallationEntry.mo15532h());
            this.f27568g = persistedInstallationEntry.mo15535e();
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* renamed from: a */
        public PersistedInstallationEntry.Builder mo15520a(@Nullable String str) {
            this.f27564c = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* renamed from: a */
        public PersistedInstallationEntry.Builder mo15522a(long j) {
            this.f27566e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        /* renamed from: a */
        public PersistedInstallationEntry mo15523a() {
            String str = "";
            if (this.f27563b == null) {
                str = str + " registrationStatus";
            }
            if (this.f27566e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f27567f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new AutoValue_PersistedInstallationEntry(this.f27562a, this.f27563b, this.f27564c, this.f27565d, this.f27566e.longValue(), this.f27567f.longValue(), this.f27568g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    /* renamed from: b */
    public String mo15539b() {
        return this.f27557d;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* renamed from: c */
    public long mo15537c() {
        return this.f27559f;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    /* renamed from: d */
    public String mo15536d() {
        return this.f27555b;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    /* renamed from: e */
    public String mo15535e() {
        return this.f27561h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PersistedInstallationEntry)) {
            return false;
        }
        PersistedInstallationEntry persistedInstallationEntry = (PersistedInstallationEntry) obj;
        String str3 = this.f27555b;
        if (str3 != null ? str3.equals(persistedInstallationEntry.mo15536d()) : persistedInstallationEntry.mo15536d() == null) {
            if (this.f27556c.equals(persistedInstallationEntry.mo15533g()) && ((str = this.f27557d) != null ? str.equals(persistedInstallationEntry.mo15539b()) : persistedInstallationEntry.mo15539b() == null) && ((str2 = this.f27558e) != null ? str2.equals(persistedInstallationEntry.mo15534f()) : persistedInstallationEntry.mo15534f() == null) && this.f27559f == persistedInstallationEntry.mo15537c() && this.f27560g == persistedInstallationEntry.mo15532h()) {
                String str4 = this.f27561h;
                if (str4 == null) {
                    if (persistedInstallationEntry.mo15535e() == null) {
                        return true;
                    }
                } else if (str4.equals(persistedInstallationEntry.mo15535e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    /* renamed from: f */
    public String mo15534f() {
        return this.f27558e;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @NonNull
    /* renamed from: g */
    public PersistedInstallation.RegistrationStatus mo15533g() {
        return this.f27556c;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* renamed from: h */
    public long mo15532h() {
        return this.f27560g;
    }

    public int hashCode() {
        String str = this.f27555b;
        int i = 0;
        int hashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f27556c.hashCode()) * 1000003;
        String str2 = this.f27557d;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f27558e;
        int hashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.f27559f;
        long j2 = this.f27560g;
        int i2 = (((((hashCode2 ^ hashCode3) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.f27561h;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return i2 ^ i;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    /* renamed from: n */
    public PersistedInstallationEntry.Builder mo15526n() {
        return new Builder(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f27555b + ", registrationStatus=" + this.f27556c + ", authToken=" + this.f27557d + ", refreshToken=" + this.f27558e + ", expiresInSecs=" + this.f27559f + ", tokenCreationEpochInSecs=" + this.f27560g + ", fisError=" + this.f27561h + "}";
    }

    public AutoValue_PersistedInstallationEntry(@Nullable String str, PersistedInstallation.RegistrationStatus registrationStatus, @Nullable String str2, @Nullable String str3, long j, long j2, @Nullable String str4) {
        this.f27555b = str;
        this.f27556c = registrationStatus;
        this.f27557d = str2;
        this.f27558e = str3;
        this.f27559f = j;
        this.f27560g = j2;
        this.f27561h = str4;
    }
}
