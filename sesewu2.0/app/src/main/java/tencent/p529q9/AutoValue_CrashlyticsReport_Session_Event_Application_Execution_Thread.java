package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.q */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d {

    /* renamed from: a */
    public final String f18009a;

    /* renamed from: b */
    public final int f18010b;

    /* renamed from: c */
    public final C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a> f18011c;

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread(String str, int i, C4532b0 b0Var, C4554a aVar) {
        this.f18009a = str;
        this.f18010b = i;
        this.f18011c = b0Var;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d
    /* renamed from: a */
    public C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a> mo4615a() {
        return this.f18011c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d
    /* renamed from: b */
    public int mo4614b() {
        return this.f18010b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d
    /* renamed from: c */
    public String mo4613c() {
        return this.f18009a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d dVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d) obj;
        return this.f18009a.equals(dVar.mo4613c()) && this.f18010b == dVar.mo4614b() && this.f18011c.equals(dVar.mo4615a());
    }

    public int hashCode() {
        return ((((this.f18009a.hashCode() ^ 1000003) * 1000003) ^ this.f18010b) * 1000003) ^ this.f18011c.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Thread{name=");
        T.append(this.f18009a);
        T.append(", importance=");
        T.append(this.f18010b);
        T.append(", frames=");
        T.append(this.f18011c);
        T.append("}");
        return T.toString();
    }
}
