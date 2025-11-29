package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.firebase.installations.InstallationTokenResult;

/* compiled from: com.google.firebase:firebase-installations-interop@@16.0.0 */
/* loaded from: classes2.dex */
public final class AutoValue_InstallationTokenResult extends InstallationTokenResult {

    /* renamed from: a */
    public final String f27512a;

    /* renamed from: b */
    public final long f27513b;

    /* renamed from: c */
    public final long f27514c;

    @Override // com.google.firebase.installations.InstallationTokenResult
    @NonNull
    /* renamed from: b */
    public String mo15571b() {
        return this.f27512a;
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    @NonNull
    /* renamed from: c */
    public long mo15570c() {
        return this.f27514c;
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    @NonNull
    /* renamed from: d */
    public long mo15569d() {
        return this.f27513b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallationTokenResult)) {
            return false;
        }
        InstallationTokenResult installationTokenResult = (InstallationTokenResult) obj;
        return this.f27512a.equals(installationTokenResult.mo15571b()) && this.f27513b == installationTokenResult.mo15569d() && this.f27514c == installationTokenResult.mo15570c();
    }

    public int hashCode() {
        long j = this.f27513b;
        long j2 = this.f27514c;
        return ((((this.f27512a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f27512a + ", tokenExpirationTimestamp=" + this.f27513b + ", tokenCreationTimestamp=" + this.f27514c + "}";
    }

    /* compiled from: com.google.firebase:firebase-installations-interop@@16.0.0 */
    /* loaded from: classes2.dex */
    static final class Builder extends InstallationTokenResult.Builder {

        /* renamed from: a */
        public String f27515a;

        /* renamed from: b */
        public Long f27516b;

        /* renamed from: c */
        public Long f27517c;

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        /* renamed from: a */
        public InstallationTokenResult.Builder mo15566a(String str) {
            if (str != null) {
                this.f27515a = str;
                return this;
            }
            throw new NullPointerException("Null token");
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        /* renamed from: b */
        public InstallationTokenResult.Builder mo15565b(long j) {
            this.f27516b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        /* renamed from: a */
        public InstallationTokenResult.Builder mo15567a(long j) {
            this.f27517c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        /* renamed from: a */
        public InstallationTokenResult mo15568a() {
            String str = "";
            if (this.f27515a == null) {
                str = str + " token";
            }
            if (this.f27516b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f27517c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new AutoValue_InstallationTokenResult(this.f27515a, this.f27516b.longValue(), this.f27517c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_InstallationTokenResult(String str, long j, long j2) {
        this.f27512a = str;
        this.f27513b = j;
        this.f27514c = j2;
    }
}
