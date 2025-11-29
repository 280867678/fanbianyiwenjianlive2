package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.l */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Application extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a {

    /* renamed from: a */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b f17982a;

    /* renamed from: b */
    public final C4532b0<CrashlyticsReport.AbstractC4505c> f17983b;

    /* renamed from: c */
    public final C4532b0<CrashlyticsReport.AbstractC4505c> f17984c;

    /* renamed from: d */
    public final Boolean f17985d;

    /* renamed from: e */
    public final int f17986e;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    /* renamed from: tencent.q9.l$b */
    /* loaded from: classes.dex */
    public static final class C4549b extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4516a {

        /* renamed from: a */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b f17987a;

        /* renamed from: b */
        public C4532b0<CrashlyticsReport.AbstractC4505c> f17988b;

        /* renamed from: c */
        public C4532b0<CrashlyticsReport.AbstractC4505c> f17989c;

        /* renamed from: d */
        public Boolean f17990d;

        /* renamed from: e */
        public Integer f17991e;

        public C4549b() {
        }

        /* renamed from: a */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a m4633a() {
            String str = this.f17987a == null ? " execution" : "";
            if (this.f17991e == null) {
                str = outline.m3662D(str, " uiOrientation");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application(this.f17987a, this.f17988b, this.f17989c, this.f17990d, this.f17991e.intValue(), null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }

        public C4549b(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a aVar, C4548a aVar2) {
            AutoValue_CrashlyticsReport_Session_Event_Application lVar = (AutoValue_CrashlyticsReport_Session_Event_Application) aVar;
            this.f17987a = lVar.f17982a;
            this.f17988b = lVar.f17983b;
            this.f17989c = lVar.f17984c;
            this.f17990d = lVar.f17985d;
            this.f17991e = Integer.valueOf(lVar.f17986e);
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b bVar, C4532b0 b0Var, C4532b0 b0Var2, Boolean bool, int i, C4548a aVar) {
        this.f17982a = bVar;
        this.f17983b = b0Var;
        this.f17984c = b0Var2;
        this.f17985d = bool;
        this.f17986e = i;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a
    /* renamed from: a */
    public Boolean mo4639a() {
        return this.f17985d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a
    /* renamed from: b */
    public C4532b0<CrashlyticsReport.AbstractC4505c> mo4638b() {
        return this.f17983b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a
    /* renamed from: c */
    public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b mo4637c() {
        return this.f17982a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a
    /* renamed from: d */
    public C4532b0<CrashlyticsReport.AbstractC4505c> mo4636d() {
        return this.f17984c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a
    /* renamed from: e */
    public int mo4635e() {
        return this.f17986e;
    }

    public boolean equals(Object obj) {
        C4532b0<CrashlyticsReport.AbstractC4505c> b0Var;
        C4532b0<CrashlyticsReport.AbstractC4505c> b0Var2;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a aVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a) obj;
        return this.f17982a.equals(aVar.mo4637c()) && ((b0Var = this.f17983b) != null ? b0Var.equals(aVar.mo4638b()) : aVar.mo4638b() == null) && ((b0Var2 = this.f17984c) != null ? b0Var2.equals(aVar.mo4636d()) : aVar.mo4636d() == null) && ((bool = this.f17985d) != null ? bool.equals(aVar.mo4639a()) : aVar.mo4639a() == null) && this.f17986e == aVar.mo4635e();
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a
    /* renamed from: f */
    public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4516a mo4634f() {
        return new C4549b(this, null);
    }

    public int hashCode() {
        int hashCode = (this.f17982a.hashCode() ^ 1000003) * 1000003;
        C4532b0<CrashlyticsReport.AbstractC4505c> b0Var = this.f17983b;
        int i = 0;
        int hashCode2 = (hashCode ^ (b0Var == null ? 0 : b0Var.hashCode())) * 1000003;
        C4532b0<CrashlyticsReport.AbstractC4505c> b0Var2 = this.f17984c;
        int hashCode3 = (hashCode2 ^ (b0Var2 == null ? 0 : b0Var2.hashCode())) * 1000003;
        Boolean bool = this.f17985d;
        if (bool != null) {
            i = bool.hashCode();
        }
        return ((hashCode3 ^ i) * 1000003) ^ this.f17986e;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Application{execution=");
        T.append(this.f17982a);
        T.append(", customAttributes=");
        T.append(this.f17983b);
        T.append(", internalKeys=");
        T.append(this.f17984c);
        T.append(", background=");
        T.append(this.f17985d);
        T.append(", uiOrientation=");
        return outline.m3656J(T, this.f17986e, "}");
    }
}
