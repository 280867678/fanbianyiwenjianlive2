package tencent.p344ka;

import tencent.p344ka.InstallationResponse;
import tencent.p583s1.outline;

/* renamed from: tencent.ka.a */
/* loaded from: classes.dex */
public final class AutoValue_InstallationResponse extends InstallationResponse {

    /* renamed from: a */
    public final String f12748a;

    /* renamed from: b */
    public final String f12749b;

    /* renamed from: c */
    public final String f12750c;

    /* renamed from: d */
    public final TokenResult f12751d;

    /* renamed from: e */
    public final InstallationResponse.EnumC2883a f12752e;

    public AutoValue_InstallationResponse(String str, String str2, String str3, TokenResult fVar, InstallationResponse.EnumC2883a aVar, C2880a aVar2) {
        this.f12748a = str;
        this.f12749b = str2;
        this.f12750c = str3;
        this.f12751d = fVar;
        this.f12752e = aVar;
    }

    @Override // tencent.p344ka.InstallationResponse
    /* renamed from: a */
    public TokenResult mo7387a() {
        return this.f12751d;
    }

    @Override // tencent.p344ka.InstallationResponse
    /* renamed from: b */
    public String mo7386b() {
        return this.f12749b;
    }

    @Override // tencent.p344ka.InstallationResponse
    /* renamed from: c */
    public String mo7385c() {
        return this.f12750c;
    }

    @Override // tencent.p344ka.InstallationResponse
    /* renamed from: d */
    public InstallationResponse.EnumC2883a mo7384d() {
        return this.f12752e;
    }

    @Override // tencent.p344ka.InstallationResponse
    /* renamed from: e */
    public String mo7383e() {
        return this.f12748a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallationResponse)) {
            return false;
        }
        InstallationResponse dVar = (InstallationResponse) obj;
        String str = this.f12748a;
        if (str != null ? str.equals(dVar.mo7383e()) : dVar.mo7383e() == null) {
            String str2 = this.f12749b;
            if (str2 != null ? str2.equals(dVar.mo7386b()) : dVar.mo7386b() == null) {
                String str3 = this.f12750c;
                if (str3 != null ? str3.equals(dVar.mo7385c()) : dVar.mo7385c() == null) {
                    TokenResult fVar = this.f12751d;
                    if (fVar != null ? fVar.equals(dVar.mo7387a()) : dVar.mo7387a() == null) {
                        InstallationResponse.EnumC2883a aVar = this.f12752e;
                        if (aVar == null) {
                            if (dVar.mo7384d() == null) {
                                return true;
                            }
                        } else if (aVar.equals(dVar.mo7384d())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f12748a;
        int i = 0;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f12749b;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f12750c;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        TokenResult fVar = this.f12751d;
        int hashCode4 = (hashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        InstallationResponse.EnumC2883a aVar = this.f12752e;
        if (aVar != null) {
            i = aVar.hashCode();
        }
        return hashCode4 ^ i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("InstallationResponse{uri=");
        T.append(this.f12748a);
        T.append(", fid=");
        T.append(this.f12749b);
        T.append(", refreshToken=");
        T.append(this.f12750c);
        T.append(", authToken=");
        T.append(this.f12751d);
        T.append(", responseCode=");
        T.append(this.f12752e);
        T.append("}");
        return T.toString();
    }
}
