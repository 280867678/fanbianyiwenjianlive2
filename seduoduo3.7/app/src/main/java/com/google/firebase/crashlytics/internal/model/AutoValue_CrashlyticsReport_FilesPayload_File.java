package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class AutoValue_CrashlyticsReport_FilesPayload_File extends CrashlyticsReport.FilesPayload.File {

    /* renamed from: a */
    public final String f27131a;

    /* renamed from: b */
    public final byte[] f27132b;

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File
    @NonNull
    /* renamed from: b */
    public byte[] mo16118b() {
        return this.f27132b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File
    @NonNull
    /* renamed from: c */
    public String mo16117c() {
        return this.f27131a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.FilesPayload.File)) {
            return false;
        }
        CrashlyticsReport.FilesPayload.File file = (CrashlyticsReport.FilesPayload.File) obj;
        if (this.f27131a.equals(file.mo16117c())) {
            if (Arrays.equals(this.f27132b, file instanceof AutoValue_CrashlyticsReport_FilesPayload_File ? ((AutoValue_CrashlyticsReport_FilesPayload_File) file).f27132b : file.mo16118b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f27131a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f27132b);
    }

    public String toString() {
        return "File{filename=" + this.f27131a + ", contents=" + Arrays.toString(this.f27132b) + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends CrashlyticsReport.FilesPayload.File.Builder {

        /* renamed from: a */
        public String f27133a;

        /* renamed from: b */
        public byte[] f27134b;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        /* renamed from: a */
        public CrashlyticsReport.FilesPayload.File.Builder mo16115a(String str) {
            if (str != null) {
                this.f27133a = str;
                return this;
            }
            throw new NullPointerException("Null filename");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        /* renamed from: a */
        public CrashlyticsReport.FilesPayload.File.Builder mo16114a(byte[] bArr) {
            if (bArr != null) {
                this.f27134b = bArr;
                return this;
            }
            throw new NullPointerException("Null contents");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        /* renamed from: a */
        public CrashlyticsReport.FilesPayload.File mo16116a() {
            String str = "";
            if (this.f27133a == null) {
                str = str + " filename";
            }
            if (this.f27134b == null) {
                str = str + " contents";
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_FilesPayload_File(this.f27133a, this.f27134b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_CrashlyticsReport_FilesPayload_File(String str, byte[] bArr) {
        this.f27131a = str;
        this.f27132b = bArr;
    }
}
