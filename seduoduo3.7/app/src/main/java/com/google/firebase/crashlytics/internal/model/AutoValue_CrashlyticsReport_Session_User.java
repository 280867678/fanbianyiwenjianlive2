package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_User extends CrashlyticsReport.Session.User {

    /* renamed from: a */
    public final String f27274a;

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User
    @NonNull
    /* renamed from: b */
    public String mo15937b() {
        return this.f27274a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.Session.User) {
            return this.f27274a.equals(((CrashlyticsReport.Session.User) obj).mo15937b());
        }
        return false;
    }

    public int hashCode() {
        return this.f27274a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f27274a + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.User.Builder {

        /* renamed from: a */
        public String f27275a;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.User.Builder mo15935a(String str) {
            if (str != null) {
                this.f27275a = str;
                return this;
            }
            throw new NullPointerException("Null identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.User mo15936a() {
            String str = "";
            if (this.f27275a == null) {
                str = str + " identifier";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_User(this.f27275a);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_CrashlyticsReport_Session_User(String str) {
        this.f27274a = str;
    }
}
