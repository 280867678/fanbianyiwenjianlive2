package tencent.p529q9;

import java.util.Arrays;
import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.q9.f */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReport_FilesPayload_File extends CrashlyticsReport.AbstractC4506d.AbstractC4507a {

    /* renamed from: a */
    public final String f17923a;

    /* renamed from: b */
    public final byte[] f17924b;

    public AutoValue_CrashlyticsReport_FilesPayload_File(String str, byte[] bArr, C4540a aVar) {
        this.f17923a = str;
        this.f17924b = bArr;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4506d.AbstractC4507a
    /* renamed from: a */
    public byte[] mo4684a() {
        return this.f17924b;
    }

    @Override // tencent.p529q9.CrashlyticsReport.AbstractC4506d.AbstractC4507a
    /* renamed from: b */
    public String mo4683b() {
        return this.f17923a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.AbstractC4506d.AbstractC4507a)) {
            return false;
        }
        CrashlyticsReport.AbstractC4506d.AbstractC4507a aVar = (CrashlyticsReport.AbstractC4506d.AbstractC4507a) obj;
        if (this.f17923a.equals(aVar.mo4683b())) {
            if (Arrays.equals(this.f17924b, aVar instanceof AutoValue_CrashlyticsReport_FilesPayload_File ? ((AutoValue_CrashlyticsReport_FilesPayload_File) aVar).f17924b : aVar.mo4684a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f17923a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f17924b);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("File{filename=");
        T.append(this.f17923a);
        T.append(", contents=");
        T.append(Arrays.toString(this.f17924b));
        T.append("}");
        return T.toString();
    }
}
