package com.google.firebase.installations.remote;

import androidx.annotation.Nullable;
import com.google.firebase.installations.remote.InstallationResponse;

/* loaded from: classes2.dex */
public final class AutoValue_InstallationResponse extends InstallationResponse {

    /* renamed from: a */
    public final String f27581a;

    /* renamed from: b */
    public final String f27582b;

    /* renamed from: c */
    public final String f27583c;

    /* renamed from: d */
    public final TokenResult f27584d;

    /* renamed from: e */
    public final InstallationResponse.ResponseCode f27585e;

    /* loaded from: classes2.dex */
    static final class Builder extends InstallationResponse.Builder {

        /* renamed from: a */
        public String f27586a;

        /* renamed from: b */
        public String f27587b;

        /* renamed from: c */
        public String f27588c;

        /* renamed from: d */
        public TokenResult f27589d;

        /* renamed from: e */
        public InstallationResponse.ResponseCode f27590e;

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* renamed from: a */
        public InstallationResponse.Builder mo15487a(String str) {
            this.f27587b = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* renamed from: b */
        public InstallationResponse.Builder mo15486b(String str) {
            this.f27588c = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* renamed from: c */
        public InstallationResponse.Builder mo15485c(String str) {
            this.f27586a = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* renamed from: a */
        public InstallationResponse.Builder mo15488a(TokenResult tokenResult) {
            this.f27589d = tokenResult;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* renamed from: a */
        public InstallationResponse.Builder mo15489a(InstallationResponse.ResponseCode responseCode) {
            this.f27590e = responseCode;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* renamed from: a */
        public InstallationResponse mo15490a() {
            return new AutoValue_InstallationResponse(this.f27586a, this.f27587b, this.f27588c, this.f27589d, this.f27590e);
        }
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    /* renamed from: b */
    public TokenResult mo15495b() {
        return this.f27584d;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    /* renamed from: c */
    public String mo15494c() {
        return this.f27582b;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    /* renamed from: d */
    public String mo15493d() {
        return this.f27583c;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    /* renamed from: e */
    public InstallationResponse.ResponseCode mo15492e() {
        return this.f27585e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallationResponse)) {
            return false;
        }
        InstallationResponse installationResponse = (InstallationResponse) obj;
        String str = this.f27581a;
        if (str != null ? str.equals(installationResponse.mo15491f()) : installationResponse.mo15491f() == null) {
            String str2 = this.f27582b;
            if (str2 != null ? str2.equals(installationResponse.mo15494c()) : installationResponse.mo15494c() == null) {
                String str3 = this.f27583c;
                if (str3 != null ? str3.equals(installationResponse.mo15493d()) : installationResponse.mo15493d() == null) {
                    TokenResult tokenResult = this.f27584d;
                    if (tokenResult != null ? tokenResult.equals(installationResponse.mo15495b()) : installationResponse.mo15495b() == null) {
                        InstallationResponse.ResponseCode responseCode = this.f27585e;
                        if (responseCode == null) {
                            if (installationResponse.mo15492e() == null) {
                                return true;
                            }
                        } else if (responseCode.equals(installationResponse.mo15492e())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    @Nullable
    /* renamed from: f */
    public String mo15491f() {
        return this.f27581a;
    }

    public int hashCode() {
        String str = this.f27581a;
        int i = 0;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f27582b;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f27583c;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        TokenResult tokenResult = this.f27584d;
        int hashCode4 = (hashCode3 ^ (tokenResult == null ? 0 : tokenResult.hashCode())) * 1000003;
        InstallationResponse.ResponseCode responseCode = this.f27585e;
        if (responseCode != null) {
            i = responseCode.hashCode();
        }
        return hashCode4 ^ i;
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f27581a + ", fid=" + this.f27582b + ", refreshToken=" + this.f27583c + ", authToken=" + this.f27584d + ", responseCode=" + this.f27585e + "}";
    }

    public AutoValue_InstallationResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable TokenResult tokenResult, @Nullable InstallationResponse.ResponseCode responseCode) {
        this.f27581a = str;
        this.f27582b = str2;
        this.f27583c = str3;
        this.f27584d = tokenResult;
        this.f27585e = responseCode;
    }
}
