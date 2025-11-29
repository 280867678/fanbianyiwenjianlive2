package tencent.p560r9;

import android.util.JsonReader;
import java.util.Objects;
import tencent.p030aa.DataEncoder;
import tencent.p529q9.AutoValue_CrashlyticsReport_CustomAttribute;
import tencent.p560r9.CrashlyticsReportJsonTransform;
import tencent.p583s1.outline;

/* compiled from: lambda */
/* renamed from: tencent.r9.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C5094f implements CrashlyticsReportJsonTransform.AbstractC5095a {

    /* renamed from: a */
    public static final /* synthetic */ C5094f f19730a = new C5094f();

    @Override // tencent.p560r9.CrashlyticsReportJsonTransform.AbstractC5095a
    /* renamed from: a */
    public final Object mo3819a(JsonReader jsonReader) {
        DataEncoder aVar = CrashlyticsReportJsonTransform.f19731a;
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("key")) {
                str = jsonReader.nextString();
                Objects.requireNonNull(str, "Null key");
            } else if (!nextName.equals("value")) {
                jsonReader.skipValue();
            } else {
                str2 = jsonReader.nextString();
                Objects.requireNonNull(str2, "Null value");
            }
        }
        jsonReader.endObject();
        String str3 = str == null ? " key" : "";
        if (str2 == null) {
            str3 = outline.m3662D(str3, " value");
        }
        if (str3.isEmpty()) {
            return new AutoValue_CrashlyticsReport_CustomAttribute(str, str2, null);
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str3));
    }
}
