package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.r */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a {

    /* renamed from: a */
    public final long f18012a;

    /* renamed from: b */
    public final String f18013b;

    /* renamed from: c */
    public final String f18014c;

    /* renamed from: d */
    public final long f18015d;

    /* renamed from: e */
    public final int f18016e;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    /* renamed from: tencent.q9.r$b */
    /* loaded from: classes.dex */
    public static final class C4556b extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a.AbstractC4523a {

        /* renamed from: a */
        public Long f18017a;

        /* renamed from: b */
        public String f18018b;

        /* renamed from: c */
        public String f18019c;

        /* renamed from: d */
        public Long f18020d;

        /* renamed from: e */
        public Integer f18021e;

        /* renamed from: a */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a m4607a() {
            String str = this.f18017a == null ? " pc" : "";
            if (this.f18018b == null) {
                str = outline.m3662D(str, " symbol");
            }
            if (this.f18020d == null) {
                str = outline.m3662D(str, " offset");
            }
            if (this.f18021e == null) {
                str = outline.m3662D(str, " importance");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame(this.f18017a.longValue(), this.f18018b, this.f18019c, this.f18020d.longValue(), this.f18021e.intValue(), null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame(long j, String str, String str2, long j2, int i, C4555a aVar) {
        this.f18012a = j;
        this.f18013b = str;
        this.f18014c = str2;
        this.f18015d = j2;
        this.f18016e = i;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a
    /* renamed from: a */
    public String mo4612a() {
        return this.f18014c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a
    /* renamed from: b */
    public int mo4611b() {
        return this.f18016e;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a
    /* renamed from: c */
    public long mo4610c() {
        return this.f18015d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a
    /* renamed from: d */
    public long mo4609d() {
        return this.f18012a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a
    /* renamed from: e */
    public String mo4608e() {
        return this.f18013b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a aVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a) obj;
        return this.f18012a == aVar.mo4609d() && this.f18013b.equals(aVar.mo4608e()) && ((str = this.f18014c) != null ? str.equals(aVar.mo4612a()) : aVar.mo4612a() == null) && this.f18015d == aVar.mo4610c() && this.f18016e == aVar.mo4611b();
    }

    public int hashCode() {
        long j = this.f18012a;
        int hashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f18013b.hashCode()) * 1000003;
        String str = this.f18014c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j2 = this.f18015d;
        return ((((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f18016e;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Frame{pc=");
        T.append(this.f18012a);
        T.append(", symbol=");
        T.append(this.f18013b);
        T.append(", file=");
        T.append(this.f18014c);
        T.append(", offset=");
        T.append(this.f18015d);
        T.append(", importance=");
        return outline.m3656J(T, this.f18016e, "}");
    }
}
