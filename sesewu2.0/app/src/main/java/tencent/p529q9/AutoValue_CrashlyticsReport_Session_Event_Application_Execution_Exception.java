package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.o */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b {

    /* renamed from: a */
    public final String f18001a;

    /* renamed from: b */
    public final String f18002b;

    /* renamed from: c */
    public final C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a> f18003c;

    /* renamed from: d */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b f18004d;

    /* renamed from: e */
    public final int f18005e;

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception(String str, String str2, C4532b0 b0Var, CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar, int i, C4552a aVar) {
        this.f18001a = str;
        this.f18002b = str2;
        this.f18003c = b0Var;
        this.f18004d = bVar;
        this.f18005e = i;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b
    /* renamed from: a */
    public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b mo4623a() {
        return this.f18004d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b
    /* renamed from: b */
    public C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a> mo4622b() {
        return this.f18003c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b
    /* renamed from: c */
    public int mo4621c() {
        return this.f18005e;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b
    /* renamed from: d */
    public String mo4620d() {
        return this.f18002b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b
    /* renamed from: e */
    public String mo4619e() {
        return this.f18001a;
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar2 = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b) obj;
        return this.f18001a.equals(bVar2.mo4619e()) && ((str = this.f18002b) != null ? str.equals(bVar2.mo4620d()) : bVar2.mo4620d() == null) && this.f18003c.equals(bVar2.mo4622b()) && ((bVar = this.f18004d) != null ? bVar.equals(bVar2.mo4623a()) : bVar2.mo4623a() == null) && this.f18005e == bVar2.mo4621c();
    }

    public int hashCode() {
        int hashCode = (this.f18001a.hashCode() ^ 1000003) * 1000003;
        String str = this.f18002b;
        int i = 0;
        int hashCode2 = (((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f18003c.hashCode()) * 1000003;
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar = this.f18004d;
        if (bVar != null) {
            i = bVar.hashCode();
        }
        return ((hashCode2 ^ i) * 1000003) ^ this.f18005e;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Exception{type=");
        T.append(this.f18001a);
        T.append(", reason=");
        T.append(this.f18002b);
        T.append(", frames=");
        T.append(this.f18003c);
        T.append(", causedBy=");
        T.append(this.f18004d);
        T.append(", overflowCount=");
        return outline.m3656J(T, this.f18005e, "}");
    }
}
