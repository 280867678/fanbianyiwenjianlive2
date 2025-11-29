package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReportWithSessionId extends CrashlyticsReportWithSessionId {

    /* renamed from: a */
    public final CrashlyticsReport f26863a;

    /* renamed from: b */
    public final String f26864b;

    public AutoValue_CrashlyticsReportWithSessionId(CrashlyticsReport crashlyticsReport, String str) {
        if (crashlyticsReport != null) {
            this.f26863a = crashlyticsReport;
            if (str != null) {
                this.f26864b = str;
                return;
            }
            throw new NullPointerException("Null sessionId");
        }
        throw new NullPointerException("Null report");
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    /* renamed from: a */
    public CrashlyticsReport mo16301a() {
        return this.f26863a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    /* renamed from: b */
    public String mo16299b() {
        return this.f26864b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReportWithSessionId)) {
            return false;
        }
        CrashlyticsReportWithSessionId crashlyticsReportWithSessionId = (CrashlyticsReportWithSessionId) obj;
        return this.f26863a.equals(crashlyticsReportWithSessionId.mo16301a()) && this.f26864b.equals(crashlyticsReportWithSessionId.mo16299b());
    }

    public int hashCode() {
        return ((this.f26863a.hashCode() ^ 1000003) * 1000003) ^ this.f26864b.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f26863a + ", sessionId=" + this.f26864b + "}";
    }
}
