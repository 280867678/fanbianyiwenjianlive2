package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_Application_Organization extends CrashlyticsReport.Session.Application.Organization {

    /* renamed from: a */
    public final String f27167a;

    /* loaded from: classes2.dex */
    static final class Builder extends CrashlyticsReport.Session.Application.Organization.Builder {
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization
    @NonNull
    /* renamed from: a */
    public String mo16086a() {
        return this.f27167a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.Session.Application.Organization) {
            return this.f27167a.equals(((CrashlyticsReport.Session.Application.Organization) obj).mo16086a());
        }
        return false;
    }

    public int hashCode() {
        return this.f27167a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Organization{clsId=" + this.f27167a + "}";
    }
}
