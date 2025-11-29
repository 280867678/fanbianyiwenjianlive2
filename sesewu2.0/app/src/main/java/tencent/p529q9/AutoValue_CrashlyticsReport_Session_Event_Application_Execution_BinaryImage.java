package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.n */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a {

    /* renamed from: a */
    public final long f17997a;

    /* renamed from: b */
    public final long f17998b;

    /* renamed from: c */
    public final String f17999c;

    /* renamed from: d */
    public final String f18000d;

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage(long j, long j2, String str, String str2, C4551a aVar) {
        this.f17997a = j;
        this.f17998b = j2;
        this.f17999c = str;
        this.f18000d = str2;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a
    /* renamed from: a */
    public long mo4627a() {
        return this.f17997a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a
    /* renamed from: b */
    public String mo4626b() {
        return this.f17999c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a
    /* renamed from: c */
    public long mo4625c() {
        return this.f17998b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a
    /* renamed from: d */
    public String mo4624d() {
        return this.f18000d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a aVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a) obj;
        if (this.f17997a == aVar.mo4627a() && this.f17998b == aVar.mo4625c() && this.f17999c.equals(aVar.mo4626b())) {
            String str = this.f18000d;
            if (str == null) {
                if (aVar.mo4624d() == null) {
                    return true;
                }
            } else if (str.equals(aVar.mo4624d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f17997a;
        long j2 = this.f17998b;
        int hashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f17999c.hashCode()) * 1000003;
        String str = this.f18000d;
        return hashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BinaryImage{baseAddress=");
        T.append(this.f17997a);
        T.append(", size=");
        T.append(this.f17998b);
        T.append(", name=");
        T.append(this.f17999c);
        T.append(", uuid=");
        return outline.m3653M(T, this.f18000d, "}");
    }
}
