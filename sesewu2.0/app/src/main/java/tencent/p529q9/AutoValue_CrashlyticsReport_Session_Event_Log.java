package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.t */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Log extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d {

    /* renamed from: a */
    public final String f18034a;

    public AutoValue_CrashlyticsReport_Session_Event_Log(String str, C4559a aVar) {
        this.f18034a = str;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d
    /* renamed from: a */
    public String mo4599a() {
        return this.f18034a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d) {
            return this.f18034a.equals(((CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d) obj).mo4599a());
        }
        return false;
    }

    public int hashCode() {
        return this.f18034a.hashCode() ^ 1000003;
    }

    public String toString() {
        return outline.m3653M(outline.m3646T("Log{content="), this.f18034a, "}");
    }
}
