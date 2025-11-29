package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception */
/* loaded from: classes2.dex */
public final class C4039xc2f5febc extends CrashlyticsReport.Session.Event.Application.Execution.Exception {

    /* renamed from: a */
    public final String f27220a;

    /* renamed from: b */
    public final String f27221b;

    /* renamed from: c */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> f27222c;

    /* renamed from: d */
    public final CrashlyticsReport.Session.Event.Application.Execution.Exception f27223d;

    /* renamed from: e */
    public final int f27224e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder {

        /* renamed from: a */
        public String f27225a;

        /* renamed from: b */
        public String f27226b;

        /* renamed from: c */
        public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> f27227c;

        /* renamed from: d */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception f27228d;

        /* renamed from: e */
        public Integer f27229e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo16002a(String str) {
            this.f27226b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo16001b(String str) {
            if (str != null) {
                this.f27225a = str;
                return this;
            }
            throw new NullPointerException("Null type");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo16003a(ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> immutableList) {
            if (immutableList != null) {
                this.f27227c = immutableList;
                return this;
            }
            throw new NullPointerException("Null frames");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo16004a(CrashlyticsReport.Session.Event.Application.Execution.Exception exception) {
            this.f27228d = exception;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo16005a(int i) {
            this.f27229e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception mo16006a() {
            String str = "";
            if (this.f27225a == null) {
                str = str + " type";
            }
            if (this.f27227c == null) {
                str = str + " frames";
            }
            if (this.f27229e == null) {
                str = str + " overflowCount";
            }
            if (str.isEmpty()) {
                return new C4039xc2f5febc(this.f27225a, this.f27226b, this.f27227c, this.f27228d, this.f27229e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    @Nullable
    /* renamed from: b */
    public CrashlyticsReport.Session.Event.Application.Execution.Exception mo16011b() {
        return this.f27223d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    @NonNull
    /* renamed from: c */
    public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> mo16010c() {
        return this.f27222c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    /* renamed from: d */
    public int mo16009d() {
        return this.f27224e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    @Nullable
    /* renamed from: e */
    public String mo16008e() {
        return this.f27221b;
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Exception)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception2 = (CrashlyticsReport.Session.Event.Application.Execution.Exception) obj;
        return this.f27220a.equals(exception2.mo16007f()) && ((str = this.f27221b) != null ? str.equals(exception2.mo16008e()) : exception2.mo16008e() == null) && this.f27222c.equals(exception2.mo16010c()) && ((exception = this.f27223d) != null ? exception.equals(exception2.mo16011b()) : exception2.mo16011b() == null) && this.f27224e == exception2.mo16009d();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    @NonNull
    /* renamed from: f */
    public String mo16007f() {
        return this.f27220a;
    }

    public int hashCode() {
        int hashCode = (this.f27220a.hashCode() ^ 1000003) * 1000003;
        String str = this.f27221b;
        int i = 0;
        int hashCode2 = (((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f27222c.hashCode()) * 1000003;
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception = this.f27223d;
        if (exception != null) {
            i = exception.hashCode();
        }
        return ((hashCode2 ^ i) * 1000003) ^ this.f27224e;
    }

    public String toString() {
        return "Exception{type=" + this.f27220a + ", reason=" + this.f27221b + ", frames=" + this.f27222c + ", causedBy=" + this.f27223d + ", overflowCount=" + this.f27224e + "}";
    }

    public C4039xc2f5febc(String str, @Nullable String str2, ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> immutableList, @Nullable CrashlyticsReport.Session.Event.Application.Execution.Exception exception, int i) {
        this.f27220a = str;
        this.f27221b = str2;
        this.f27222c = immutableList;
        this.f27223d = exception;
        this.f27224e = i;
    }
}
