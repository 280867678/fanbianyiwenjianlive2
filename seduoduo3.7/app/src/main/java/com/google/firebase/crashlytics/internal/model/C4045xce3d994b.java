package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame */
/* loaded from: classes2.dex */
public final class C4045xce3d994b extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame {

    /* renamed from: a */
    public final long f27242a;

    /* renamed from: b */
    public final String f27243b;

    /* renamed from: c */
    public final String f27244c;

    /* renamed from: d */
    public final long f27245d;

    /* renamed from: e */
    public final int f27246e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder {

        /* renamed from: a */
        public Long f27247a;

        /* renamed from: b */
        public String f27248b;

        /* renamed from: c */
        public String f27249c;

        /* renamed from: d */
        public Long f27250d;

        /* renamed from: e */
        public Integer f27251e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo15975a(String str) {
            this.f27249c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo15974b(long j) {
            this.f27247a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo15976a(long j) {
            this.f27250d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo15973b(String str) {
            if (str != null) {
                this.f27248b = str;
                return this;
            }
            throw new NullPointerException("Null symbol");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo15977a(int i) {
            this.f27251e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame mo15978a() {
            String str = "";
            if (this.f27247a == null) {
                str = str + " pc";
            }
            if (this.f27248b == null) {
                str = str + " symbol";
            }
            if (this.f27250d == null) {
                str = str + " offset";
            }
            if (this.f27251e == null) {
                str = str + " importance";
            }
            if (str.isEmpty()) {
                return new C4045xce3d994b(this.f27247a.longValue(), this.f27248b, this.f27249c, this.f27250d.longValue(), this.f27251e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    @Nullable
    /* renamed from: b */
    public String mo15983b() {
        return this.f27244c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    /* renamed from: c */
    public int mo15982c() {
        return this.f27246e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    /* renamed from: d */
    public long mo15981d() {
        return this.f27245d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    /* renamed from: e */
    public long mo15980e() {
        return this.f27242a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame = (CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame) obj;
        return this.f27242a == frame.mo15980e() && this.f27243b.equals(frame.mo15979f()) && ((str = this.f27244c) != null ? str.equals(frame.mo15983b()) : frame.mo15983b() == null) && this.f27245d == frame.mo15981d() && this.f27246e == frame.mo15982c();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    @NonNull
    /* renamed from: f */
    public String mo15979f() {
        return this.f27243b;
    }

    public int hashCode() {
        long j = this.f27242a;
        int hashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f27243b.hashCode()) * 1000003;
        String str = this.f27244c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j2 = this.f27245d;
        return this.f27246e ^ ((((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.f27242a + ", symbol=" + this.f27243b + ", file=" + this.f27244c + ", offset=" + this.f27245d + ", importance=" + this.f27246e + "}";
    }

    public C4045xce3d994b(long j, String str, @Nullable String str2, long j2, int i) {
        this.f27242a = j;
        this.f27243b = str;
        this.f27244c = str2;
        this.f27245d = j2;
        this.f27246e = i;
    }
}
