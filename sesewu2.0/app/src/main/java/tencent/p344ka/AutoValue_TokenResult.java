package tencent.p344ka;

import tencent.p344ka.TokenResult;
import tencent.p583s1.outline;

/* renamed from: tencent.ka.b */
/* loaded from: classes.dex */
public final class AutoValue_TokenResult extends TokenResult {

    /* renamed from: a */
    public final String f12753a;

    /* renamed from: b */
    public final long f12754b;

    /* renamed from: c */
    public final TokenResult.EnumC2885b f12755c;

    /* compiled from: AutoValue_TokenResult.java */
    /* renamed from: tencent.ka.b$b */
    /* loaded from: classes.dex */
    public static final class C2882b extends TokenResult.AbstractC2884a {

        /* renamed from: a */
        public String f12756a;

        /* renamed from: b */
        public Long f12757b;

        /* renamed from: c */
        public TokenResult.EnumC2885b f12758c;

        @Override // tencent.p344ka.TokenResult.AbstractC2884a
        /* renamed from: a */
        public TokenResult mo7376a() {
            String str = this.f12757b == null ? " tokenExpirationTimestamp" : "";
            if (str.isEmpty()) {
                return new AutoValue_TokenResult(this.f12756a, this.f12757b.longValue(), this.f12758c, null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }

        @Override // tencent.p344ka.TokenResult.AbstractC2884a
        /* renamed from: b */
        public TokenResult.AbstractC2884a mo7375b(long j) {
            this.f12757b = Long.valueOf(j);
            return this;
        }
    }

    public AutoValue_TokenResult(String str, long j, TokenResult.EnumC2885b bVar, C2881a aVar) {
        this.f12753a = str;
        this.f12754b = j;
        this.f12755c = bVar;
    }

    @Override // tencent.p344ka.TokenResult
    /* renamed from: b */
    public TokenResult.EnumC2885b mo7379b() {
        return this.f12755c;
    }

    @Override // tencent.p344ka.TokenResult
    /* renamed from: c */
    public String mo7378c() {
        return this.f12753a;
    }

    @Override // tencent.p344ka.TokenResult
    /* renamed from: d */
    public long mo7377d() {
        return this.f12754b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TokenResult)) {
            return false;
        }
        TokenResult fVar = (TokenResult) obj;
        String str = this.f12753a;
        if (str != null ? str.equals(fVar.mo7378c()) : fVar.mo7378c() == null) {
            if (this.f12754b == fVar.mo7377d()) {
                TokenResult.EnumC2885b bVar = this.f12755c;
                if (bVar == null) {
                    if (fVar.mo7379b() == null) {
                        return true;
                    }
                } else if (bVar.equals(fVar.mo7379b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f12753a;
        int i = 0;
        int hashCode = str == null ? 0 : str.hashCode();
        long j = this.f12754b;
        int i2 = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        TokenResult.EnumC2885b bVar = this.f12755c;
        if (bVar != null) {
            i = bVar.hashCode();
        }
        return i2 ^ i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TokenResult{token=");
        T.append(this.f12753a);
        T.append(", tokenExpirationTimestamp=");
        T.append(this.f12754b);
        T.append(", responseCode=");
        T.append(this.f12755c);
        T.append("}");
        return T.toString();
    }
}
