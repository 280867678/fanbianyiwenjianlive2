package com.google.firebase.installations.remote;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.installations.remote.TokenResult;

/* loaded from: classes2.dex */
public final class AutoValue_TokenResult extends TokenResult {

    /* renamed from: a */
    public final String f27591a;

    /* renamed from: b */
    public final long f27592b;

    /* renamed from: c */
    public final TokenResult.ResponseCode f27593c;

    /* loaded from: classes2.dex */
    static final class Builder extends TokenResult.Builder {

        /* renamed from: a */
        public String f27594a;

        /* renamed from: b */
        public Long f27595b;

        /* renamed from: c */
        public TokenResult.ResponseCode f27596c;

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        /* renamed from: a */
        public TokenResult.Builder mo15477a(String str) {
            this.f27594a = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        /* renamed from: a */
        public TokenResult.Builder mo15479a(long j) {
            this.f27595b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        /* renamed from: a */
        public TokenResult.Builder mo15478a(TokenResult.ResponseCode responseCode) {
            this.f27596c = responseCode;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        /* renamed from: a */
        public TokenResult mo15480a() {
            String str = "";
            if (this.f27595b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new AutoValue_TokenResult(this.f27594a, this.f27595b.longValue(), this.f27596c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @Nullable
    /* renamed from: b */
    public TokenResult.ResponseCode mo15483b() {
        return this.f27593c;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @Nullable
    /* renamed from: c */
    public String mo15482c() {
        return this.f27591a;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    @NonNull
    /* renamed from: d */
    public long mo15481d() {
        return this.f27592b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TokenResult)) {
            return false;
        }
        TokenResult tokenResult = (TokenResult) obj;
        String str = this.f27591a;
        if (str != null ? str.equals(tokenResult.mo15482c()) : tokenResult.mo15482c() == null) {
            if (this.f27592b == tokenResult.mo15481d()) {
                TokenResult.ResponseCode responseCode = this.f27593c;
                if (responseCode == null) {
                    if (tokenResult.mo15483b() == null) {
                        return true;
                    }
                } else if (responseCode.equals(tokenResult.mo15483b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f27591a;
        int i = 0;
        int hashCode = str == null ? 0 : str.hashCode();
        long j = this.f27592b;
        int i2 = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        TokenResult.ResponseCode responseCode = this.f27593c;
        if (responseCode != null) {
            i = responseCode.hashCode();
        }
        return i2 ^ i;
    }

    public String toString() {
        return "TokenResult{token=" + this.f27591a + ", tokenExpirationTimestamp=" + this.f27592b + ", responseCode=" + this.f27593c + "}";
    }

    public AutoValue_TokenResult(@Nullable String str, long j, @Nullable TokenResult.ResponseCode responseCode) {
        this.f27591a = str;
        this.f27592b = j;
        this.f27593c = responseCode;
    }
}
