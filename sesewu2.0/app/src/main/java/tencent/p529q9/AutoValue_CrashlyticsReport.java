package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.b */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport extends CrashlyticsReport {

    /* renamed from: b */
    public final String f17886b;

    /* renamed from: c */
    public final String f17887c;

    /* renamed from: d */
    public final int f17888d;

    /* renamed from: e */
    public final String f17889e;

    /* renamed from: f */
    public final String f17890f;

    /* renamed from: g */
    public final String f17891g;

    /* renamed from: h */
    public final CrashlyticsReport.AbstractC4508e f17892h;

    /* renamed from: i */
    public final CrashlyticsReport.AbstractC4506d f17893i;

    /* compiled from: AutoValue_CrashlyticsReport.java */
    /* renamed from: tencent.q9.b$b */
    /* loaded from: classes.dex */
    public static final class C4531b extends CrashlyticsReport.AbstractC4504b {

        /* renamed from: a */
        public String f17894a;

        /* renamed from: b */
        public String f17895b;

        /* renamed from: c */
        public Integer f17896c;

        /* renamed from: d */
        public String f17897d;

        /* renamed from: e */
        public String f17898e;

        /* renamed from: f */
        public String f17899f;

        /* renamed from: g */
        public CrashlyticsReport.AbstractC4508e f17900g;

        /* renamed from: h */
        public CrashlyticsReport.AbstractC4506d f17901h;

        public C4531b() {
        }

        @Override // tencent.p529q9.CrashlyticsReport.AbstractC4504b
        /* renamed from: a */
        public CrashlyticsReport mo4698a() {
            String str = this.f17894a == null ? " sdkVersion" : "";
            if (this.f17895b == null) {
                str = outline.m3662D(str, " gmpAppId");
            }
            if (this.f17896c == null) {
                str = outline.m3662D(str, " platform");
            }
            if (this.f17897d == null) {
                str = outline.m3662D(str, " installationUuid");
            }
            if (this.f17898e == null) {
                str = outline.m3662D(str, " buildVersion");
            }
            if (this.f17899f == null) {
                str = outline.m3662D(str, " displayVersion");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport(this.f17894a, this.f17895b, this.f17896c.intValue(), this.f17897d, this.f17898e, this.f17899f, this.f17900g, this.f17901h, null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }

        public C4531b(CrashlyticsReport a0Var, C4530a aVar) {
            AutoValue_CrashlyticsReport bVar = (AutoValue_CrashlyticsReport) a0Var;
            this.f17894a = bVar.f17886b;
            this.f17895b = bVar.f17887c;
            this.f17896c = Integer.valueOf(bVar.f17888d);
            this.f17897d = bVar.f17889e;
            this.f17898e = bVar.f17890f;
            this.f17899f = bVar.f17891g;
            this.f17900g = bVar.f17892h;
            this.f17901h = bVar.f17893i;
        }
    }

    public AutoValue_CrashlyticsReport(String str, String str2, int i, String str3, String str4, String str5, CrashlyticsReport.AbstractC4508e eVar, CrashlyticsReport.AbstractC4506d dVar, C4530a aVar) {
        this.f17886b = str;
        this.f17887c = str2;
        this.f17888d = i;
        this.f17889e = str3;
        this.f17890f = str4;
        this.f17891g = str5;
        this.f17892h = eVar;
        this.f17893i = dVar;
    }

    @Override // tencent.p529q9.CrashlyticsReport
    /* renamed from: a */
    public String mo4707a() {
        return this.f17890f;
    }

    @Override // tencent.p529q9.CrashlyticsReport
    /* renamed from: b */
    public String mo4706b() {
        return this.f17891g;
    }

    @Override // tencent.p529q9.CrashlyticsReport
    /* renamed from: c */
    public String mo4705c() {
        return this.f17887c;
    }

    @Override // tencent.p529q9.CrashlyticsReport
    /* renamed from: d */
    public String mo4704d() {
        return this.f17889e;
    }

    @Override // tencent.p529q9.CrashlyticsReport
    /* renamed from: e */
    public CrashlyticsReport.AbstractC4506d mo4703e() {
        return this.f17893i;
    }

    public boolean equals(Object obj) {
        CrashlyticsReport.AbstractC4508e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport)) {
            return false;
        }
        CrashlyticsReport a0Var = (CrashlyticsReport) obj;
        if (this.f17886b.equals(a0Var.mo4701g()) && this.f17887c.equals(a0Var.mo4705c()) && this.f17888d == a0Var.mo4702f() && this.f17889e.equals(a0Var.mo4704d()) && this.f17890f.equals(a0Var.mo4707a()) && this.f17891g.equals(a0Var.mo4706b()) && ((eVar = this.f17892h) != null ? eVar.equals(a0Var.mo4700h()) : a0Var.mo4700h() == null)) {
            CrashlyticsReport.AbstractC4506d dVar = this.f17893i;
            if (dVar == null) {
                if (a0Var.mo4703e() == null) {
                    return true;
                }
            } else if (dVar.equals(a0Var.mo4703e())) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p529q9.CrashlyticsReport
    /* renamed from: f */
    public int mo4702f() {
        return this.f17888d;
    }

    @Override // tencent.p529q9.CrashlyticsReport
    /* renamed from: g */
    public String mo4701g() {
        return this.f17886b;
    }

    @Override // tencent.p529q9.CrashlyticsReport
    /* renamed from: h */
    public CrashlyticsReport.AbstractC4508e mo4700h() {
        return this.f17892h;
    }

    public int hashCode() {
        int hashCode = (((((((((((this.f17886b.hashCode() ^ 1000003) * 1000003) ^ this.f17887c.hashCode()) * 1000003) ^ this.f17888d) * 1000003) ^ this.f17889e.hashCode()) * 1000003) ^ this.f17890f.hashCode()) * 1000003) ^ this.f17891g.hashCode()) * 1000003;
        CrashlyticsReport.AbstractC4508e eVar = this.f17892h;
        int i = 0;
        int hashCode2 = (hashCode ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        CrashlyticsReport.AbstractC4506d dVar = this.f17893i;
        if (dVar != null) {
            i = dVar.hashCode();
        }
        return hashCode2 ^ i;
    }

    @Override // tencent.p529q9.CrashlyticsReport
    /* renamed from: i */
    public CrashlyticsReport.AbstractC4504b mo4699i() {
        return new C4531b(this, null);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("CrashlyticsReport{sdkVersion=");
        T.append(this.f17886b);
        T.append(", gmpAppId=");
        T.append(this.f17887c);
        T.append(", platform=");
        T.append(this.f17888d);
        T.append(", installationUuid=");
        T.append(this.f17889e);
        T.append(", buildVersion=");
        T.append(this.f17890f);
        T.append(", displayVersion=");
        T.append(this.f17891g);
        T.append(", session=");
        T.append(this.f17892h);
        T.append(", ndkPayload=");
        T.append(this.f17893i);
        T.append("}");
        return T.toString();
    }
}
