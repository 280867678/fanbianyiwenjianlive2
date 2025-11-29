package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_Session_Event extends CrashlyticsReport.Session.Event {

    /* renamed from: a */
    public final long f27186a;

    /* renamed from: b */
    public final String f27187b;

    /* renamed from: c */
    public final CrashlyticsReport.Session.Event.Application f27188c;

    /* renamed from: d */
    public final CrashlyticsReport.Session.Event.Device f27189d;

    /* renamed from: e */
    public final CrashlyticsReport.Session.Event.Log f27190e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Builder {

        /* renamed from: a */
        public Long f27191a;

        /* renamed from: b */
        public String f27192b;

        /* renamed from: c */
        public CrashlyticsReport.Session.Event.Application f27193c;

        /* renamed from: d */
        public CrashlyticsReport.Session.Event.Device f27194d;

        /* renamed from: e */
        public CrashlyticsReport.Session.Event.Log f27195e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Builder mo15971a(long j) {
            this.f27191a = Long.valueOf(j);
            return this;
        }

        public Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Builder mo15967a(String str) {
            if (str != null) {
                this.f27192b = str;
                return this;
            }
            throw new NullPointerException("Null type");
        }

        public Builder(CrashlyticsReport.Session.Event event) {
            this.f27191a = Long.valueOf(event.mo16048e());
            this.f27192b = event.mo16047f();
            this.f27193c = event.mo16051b();
            this.f27194d = event.mo16050c();
            this.f27195e = event.mo16049d();
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Builder mo15970a(CrashlyticsReport.Session.Event.Application application) {
            if (application != null) {
                this.f27193c = application;
                return this;
            }
            throw new NullPointerException("Null app");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Builder mo15969a(CrashlyticsReport.Session.Event.Device device) {
            if (device != null) {
                this.f27194d = device;
                return this;
            }
            throw new NullPointerException("Null device");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Builder mo15968a(CrashlyticsReport.Session.Event.Log log) {
            this.f27195e = log;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event mo15972a() {
            String str = "";
            if (this.f27191a == null) {
                str = str + " timestamp";
            }
            if (this.f27192b == null) {
                str = str + " type";
            }
            if (this.f27193c == null) {
                str = str + " app";
            }
            if (this.f27194d == null) {
                str = str + " device";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event(this.f27191a.longValue(), this.f27192b, this.f27193c, this.f27194d, this.f27195e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    @NonNull
    /* renamed from: b */
    public CrashlyticsReport.Session.Event.Application mo16051b() {
        return this.f27188c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    @NonNull
    /* renamed from: c */
    public CrashlyticsReport.Session.Event.Device mo16050c() {
        return this.f27189d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    @Nullable
    /* renamed from: d */
    public CrashlyticsReport.Session.Event.Log mo16049d() {
        return this.f27190e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    /* renamed from: e */
    public long mo16048e() {
        return this.f27186a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event)) {
            return false;
        }
        CrashlyticsReport.Session.Event event = (CrashlyticsReport.Session.Event) obj;
        if (this.f27186a == event.mo16048e() && this.f27187b.equals(event.mo16047f()) && this.f27188c.equals(event.mo16051b()) && this.f27189d.equals(event.mo16050c())) {
            CrashlyticsReport.Session.Event.Log log = this.f27190e;
            if (log == null) {
                if (event.mo16049d() == null) {
                    return true;
                }
            } else if (log.equals(event.mo16049d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    @NonNull
    /* renamed from: f */
    public String mo16047f() {
        return this.f27187b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    /* renamed from: g */
    public CrashlyticsReport.Session.Event.Builder mo16046g() {
        return new Builder(this);
    }

    public int hashCode() {
        long j = this.f27186a;
        int hashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f27187b.hashCode()) * 1000003) ^ this.f27188c.hashCode()) * 1000003) ^ this.f27189d.hashCode()) * 1000003;
        CrashlyticsReport.Session.Event.Log log = this.f27190e;
        return (log == null ? 0 : log.hashCode()) ^ hashCode;
    }

    public String toString() {
        return "Event{timestamp=" + this.f27186a + ", type=" + this.f27187b + ", app=" + this.f27188c + ", device=" + this.f27189d + ", log=" + this.f27190e + "}";
    }

    public AutoValue_CrashlyticsReport_Session_Event(long j, String str, CrashlyticsReport.Session.Event.Application application, CrashlyticsReport.Session.Event.Device device, @Nullable CrashlyticsReport.Session.Event.Log log) {
        this.f27186a = j;
        this.f27187b = str;
        this.f27188c = application;
        this.f27189d = device;
        this.f27190e = log;
    }
}
