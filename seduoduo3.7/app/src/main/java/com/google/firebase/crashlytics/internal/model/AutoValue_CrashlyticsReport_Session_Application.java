package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_Application extends CrashlyticsReport.Session.Application {

    /* renamed from: a */
    public final String f27157a;

    /* renamed from: b */
    public final String f27158b;

    /* renamed from: c */
    public final String f27159c;

    /* renamed from: d */
    public final CrashlyticsReport.Session.Application.Organization f27160d;

    /* renamed from: e */
    public final String f27161e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Application.Builder {

        /* renamed from: a */
        public String f27162a;

        /* renamed from: b */
        public String f27163b;

        /* renamed from: c */
        public String f27164c;

        /* renamed from: d */
        public CrashlyticsReport.Session.Application.Organization f27165d;

        /* renamed from: e */
        public String f27166e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Application.Builder mo16090a(String str) {
            this.f27164c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Application.Builder mo16089b(String str) {
            if (str != null) {
                this.f27162a = str;
                return this;
            }
            throw new NullPointerException("Null identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* renamed from: c */
        public CrashlyticsReport.Session.Application.Builder mo16088c(String str) {
            this.f27166e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* renamed from: d */
        public CrashlyticsReport.Session.Application.Builder mo16087d(String str) {
            if (str != null) {
                this.f27163b = str;
                return this;
            }
            throw new NullPointerException("Null version");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Application mo16091a() {
            String str = "";
            if (this.f27162a == null) {
                str = str + " identifier";
            }
            if (this.f27163b == null) {
                str = str + " version";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Application(this.f27162a, this.f27163b, this.f27164c, this.f27165d, this.f27166e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @Nullable
    /* renamed from: b */
    public String mo16096b() {
        return this.f27159c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @NonNull
    /* renamed from: c */
    public String mo16095c() {
        return this.f27157a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @Nullable
    /* renamed from: d */
    public String mo16094d() {
        return this.f27161e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @Nullable
    /* renamed from: e */
    public CrashlyticsReport.Session.Application.Organization mo16093e() {
        return this.f27160d;
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.Session.Application.Organization organization;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Application)) {
            return false;
        }
        CrashlyticsReport.Session.Application application = (CrashlyticsReport.Session.Application) obj;
        if (this.f27157a.equals(application.mo16095c()) && this.f27158b.equals(application.mo16092f()) && ((str = this.f27159c) != null ? str.equals(application.mo16096b()) : application.mo16096b() == null) && ((organization = this.f27160d) != null ? organization.equals(application.mo16093e()) : application.mo16093e() == null)) {
            String str2 = this.f27161e;
            if (str2 == null) {
                if (application.mo16094d() == null) {
                    return true;
                }
            } else if (str2.equals(application.mo16094d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @NonNull
    /* renamed from: f */
    public String mo16092f() {
        return this.f27158b;
    }

    public int hashCode() {
        int hashCode = (((this.f27157a.hashCode() ^ 1000003) * 1000003) ^ this.f27158b.hashCode()) * 1000003;
        String str = this.f27159c;
        int i = 0;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        CrashlyticsReport.Session.Application.Organization organization = this.f27160d;
        int hashCode3 = (hashCode2 ^ (organization == null ? 0 : organization.hashCode())) * 1000003;
        String str2 = this.f27161e;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode3 ^ i;
    }

    public String toString() {
        return "Application{identifier=" + this.f27157a + ", version=" + this.f27158b + ", displayVersion=" + this.f27159c + ", organization=" + this.f27160d + ", installationUuid=" + this.f27161e + "}";
    }

    public AutoValue_CrashlyticsReport_Session_Application(String str, String str2, @Nullable String str3, @Nullable CrashlyticsReport.Session.Application.Organization organization, @Nullable String str4) {
        this.f27157a = str;
        this.f27158b = str2;
        this.f27159c = str3;
        this.f27160d = organization;
        this.f27161e = str4;
    }
}
