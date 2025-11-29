package tencent.p313ja;

import java.util.Objects;
import tencent.p313ja.PersistedInstallation;
import tencent.p313ja.PersistedInstallationEntry;
import tencent.p583s1.outline;

/* renamed from: tencent.ja.a */
/* loaded from: classes.dex */
public final class AutoValue_PersistedInstallationEntry extends PersistedInstallationEntry {

    /* renamed from: b */
    public final String f11734b;

    /* renamed from: c */
    public final PersistedInstallation.EnumC2638a f11735c;

    /* renamed from: d */
    public final String f11736d;

    /* renamed from: e */
    public final String f11737e;

    /* renamed from: f */
    public final long f11738f;

    /* renamed from: g */
    public final long f11739g;

    /* renamed from: h */
    public final String f11740h;

    /* compiled from: AutoValue_PersistedInstallationEntry.java */
    /* renamed from: tencent.ja.a$b */
    /* loaded from: classes.dex */
    public static final class C2637b extends PersistedInstallationEntry.AbstractC2639a {

        /* renamed from: a */
        public String f11741a;

        /* renamed from: b */
        public PersistedInstallation.EnumC2638a f11742b;

        /* renamed from: c */
        public String f11743c;

        /* renamed from: d */
        public String f11744d;

        /* renamed from: e */
        public Long f11745e;

        /* renamed from: f */
        public Long f11746f;

        /* renamed from: g */
        public String f11747g;

        public C2637b() {
        }

        @Override // tencent.p313ja.PersistedInstallationEntry.AbstractC2639a
        /* renamed from: a */
        public PersistedInstallationEntry mo7725a() {
            String str = this.f11742b == null ? " registrationStatus" : "";
            if (this.f11745e == null) {
                str = outline.m3662D(str, " expiresInSecs");
            }
            if (this.f11746f == null) {
                str = outline.m3662D(str, " tokenCreationEpochInSecs");
            }
            if (str.isEmpty()) {
                return new AutoValue_PersistedInstallationEntry(this.f11741a, this.f11742b, this.f11743c, this.f11744d, this.f11745e.longValue(), this.f11746f.longValue(), this.f11747g, null);
            }
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
        }

        @Override // tencent.p313ja.PersistedInstallationEntry.AbstractC2639a
        /* renamed from: b */
        public PersistedInstallationEntry.AbstractC2639a mo7724b(PersistedInstallation.EnumC2638a aVar) {
            Objects.requireNonNull(aVar, "Null registrationStatus");
            this.f11742b = aVar;
            return this;
        }

        /* renamed from: c */
        public PersistedInstallationEntry.AbstractC2639a m7741c(long j) {
            this.f11745e = Long.valueOf(j);
            return this;
        }

        /* renamed from: d */
        public PersistedInstallationEntry.AbstractC2639a m7740d(long j) {
            this.f11746f = Long.valueOf(j);
            return this;
        }

        public C2637b(PersistedInstallationEntry dVar, C2636a aVar) {
            AutoValue_PersistedInstallationEntry aVar2 = (AutoValue_PersistedInstallationEntry) dVar;
            this.f11741a = aVar2.f11734b;
            this.f11742b = aVar2.f11735c;
            this.f11743c = aVar2.f11736d;
            this.f11744d = aVar2.f11737e;
            this.f11745e = Long.valueOf(aVar2.f11738f);
            this.f11746f = Long.valueOf(aVar2.f11739g);
            this.f11747g = aVar2.f11740h;
        }
    }

    public AutoValue_PersistedInstallationEntry(String str, PersistedInstallation.EnumC2638a aVar, String str2, String str3, long j, long j2, String str4, C2636a aVar2) {
        this.f11734b = str;
        this.f11735c = aVar;
        this.f11736d = str2;
        this.f11737e = str3;
        this.f11738f = j;
        this.f11739g = j2;
        this.f11740h = str4;
    }

    @Override // tencent.p313ja.PersistedInstallationEntry
    /* renamed from: a */
    public String mo7735a() {
        return this.f11736d;
    }

    @Override // tencent.p313ja.PersistedInstallationEntry
    /* renamed from: b */
    public long mo7734b() {
        return this.f11738f;
    }

    @Override // tencent.p313ja.PersistedInstallationEntry
    /* renamed from: c */
    public String mo7733c() {
        return this.f11734b;
    }

    @Override // tencent.p313ja.PersistedInstallationEntry
    /* renamed from: d */
    public String mo7732d() {
        return this.f11740h;
    }

    @Override // tencent.p313ja.PersistedInstallationEntry
    /* renamed from: e */
    public String mo7731e() {
        return this.f11737e;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PersistedInstallationEntry)) {
            return false;
        }
        PersistedInstallationEntry dVar = (PersistedInstallationEntry) obj;
        String str3 = this.f11734b;
        if (str3 != null ? str3.equals(dVar.mo7733c()) : dVar.mo7733c() == null) {
            if (this.f11735c.equals(dVar.mo7730f()) && ((str = this.f11736d) != null ? str.equals(dVar.mo7735a()) : dVar.mo7735a() == null) && ((str2 = this.f11737e) != null ? str2.equals(dVar.mo7731e()) : dVar.mo7731e() == null) && this.f11738f == dVar.mo7734b() && this.f11739g == dVar.mo7729g()) {
                String str4 = this.f11740h;
                if (str4 == null) {
                    if (dVar.mo7732d() == null) {
                        return true;
                    }
                } else if (str4.equals(dVar.mo7732d())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // tencent.p313ja.PersistedInstallationEntry
    /* renamed from: f */
    public PersistedInstallation.EnumC2638a mo7730f() {
        return this.f11735c;
    }

    @Override // tencent.p313ja.PersistedInstallationEntry
    /* renamed from: g */
    public long mo7729g() {
        return this.f11739g;
    }

    public int hashCode() {
        String str = this.f11734b;
        int i = 0;
        int hashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f11735c.hashCode()) * 1000003;
        String str2 = this.f11736d;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f11737e;
        int hashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.f11738f;
        long j2 = this.f11739g;
        int i2 = (((((hashCode2 ^ hashCode3) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.f11740h;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return i2 ^ i;
    }

    @Override // tencent.p313ja.PersistedInstallationEntry
    /* renamed from: j */
    public PersistedInstallationEntry.AbstractC2639a mo7726j() {
        return new C2637b(this, null);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("PersistedInstallationEntry{firebaseInstallationId=");
        T.append(this.f11734b);
        T.append(", registrationStatus=");
        T.append(this.f11735c);
        T.append(", authToken=");
        T.append(this.f11736d);
        T.append(", refreshToken=");
        T.append(this.f11737e);
        T.append(", expiresInSecs=");
        T.append(this.f11738f);
        T.append(", tokenCreationEpochInSecs=");
        T.append(this.f11739g);
        T.append(", fisError=");
        return outline.m3653M(T, this.f11740h, "}");
    }
}
