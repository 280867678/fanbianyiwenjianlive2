package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.m */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b {

    /* renamed from: a */
    public final C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d> f17992a;

    /* renamed from: b */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b f17993b;

    /* renamed from: c */
    public final CrashlyticsReport.AbstractC4502a f17994c;

    /* renamed from: d */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c f17995d;

    /* renamed from: e */
    public final C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a> f17996e;

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution(C4532b0 b0Var, CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar, CrashlyticsReport.AbstractC4502a aVar, CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c cVar, C4532b0 b0Var2, C4550a aVar2) {
        this.f17992a = b0Var;
        this.f17993b = bVar;
        this.f17994c = aVar;
        this.f17995d = cVar;
        this.f17996e = b0Var2;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b
    /* renamed from: a */
    public CrashlyticsReport.AbstractC4502a mo4632a() {
        return this.f17994c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b
    /* renamed from: b */
    public C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a> mo4631b() {
        return this.f17996e;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b
    /* renamed from: c */
    public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b mo4630c() {
        return this.f17993b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b
    /* renamed from: d */
    public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c mo4629d() {
        return this.f17995d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b
    /* renamed from: e */
    public C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d> mo4628e() {
        return this.f17992a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b bVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b) obj;
        C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d> b0Var = this.f17992a;
        if (b0Var != null ? b0Var.equals(bVar.mo4628e()) : bVar.mo4628e() == null) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar2 = this.f17993b;
            if (bVar2 != null ? bVar2.equals(bVar.mo4630c()) : bVar.mo4630c() == null) {
                CrashlyticsReport.AbstractC4502a aVar = this.f17994c;
                if (aVar != null ? aVar.equals(bVar.mo4632a()) : bVar.mo4632a() == null) {
                    if (this.f17995d.equals(bVar.mo4629d()) && this.f17996e.equals(bVar.mo4631b())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d> b0Var = this.f17992a;
        int i = 0;
        int hashCode = ((b0Var == null ? 0 : b0Var.hashCode()) ^ 1000003) * 1000003;
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar = this.f17993b;
        int hashCode2 = (hashCode ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        CrashlyticsReport.AbstractC4502a aVar = this.f17994c;
        if (aVar != null) {
            i = aVar.hashCode();
        }
        return ((((hashCode2 ^ i) * 1000003) ^ this.f17995d.hashCode()) * 1000003) ^ this.f17996e.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Execution{threads=");
        T.append(this.f17992a);
        T.append(", exception=");
        T.append(this.f17993b);
        T.append(", appExitInfo=");
        T.append(this.f17994c);
        T.append(", signal=");
        T.append(this.f17995d);
        T.append(", binaries=");
        T.append(this.f17996e);
        T.append("}");
        return T.toString();
    }
}
