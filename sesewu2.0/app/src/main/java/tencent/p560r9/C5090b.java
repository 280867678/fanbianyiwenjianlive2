package tencent.p560r9;

import android.util.JsonReader;
import java.util.Objects;
import tencent.p030aa.DataEncoder;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame;
import tencent.p560r9.CrashlyticsReportJsonTransform;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: lambda */
/* renamed from: tencent.r9.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C5090b implements CrashlyticsReportJsonTransform.AbstractC5095a {

    /* renamed from: a */
    public static final /* synthetic */ C5090b f19726a = new C5090b();

    @Override // tencent.p560r9.CrashlyticsReportJsonTransform.AbstractC5095a
    /* renamed from: a */
    public final Object mo3819a(JsonReader jsonReader) {
        DataEncoder aVar = CrashlyticsReportJsonTransform.f19731a;
        AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.C4556b bVar = new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.C4556b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1019779949:
                    if (nextName.equals(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET)) {
                        c = 0;
                        break;
                    }
                    break;
                case -887523944:
                    if (nextName.equals("symbol")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3571:
                    if (nextName.equals("pc")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3143036:
                    if (nextName.equals("file")) {
                        c = 3;
                        break;
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    bVar.f18020d = Long.valueOf(jsonReader.nextLong());
                    break;
                case 1:
                    String nextString = jsonReader.nextString();
                    Objects.requireNonNull(nextString, "Null symbol");
                    bVar.f18018b = nextString;
                    break;
                case 2:
                    bVar.f18017a = Long.valueOf(jsonReader.nextLong());
                    break;
                case 3:
                    bVar.f18019c = jsonReader.nextString();
                    break;
                case 4:
                    bVar.f18021e = Integer.valueOf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVar.m4607a();
    }
}
