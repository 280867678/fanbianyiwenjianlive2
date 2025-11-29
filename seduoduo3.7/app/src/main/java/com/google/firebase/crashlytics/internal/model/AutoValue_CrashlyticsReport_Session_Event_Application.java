package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Application extends CrashlyticsReport.Session.Event.Application {

    /* renamed from: a */
    public final CrashlyticsReport.Session.Event.Application.Execution f27196a;

    /* renamed from: b */
    public final ImmutableList<CrashlyticsReport.CustomAttribute> f27197b;

    /* renamed from: c */
    public final Boolean f27198c;

    /* renamed from: d */
    public final int f27199d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Builder {

        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution f27200a;

        /* renamed from: b */
        public ImmutableList<CrashlyticsReport.CustomAttribute> f27201b;

        /* renamed from: c */
        public Boolean f27202c;

        /* renamed from: d */
        public Integer f27203d;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Builder mo16037a(CrashlyticsReport.Session.Event.Application.Execution execution) {
            if (execution != null) {
                this.f27200a = execution;
                return this;
            }
            throw new NullPointerException("Null execution");
        }

        public Builder() {
        }

        public Builder(CrashlyticsReport.Session.Event.Application application) {
            this.f27200a = application.mo16042d();
            this.f27201b = application.mo16043c();
            this.f27202c = application.mo16044b();
            this.f27203d = Integer.valueOf(application.mo16041e());
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Builder mo16036a(ImmutableList<CrashlyticsReport.CustomAttribute> immutableList) {
            this.f27201b = immutableList;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Builder mo16035a(@Nullable Boolean bool) {
            this.f27202c = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Builder mo16038a(int i) {
            this.f27203d = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application mo16039a() {
            String str = "";
            if (this.f27200a == null) {
                str = str + " execution";
            }
            if (this.f27203d == null) {
                str = str + " uiOrientation";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application(this.f27200a, this.f27201b, this.f27202c, this.f27203d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    @Nullable
    /* renamed from: b */
    public Boolean mo16044b() {
        return this.f27198c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    @Nullable
    /* renamed from: c */
    public ImmutableList<CrashlyticsReport.CustomAttribute> mo16043c() {
        return this.f27197b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    @NonNull
    /* renamed from: d */
    public CrashlyticsReport.Session.Event.Application.Execution mo16042d() {
        return this.f27196a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* renamed from: e */
    public int mo16041e() {
        return this.f27199d;
    }

    public boolean equals(Object obj) {
        ImmutableList<CrashlyticsReport.CustomAttribute> immutableList;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application application = (CrashlyticsReport.Session.Event.Application) obj;
        return this.f27196a.equals(application.mo16042d()) && ((immutableList = this.f27197b) != null ? immutableList.equals(application.mo16043c()) : application.mo16043c() == null) && ((bool = this.f27198c) != null ? bool.equals(application.mo16044b()) : application.mo16044b() == null) && this.f27199d == application.mo16041e();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* renamed from: f */
    public CrashlyticsReport.Session.Event.Application.Builder mo16040f() {
        return new Builder(this);
    }

    public int hashCode() {
        int hashCode = (this.f27196a.hashCode() ^ 1000003) * 1000003;
        ImmutableList<CrashlyticsReport.CustomAttribute> immutableList = this.f27197b;
        int i = 0;
        int hashCode2 = (hashCode ^ (immutableList == null ? 0 : immutableList.hashCode())) * 1000003;
        Boolean bool = this.f27198c;
        if (bool != null) {
            i = bool.hashCode();
        }
        return ((hashCode2 ^ i) * 1000003) ^ this.f27199d;
    }

    public String toString() {
        return "Application{execution=" + this.f27196a + ", customAttributes=" + this.f27197b + ", background=" + this.f27198c + ", uiOrientation=" + this.f27199d + "}";
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application(CrashlyticsReport.Session.Event.Application.Execution execution, @Nullable ImmutableList<CrashlyticsReport.CustomAttribute> immutableList, @Nullable Boolean bool, int i) {
        this.f27196a = execution;
        this.f27197b = immutableList;
        this.f27198c = bool;
        this.f27199d = i;
    }
}
