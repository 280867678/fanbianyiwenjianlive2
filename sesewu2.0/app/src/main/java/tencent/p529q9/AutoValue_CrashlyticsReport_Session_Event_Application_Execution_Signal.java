package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.p */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c {

    /* renamed from: a */
    public final String f18006a;

    /* renamed from: b */
    public final String f18007b;

    /* renamed from: c */
    public final long f18008c;

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal(String str, String str2, long j, C4553a aVar) {
        this.f18006a = str;
        this.f18007b = str2;
        this.f18008c = j;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c
    /* renamed from: a */
    public long mo4618a() {
        return this.f18008c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c
    /* renamed from: b */
    public String mo4617b() {
        return this.f18007b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c
    /* renamed from: c */
    public String mo4616c() {
        return this.f18006a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c cVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c) obj;
        return this.f18006a.equals(cVar.mo4616c()) && this.f18007b.equals(cVar.mo4617b()) && this.f18008c == cVar.mo4618a();
    }

    public int hashCode() {
        long j = this.f18008c;
        return ((((this.f18006a.hashCode() ^ 1000003) * 1000003) ^ this.f18007b.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Signal{name=");
        T.append(this.f18006a);
        T.append(", code=");
        T.append(this.f18007b);
        T.append(", address=");
        T.append(this.f18008c);
        T.append("}");
        return T.toString();
    }
}
