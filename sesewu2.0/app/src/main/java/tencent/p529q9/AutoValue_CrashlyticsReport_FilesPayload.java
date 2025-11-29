package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.e */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_FilesPayload extends CrashlyticsReport.AbstractC4506d {

    /* renamed from: a */
    public final C4532b0<CrashlyticsReport.AbstractC4506d.AbstractC4507a> f17921a;

    /* renamed from: b */
    public final String f17922b;

    public AutoValue_CrashlyticsReport_FilesPayload(C4532b0 b0Var, String str, C4539a aVar) {
        this.f17921a = b0Var;
        this.f17922b = str;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4506d
    /* renamed from: a */
    public C4532b0<CrashlyticsReport.AbstractC4506d.AbstractC4507a> mo4686a() {
        return this.f17921a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4506d
    /* renamed from: b */
    public String mo4685b() {
        return this.f17922b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4506d)) {
            return false;
        }
        CrashlyticsReport.AbstractC4506d dVar = (CrashlyticsReport.AbstractC4506d) obj;
        if (this.f17921a.equals(dVar.mo4686a())) {
            String str = this.f17922b;
            if (str == null) {
                if (dVar.mo4685b() == null) {
                    return true;
                }
            } else if (str.equals(dVar.mo4685b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f17921a.hashCode() ^ 1000003) * 1000003;
        String str = this.f17922b;
        return hashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FilesPayload{files=");
        T.append(this.f17921a);
        T.append(", orgId=");
        return outline.m3653M(T, this.f17922b, "}");
    }
}
