package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.u */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_OperatingSystem extends CrashlyticsReport.AbstractC4508e.AbstractC4528e {

    /* renamed from: a */
    public final int f18035a;

    /* renamed from: b */
    public final String f18036b;

    /* renamed from: c */
    public final String f18037c;

    /* renamed from: d */
    public final boolean f18038d;

    public AutoValue_CrashlyticsReport_Session_OperatingSystem(int i, String str, String str2, boolean z, C4560a aVar) {
        this.f18035a = i;
        this.f18036b = str;
        this.f18037c = str2;
        this.f18038d = z;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4528e
    /* renamed from: a */
    public String mo4598a() {
        return this.f18037c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4528e
    /* renamed from: b */
    public int mo4597b() {
        return this.f18035a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4528e
    /* renamed from: c */
    public String mo4596c() {
        return this.f18036b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4528e
    /* renamed from: d */
    public boolean mo4595d() {
        return this.f18038d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4528e)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4528e eVar = (CrashlyticsReport.AbstractC4508e.AbstractC4528e) obj;
        return this.f18035a == eVar.mo4597b() && this.f18036b.equals(eVar.mo4596c()) && this.f18037c.equals(eVar.mo4598a()) && this.f18038d == eVar.mo4595d();
    }

    public int hashCode() {
        return ((((((this.f18035a ^ 1000003) * 1000003) ^ this.f18036b.hashCode()) * 1000003) ^ this.f18037c.hashCode()) * 1000003) ^ (this.f18038d ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("OperatingSystem{platform=");
        T.append(this.f18035a);
        T.append(", version=");
        T.append(this.f18036b);
        T.append(", buildVersion=");
        T.append(this.f18037c);
        T.append(", jailbroken=");
        T.append(this.f18038d);
        T.append("}");
        return T.toString();
    }
}
