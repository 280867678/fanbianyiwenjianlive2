package tencent.p276i4;

import tencent.p583s1.outline;

/* renamed from: tencent.i4.h */
/* loaded from: classes.dex */
public final class AutoValue_AndroidClientInfo extends AndroidClientInfo {

    /* renamed from: a */
    public final Integer f10548a;

    /* renamed from: b */
    public final String f10549b;

    /* renamed from: c */
    public final String f10550c;

    /* renamed from: d */
    public final String f10551d;

    /* renamed from: e */
    public final String f10552e;

    /* renamed from: f */
    public final String f10553f;

    /* renamed from: g */
    public final String f10554g;

    /* renamed from: h */
    public final String f10555h;

    /* renamed from: i */
    public final String f10556i;

    /* renamed from: j */
    public final String f10557j;

    /* renamed from: k */
    public final String f10558k;

    /* renamed from: l */
    public final String f10559l;

    public AutoValue_AndroidClientInfo(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, C2361a aVar) {
        this.f10548a = num;
        this.f10549b = str;
        this.f10550c = str2;
        this.f10551d = str3;
        this.f10552e = str4;
        this.f10553f = str5;
        this.f10554g = str6;
        this.f10555h = str7;
        this.f10556i = str8;
        this.f10557j = str9;
        this.f10558k = str10;
        this.f10559l = str11;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: a */
    public String mo8199a() {
        return this.f10559l;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: b */
    public String mo8198b() {
        return this.f10557j;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: c */
    public String mo8197c() {
        return this.f10551d;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: d */
    public String mo8196d() {
        return this.f10555h;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: e */
    public String mo8195e() {
        return this.f10550c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AndroidClientInfo)) {
            return false;
        }
        AndroidClientInfo aVar = (AndroidClientInfo) obj;
        Integer num = this.f10548a;
        if (num != null ? num.equals(aVar.mo8188l()) : aVar.mo8188l() == null) {
            String str = this.f10549b;
            if (str != null ? str.equals(aVar.mo8191i()) : aVar.mo8191i() == null) {
                String str2 = this.f10550c;
                if (str2 != null ? str2.equals(aVar.mo8195e()) : aVar.mo8195e() == null) {
                    String str3 = this.f10551d;
                    if (str3 != null ? str3.equals(aVar.mo8197c()) : aVar.mo8197c() == null) {
                        String str4 = this.f10552e;
                        if (str4 != null ? str4.equals(aVar.mo8189k()) : aVar.mo8189k() == null) {
                            String str5 = this.f10553f;
                            if (str5 != null ? str5.equals(aVar.mo8190j()) : aVar.mo8190j() == null) {
                                String str6 = this.f10554g;
                                if (str6 != null ? str6.equals(aVar.mo8193g()) : aVar.mo8193g() == null) {
                                    String str7 = this.f10555h;
                                    if (str7 != null ? str7.equals(aVar.mo8196d()) : aVar.mo8196d() == null) {
                                        String str8 = this.f10556i;
                                        if (str8 != null ? str8.equals(aVar.mo8194f()) : aVar.mo8194f() == null) {
                                            String str9 = this.f10557j;
                                            if (str9 != null ? str9.equals(aVar.mo8198b()) : aVar.mo8198b() == null) {
                                                String str10 = this.f10558k;
                                                if (str10 != null ? str10.equals(aVar.mo8192h()) : aVar.mo8192h() == null) {
                                                    String str11 = this.f10559l;
                                                    if (str11 == null) {
                                                        if (aVar.mo8199a() == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(aVar.mo8199a())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: f */
    public String mo8194f() {
        return this.f10556i;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: g */
    public String mo8193g() {
        return this.f10554g;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: h */
    public String mo8192h() {
        return this.f10558k;
    }

    public int hashCode() {
        Integer num = this.f10548a;
        int i = 0;
        int hashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f10549b;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f10550c;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f10551d;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f10552e;
        int hashCode5 = (hashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f10553f;
        int hashCode6 = (hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f10554g;
        int hashCode7 = (hashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f10555h;
        int hashCode8 = (hashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f10556i;
        int hashCode9 = (hashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f10557j;
        int hashCode10 = (hashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f10558k;
        int hashCode11 = (hashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f10559l;
        if (str11 != null) {
            i = str11.hashCode();
        }
        return hashCode11 ^ i;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: i */
    public String mo8191i() {
        return this.f10549b;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: j */
    public String mo8190j() {
        return this.f10553f;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: k */
    public String mo8189k() {
        return this.f10552e;
    }

    @Override // tencent.p276i4.AndroidClientInfo
    /* renamed from: l */
    public Integer mo8188l() {
        return this.f10548a;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AndroidClientInfo{sdkVersion=");
        T.append(this.f10548a);
        T.append(", model=");
        T.append(this.f10549b);
        T.append(", hardware=");
        T.append(this.f10550c);
        T.append(", device=");
        T.append(this.f10551d);
        T.append(", product=");
        T.append(this.f10552e);
        T.append(", osBuild=");
        T.append(this.f10553f);
        T.append(", manufacturer=");
        T.append(this.f10554g);
        T.append(", fingerprint=");
        T.append(this.f10555h);
        T.append(", locale=");
        T.append(this.f10556i);
        T.append(", country=");
        T.append(this.f10557j);
        T.append(", mccMnc=");
        T.append(this.f10558k);
        T.append(", applicationBuild=");
        return outline.m3653M(T, this.f10559l, "}");
    }
}
