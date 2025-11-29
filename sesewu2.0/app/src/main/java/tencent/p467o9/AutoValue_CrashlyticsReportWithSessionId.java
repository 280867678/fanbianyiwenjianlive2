package tencent.p467o9;

import java.io.File;
import java.util.Objects;
import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.o9.i */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReportWithSessionId extends CrashlyticsReportWithSessionId {

    /* renamed from: a */
    public final CrashlyticsReport f16260a;

    /* renamed from: b */
    public final String f16261b;

    /* renamed from: c */
    public final File f16262c;

    public AutoValue_CrashlyticsReportWithSessionId(CrashlyticsReport a0Var, String str, File file) {
        Objects.requireNonNull(a0Var, "Null report");
        this.f16260a = a0Var;
        Objects.requireNonNull(str, "Null sessionId");
        this.f16261b = str;
        Objects.requireNonNull(file, "Null reportFile");
        this.f16262c = file;
    }

    @Override // tencent.p467o9.CrashlyticsReportWithSessionId
    /* renamed from: a */
    public CrashlyticsReport mo5417a() {
        return this.f16260a;
    }

    @Override // tencent.p467o9.CrashlyticsReportWithSessionId
    /* renamed from: b */
    public File mo5416b() {
        return this.f16262c;
    }

    @Override // tencent.p467o9.CrashlyticsReportWithSessionId
    /* renamed from: c */
    public String mo5415c() {
        return this.f16261b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReportWithSessionId)) {
            return false;
        }
        CrashlyticsReportWithSessionId e0Var = (CrashlyticsReportWithSessionId) obj;
        return this.f16260a.equals(e0Var.mo5417a()) && this.f16261b.equals(e0Var.mo5415c()) && this.f16262c.equals(e0Var.mo5416b());
    }

    public int hashCode() {
        return ((((this.f16260a.hashCode() ^ 1000003) * 1000003) ^ this.f16261b.hashCode()) * 1000003) ^ this.f16262c.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("CrashlyticsReportWithSessionId{report=");
        T.append(this.f16260a);
        T.append(", sessionId=");
        T.append(this.f16261b);
        T.append(", reportFile=");
        T.append(this.f16262c);
        T.append("}");
        return T.toString();
    }
}
