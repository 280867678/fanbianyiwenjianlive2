package tencent.p529q9;

import java.util.Objects;
import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.k */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event extends CrashlyticsReport.AbstractC4508e.AbstractC4514d {

    /* renamed from: a */
    public final long f17972a;

    /* renamed from: b */
    public final String f17973b;

    /* renamed from: c */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a f17974c;

    /* renamed from: d */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c f17975d;

    /* renamed from: e */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d f17976e;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    /* renamed from: tencent.q9.k$b */
    /* loaded from: classes.dex */
    public static final class C4547b extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4524b {

        /* renamed from: a */
        public Long f17977a;

        /* renamed from: b */
        public String f17978b;

        /* renamed from: c */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a f17979c;

        /* renamed from: d */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c f17980d;

        /* renamed from: e */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d f17981e;

        public C4547b() {
        }

        @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4524b
        /* renamed from: a */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d mo4644a() {
            String str = this.f17977a == null ? " timestamp" : "";
            if (this.f17978b == null) {
                str = outline.m3662D(str, " type");
            }
            if (this.f17979c == null) {
                str = outline.m3662D(str, " app");
            }
            if (this.f17980d == null) {
                str = outline.m3662D(str, " device");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event(this.f17977a.longValue(), this.f17978b, this.f17979c, this.f17980d, this.f17981e, null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }

        @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4524b
        /* renamed from: b */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4524b mo4643b(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a aVar) {
            this.f17979c = aVar;
            return this;
        }

        /* renamed from: c */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4524b m4642c(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c cVar) {
            this.f17980d = cVar;
            return this;
        }

        /* renamed from: d */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4524b m4641d(long j) {
            this.f17977a = Long.valueOf(j);
            return this;
        }

        /* renamed from: e */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4524b m4640e(String str) {
            Objects.requireNonNull(str, "Null type");
            this.f17978b = str;
            return this;
        }

        public C4547b(CrashlyticsReport.AbstractC4508e.AbstractC4514d dVar, C4546a aVar) {
            AutoValue_CrashlyticsReport_Session_Event kVar = (AutoValue_CrashlyticsReport_Session_Event) dVar;
            this.f17977a = Long.valueOf(kVar.f17972a);
            this.f17978b = kVar.f17973b;
            this.f17979c = kVar.f17974c;
            this.f17980d = kVar.f17975d;
            this.f17981e = kVar.f17976e;
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event(long j, String str, CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a aVar, CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c cVar, CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d dVar, C4546a aVar2) {
        this.f17972a = j;
        this.f17973b = str;
        this.f17974c = aVar;
        this.f17975d = cVar;
        this.f17976e = dVar;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d
    /* renamed from: a */
    public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a mo4650a() {
        return this.f17974c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d
    /* renamed from: b */
    public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c mo4649b() {
        return this.f17975d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d
    /* renamed from: c */
    public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d mo4648c() {
        return this.f17976e;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d
    /* renamed from: d */
    public long mo4647d() {
        return this.f17972a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d
    /* renamed from: e */
    public String mo4646e() {
        return this.f17973b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d dVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d) obj;
        if (this.f17972a == dVar.mo4647d() && this.f17973b.equals(dVar.mo4646e()) && this.f17974c.equals(dVar.mo4650a()) && this.f17975d.equals(dVar.mo4649b())) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d dVar2 = this.f17976e;
            if (dVar2 == null) {
                if (dVar.mo4648c() == null) {
                    return true;
                }
            } else if (dVar2.equals(dVar.mo4648c())) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d
    /* renamed from: f */
    public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4524b mo4645f() {
        return new C4547b(this, null);
    }

    public int hashCode() {
        long j = this.f17972a;
        int hashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f17973b.hashCode()) * 1000003) ^ this.f17974c.hashCode()) * 1000003) ^ this.f17975d.hashCode()) * 1000003;
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d dVar = this.f17976e;
        return hashCode ^ (dVar == null ? 0 : dVar.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Event{timestamp=");
        T.append(this.f17972a);
        T.append(", type=");
        T.append(this.f17973b);
        T.append(", app=");
        T.append(this.f17974c);
        T.append(", device=");
        T.append(this.f17975d);
        T.append(", log=");
        T.append(this.f17976e);
        T.append("}");
        return T.toString();
    }
}
