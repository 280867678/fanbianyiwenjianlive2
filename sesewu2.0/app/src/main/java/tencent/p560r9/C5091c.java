package tencent.p560r9;

import android.util.JsonReader;
import java.util.Objects;
import tencent.p030aa.DataEncoder;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread;
import tencent.p529q9.C4532b0;
import tencent.p560r9.CrashlyticsReportJsonTransform;
import tencent.p583s1.outline;

/* compiled from: lambda */
/* renamed from: tencent.r9.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C5091c implements CrashlyticsReportJsonTransform.AbstractC5095a {

    /* renamed from: a */
    public static final /* synthetic */ C5091c f19727a = new C5091c();

    @Override // tencent.p560r9.CrashlyticsReportJsonTransform.AbstractC5095a
    /* renamed from: a */
    public final Object mo3819a(JsonReader jsonReader) {
        DataEncoder aVar = CrashlyticsReportJsonTransform.f19731a;
        jsonReader.beginObject();
        String str = null;
        Integer num = null;
        C4532b0 b0Var = null;
        while (jsonReader.hasNext()) {
            String t = outline.m3601t(jsonReader);
            char c = 65535;
            switch (t.hashCode()) {
                case -1266514778:
                    if (t.equals("frames")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3373707:
                    if (t.equals("name")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2125650548:
                    if (t.equals("importance")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    b0Var = CrashlyticsReportJsonTransform.m3825a(jsonReader, C5090b.f19726a);
                    break;
                case 1:
                    str = jsonReader.nextString();
                    Objects.requireNonNull(str, "Null name");
                    break;
                case 2:
                    num = Integer.valueOf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        String str2 = str == null ? " name" : "";
        if (num == null) {
            str2 = outline.m3662D(str2, " importance");
        }
        if (b0Var == null) {
            str2 = outline.m3662D(str2, " frames");
        }
        if (str2.isEmpty()) {
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread(str, num.intValue(), b0Var, null);
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str2));
    }
}
