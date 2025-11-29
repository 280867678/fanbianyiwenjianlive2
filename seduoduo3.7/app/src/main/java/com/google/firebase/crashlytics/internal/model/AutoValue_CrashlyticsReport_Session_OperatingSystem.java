package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_OperatingSystem extends CrashlyticsReport.Session.OperatingSystem {

    /* renamed from: a */
    public final int f27266a;

    /* renamed from: b */
    public final String f27267b;

    /* renamed from: c */
    public final String f27268c;

    /* renamed from: d */
    public final boolean f27269d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.OperatingSystem.Builder {

        /* renamed from: a */
        public Integer f27270a;

        /* renamed from: b */
        public String f27271b;

        /* renamed from: c */
        public String f27272c;

        /* renamed from: d */
        public Boolean f27273d;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.OperatingSystem.Builder mo15942a(int i) {
            this.f27270a = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.OperatingSystem.Builder mo15939b(String str) {
            if (str != null) {
                this.f27271b = str;
                return this;
            }
            throw new NullPointerException("Null version");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.OperatingSystem.Builder mo15941a(String str) {
            if (str != null) {
                this.f27272c = str;
                return this;
            }
            throw new NullPointerException("Null buildVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.OperatingSystem.Builder mo15940a(boolean z) {
            this.f27273d = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.OperatingSystem mo15943a() {
            String str = "";
            if (this.f27270a == null) {
                str = str + " platform";
            }
            if (this.f27271b == null) {
                str = str + " version";
            }
            if (this.f27272c == null) {
                str = str + " buildVersion";
            }
            if (this.f27273d == null) {
                str = str + " jailbroken";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_OperatingSystem(this.f27270a.intValue(), this.f27271b, this.f27272c, this.f27273d.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    @NonNull
    /* renamed from: b */
    public String mo15947b() {
        return this.f27268c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    /* renamed from: c */
    public int mo15946c() {
        return this.f27266a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    @NonNull
    /* renamed from: d */
    public String mo15945d() {
        return this.f27267b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    /* renamed from: e */
    public boolean mo15944e() {
        return this.f27269d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.OperatingSystem)) {
            return false;
        }
        CrashlyticsReport.Session.OperatingSystem operatingSystem = (CrashlyticsReport.Session.OperatingSystem) obj;
        return this.f27266a == operatingSystem.mo15946c() && this.f27267b.equals(operatingSystem.mo15945d()) && this.f27268c.equals(operatingSystem.mo15947b()) && this.f27269d == operatingSystem.mo15944e();
    }

    public int hashCode() {
        return ((((((this.f27266a ^ 1000003) * 1000003) ^ this.f27267b.hashCode()) * 1000003) ^ this.f27268c.hashCode()) * 1000003) ^ (this.f27269d ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f27266a + ", version=" + this.f27267b + ", buildVersion=" + this.f27268c + ", jailbroken=" + this.f27269d + "}";
    }

    public AutoValue_CrashlyticsReport_Session_OperatingSystem(int i, String str, String str2, boolean z) {
        this.f27266a = i;
        this.f27267b = str;
        this.f27268c = str2;
        this.f27269d = z;
    }
}
