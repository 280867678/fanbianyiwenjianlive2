package tencent.p529q9;

import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.j */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_Session_Device extends CrashlyticsReport.AbstractC4508e.AbstractC4512c {

    /* renamed from: a */
    public final int f17954a;

    /* renamed from: b */
    public final String f17955b;

    /* renamed from: c */
    public final int f17956c;

    /* renamed from: d */
    public final long f17957d;

    /* renamed from: e */
    public final long f17958e;

    /* renamed from: f */
    public final boolean f17959f;

    /* renamed from: g */
    public final int f17960g;

    /* renamed from: h */
    public final String f17961h;

    /* renamed from: i */
    public final String f17962i;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
    /* renamed from: tencent.q9.j$b */
    /* loaded from: classes.dex */
    public static final class C4545b extends CrashlyticsReport.AbstractC4508e.AbstractC4512c.AbstractC4513a {

        /* renamed from: a */
        public Integer f17963a;

        /* renamed from: b */
        public String f17964b;

        /* renamed from: c */
        public Integer f17965c;

        /* renamed from: d */
        public Long f17966d;

        /* renamed from: e */
        public Long f17967e;

        /* renamed from: f */
        public Boolean f17968f;

        /* renamed from: g */
        public Integer f17969g;

        /* renamed from: h */
        public String f17970h;

        /* renamed from: i */
        public String f17971i;

        /* renamed from: a */
        public CrashlyticsReport.AbstractC4508e.AbstractC4512c m4651a() {
            String str = this.f17963a == null ? " arch" : "";
            if (this.f17964b == null) {
                str = outline.m3662D(str, " model");
            }
            if (this.f17965c == null) {
                str = outline.m3662D(str, " cores");
            }
            if (this.f17966d == null) {
                str = outline.m3662D(str, " ram");
            }
            if (this.f17967e == null) {
                str = outline.m3662D(str, " diskSpace");
            }
            if (this.f17968f == null) {
                str = outline.m3662D(str, " simulator");
            }
            if (this.f17969g == null) {
                str = outline.m3662D(str, " state");
            }
            if (this.f17970h == null) {
                str = outline.m3662D(str, " manufacturer");
            }
            if (this.f17971i == null) {
                str = outline.m3662D(str, " modelClass");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Device(this.f17963a.intValue(), this.f17964b, this.f17965c.intValue(), this.f17966d.longValue(), this.f17967e.longValue(), this.f17968f.booleanValue(), this.f17969g.intValue(), this.f17970h, this.f17971i, null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }
    }

    public AutoValue_CrashlyticsReport_Session_Device(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3, C4544a aVar) {
        this.f17954a = i;
        this.f17955b = str;
        this.f17956c = i2;
        this.f17957d = j;
        this.f17958e = j2;
        this.f17959f = z;
        this.f17960g = i3;
        this.f17961h = str2;
        this.f17962i = str3;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4512c
    /* renamed from: a */
    public int mo4660a() {
        return this.f17954a;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4512c
    /* renamed from: b */
    public int mo4659b() {
        return this.f17956c;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4512c
    /* renamed from: c */
    public long mo4658c() {
        return this.f17958e;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4512c
    /* renamed from: d */
    public String mo4657d() {
        return this.f17961h;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4512c
    /* renamed from: e */
    public String mo4656e() {
        return this.f17955b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4508e.AbstractC4512c)) {
            return false;
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4512c cVar = (CrashlyticsReport.AbstractC4508e.AbstractC4512c) obj;
        return this.f17954a == cVar.mo4660a() && this.f17955b.equals(cVar.mo4656e()) && this.f17956c == cVar.mo4659b() && this.f17957d == cVar.mo4654g() && this.f17958e == cVar.mo4658c() && this.f17959f == cVar.mo4652i() && this.f17960g == cVar.mo4653h() && this.f17961h.equals(cVar.mo4657d()) && this.f17962i.equals(cVar.mo4655f());
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4512c
    /* renamed from: f */
    public String mo4655f() {
        return this.f17962i;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4512c
    /* renamed from: g */
    public long mo4654g() {
        return this.f17957d;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4512c
    /* renamed from: h */
    public int mo4653h() {
        return this.f17960g;
    }

    public int hashCode() {
        long j = this.f17957d;
        long j2 = this.f17958e;
        return ((((((((((((((((this.f17954a ^ 1000003) * 1000003) ^ this.f17955b.hashCode()) * 1000003) ^ this.f17956c) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f17959f ? 1231 : 1237)) * 1000003) ^ this.f17960g) * 1000003) ^ this.f17961h.hashCode()) * 1000003) ^ this.f17962i.hashCode();
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4512c
    /* renamed from: i */
    public boolean mo4652i() {
        return this.f17959f;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Device{arch=");
        T.append(this.f17954a);
        T.append(", model=");
        T.append(this.f17955b);
        T.append(", cores=");
        T.append(this.f17956c);
        T.append(", ram=");
        T.append(this.f17957d);
        T.append(", diskSpace=");
        T.append(this.f17958e);
        T.append(", simulator=");
        T.append(this.f17959f);
        T.append(", state=");
        T.append(this.f17960g);
        T.append(", manufacturer=");
        T.append(this.f17961h);
        T.append(", modelClass=");
        return outline.m3653M(T, this.f17962i, "}");
    }
}
