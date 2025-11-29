package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.s */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Device extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c {

    /* renamed from: a */
    public final Double f18022a;

    /* renamed from: b */
    public final int f18023b;

    /* renamed from: c */
    public final boolean f18024c;

    /* renamed from: d */
    public final int f18025d;

    /* renamed from: e */
    public final long f18026e;

    /* renamed from: f */
    public final long f18027f;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
    /* renamed from: tencent.q9.s$b */
    /* loaded from: classes.dex */
    public static final class C4558b extends CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c.AbstractC4526a {

        /* renamed from: a */
        public Double f18028a;

        /* renamed from: b */
        public Integer f18029b;

        /* renamed from: c */
        public Boolean f18030c;

        /* renamed from: d */
        public Integer f18031d;

        /* renamed from: e */
        public Long f18032e;

        /* renamed from: f */
        public Long f18033f;

        /* renamed from: a */
        public CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c m4600a() {
            String str = this.f18029b == null ? " batteryVelocity" : "";
            if (this.f18030c == null) {
                str = outline.m3662D(str, " proximityOn");
            }
            if (this.f18031d == null) {
                str = outline.m3662D(str, " orientation");
            }
            if (this.f18032e == null) {
                str = outline.m3662D(str, " ramUsed");
            }
            if (this.f18033f == null) {
                str = outline.m3662D(str, " diskUsed");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Device(this.f18028a, this.f18029b.intValue(), this.f18030c.booleanValue(), this.f18031d.intValue(), this.f18032e.longValue(), this.f18033f.longValue(), null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Device(Double d, int i, boolean z, int i2, long j, long j2, C4557a aVar) {
        this.f18022a = d;
        this.f18023b = i;
        this.f18024c = z;
        this.f18025d = i2;
        this.f18026e = j;
        this.f18027f = j2;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c
    /* renamed from: a */
    public Double mo4606a() {
        return this.f18022a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c
    /* renamed from: b */
    public int mo4605b() {
        return this.f18023b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c
    /* renamed from: c */
    public long mo4604c() {
        return this.f18027f;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c
    /* renamed from: d */
    public int mo4603d() {
        return this.f18025d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c
    /* renamed from: e */
    public long mo4602e() {
        return this.f18026e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c cVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c) obj;
        Double d = this.f18022a;
        if (d != null ? d.equals(cVar.mo4606a()) : cVar.mo4606a() == null) {
            if (this.f18023b == cVar.mo4605b() && this.f18024c == cVar.mo4601f() && this.f18025d == cVar.mo4603d() && this.f18026e == cVar.mo4602e() && this.f18027f == cVar.mo4604c()) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c
    /* renamed from: f */
    public boolean mo4601f() {
        return this.f18024c;
    }

    public int hashCode() {
        Double d = this.f18022a;
        int hashCode = ((((d == null ? 0 : d.hashCode()) ^ 1000003) * 1000003) ^ this.f18023b) * 1000003;
        int i = this.f18024c ? 1231 : 1237;
        long j = this.f18026e;
        long j2 = this.f18027f;
        return ((((((hashCode ^ i) * 1000003) ^ this.f18025d) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Device{batteryLevel=");
        T.append(this.f18022a);
        T.append(", batteryVelocity=");
        T.append(this.f18023b);
        T.append(", proximityOn=");
        T.append(this.f18024c);
        T.append(", orientation=");
        T.append(this.f18025d);
        T.append(", ramUsed=");
        T.append(this.f18026e);
        T.append(", diskUsed=");
        T.append(this.f18027f);
        T.append("}");
        return T.toString();
    }
}
