package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal */
/* loaded from: classes2.dex */
public final class C4041x7c929f5b extends CrashlyticsReport.Session.Event.Application.Execution.Signal {

    /* renamed from: a */
    public final String f27230a;

    /* renamed from: b */
    public final String f27231b;

    /* renamed from: c */
    public final long f27232c;

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal
    @NonNull
    /* renamed from: b */
    public long mo15999b() {
        return this.f27232c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal
    @NonNull
    /* renamed from: c */
    public String mo15998c() {
        return this.f27231b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal
    @NonNull
    /* renamed from: d */
    public String mo15997d() {
        return this.f27230a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Signal)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Signal signal = (CrashlyticsReport.Session.Event.Application.Execution.Signal) obj;
        return this.f27230a.equals(signal.mo15997d()) && this.f27231b.equals(signal.mo15998c()) && this.f27232c == signal.mo15999b();
    }

    public int hashCode() {
        long j = this.f27232c;
        return ((((this.f27230a.hashCode() ^ 1000003) * 1000003) ^ this.f27231b.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.f27230a + ", code=" + this.f27231b + ", address=" + this.f27232c + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder {

        /* renamed from: a */
        public String f27233a;

        /* renamed from: b */
        public String f27234b;

        /* renamed from: c */
        public Long f27235c;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder mo15994a(String str) {
            if (str != null) {
                this.f27234b = str;
                return this;
            }
            throw new NullPointerException("Null code");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder mo15993b(String str) {
            if (str != null) {
                this.f27233a = str;
                return this;
            }
            throw new NullPointerException("Null name");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder mo15995a(long j) {
            this.f27235c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal mo15996a() {
            String str = "";
            if (this.f27233a == null) {
                str = str + " name";
            }
            if (this.f27234b == null) {
                str = str + " code";
            }
            if (this.f27235c == null) {
                str = str + " address";
            }
            if (str.isEmpty()) {
                return new C4041x7c929f5b(this.f27233a, this.f27234b, this.f27235c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public C4041x7c929f5b(String str, String str2, long j) {
        this.f27230a = str;
        this.f27231b = str2;
        this.f27232c = j;
    }
}
