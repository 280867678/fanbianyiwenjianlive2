package tencent.p560r9;

import android.util.Base64;
import android.util.JsonReader;
import java.util.Objects;
import tencent.p030aa.DataEncoder;
import tencent.p529q9.AutoValue_CrashlyticsReport_FilesPayload_File;
import tencent.p560r9.CrashlyticsReportJsonTransform;
import tencent.p583s1.outline;

/* compiled from: lambda */
/* renamed from: tencent.r9.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C5092d implements CrashlyticsReportJsonTransform.AbstractC5095a {

    /* renamed from: a */
    public static final /* synthetic */ C5092d f19728a = new C5092d();

    @Override // tencent.p560r9.CrashlyticsReportJsonTransform.AbstractC5095a
    /* renamed from: a */
    public final Object mo3819a(JsonReader jsonReader) {
        DataEncoder aVar = CrashlyticsReportJsonTransform.f19731a;
        jsonReader.beginObject();
        String str = null;
        byte[] bArr = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("filename")) {
                str = jsonReader.nextString();
                Objects.requireNonNull(str, "Null filename");
            } else if (!nextName.equals("contents")) {
                jsonReader.skipValue();
            } else {
                bArr = Base64.decode(jsonReader.nextString(), 2);
                Objects.requireNonNull(bArr, "Null contents");
            }
        }
        jsonReader.endObject();
        String str2 = str == null ? " filename" : "";
        if (bArr == null) {
            str2 = outline.m3662D(str2, " contents");
        }
        if (str2.isEmpty()) {
            return new AutoValue_CrashlyticsReport_FilesPayload_File(str, bArr, null);
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str2));
    }
}
