package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.g */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session extends CrashlyticsReport.AbstractC4508e {

    /* renamed from: a */
    public final String f17925a;

    /* renamed from: b */
    public final String f17926b;

    /* renamed from: c */
    public final long f17927c;

    /* renamed from: d */
    public final Long f17928d;

    /* renamed from: e */
    public final boolean f17929e;

    /* renamed from: f */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4509a f17930f;

    /* renamed from: g */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4529f f17931g;

    /* renamed from: h */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4528e f17932h;

    /* renamed from: i */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4512c f17933i;

    /* renamed from: j */
    public final C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d> f17934j;

    /* renamed from: k */
    public final int f17935k;

    /* compiled from: AutoValue_CrashlyticsReport_Session.java */
    /* renamed from: tencent.q9.g$b */
    /* loaded from: classes.dex */
    public static final class C4542b extends CrashlyticsReport.AbstractC4508e.AbstractC4511b {

        /* renamed from: a */
        public String f17936a;

        /* renamed from: b */
        public String f17937b;

        /* renamed from: c */
        public Long f17938c;

        /* renamed from: d */
        public Long f17939d;

        /* renamed from: e */
        public Boolean f17940e;

        /* renamed from: f */
        public CrashlyticsReport.AbstractC4508e.AbstractC4509a f17941f;

        /* renamed from: g */
        public CrashlyticsReport.AbstractC4508e.AbstractC4529f f17942g;

        /* renamed from: h */
        public CrashlyticsReport.AbstractC4508e.AbstractC4528e f17943h;

        /* renamed from: i */
        public CrashlyticsReport.AbstractC4508e.AbstractC4512c f17944i;

        /* renamed from: j */
        public C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d> f17945j;

        /* renamed from: k */
        public Integer f17946k;

        public C4542b() {
        }

        @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4511b
        /* renamed from: a */
        public CrashlyticsReport.AbstractC4508e mo4670a() {
            String str = this.f17936a == null ? " generator" : "";
            if (this.f17937b == null) {
                str = outline.m3662D(str, " identifier");
            }
            if (this.f17938c == null) {
                str = outline.m3662D(str, " startedAt");
            }
            if (this.f17940e == null) {
                str = outline.m3662D(str, " crashed");
            }
            if (this.f17941f == null) {
                str = outline.m3662D(str, " app");
            }
            if (this.f17946k == null) {
                str = outline.m3662D(str, " generatorType");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session(this.f17936a, this.f17937b, this.f17938c.longValue(), this.f17939d, this.f17940e.booleanValue(), this.f17941f, this.f17942g, this.f17943h, this.f17944i, this.f17945j, this.f17946k.intValue(), null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }

        /* renamed from: b */
        public CrashlyticsReport.AbstractC4508e.AbstractC4511b m4669b(boolean z) {
            this.f17940e = Boolean.valueOf(z);
            return this;
        }

        public C4542b(CrashlyticsReport.AbstractC4508e eVar, C4541a aVar) {
            AutoValue_CrashlyticsReport_Session gVar = (AutoValue_CrashlyticsReport_Session) eVar;
            this.f17936a = gVar.f17925a;
            this.f17937b = gVar.f17926b;
            this.f17938c = Long.valueOf(gVar.f17927c);
            this.f17939d = gVar.f17928d;
            this.f17940e = Boolean.valueOf(gVar.f17929e);
            this.f17941f = gVar.f17930f;
            this.f17942g = gVar.f17931g;
            this.f17943h = gVar.f17932h;
            this.f17944i = gVar.f17933i;
            this.f17945j = gVar.f17934j;
            this.f17946k = Integer.valueOf(gVar.f17935k);
        }
    }

    public AutoValue_CrashlyticsReport_Session(String str, String str2, long j, Long l, boolean z, CrashlyticsReport.AbstractC4508e.AbstractC4509a aVar, CrashlyticsReport.AbstractC4508e.AbstractC4529f fVar, CrashlyticsReport.AbstractC4508e.AbstractC4528e eVar, CrashlyticsReport.AbstractC4508e.AbstractC4512c cVar, C4532b0 b0Var, int i, C4541a aVar2) {
        this.f17925a = str;
        this.f17926b = str2;
        this.f17927c = j;
        this.f17928d = l;
        this.f17929e = z;
        this.f17930f = aVar;
        this.f17931g = fVar;
        this.f17932h = eVar;
        this.f17933i = cVar;
        this.f17934j = b0Var;
        this.f17935k = i;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: a */
    public CrashlyticsReport.AbstractC4508e.AbstractC4509a mo4682a() {
        return this.f17930f;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: b */
    public CrashlyticsReport.AbstractC4508e.AbstractC4512c mo4681b() {
        return this.f17933i;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: c */
    public Long mo4680c() {
        return this.f17928d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: d */
    public C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d> mo4679d() {
        return this.f17934j;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: e */
    public String mo4678e() {
        return this.f17925a;
    }

    public boolean equals(Object obj) {
        Long l;
        CrashlyticsReport.AbstractC4508e.AbstractC4529f fVar;
        CrashlyticsReport.AbstractC4508e.AbstractC4528e eVar;
        CrashlyticsReport.AbstractC4508e.AbstractC4512c cVar;
        C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d> b0Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e eVar2 = (CrashlyticsReport.AbstractC4508e) obj;
        return this.f17925a.equals(eVar2.mo4678e()) && this.f17926b.equals(eVar2.mo4676g()) && this.f17927c == eVar2.mo4674i() && ((l = this.f17928d) != null ? l.equals(eVar2.mo4680c()) : eVar2.mo4680c() == null) && this.f17929e == eVar2.mo4672k() && this.f17930f.equals(eVar2.mo4682a()) && ((fVar = this.f17931g) != null ? fVar.equals(eVar2.mo4673j()) : eVar2.mo4673j() == null) && ((eVar = this.f17932h) != null ? eVar.equals(eVar2.mo4675h()) : eVar2.mo4675h() == null) && ((cVar = this.f17933i) != null ? cVar.equals(eVar2.mo4681b()) : eVar2.mo4681b() == null) && ((b0Var = this.f17934j) != null ? b0Var.equals(eVar2.mo4679d()) : eVar2.mo4679d() == null) && this.f17935k == eVar2.mo4677f();
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: f */
    public int mo4677f() {
        return this.f17935k;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: g */
    public String mo4676g() {
        return this.f17926b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: h */
    public CrashlyticsReport.AbstractC4508e.AbstractC4528e mo4675h() {
        return this.f17932h;
    }

    public int hashCode() {
        long j = this.f17927c;
        int hashCode = (((((this.f17925a.hashCode() ^ 1000003) * 1000003) ^ this.f17926b.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        Long l = this.f17928d;
        int i = 0;
        int hashCode2 = (((((hashCode ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f17929e ? 1231 : 1237)) * 1000003) ^ this.f17930f.hashCode()) * 1000003;
        CrashlyticsReport.AbstractC4508e.AbstractC4529f fVar = this.f17931g;
        int hashCode3 = (hashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        CrashlyticsReport.AbstractC4508e.AbstractC4528e eVar = this.f17932h;
        int hashCode4 = (hashCode3 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        CrashlyticsReport.AbstractC4508e.AbstractC4512c cVar = this.f17933i;
        int hashCode5 = (hashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d> b0Var = this.f17934j;
        if (b0Var != null) {
            i = b0Var.hashCode();
        }
        return ((hashCode5 ^ i) * 1000003) ^ this.f17935k;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: i */
    public long mo4674i() {
        return this.f17927c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: j */
    public CrashlyticsReport.AbstractC4508e.AbstractC4529f mo4673j() {
        return this.f17931g;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: k */
    public boolean mo4672k() {
        return this.f17929e;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e
    /* renamed from: l */
    public CrashlyticsReport.AbstractC4508e.AbstractC4511b mo4671l() {
        return new C4542b(this, null);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Session{generator=");
        T.append(this.f17925a);
        T.append(", identifier=");
        T.append(this.f17926b);
        T.append(", startedAt=");
        T.append(this.f17927c);
        T.append(", endedAt=");
        T.append(this.f17928d);
        T.append(", crashed=");
        T.append(this.f17929e);
        T.append(", app=");
        T.append(this.f17930f);
        T.append(", user=");
        T.append(this.f17931g);
        T.append(", os=");
        T.append(this.f17932h);
        T.append(", device=");
        T.append(this.f17933i);
        T.append(", events=");
        T.append(this.f17934j);
        T.append(", generatorType=");
        return outline.m3656J(T, this.f17935k, "}");
    }
}
