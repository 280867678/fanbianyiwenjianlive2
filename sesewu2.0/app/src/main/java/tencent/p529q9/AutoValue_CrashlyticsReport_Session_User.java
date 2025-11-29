package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.v */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_User extends CrashlyticsReport.AbstractC4508e.AbstractC4529f {

    /* renamed from: a */
    public final String f18039a;

    public AutoValue_CrashlyticsReport_Session_User(String str, C4561a aVar) {
        this.f18039a = str;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4529f
    /* renamed from: a */
    public String mo4594a() {
        return this.f18039a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4529f) {
            return this.f18039a.equals(((CrashlyticsReport.AbstractC4508e.AbstractC4529f) obj).mo4594a());
        }
        return false;
    }

    public int hashCode() {
        return this.f18039a.hashCode() ^ 1000003;
    }

    public String toString() {
        return outline.m3653M(outline.m3646T("User{identifier="), this.f18039a, "}");
    }
}
