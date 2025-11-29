package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread */
/* loaded from: classes2.dex */
public final class C4043x7e3e3ebd extends CrashlyticsReport.Session.Event.Application.Execution.Thread {

    /* renamed from: a */
    public final String f27236a;

    /* renamed from: b */
    public final int f27237b;

    /* renamed from: c */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> f27238c;

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread
    @NonNull
    /* renamed from: b */
    public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> mo15991b() {
        return this.f27238c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread
    /* renamed from: c */
    public int mo15990c() {
        return this.f27237b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread
    @NonNull
    /* renamed from: d */
    public String mo15989d() {
        return this.f27236a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Thread)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Thread thread = (CrashlyticsReport.Session.Event.Application.Execution.Thread) obj;
        return this.f27236a.equals(thread.mo15989d()) && this.f27237b == thread.mo15990c() && this.f27238c.equals(thread.mo15991b());
    }

    public int hashCode() {
        return ((((this.f27236a.hashCode() ^ 1000003) * 1000003) ^ this.f27237b) * 1000003) ^ this.f27238c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.f27236a + ", importance=" + this.f27237b + ", frames=" + this.f27238c + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder {

        /* renamed from: a */
        public String f27239a;

        /* renamed from: b */
        public Integer f27240b;

        /* renamed from: c */
        public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> f27241c;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder mo15985a(String str) {
            if (str != null) {
                this.f27239a = str;
                return this;
            }
            throw new NullPointerException("Null name");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder mo15987a(int i) {
            this.f27240b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder mo15986a(ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> immutableList) {
            if (immutableList != null) {
                this.f27241c = immutableList;
                return this;
            }
            throw new NullPointerException("Null frames");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread mo15988a() {
            String str = "";
            if (this.f27239a == null) {
                str = str + " name";
            }
            if (this.f27240b == null) {
                str = str + " importance";
            }
            if (this.f27241c == null) {
                str = str + " frames";
            }
            if (str.isEmpty()) {
                return new C4043x7e3e3ebd(this.f27239a, this.f27240b.intValue(), this.f27241c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public C4043x7e3e3ebd(String str, int i, ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> immutableList) {
        this.f27236a = str;
        this.f27237b = i;
        this.f27238c = immutableList;
    }
}
