package tencent.p560r9;

import android.util.Base64;
import android.util.JsonReader;
import java.util.Objects;
import tencent.p030aa.DataEncoder;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage;
import tencent.p529q9.CrashlyticsReport;
import tencent.p560r9.CrashlyticsReportJsonTransform;
import tencent.p583s1.outline;

/* compiled from: lambda */
/* renamed from: tencent.r9.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C5093e implements CrashlyticsReportJsonTransform.AbstractC5095a {

    /* renamed from: a */
    public static final /* synthetic */ C5093e f19729a = new C5093e();

    @Override // tencent.p560r9.CrashlyticsReportJsonTransform.AbstractC5095a
    /* renamed from: a */
    public final Object mo3819a(JsonReader jsonReader) {
        DataEncoder aVar = CrashlyticsReportJsonTransform.f19731a;
        jsonReader.beginObject();
        Long l = null;
        Long l2 = null;
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String t = outline.m3601t(jsonReader);
            char c = 65535;
            switch (t.hashCode()) {
                case 3373707:
                    if (t.equals("name")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3530753:
                    if (t.equals("size")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3601339:
                    if (t.equals("uuid")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1153765347:
                    if (t.equals("baseAddress")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    str = jsonReader.nextString();
                    Objects.requireNonNull(str, "Null name");
                    break;
                case 1:
                    l2 = Long.valueOf(jsonReader.nextLong());
                    break;
                case 2:
                    str2 = new String(Base64.decode(jsonReader.nextString(), 2), CrashlyticsReport.f17885a);
                    break;
                case 3:
                    l = Long.valueOf(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        String str3 = l == null ? " baseAddress" : "";
        if (l2 == null) {
            str3 = outline.m3662D(str3, " size");
        }
        if (str == null) {
            str3 = outline.m3662D(str3, " name");
        }
        if (str3.isEmpty()) {
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage(l.longValue(), l2.longValue(), str, str2, null);
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str3));
    }
}
