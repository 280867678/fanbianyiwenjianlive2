package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_FilesPayload extends CrashlyticsReport.FilesPayload {

    /* renamed from: a */
    public final ImmutableList<CrashlyticsReport.FilesPayload.File> f27127a;

    /* renamed from: b */
    public final String f27128b;

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload
    @NonNull
    /* renamed from: b */
    public ImmutableList<CrashlyticsReport.FilesPayload.File> mo16124b() {
        return this.f27127a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload
    @Nullable
    /* renamed from: c */
    public String mo16123c() {
        return this.f27128b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.FilesPayload)) {
            return false;
        }
        CrashlyticsReport.FilesPayload filesPayload = (CrashlyticsReport.FilesPayload) obj;
        if (this.f27127a.equals(filesPayload.mo16124b())) {
            String str = this.f27128b;
            if (str == null) {
                if (filesPayload.mo16123c() == null) {
                    return true;
                }
            } else if (str.equals(filesPayload.mo16123c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f27127a.hashCode() ^ 1000003) * 1000003;
        String str = this.f27128b;
        return hashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.f27127a + ", orgId=" + this.f27128b + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.FilesPayload.Builder {

        /* renamed from: a */
        public ImmutableList<CrashlyticsReport.FilesPayload.File> f27129a;

        /* renamed from: b */
        public String f27130b;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder
        /* renamed from: a */
        public CrashlyticsReport.FilesPayload.Builder mo16121a(ImmutableList<CrashlyticsReport.FilesPayload.File> immutableList) {
            if (immutableList != null) {
                this.f27129a = immutableList;
                return this;
            }
            throw new NullPointerException("Null files");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder
        /* renamed from: a */
        public CrashlyticsReport.FilesPayload.Builder mo16120a(String str) {
            this.f27130b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder
        /* renamed from: a */
        public CrashlyticsReport.FilesPayload mo16122a() {
            String str = "";
            if (this.f27129a == null) {
                str = str + " files";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_FilesPayload(this.f27129a, this.f27130b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_CrashlyticsReport_FilesPayload(ImmutableList<CrashlyticsReport.FilesPayload.File> immutableList, @Nullable String str) {
        this.f27127a = immutableList;
        this.f27128b = str;
    }
}
