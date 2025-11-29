package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.c */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_ApplicationExitInfo extends CrashlyticsReport.AbstractC4502a {

    /* renamed from: a */
    public final int f17903a;

    /* renamed from: b */
    public final String f17904b;

    /* renamed from: c */
    public final int f17905c;

    /* renamed from: d */
    public final int f17906d;

    /* renamed from: e */
    public final long f17907e;

    /* renamed from: f */
    public final long f17908f;

    /* renamed from: g */
    public final long f17909g;

    /* renamed from: h */
    public final String f17910h;

    /* compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
    /* renamed from: tencent.q9.c$b */
    /* loaded from: classes.dex */
    public static final class C4534b extends CrashlyticsReport.AbstractC4502a.AbstractC4503a {

        /* renamed from: a */
        public Integer f17911a;

        /* renamed from: b */
        public String f17912b;

        /* renamed from: c */
        public Integer f17913c;

        /* renamed from: d */
        public Integer f17914d;

        /* renamed from: e */
        public Long f17915e;

        /* renamed from: f */
        public Long f17916f;

        /* renamed from: g */
        public Long f17917g;

        /* renamed from: h */
        public String f17918h;

        /* renamed from: a */
        public CrashlyticsReport.AbstractC4502a m4689a() {
            String str = this.f17911a == null ? " pid" : "";
            if (this.f17912b == null) {
                str = outline.m3662D(str, " processName");
            }
            if (this.f17913c == null) {
                str = outline.m3662D(str, " reasonCode");
            }
            if (this.f17914d == null) {
                str = outline.m3662D(str, " importance");
            }
            if (this.f17915e == null) {
                str = outline.m3662D(str, " pss");
            }
            if (this.f17916f == null) {
                str = outline.m3662D(str, " rss");
            }
            if (this.f17917g == null) {
                str = outline.m3662D(str, " timestamp");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_ApplicationExitInfo(this.f17911a.intValue(), this.f17912b, this.f17913c.intValue(), this.f17914d.intValue(), this.f17915e.longValue(), this.f17916f.longValue(), this.f17917g.longValue(), this.f17918h, null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }
    }

    public AutoValue_CrashlyticsReport_ApplicationExitInfo(int i, String str, int i2, int i3, long j, long j2, long j3, String str2, C4533a aVar) {
        this.f17903a = i;
        this.f17904b = str;
        this.f17905c = i2;
        this.f17906d = i3;
        this.f17907e = j;
        this.f17908f = j2;
        this.f17909g = j3;
        this.f17910h = str2;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4502a
    /* renamed from: a */
    public int mo4697a() {
        return this.f17906d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4502a
    /* renamed from: b */
    public int mo4696b() {
        return this.f17903a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4502a
    /* renamed from: c */
    public String mo4695c() {
        return this.f17904b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4502a
    /* renamed from: d */
    public long mo4694d() {
        return this.f17907e;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4502a
    /* renamed from: e */
    public int mo4693e() {
        return this.f17905c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4502a)) {
            return false;
        }
        CrashlyticsReport.AbstractC4502a aVar = (CrashlyticsReport.AbstractC4502a) obj;
        if (this.f17903a == aVar.mo4696b() && this.f17904b.equals(aVar.mo4695c()) && this.f17905c == aVar.mo4693e() && this.f17906d == aVar.mo4697a() && this.f17907e == aVar.mo4694d() && this.f17908f == aVar.mo4692f() && this.f17909g == aVar.mo4691g()) {
            String str = this.f17910h;
            if (str == null) {
                if (aVar.mo4690h() == null) {
                    return true;
                }
            } else if (str.equals(aVar.mo4690h())) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4502a
    /* renamed from: f */
    public long mo4692f() {
        return this.f17908f;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4502a
    /* renamed from: g */
    public long mo4691g() {
        return this.f17909g;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4502a
    /* renamed from: h */
    public String mo4690h() {
        return this.f17910h;
    }

    public int hashCode() {
        long j = this.f17907e;
        long j2 = this.f17908f;
        long j3 = this.f17909g;
        int hashCode = (((((((((((((this.f17903a ^ 1000003) * 1000003) ^ this.f17904b.hashCode()) * 1000003) ^ this.f17905c) * 1000003) ^ this.f17906d) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str = this.f17910h;
        return hashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ApplicationExitInfo{pid=");
        T.append(this.f17903a);
        T.append(", processName=");
        T.append(this.f17904b);
        T.append(", reasonCode=");
        T.append(this.f17905c);
        T.append(", importance=");
        T.append(this.f17906d);
        T.append(", pss=");
        T.append(this.f17907e);
        T.append(", rss=");
        T.append(this.f17908f);
        T.append(", timestamp=");
        T.append(this.f17909g);
        T.append(", traceFile=");
        return outline.m3653M(T, this.f17910h, "}");
    }
}
