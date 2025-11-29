package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.h */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Application extends CrashlyticsReport.AbstractC4508e.AbstractC4509a {

    /* renamed from: a */
    public final String f17947a;

    /* renamed from: b */
    public final String f17948b;

    /* renamed from: c */
    public final String f17949c;

    /* renamed from: d */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4509a.AbstractC4510a f17950d = null;

    /* renamed from: e */
    public final String f17951e;

    /* renamed from: f */
    public final String f17952f;

    /* renamed from: g */
    public final String f17953g;

    public AutoValue_CrashlyticsReport_Session_Application(String str, String str2, String str3, CrashlyticsReport.AbstractC4508e.AbstractC4509a.AbstractC4510a aVar, String str4, String str5, String str6, C4543a aVar2) {
        this.f17947a = str;
        this.f17948b = str2;
        this.f17949c = str3;
        this.f17951e = str4;
        this.f17952f = str5;
        this.f17953g = str6;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4509a
    /* renamed from: a */
    public String mo4668a() {
        return this.f17952f;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4509a
    /* renamed from: b */
    public String mo4667b() {
        return this.f17953g;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4509a
    /* renamed from: c */
    public String mo4666c() {
        return this.f17949c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4509a
    /* renamed from: d */
    public String mo4665d() {
        return this.f17947a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4509a
    /* renamed from: e */
    public String mo4664e() {
        return this.f17951e;
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.AbstractC4508e.AbstractC4509a.AbstractC4510a aVar;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4509a)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4509a aVar2 = (CrashlyticsReport.AbstractC4508e.AbstractC4509a) obj;
        if (this.f17947a.equals(aVar2.mo4665d()) && this.f17948b.equals(aVar2.mo4662g()) && ((str = this.f17949c) != null ? str.equals(aVar2.mo4666c()) : aVar2.mo4666c() == null) && ((aVar = this.f17950d) != null ? aVar.equals(aVar2.mo4663f()) : aVar2.mo4663f() == null) && ((str2 = this.f17951e) != null ? str2.equals(aVar2.mo4664e()) : aVar2.mo4664e() == null) && ((str3 = this.f17952f) != null ? str3.equals(aVar2.mo4668a()) : aVar2.mo4668a() == null)) {
            String str4 = this.f17953g;
            if (str4 == null) {
                if (aVar2.mo4667b() == null) {
                    return true;
                }
            } else if (str4.equals(aVar2.mo4667b())) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4509a
    /* renamed from: f */
    public CrashlyticsReport.AbstractC4508e.AbstractC4509a.AbstractC4510a mo4663f() {
        return this.f17950d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4509a
    /* renamed from: g */
    public String mo4662g() {
        return this.f17948b;
    }

    public int hashCode() {
        int hashCode = (((this.f17947a.hashCode() ^ 1000003) * 1000003) ^ this.f17948b.hashCode()) * 1000003;
        String str = this.f17949c;
        int i = 0;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        CrashlyticsReport.AbstractC4508e.AbstractC4509a.AbstractC4510a aVar = this.f17950d;
        int hashCode3 = (hashCode2 ^ (aVar == null ? 0 : aVar.hashCode())) * 1000003;
        String str2 = this.f17951e;
        int hashCode4 = (hashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f17952f;
        int hashCode5 = (hashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f17953g;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode5 ^ i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Application{identifier=");
        T.append(this.f17947a);
        T.append(", version=");
        T.append(this.f17948b);
        T.append(", displayVersion=");
        T.append(this.f17949c);
        T.append(", organization=");
        T.append(this.f17950d);
        T.append(", installationUuid=");
        T.append(this.f17951e);
        T.append(", developmentPlatform=");
        T.append(this.f17952f);
        T.append(", developmentPlatformVersion=");
        return outline.m3653M(T, this.f17953g, "}");
    }
}
