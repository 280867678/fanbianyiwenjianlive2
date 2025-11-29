package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution extends CrashlyticsReport.Session.Event.Application.Execution {

    /* renamed from: a */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> f27204a;

    /* renamed from: b */
    public final CrashlyticsReport.Session.Event.Application.Execution.Exception f27205b;

    /* renamed from: c */
    public final CrashlyticsReport.Session.Event.Application.Execution.Signal f27206c;

    /* renamed from: d */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> f27207d;

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    @NonNull
    /* renamed from: b */
    public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> mo16033b() {
        return this.f27207d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    @NonNull
    /* renamed from: c */
    public CrashlyticsReport.Session.Event.Application.Execution.Exception mo16032c() {
        return this.f27205b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    @NonNull
    /* renamed from: d */
    public CrashlyticsReport.Session.Event.Application.Execution.Signal mo16031d() {
        return this.f27206c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    @NonNull
    /* renamed from: e */
    public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> mo16030e() {
        return this.f27204a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution execution = (CrashlyticsReport.Session.Event.Application.Execution) obj;
        return this.f27204a.equals(execution.mo16030e()) && this.f27205b.equals(execution.mo16032c()) && this.f27206c.equals(execution.mo16031d()) && this.f27207d.equals(execution.mo16033b());
    }

    public int hashCode() {
        return ((((((this.f27204a.hashCode() ^ 1000003) * 1000003) ^ this.f27205b.hashCode()) * 1000003) ^ this.f27206c.hashCode()) * 1000003) ^ this.f27207d.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.f27204a + ", exception=" + this.f27205b + ", signal=" + this.f27206c + ", binaries=" + this.f27207d + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Builder {

        /* renamed from: a */
        public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> f27208a;

        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception f27209b;

        /* renamed from: c */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal f27210c;

        /* renamed from: d */
        public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> f27211d;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Builder mo16016a(CrashlyticsReport.Session.Event.Application.Execution.Exception exception) {
            if (exception != null) {
                this.f27209b = exception;
                return this;
            }
            throw new NullPointerException("Null exception");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Builder mo16013b(ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> immutableList) {
            if (immutableList != null) {
                this.f27208a = immutableList;
                return this;
            }
            throw new NullPointerException("Null threads");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Builder mo16015a(CrashlyticsReport.Session.Event.Application.Execution.Signal signal) {
            if (signal != null) {
                this.f27210c = signal;
                return this;
            }
            throw new NullPointerException("Null signal");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Builder mo16014a(ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> immutableList) {
            if (immutableList != null) {
                this.f27211d = immutableList;
                return this;
            }
            throw new NullPointerException("Null binaries");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution mo16017a() {
            String str = "";
            if (this.f27208a == null) {
                str = str + " threads";
            }
            if (this.f27209b == null) {
                str = str + " exception";
            }
            if (this.f27210c == null) {
                str = str + " signal";
            }
            if (this.f27211d == null) {
                str = str + " binaries";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution(this.f27208a, this.f27209b, this.f27210c, this.f27211d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution(ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> immutableList, CrashlyticsReport.Session.Event.Application.Execution.Exception exception, CrashlyticsReport.Session.Event.Application.Execution.Signal signal, ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> immutableList2) {
        this.f27204a = immutableList;
        this.f27205b = exception;
        this.f27206c = signal;
        this.f27207d = immutableList2;
    }
}
