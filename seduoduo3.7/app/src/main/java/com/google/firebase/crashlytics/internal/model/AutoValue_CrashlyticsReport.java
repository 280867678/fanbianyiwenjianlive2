package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport extends CrashlyticsReport {

    /* renamed from: b */
    public final String f27107b;

    /* renamed from: c */
    public final String f27108c;

    /* renamed from: d */
    public final int f27109d;

    /* renamed from: e */
    public final String f27110e;

    /* renamed from: f */
    public final String f27111f;

    /* renamed from: g */
    public final String f27112g;

    /* renamed from: h */
    public final CrashlyticsReport.Session f27113h;

    /* renamed from: i */
    public final CrashlyticsReport.FilesPayload f27114i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Builder {

        /* renamed from: a */
        public String f27115a;

        /* renamed from: b */
        public String f27116b;

        /* renamed from: c */
        public Integer f27117c;

        /* renamed from: d */
        public String f27118d;

        /* renamed from: e */
        public String f27119e;

        /* renamed from: f */
        public String f27120f;

        /* renamed from: g */
        public CrashlyticsReport.Session f27121g;

        /* renamed from: h */
        public CrashlyticsReport.FilesPayload f27122h;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* renamed from: a */
        public CrashlyticsReport.Builder mo16139a(int i) {
            this.f27117c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* renamed from: b */
        public CrashlyticsReport.Builder mo16135b(String str) {
            if (str != null) {
                this.f27120f = str;
                return this;
            }
            throw new NullPointerException("Null displayVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* renamed from: c */
        public CrashlyticsReport.Builder mo16134c(String str) {
            if (str != null) {
                this.f27116b = str;
                return this;
            }
            throw new NullPointerException("Null gmpAppId");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* renamed from: d */
        public CrashlyticsReport.Builder mo16133d(String str) {
            if (str != null) {
                this.f27118d = str;
                return this;
            }
            throw new NullPointerException("Null installationUuid");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* renamed from: e */
        public CrashlyticsReport.Builder mo16132e(String str) {
            if (str != null) {
                this.f27115a = str;
                return this;
            }
            throw new NullPointerException("Null sdkVersion");
        }

        public Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* renamed from: a */
        public CrashlyticsReport.Builder mo16136a(String str) {
            if (str != null) {
                this.f27119e = str;
                return this;
            }
            throw new NullPointerException("Null buildVersion");
        }

        public Builder(CrashlyticsReport crashlyticsReport) {
            this.f27115a = crashlyticsReport.mo16144i();
            this.f27116b = crashlyticsReport.mo16148e();
            this.f27117c = Integer.valueOf(crashlyticsReport.mo16145h());
            this.f27118d = crashlyticsReport.mo16147f();
            this.f27119e = crashlyticsReport.mo16150c();
            this.f27120f = crashlyticsReport.mo16149d();
            this.f27121g = crashlyticsReport.mo16143j();
            this.f27122h = crashlyticsReport.mo16146g();
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* renamed from: a */
        public CrashlyticsReport.Builder mo16137a(CrashlyticsReport.Session session) {
            this.f27121g = session;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* renamed from: a */
        public CrashlyticsReport.Builder mo16138a(CrashlyticsReport.FilesPayload filesPayload) {
            this.f27122h = filesPayload;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* renamed from: a */
        public CrashlyticsReport mo16140a() {
            String str = "";
            if (this.f27115a == null) {
                str = str + " sdkVersion";
            }
            if (this.f27116b == null) {
                str = str + " gmpAppId";
            }
            if (this.f27117c == null) {
                str = str + " platform";
            }
            if (this.f27118d == null) {
                str = str + " installationUuid";
            }
            if (this.f27119e == null) {
                str = str + " buildVersion";
            }
            if (this.f27120f == null) {
                str = str + " displayVersion";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport(this.f27115a, this.f27116b, this.f27117c.intValue(), this.f27118d, this.f27119e, this.f27120f, this.f27121g, this.f27122h);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    /* renamed from: c */
    public String mo16150c() {
        return this.f27111f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    /* renamed from: d */
    public String mo16149d() {
        return this.f27112g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    /* renamed from: e */
    public String mo16148e() {
        return this.f27108c;
    }

    public boolean equals(Object obj) {
        CrashlyticsReport.Session session;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport)) {
            return false;
        }
        CrashlyticsReport crashlyticsReport = (CrashlyticsReport) obj;
        if (this.f27107b.equals(crashlyticsReport.mo16144i()) && this.f27108c.equals(crashlyticsReport.mo16148e()) && this.f27109d == crashlyticsReport.mo16145h() && this.f27110e.equals(crashlyticsReport.mo16147f()) && this.f27111f.equals(crashlyticsReport.mo16150c()) && this.f27112g.equals(crashlyticsReport.mo16149d()) && ((session = this.f27113h) != null ? session.equals(crashlyticsReport.mo16143j()) : crashlyticsReport.mo16143j() == null)) {
            CrashlyticsReport.FilesPayload filesPayload = this.f27114i;
            if (filesPayload == null) {
                if (crashlyticsReport.mo16146g() == null) {
                    return true;
                }
            } else if (filesPayload.equals(crashlyticsReport.mo16146g())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    /* renamed from: f */
    public String mo16147f() {
        return this.f27110e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @Nullable
    /* renamed from: g */
    public CrashlyticsReport.FilesPayload mo16146g() {
        return this.f27114i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* renamed from: h */
    public int mo16145h() {
        return this.f27109d;
    }

    public int hashCode() {
        int hashCode = (((((((((((this.f27107b.hashCode() ^ 1000003) * 1000003) ^ this.f27108c.hashCode()) * 1000003) ^ this.f27109d) * 1000003) ^ this.f27110e.hashCode()) * 1000003) ^ this.f27111f.hashCode()) * 1000003) ^ this.f27112g.hashCode()) * 1000003;
        CrashlyticsReport.Session session = this.f27113h;
        int i = 0;
        int hashCode2 = (hashCode ^ (session == null ? 0 : session.hashCode())) * 1000003;
        CrashlyticsReport.FilesPayload filesPayload = this.f27114i;
        if (filesPayload != null) {
            i = filesPayload.hashCode();
        }
        return hashCode2 ^ i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    /* renamed from: i */
    public String mo16144i() {
        return this.f27107b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @Nullable
    /* renamed from: j */
    public CrashlyticsReport.Session mo16143j() {
        return this.f27113h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* renamed from: l */
    public CrashlyticsReport.Builder mo16141l() {
        return new Builder(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f27107b + ", gmpAppId=" + this.f27108c + ", platform=" + this.f27109d + ", installationUuid=" + this.f27110e + ", buildVersion=" + this.f27111f + ", displayVersion=" + this.f27112g + ", session=" + this.f27113h + ", ndkPayload=" + this.f27114i + "}";
    }

    public AutoValue_CrashlyticsReport(String str, String str2, int i, String str3, String str4, String str5, @Nullable CrashlyticsReport.Session session, @Nullable CrashlyticsReport.FilesPayload filesPayload) {
        this.f27107b = str;
        this.f27108c = str2;
        this.f27109d = i;
        this.f27110e = str3;
        this.f27111f = str4;
        this.f27112g = str5;
        this.f27113h = session;
        this.f27114i = filesPayload;
    }
}
