package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_CustomAttribute extends CrashlyticsReport.CustomAttribute {

    /* renamed from: a */
    public final String f27123a;

    /* renamed from: b */
    public final String f27124b;

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute
    @NonNull
    /* renamed from: b */
    public String mo16130b() {
        return this.f27123a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute
    @NonNull
    /* renamed from: c */
    public String mo16129c() {
        return this.f27124b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.CustomAttribute)) {
            return false;
        }
        CrashlyticsReport.CustomAttribute customAttribute = (CrashlyticsReport.CustomAttribute) obj;
        return this.f27123a.equals(customAttribute.mo16130b()) && this.f27124b.equals(customAttribute.mo16129c());
    }

    public int hashCode() {
        return ((this.f27123a.hashCode() ^ 1000003) * 1000003) ^ this.f27124b.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f27123a + ", value=" + this.f27124b + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.CustomAttribute.Builder {

        /* renamed from: a */
        public String f27125a;

        /* renamed from: b */
        public String f27126b;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder
        /* renamed from: a */
        public CrashlyticsReport.CustomAttribute.Builder mo16127a(String str) {
            if (str != null) {
                this.f27125a = str;
                return this;
            }
            throw new NullPointerException("Null key");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder
        /* renamed from: b */
        public CrashlyticsReport.CustomAttribute.Builder mo16126b(String str) {
            if (str != null) {
                this.f27126b = str;
                return this;
            }
            throw new NullPointerException("Null value");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder
        /* renamed from: a */
        public CrashlyticsReport.CustomAttribute mo16128a() {
            String str = "";
            if (this.f27125a == null) {
                str = str + " key";
            }
            if (this.f27126b == null) {
                str = str + " value";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_CustomAttribute(this.f27125a, this.f27126b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_CrashlyticsReport_CustomAttribute(String str, String str2) {
        this.f27123a = str;
        this.f27124b = str2;
    }
}
