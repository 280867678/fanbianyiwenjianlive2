package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.encoders.annotations.Encodable;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session extends CrashlyticsReport.Session {

    /* renamed from: a */
    public final String f27135a;

    /* renamed from: b */
    public final String f27136b;

    /* renamed from: c */
    public final long f27137c;

    /* renamed from: d */
    public final Long f27138d;

    /* renamed from: e */
    public final boolean f27139e;

    /* renamed from: f */
    public final CrashlyticsReport.Session.Application f27140f;

    /* renamed from: g */
    public final CrashlyticsReport.Session.User f27141g;

    /* renamed from: h */
    public final CrashlyticsReport.Session.OperatingSystem f27142h;

    /* renamed from: i */
    public final CrashlyticsReport.Session.Device f27143i;

    /* renamed from: j */
    public final ImmutableList<CrashlyticsReport.Session.Event> f27144j;

    /* renamed from: k */
    public final int f27145k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Builder {

        /* renamed from: a */
        public String f27146a;

        /* renamed from: b */
        public String f27147b;

        /* renamed from: c */
        public Long f27148c;

        /* renamed from: d */
        public Long f27149d;

        /* renamed from: e */
        public Boolean f27150e;

        /* renamed from: f */
        public CrashlyticsReport.Session.Application f27151f;

        /* renamed from: g */
        public CrashlyticsReport.Session.User f27152g;

        /* renamed from: h */
        public CrashlyticsReport.Session.OperatingSystem f27153h;

        /* renamed from: i */
        public CrashlyticsReport.Session.Device f27154i;

        /* renamed from: j */
        public ImmutableList<CrashlyticsReport.Session.Event> f27155j;

        /* renamed from: k */
        public Integer f27156k;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16076a(String str) {
            if (str != null) {
                this.f27146a = str;
                return this;
            }
            throw new NullPointerException("Null generator");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Builder mo16073b(String str) {
            if (str != null) {
                this.f27147b = str;
                return this;
            }
            throw new NullPointerException("Null identifier");
        }

        public Builder() {
        }

        public Builder(CrashlyticsReport.Session session) {
            this.f27146a = session.mo16106f();
            this.f27147b = session.mo16104h();
            this.f27148c = Long.valueOf(session.mo16101k());
            this.f27149d = session.mo16108d();
            this.f27150e = Boolean.valueOf(session.mo16099m());
            this.f27151f = session.mo16110b();
            this.f27152g = session.mo16100l();
            this.f27153h = session.mo16102j();
            this.f27154i = session.mo16109c();
            this.f27155j = session.mo16107e();
            this.f27156k = Integer.valueOf(session.mo16105g());
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16083a(long j) {
            this.f27148c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16077a(Long l) {
            this.f27149d = l;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16075a(boolean z) {
            this.f27150e = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16082a(CrashlyticsReport.Session.Application application) {
            if (application != null) {
                this.f27151f = application;
                return this;
            }
            throw new NullPointerException("Null app");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16079a(CrashlyticsReport.Session.User user) {
            this.f27152g = user;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16080a(CrashlyticsReport.Session.OperatingSystem operatingSystem) {
            this.f27153h = operatingSystem;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16081a(CrashlyticsReport.Session.Device device) {
            this.f27154i = device;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16078a(ImmutableList<CrashlyticsReport.Session.Event> immutableList) {
            this.f27155j = immutableList;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Builder mo16084a(int i) {
            this.f27156k = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session mo16085a() {
            String str = "";
            if (this.f27146a == null) {
                str = str + " generator";
            }
            if (this.f27147b == null) {
                str = str + " identifier";
            }
            if (this.f27148c == null) {
                str = str + " startedAt";
            }
            if (this.f27150e == null) {
                str = str + " crashed";
            }
            if (this.f27151f == null) {
                str = str + " app";
            }
            if (this.f27156k == null) {
                str = str + " generatorType";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session(this.f27146a, this.f27147b, this.f27148c.longValue(), this.f27149d, this.f27150e.booleanValue(), this.f27151f, this.f27152g, this.f27153h, this.f27154i, this.f27155j, this.f27156k.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @NonNull
    /* renamed from: b */
    public CrashlyticsReport.Session.Application mo16110b() {
        return this.f27140f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    /* renamed from: c */
    public CrashlyticsReport.Session.Device mo16109c() {
        return this.f27143i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    /* renamed from: d */
    public Long mo16108d() {
        return this.f27138d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    /* renamed from: e */
    public ImmutableList<CrashlyticsReport.Session.Event> mo16107e() {
        return this.f27144j;
    }

    public boolean equals(Object obj) {
        Long l;
        CrashlyticsReport.Session.User user;
        CrashlyticsReport.Session.OperatingSystem operatingSystem;
        CrashlyticsReport.Session.Device device;
        ImmutableList<CrashlyticsReport.Session.Event> immutableList;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session)) {
            return false;
        }
        CrashlyticsReport.Session session = (CrashlyticsReport.Session) obj;
        return this.f27135a.equals(session.mo16106f()) && this.f27136b.equals(session.mo16104h()) && this.f27137c == session.mo16101k() && ((l = this.f27138d) != null ? l.equals(session.mo16108d()) : session.mo16108d() == null) && this.f27139e == session.mo16099m() && this.f27140f.equals(session.mo16110b()) && ((user = this.f27141g) != null ? user.equals(session.mo16100l()) : session.mo16100l() == null) && ((operatingSystem = this.f27142h) != null ? operatingSystem.equals(session.mo16102j()) : session.mo16102j() == null) && ((device = this.f27143i) != null ? device.equals(session.mo16109c()) : session.mo16109c() == null) && ((immutableList = this.f27144j) != null ? immutableList.equals(session.mo16107e()) : session.mo16107e() == null) && this.f27145k == session.mo16105g();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @NonNull
    /* renamed from: f */
    public String mo16106f() {
        return this.f27135a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* renamed from: g */
    public int mo16105g() {
        return this.f27145k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @NonNull
    @Encodable.Ignore
    /* renamed from: h */
    public String mo16104h() {
        return this.f27136b;
    }

    public int hashCode() {
        long j = this.f27137c;
        int hashCode = (((((this.f27135a.hashCode() ^ 1000003) * 1000003) ^ this.f27136b.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        Long l = this.f27138d;
        int i = 0;
        int hashCode2 = (((((hashCode ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f27139e ? 1231 : 1237)) * 1000003) ^ this.f27140f.hashCode()) * 1000003;
        CrashlyticsReport.Session.User user = this.f27141g;
        int hashCode3 = (hashCode2 ^ (user == null ? 0 : user.hashCode())) * 1000003;
        CrashlyticsReport.Session.OperatingSystem operatingSystem = this.f27142h;
        int hashCode4 = (hashCode3 ^ (operatingSystem == null ? 0 : operatingSystem.hashCode())) * 1000003;
        CrashlyticsReport.Session.Device device = this.f27143i;
        int hashCode5 = (hashCode4 ^ (device == null ? 0 : device.hashCode())) * 1000003;
        ImmutableList<CrashlyticsReport.Session.Event> immutableList = this.f27144j;
        if (immutableList != null) {
            i = immutableList.hashCode();
        }
        return ((hashCode5 ^ i) * 1000003) ^ this.f27145k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    /* renamed from: j */
    public CrashlyticsReport.Session.OperatingSystem mo16102j() {
        return this.f27142h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* renamed from: k */
    public long mo16101k() {
        return this.f27137c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    /* renamed from: l */
    public CrashlyticsReport.Session.User mo16100l() {
        return this.f27141g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* renamed from: m */
    public boolean mo16099m() {
        return this.f27139e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* renamed from: n */
    public CrashlyticsReport.Session.Builder mo16098n() {
        return new Builder(this);
    }

    public String toString() {
        return "Session{generator=" + this.f27135a + ", identifier=" + this.f27136b + ", startedAt=" + this.f27137c + ", endedAt=" + this.f27138d + ", crashed=" + this.f27139e + ", app=" + this.f27140f + ", user=" + this.f27141g + ", os=" + this.f27142h + ", device=" + this.f27143i + ", events=" + this.f27144j + ", generatorType=" + this.f27145k + "}";
    }

    public AutoValue_CrashlyticsReport_Session(String str, String str2, long j, @Nullable Long l, boolean z, CrashlyticsReport.Session.Application application, @Nullable CrashlyticsReport.Session.User user, @Nullable CrashlyticsReport.Session.OperatingSystem operatingSystem, @Nullable CrashlyticsReport.Session.Device device, @Nullable ImmutableList<CrashlyticsReport.Session.Event> immutableList, int i) {
        this.f27135a = str;
        this.f27136b = str2;
        this.f27137c = j;
        this.f27138d = l;
        this.f27139e = z;
        this.f27140f = application;
        this.f27141g = user;
        this.f27142h = operatingSystem;
        this.f27143i = device;
        this.f27144j = immutableList;
        this.f27145k = i;
    }
}
