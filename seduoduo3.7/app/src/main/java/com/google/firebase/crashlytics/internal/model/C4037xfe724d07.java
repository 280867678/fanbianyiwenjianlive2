package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.encoders.annotations.Encodable;

/* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage */
/* loaded from: classes2.dex */
public final class C4037xfe724d07 extends CrashlyticsReport.Session.Event.Application.Execution.BinaryImage {

    /* renamed from: a */
    public final long f27212a;

    /* renamed from: b */
    public final long f27213b;

    /* renamed from: c */
    public final String f27214c;

    /* renamed from: d */
    public final String f27215d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder {

        /* renamed from: a */
        public Long f27216a;

        /* renamed from: b */
        public Long f27217b;

        /* renamed from: c */
        public String f27218c;

        /* renamed from: d */
        public String f27219d;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder mo16022a(long j) {
            this.f27216a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder mo16019b(long j) {
            this.f27217b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder mo16021a(String str) {
            if (str != null) {
                this.f27218c = str;
                return this;
            }
            throw new NullPointerException("Null name");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder mo16018b(@Nullable String str) {
            this.f27219d = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage mo16023a() {
            String str = "";
            if (this.f27216a == null) {
                str = str + " baseAddress";
            }
            if (this.f27217b == null) {
                str = str + " size";
            }
            if (this.f27218c == null) {
                str = str + " name";
            }
            if (str.isEmpty()) {
                return new C4037xfe724d07(this.f27216a.longValue(), this.f27217b.longValue(), this.f27218c, this.f27219d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    @NonNull
    /* renamed from: b */
    public long mo16028b() {
        return this.f27212a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    @NonNull
    /* renamed from: c */
    public String mo16027c() {
        return this.f27214c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    /* renamed from: d */
    public long mo16026d() {
        return this.f27213b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    @Nullable
    @Encodable.Ignore
    /* renamed from: e */
    public String mo16025e() {
        return this.f27215d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.BinaryImage)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.BinaryImage binaryImage = (CrashlyticsReport.Session.Event.Application.Execution.BinaryImage) obj;
        if (this.f27212a == binaryImage.mo16028b() && this.f27213b == binaryImage.mo16026d() && this.f27214c.equals(binaryImage.mo16027c())) {
            String str = this.f27215d;
            if (str == null) {
                if (binaryImage.mo16025e() == null) {
                    return true;
                }
            } else if (str.equals(binaryImage.mo16025e())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f27212a;
        long j2 = this.f27213b;
        int hashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f27214c.hashCode()) * 1000003;
        String str = this.f27215d;
        return (str == null ? 0 : str.hashCode()) ^ hashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f27212a + ", size=" + this.f27213b + ", name=" + this.f27214c + ", uuid=" + this.f27215d + "}";
    }

    public C4037xfe724d07(long j, long j2, String str, @Nullable String str2) {
        this.f27212a = j;
        this.f27213b = j2;
        this.f27214c = str;
        this.f27215d = str2;
    }
}
