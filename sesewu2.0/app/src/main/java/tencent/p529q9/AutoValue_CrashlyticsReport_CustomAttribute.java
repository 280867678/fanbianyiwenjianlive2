package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.d */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_CustomAttribute extends CrashlyticsReport.AbstractC4505c {

    /* renamed from: a */
    public final String f17919a;

    /* renamed from: b */
    public final String f17920b;

    public AutoValue_CrashlyticsReport_CustomAttribute(String str, String str2, C4538a aVar) {
        this.f17919a = str;
        this.f17920b = str2;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4505c
    /* renamed from: a */
    public String mo4688a() {
        return this.f17919a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4505c
    /* renamed from: b */
    public String mo4687b() {
        return this.f17920b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4505c)) {
            return false;
        }
        CrashlyticsReport.AbstractC4505c cVar = (CrashlyticsReport.AbstractC4505c) obj;
        return this.f17919a.equals(cVar.mo4688a()) && this.f17920b.equals(cVar.mo4687b());
    }

    public int hashCode() {
        return ((this.f17919a.hashCode() ^ 1000003) * 1000003) ^ this.f17920b.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("CustomAttribute{key=");
        T.append(this.f17919a);
        T.append(", value=");
        return outline.m3653M(T, this.f17920b, "}");
    }
}
