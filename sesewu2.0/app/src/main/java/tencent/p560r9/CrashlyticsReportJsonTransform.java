package tencent.p560r9;

import android.util.Base64;
import android.util.JsonReader;
import com.umeng.analytics.pro.UContent;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p030aa.DataEncoder;
import tencent.p093ca.C1341e;
import tencent.p093ca.JsonDataEncoderBuilder;
import tencent.p529q9.AutoCrashlyticsReportEncoder;
import tencent.p529q9.AutoValue_CrashlyticsReport;
import tencent.p529q9.AutoValue_CrashlyticsReport_ApplicationExitInfo;
import tencent.p529q9.AutoValue_CrashlyticsReport_FilesPayload;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Application;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Device;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Device;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Log;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_OperatingSystem;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_User;
import tencent.p529q9.C4532b0;
import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;

/* renamed from: tencent.r9.g */
/* loaded from: classes.dex */
public class CrashlyticsReportJsonTransform {

    /* renamed from: a */
    public static final DataEncoder f19731a;

    /* compiled from: CrashlyticsReportJsonTransform.java */
    /* renamed from: tencent.r9.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC5095a<T> {
        /* renamed from: a */
        T mo3819a(JsonReader jsonReader);
    }

    static {
        C1341e eVar = new C1341e();
        ((AutoCrashlyticsReportEncoder) AutoCrashlyticsReportEncoder.f17766a).m4710a(eVar);
        eVar.f6783d = true;
        f19731a = new JsonDataEncoderBuilder(eVar);
    }

    /* renamed from: a */
    public static <T> C4532b0<T> m3825a(JsonReader jsonReader, AbstractC5095a<T> aVar) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.mo3819a(jsonReader));
        }
        jsonReader.endArray();
        return new C4532b0<>(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public static CrashlyticsReport.AbstractC4508e.AbstractC4514d m3824b(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        AutoValue_CrashlyticsReport_Session_Event.C4547b bVar = new AutoValue_CrashlyticsReport_Session_Event.C4547b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case -1335157162:
                    if (nextName.equals("device")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 96801:
                    if (nextName.equals("app")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 107332:
                    if (nextName.equals("log")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 55126294:
                    if (nextName.equals("timestamp")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            String str = "";
            if (c == 0) {
                AutoValue_CrashlyticsReport_Session_Event_Device.C4558b bVar2 = new AutoValue_CrashlyticsReport_Session_Event_Device.C4558b();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    nextName2.hashCode();
                    switch (nextName2.hashCode()) {
                        case -1708606089:
                            if (nextName2.equals("batteryLevel")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1455558134:
                            if (nextName2.equals("batteryVelocity")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1439500848:
                            if (nextName2.equals("orientation")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 279795450:
                            if (nextName2.equals("diskUsed")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 976541947:
                            if (nextName2.equals("ramUsed")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1516795582:
                            if (nextName2.equals("proximityOn")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                            bVar2.f18028a = Double.valueOf(jsonReader.nextDouble());
                            break;
                        case 1:
                            bVar2.f18029b = Integer.valueOf(jsonReader.nextInt());
                            break;
                        case 2:
                            bVar2.f18031d = Integer.valueOf(jsonReader.nextInt());
                            break;
                        case 3:
                            bVar2.f18033f = Long.valueOf(jsonReader.nextLong());
                            break;
                        case 4:
                            bVar2.f18032e = Long.valueOf(jsonReader.nextLong());
                            break;
                        case 5:
                            bVar2.f18030c = Boolean.valueOf(jsonReader.nextBoolean());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                bVar.m4642c(bVar2.m4600a());
            } else if (c == 1) {
                jsonReader.beginObject();
                Integer num = null;
                AutoValue_CrashlyticsReport_Session_Event_Application_Execution mVar = null;
                C4532b0 b0Var = null;
                C4532b0 b0Var2 = null;
                Boolean bool = null;
                while (jsonReader.hasNext()) {
                    String nextName3 = jsonReader.nextName();
                    nextName3.hashCode();
                    switch (nextName3.hashCode()) {
                        case -1332194002:
                            if (nextName3.equals("background")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -1090974952:
                            if (nextName3.equals("execution")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -80231855:
                            if (nextName3.equals("internalKeys")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 555169704:
                            if (nextName3.equals("customAttributes")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 928737948:
                            if (nextName3.equals("uiOrientation")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            bool = Boolean.valueOf(jsonReader.nextBoolean());
                            break;
                        case 1:
                            jsonReader.beginObject();
                            C4532b0 b0Var3 = null;
                            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar3 = null;
                            CrashlyticsReport.AbstractC4502a aVar = null;
                            AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal pVar = null;
                            C4532b0 b0Var4 = null;
                            while (jsonReader.hasNext()) {
                                String nextName4 = jsonReader.nextName();
                                nextName4.hashCode();
                                switch (nextName4.hashCode()) {
                                    case -1375141843:
                                        if (nextName4.equals("appExitInfo")) {
                                            c3 = 0;
                                            break;
                                        }
                                        c3 = 65535;
                                        break;
                                    case -1337936983:
                                        if (nextName4.equals("threads")) {
                                            c3 = 1;
                                            break;
                                        }
                                        c3 = 65535;
                                        break;
                                    case -902467928:
                                        if (nextName4.equals("signal")) {
                                            c3 = 2;
                                            break;
                                        }
                                        c3 = 65535;
                                        break;
                                    case 937615455:
                                        if (nextName4.equals("binaries")) {
                                            c3 = 3;
                                            break;
                                        }
                                        c3 = 65535;
                                        break;
                                    case 1481625679:
                                        if (nextName4.equals("exception")) {
                                            c3 = 4;
                                            break;
                                        }
                                        c3 = 65535;
                                        break;
                                    default:
                                        c3 = 65535;
                                        break;
                                }
                                switch (c3) {
                                    case 0:
                                        AutoValue_CrashlyticsReport_ApplicationExitInfo.C4534b bVar4 = new AutoValue_CrashlyticsReport_ApplicationExitInfo.C4534b();
                                        jsonReader.beginObject();
                                        while (jsonReader.hasNext()) {
                                            String nextName5 = jsonReader.nextName();
                                            nextName5.hashCode();
                                            switch (nextName5.hashCode()) {
                                                case 110987:
                                                    if (nextName5.equals("pid")) {
                                                        c4 = 0;
                                                        break;
                                                    }
                                                    c4 = 65535;
                                                    break;
                                                case 111312:
                                                    if (nextName5.equals("pss")) {
                                                        c4 = 1;
                                                        break;
                                                    }
                                                    c4 = 65535;
                                                    break;
                                                case 113234:
                                                    if (nextName5.equals("rss")) {
                                                        c4 = 2;
                                                        break;
                                                    }
                                                    c4 = 65535;
                                                    break;
                                                case 55126294:
                                                    if (nextName5.equals("timestamp")) {
                                                        c4 = 3;
                                                        break;
                                                    }
                                                    c4 = 65535;
                                                    break;
                                                case 202325402:
                                                    if (nextName5.equals("processName")) {
                                                        c4 = 4;
                                                        break;
                                                    }
                                                    c4 = 65535;
                                                    break;
                                                case 722137681:
                                                    if (nextName5.equals("reasonCode")) {
                                                        c4 = 5;
                                                        break;
                                                    }
                                                    c4 = 65535;
                                                    break;
                                                case 723857505:
                                                    if (nextName5.equals("traceFile")) {
                                                        c4 = 6;
                                                        break;
                                                    }
                                                    c4 = 65535;
                                                    break;
                                                case 2125650548:
                                                    if (nextName5.equals("importance")) {
                                                        c4 = 7;
                                                        break;
                                                    }
                                                    c4 = 65535;
                                                    break;
                                                default:
                                                    c4 = 65535;
                                                    break;
                                            }
                                            switch (c4) {
                                                case 0:
                                                    bVar4.f17911a = Integer.valueOf(jsonReader.nextInt());
                                                    break;
                                                case 1:
                                                    bVar4.f17915e = Long.valueOf(jsonReader.nextLong());
                                                    break;
                                                case 2:
                                                    bVar4.f17916f = Long.valueOf(jsonReader.nextLong());
                                                    break;
                                                case 3:
                                                    bVar4.f17917g = Long.valueOf(jsonReader.nextLong());
                                                    break;
                                                case 4:
                                                    String nextString = jsonReader.nextString();
                                                    Objects.requireNonNull(nextString, "Null processName");
                                                    bVar4.f17912b = nextString;
                                                    break;
                                                case 5:
                                                    bVar4.f17913c = Integer.valueOf(jsonReader.nextInt());
                                                    break;
                                                case 6:
                                                    bVar4.f17918h = jsonReader.nextString();
                                                    break;
                                                case 7:
                                                    bVar4.f17914d = Integer.valueOf(jsonReader.nextInt());
                                                    break;
                                                default:
                                                    jsonReader.skipValue();
                                                    break;
                                            }
                                        }
                                        jsonReader.endObject();
                                        aVar = bVar4.m4689a();
                                        break;
                                    case 1:
                                        b0Var3 = m3825a(jsonReader, C5091c.f19727a);
                                        break;
                                    case 2:
                                        jsonReader.beginObject();
                                        Long l = null;
                                        String str2 = null;
                                        String str3 = null;
                                        while (jsonReader.hasNext()) {
                                            String nextName6 = jsonReader.nextName();
                                            nextName6.hashCode();
                                            switch (nextName6.hashCode()) {
                                                case -1147692044:
                                                    if (nextName6.equals("address")) {
                                                        c5 = 0;
                                                        break;
                                                    }
                                                    c5 = 65535;
                                                    break;
                                                case 3059181:
                                                    if (nextName6.equals("code")) {
                                                        c5 = 1;
                                                        break;
                                                    }
                                                    c5 = 65535;
                                                    break;
                                                case 3373707:
                                                    if (nextName6.equals("name")) {
                                                        c5 = 2;
                                                        break;
                                                    }
                                                    c5 = 65535;
                                                    break;
                                                default:
                                                    c5 = 65535;
                                                    break;
                                            }
                                            switch (c5) {
                                                case 0:
                                                    l = Long.valueOf(jsonReader.nextLong());
                                                    break;
                                                case 1:
                                                    String nextString2 = jsonReader.nextString();
                                                    Objects.requireNonNull(nextString2, "Null code");
                                                    str3 = nextString2;
                                                    break;
                                                case 2:
                                                    String nextString3 = jsonReader.nextString();
                                                    Objects.requireNonNull(nextString3, "Null name");
                                                    str2 = nextString3;
                                                    break;
                                                default:
                                                    jsonReader.skipValue();
                                                    break;
                                            }
                                        }
                                        jsonReader.endObject();
                                        String str4 = str2 == null ? " name" : str;
                                        if (str3 == null) {
                                            str4 = outline.m3662D(str4, " code");
                                        }
                                        if (l == null) {
                                            str4 = outline.m3662D(str4, " address");
                                        }
                                        if (str4.isEmpty()) {
                                            pVar = new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal(str2, str3, l.longValue(), null);
                                            break;
                                        } else {
                                            throw new IllegalStateException(outline.m3662D("Missing required properties:", str4));
                                        }
                                    case 3:
                                        b0Var4 = m3825a(jsonReader, C5093e.f19729a);
                                        break;
                                    case 4:
                                        bVar3 = m3823c(jsonReader);
                                        break;
                                    default:
                                        jsonReader.skipValue();
                                        break;
                                }
                            }
                            jsonReader.endObject();
                            String str5 = pVar == null ? " signal" : str;
                            if (b0Var4 == null) {
                                str5 = outline.m3662D(str5, " binaries");
                            }
                            if (str5.isEmpty()) {
                                mVar = new AutoValue_CrashlyticsReport_Session_Event_Application_Execution(b0Var3, bVar3, aVar, pVar, b0Var4, null);
                                break;
                            } else {
                                throw new IllegalStateException(outline.m3662D("Missing required properties:", str5));
                            }
                        case 2:
                            b0Var2 = m3825a(jsonReader, C5094f.f19730a);
                            break;
                        case 3:
                            b0Var = m3825a(jsonReader, C5094f.f19730a);
                            break;
                        case 4:
                            num = Integer.valueOf(jsonReader.nextInt());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                if (mVar == null) {
                    str = " execution";
                }
                if (num == null) {
                    str = outline.m3662D(str, " uiOrientation");
                }
                if (str.isEmpty()) {
                    bVar.mo4643b(new AutoValue_CrashlyticsReport_Session_Event_Application(mVar, b0Var, b0Var2, bool, num.intValue(), null));
                } else {
                    throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
                }
            } else if (c == 2) {
                jsonReader.beginObject();
                String str6 = null;
                while (jsonReader.hasNext()) {
                    String nextName7 = jsonReader.nextName();
                    nextName7.hashCode();
                    if (!nextName7.equals("content")) {
                        jsonReader.skipValue();
                    } else {
                        str6 = jsonReader.nextString();
                        Objects.requireNonNull(str6, "Null content");
                    }
                }
                jsonReader.endObject();
                if (str6 == null) {
                    str = " content";
                }
                if (str.isEmpty()) {
                    bVar.f17981e = new AutoValue_CrashlyticsReport_Session_Event_Log(str6, null);
                } else {
                    throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
                }
            } else if (c == 3) {
                bVar.m4640e(jsonReader.nextString());
            } else if (c != 4) {
                jsonReader.skipValue();
            } else {
                bVar.m4641d(jsonReader.nextLong());
            }
        }
        jsonReader.endObject();
        return bVar.mo4644a();
    }

    /* renamed from: c */
    public static CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b m3823c(JsonReader jsonReader) {
        jsonReader.beginObject();
        Integer num = null;
        String str = null;
        String str2 = null;
        C4532b0 b0Var = null;
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar = null;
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
                case -934964668:
                    if (t.equals("reason")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3575610:
                    if (t.equals("type")) {
                        c = 2;
                        break;
                    }
                    break;
                case 91997906:
                    if (t.equals("causedBy")) {
                        c = 3;
                        break;
                    }
                    break;
                case 581754413:
                    if (t.equals("overflowCount")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    b0Var = m3825a(jsonReader, C5090b.f19726a);
                    break;
                case 1:
                    str2 = jsonReader.nextString();
                    break;
                case 2:
                    str = jsonReader.nextString();
                    Objects.requireNonNull(str, "Null type");
                    break;
                case 3:
                    bVar = m3823c(jsonReader);
                    break;
                case 4:
                    num = Integer.valueOf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        String str3 = str == null ? " type" : "";
        if (b0Var == null) {
            str3 = outline.m3662D(str3, " frames");
        }
        if (num == null) {
            str3 = outline.m3662D(str3, " overflowCount");
        }
        if (str3.isEmpty()) {
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception(str, str2, b0Var, bVar, num.intValue(), null);
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str3));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: d */
    public static CrashlyticsReport m3822d(JsonReader jsonReader) {
        char c;
        char c2;
        String str;
        char c3;
        String str2;
        char c4;
        Charset charset = CrashlyticsReport.f17885a;
        AutoValue_CrashlyticsReport.C4531b bVar = new AutoValue_CrashlyticsReport.C4531b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case -2118372775:
                    if (nextName.equals("ndkPayload")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1962630338:
                    if (nextName.equals("sdkVersion")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 344431858:
                    if (nextName.equals("gmpAppId")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1984987798:
                    if (nextName.equals(UContent.f3519at)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            String str3 = "";
            switch (c) {
                case 0:
                    jsonReader.beginObject();
                    String str4 = null;
                    C4532b0 b0Var = null;
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (nextName2.equals("files")) {
                            b0Var = m3825a(jsonReader, C5092d.f19728a);
                        } else if (!nextName2.equals("orgId")) {
                            jsonReader.skipValue();
                        } else {
                            str4 = jsonReader.nextString();
                        }
                    }
                    jsonReader.endObject();
                    String str5 = b0Var == null ? " files" : str3;
                    if (str5.isEmpty()) {
                        bVar.f17901h = new AutoValue_CrashlyticsReport_FilesPayload(b0Var, str4, null);
                        break;
                    } else {
                        throw new IllegalStateException(outline.m3662D("Missing required properties:", str5));
                    }
                case 1:
                    String nextString = jsonReader.nextString();
                    Objects.requireNonNull(nextString, "Null sdkVersion");
                    bVar.f17894a = nextString;
                    break;
                case 2:
                    String nextString2 = jsonReader.nextString();
                    Objects.requireNonNull(nextString2, "Null buildVersion");
                    bVar.f17898e = nextString2;
                    break;
                case 3:
                    String nextString3 = jsonReader.nextString();
                    Objects.requireNonNull(nextString3, "Null gmpAppId");
                    bVar.f17895b = nextString3;
                    break;
                case 4:
                    String nextString4 = jsonReader.nextString();
                    Objects.requireNonNull(nextString4, "Null installationUuid");
                    bVar.f17897d = nextString4;
                    break;
                case 5:
                    bVar.f17896c = Integer.valueOf(jsonReader.nextInt());
                    break;
                case 6:
                    String nextString5 = jsonReader.nextString();
                    Objects.requireNonNull(nextString5, "Null displayVersion");
                    bVar.f17899f = nextString5;
                    break;
                case 7:
                    AutoValue_CrashlyticsReport_Session.C4542b bVar2 = new AutoValue_CrashlyticsReport_Session.C4542b();
                    bVar2.m4669b(false);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.hashCode();
                        switch (nextName3.hashCode()) {
                            case -2128794476:
                                if (nextName3.equals("startedAt")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1618432855:
                                if (nextName3.equals("identifier")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1606742899:
                                if (nextName3.equals("endedAt")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1335157162:
                                if (nextName3.equals("device")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1291329255:
                                if (nextName3.equals(UContent.f3514ao)) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 3556:
                                if (nextName3.equals(UMCommonContent.f4385w)) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 96801:
                                if (nextName3.equals("app")) {
                                    c2 = 6;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 3599307:
                                if (nextName3.equals("user")) {
                                    c2 = 7;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 286956243:
                                if (nextName3.equals("generator")) {
                                    c2 = '\b';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1025385094:
                                if (nextName3.equals("crashed")) {
                                    c2 = '\t';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2047016109:
                                if (nextName3.equals("generatorType")) {
                                    c2 = '\n';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 0:
                                str = str3;
                                bVar2.f17938c = Long.valueOf(jsonReader.nextLong());
                                break;
                            case 1:
                                str = str3;
                                bVar2.f17937b = new String(Base64.decode(jsonReader.nextString(), 2), CrashlyticsReport.f17885a);
                                break;
                            case 2:
                                str = str3;
                                bVar2.f17939d = Long.valueOf(jsonReader.nextLong());
                                break;
                            case 3:
                                str = str3;
                                char c5 = 3;
                                AutoValue_CrashlyticsReport_Session_Device.C4545b bVar3 = new AutoValue_CrashlyticsReport_Session_Device.C4545b();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    nextName4.hashCode();
                                    switch (nextName4.hashCode()) {
                                        case -1981332476:
                                            if (nextName4.equals("simulator")) {
                                                c5 = 0;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case -1969347631:
                                            if (nextName4.equals("manufacturer")) {
                                                c5 = 1;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 112670:
                                            if (nextName4.equals("ram")) {
                                                c5 = 2;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 3002454:
                                            if (nextName4.equals("arch")) {
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 81784169:
                                            if (nextName4.equals("diskSpace")) {
                                                c5 = 4;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 94848180:
                                            if (nextName4.equals("cores")) {
                                                c5 = 5;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 104069929:
                                            if (nextName4.equals("model")) {
                                                c5 = 6;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 109757585:
                                            if (nextName4.equals("state")) {
                                                c5 = 7;
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        case 2078953423:
                                            if (nextName4.equals("modelClass")) {
                                                c5 = '\b';
                                                break;
                                            }
                                            c5 = 65535;
                                            break;
                                        default:
                                            c5 = 65535;
                                            break;
                                    }
                                    switch (c5) {
                                        case 0:
                                            bVar3.f17968f = Boolean.valueOf(jsonReader.nextBoolean());
                                            break;
                                        case 1:
                                            String nextString6 = jsonReader.nextString();
                                            Objects.requireNonNull(nextString6, "Null manufacturer");
                                            bVar3.f17970h = nextString6;
                                            break;
                                        case 2:
                                            bVar3.f17966d = Long.valueOf(jsonReader.nextLong());
                                            break;
                                        case 3:
                                            bVar3.f17963a = Integer.valueOf(jsonReader.nextInt());
                                            break;
                                        case 4:
                                            bVar3.f17967e = Long.valueOf(jsonReader.nextLong());
                                            break;
                                        case 5:
                                            bVar3.f17965c = Integer.valueOf(jsonReader.nextInt());
                                            break;
                                        case 6:
                                            String nextString7 = jsonReader.nextString();
                                            Objects.requireNonNull(nextString7, "Null model");
                                            bVar3.f17964b = nextString7;
                                            break;
                                        case 7:
                                            bVar3.f17969g = Integer.valueOf(jsonReader.nextInt());
                                            break;
                                        case '\b':
                                            String nextString8 = jsonReader.nextString();
                                            Objects.requireNonNull(nextString8, "Null modelClass");
                                            bVar3.f17971i = nextString8;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                bVar2.f17944i = bVar3.m4651a();
                                break;
                            case 4:
                                str = str3;
                                bVar2.f17945j = m3825a(jsonReader, C5089a.f19725a);
                                break;
                            case 5:
                                str = str3;
                                jsonReader.beginObject();
                                Boolean bool = null;
                                Integer num = null;
                                String str6 = null;
                                String str7 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    nextName5.hashCode();
                                    switch (nextName5.hashCode()) {
                                        case -911706486:
                                            if (nextName5.equals("buildVersion")) {
                                                c3 = 0;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -293026577:
                                            if (nextName5.equals("jailbroken")) {
                                                c3 = 1;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 351608024:
                                            if (nextName5.equals("version")) {
                                                c3 = 2;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 1874684019:
                                            if (nextName5.equals("platform")) {
                                                c3 = 3;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        default:
                                            c3 = 65535;
                                            break;
                                    }
                                    if (c3 == 0) {
                                        String nextString9 = jsonReader.nextString();
                                        Objects.requireNonNull(nextString9, "Null buildVersion");
                                        str7 = nextString9;
                                    } else if (c3 == 1) {
                                        bool = Boolean.valueOf(jsonReader.nextBoolean());
                                    } else if (c3 == 2) {
                                        String nextString10 = jsonReader.nextString();
                                        Objects.requireNonNull(nextString10, "Null version");
                                        str6 = nextString10;
                                    } else if (c3 != 3) {
                                        jsonReader.skipValue();
                                    } else {
                                        num = Integer.valueOf(jsonReader.nextInt());
                                    }
                                }
                                jsonReader.endObject();
                                String str8 = num == null ? " platform" : str;
                                if (str6 == null) {
                                    str8 = outline.m3662D(str8, " version");
                                }
                                if (str7 == null) {
                                    str8 = outline.m3662D(str8, " buildVersion");
                                }
                                if (bool == null) {
                                    str8 = outline.m3662D(str8, " jailbroken");
                                }
                                if (str8.isEmpty()) {
                                    bVar2.f17943h = new AutoValue_CrashlyticsReport_Session_OperatingSystem(num.intValue(), str6, str7, bool.booleanValue(), null);
                                    break;
                                } else {
                                    throw new IllegalStateException(outline.m3662D("Missing required properties:", str8));
                                }
                            case 6:
                                jsonReader.beginObject();
                                String str9 = null;
                                String str10 = null;
                                String str11 = null;
                                String str12 = null;
                                String str13 = null;
                                String str14 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName6 = jsonReader.nextName();
                                    nextName6.hashCode();
                                    switch (nextName6.hashCode()) {
                                        case -1618432855:
                                            str2 = str3;
                                            if (nextName6.equals("identifier")) {
                                                c4 = 0;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case -519438642:
                                            str2 = str3;
                                            if (nextName6.equals("developmentPlatform")) {
                                                c4 = 1;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 213652010:
                                            str2 = str3;
                                            if (nextName6.equals("developmentPlatformVersion")) {
                                                c4 = 2;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 351608024:
                                            if (nextName6.equals("version")) {
                                                c4 = 3;
                                                str2 = str3;
                                                break;
                                            }
                                            str2 = str3;
                                            c4 = 65535;
                                            break;
                                        case 719853845:
                                            if (nextName6.equals("installationUuid")) {
                                                c4 = 4;
                                                str2 = str3;
                                                break;
                                            }
                                            str2 = str3;
                                            c4 = 65535;
                                            break;
                                        case 1975623094:
                                            if (nextName6.equals("displayVersion")) {
                                                c4 = 5;
                                                str2 = str3;
                                                break;
                                            }
                                            str2 = str3;
                                            c4 = 65535;
                                            break;
                                        default:
                                            str2 = str3;
                                            c4 = 65535;
                                            break;
                                    }
                                    if (c4 == 0) {
                                        String nextString11 = jsonReader.nextString();
                                        Objects.requireNonNull(nextString11, "Null identifier");
                                        str9 = nextString11;
                                    } else if (c4 == 1) {
                                        str13 = jsonReader.nextString();
                                    } else if (c4 == 2) {
                                        str14 = jsonReader.nextString();
                                    } else if (c4 == 3) {
                                        String nextString12 = jsonReader.nextString();
                                        Objects.requireNonNull(nextString12, "Null version");
                                        str10 = nextString12;
                                    } else if (c4 == 4) {
                                        str12 = jsonReader.nextString();
                                    } else if (c4 != 5) {
                                        jsonReader.skipValue();
                                    } else {
                                        str11 = jsonReader.nextString();
                                    }
                                    str3 = str2;
                                }
                                str = str3;
                                jsonReader.endObject();
                                String str15 = str9 == null ? " identifier" : str;
                                if (str10 == null) {
                                    str15 = outline.m3662D(str15, " version");
                                }
                                if (str15.isEmpty()) {
                                    bVar2.f17941f = new AutoValue_CrashlyticsReport_Session_Application(str9, str10, str11, null, str12, str13, str14, null);
                                    break;
                                } else {
                                    throw new IllegalStateException(outline.m3662D("Missing required properties:", str15));
                                }
                            case 7:
                                jsonReader.beginObject();
                                String str16 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName7 = jsonReader.nextName();
                                    nextName7.hashCode();
                                    if (!nextName7.equals("identifier")) {
                                        jsonReader.skipValue();
                                    } else {
                                        str16 = jsonReader.nextString();
                                        Objects.requireNonNull(str16, "Null identifier");
                                    }
                                }
                                jsonReader.endObject();
                                String str17 = str16 == null ? " identifier" : str3;
                                if (str17.isEmpty()) {
                                    bVar2.f17942g = new AutoValue_CrashlyticsReport_Session_User(str16, null);
                                    str = str3;
                                    break;
                                } else {
                                    throw new IllegalStateException(outline.m3662D("Missing required properties:", str17));
                                }
                            case '\b':
                                String nextString13 = jsonReader.nextString();
                                Objects.requireNonNull(nextString13, "Null generator");
                                bVar2.f17936a = nextString13;
                                str = str3;
                                break;
                            case '\t':
                                bVar2.m4669b(jsonReader.nextBoolean());
                                str = str3;
                                break;
                            case '\n':
                                bVar2.f17946k = Integer.valueOf(jsonReader.nextInt());
                                str = str3;
                                break;
                            default:
                                str = str3;
                                jsonReader.skipValue();
                                break;
                        }
                        str3 = str;
                    }
                    jsonReader.endObject();
                    bVar.f17900g = bVar2.mo4670a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVar.mo4698a();
    }

    /* renamed from: e */
    public CrashlyticsReport m3821e(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            CrashlyticsReport d = m3822d(jsonReader);
            jsonReader.close();
            return d;
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    /* renamed from: f */
    public String m3820f(CrashlyticsReport a0Var) {
        JsonDataEncoderBuilder dVar = (JsonDataEncoderBuilder) f19731a;
        Objects.requireNonNull(dVar);
        StringWriter stringWriter = new StringWriter();
        try {
            dVar.m9384a(a0Var, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }
}
