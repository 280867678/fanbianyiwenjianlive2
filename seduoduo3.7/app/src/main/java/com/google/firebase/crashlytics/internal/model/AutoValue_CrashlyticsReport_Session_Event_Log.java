package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Log extends CrashlyticsReport.Session.Event.Log {

    /* renamed from: a */
    public final String f27264a;

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log
    @NonNull
    /* renamed from: b */
    public String mo15951b() {
        return this.f27264a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.Session.Event.Log) {
            return this.f27264a.equals(((CrashlyticsReport.Session.Event.Log) obj).mo15951b());
        }
        return false;
    }

    public int hashCode() {
        return this.f27264a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f27264a + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Log.Builder {

        /* renamed from: a */
        public String f27265a;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Log.Builder mo15949a(String str) {
            if (str != null) {
                this.f27265a = str;
                return this;
            }
            throw new NullPointerException("Null content");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Log mo15950a() {
            String str = "";
            if (this.f27265a == null) {
                str = str + " content";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Log(this.f27265a);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Log(String str) {
        this.f27264a = str;
    }
}
