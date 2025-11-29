package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.Base64;
import android.util.JsonReader;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.ImmutableList;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes2.dex */
public class CrashlyticsReportJsonTransform {

    /* renamed from: a */
    public static final DataEncoder f27282a = new JsonDataEncoderBuilder().m15649a(AutoCrashlyticsReportEncoder.f27086a).m15642a(true).m15650a();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public interface ObjectParser<T> {
        /* renamed from: a */
        T mo15894a(@NonNull JsonReader jsonReader) throws IOException;
    }

    @NonNull
    /* renamed from: h */
    public static CrashlyticsReport.Session.Application m15920h(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Application.Builder a = CrashlyticsReport.Session.Application.m16097a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1618432855:
                    if (nextName.equals("identifier")) {
                        c = 0;
                        break;
                    }
                    break;
                case 351608024:
                    if (nextName.equals(VUserManagerService.ATTR_USER_VERSION)) {
                        c = 1;
                        break;
                    }
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                a.mo16089b(jsonReader.nextString());
            } else if (c == 1) {
                a.mo16087d(jsonReader.nextString());
            } else if (c == 2) {
                a.mo16090a(jsonReader.nextString());
            } else if (c != 3) {
                jsonReader.skipValue();
            } else {
                a.mo16088c(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a.mo16091a();
    }

    @NonNull
    /* renamed from: i */
    public static CrashlyticsReport.CustomAttribute m15919i(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.CustomAttribute.Builder a = CrashlyticsReport.CustomAttribute.m16131a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 106079) {
                if (hashCode == 111972721 && nextName.equals("value")) {
                    c = 1;
                }
            } else if (nextName.equals("key")) {
                c = 0;
            }
            if (c == 0) {
                a.mo16127a(jsonReader.nextString());
            } else if (c != 1) {
                jsonReader.skipValue();
            } else {
                a.mo16126b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a.mo16128a();
    }

    @NonNull
    /* renamed from: j */
    public static CrashlyticsReport.Session.Device m15918j(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Device.Builder a = CrashlyticsReport.Session.Device.m16072a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1981332476:
                    if (nextName.equals("simulator")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1969347631:
                    if (nextName.equals("manufacturer")) {
                        c = 7;
                        break;
                    }
                    break;
                case 112670:
                    if (nextName.equals("ram")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3002454:
                    if (nextName.equals("arch")) {
                        c = 0;
                        break;
                    }
                    break;
                case 81784169:
                    if (nextName.equals("diskSpace")) {
                        c = 4;
                        break;
                    }
                    break;
                case 94848180:
                    if (nextName.equals("cores")) {
                        c = 2;
                        break;
                    }
                    break;
                case 104069929:
                    if (nextName.equals("model")) {
                        c = 1;
                        break;
                    }
                    break;
                case 109757585:
                    if (nextName.equals("state")) {
                        c = 6;
                        break;
                    }
                    break;
                case 2078953423:
                    if (nextName.equals("modelClass")) {
                        c = '\b';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    a.mo16061a(jsonReader.nextInt());
                    break;
                case 1:
                    a.mo16055b(jsonReader.nextString());
                    break;
                case 2:
                    a.mo16057b(jsonReader.nextInt());
                    break;
                case 3:
                    a.mo16056b(jsonReader.nextLong());
                    break;
                case 4:
                    a.mo16060a(jsonReader.nextLong());
                    break;
                case 5:
                    a.mo16058a(jsonReader.nextBoolean());
                    break;
                case 6:
                    a.mo16054c(jsonReader.nextInt());
                    break;
                case 7:
                    a.mo16059a(jsonReader.nextString());
                    break;
                case '\b':
                    a.mo16053c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a.mo16062a();
    }

    @NonNull
    /* renamed from: k */
    public static CrashlyticsReport.Session.Event m15917k(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Builder a = CrashlyticsReport.Session.Event.m16052a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1335157162:
                    if (nextName.equals(ServiceManagerNative.DEVICE)) {
                        c = 3;
                        break;
                    }
                    break;
                case 96801:
                    if (nextName.equals(ServiceManagerNative.APP)) {
                        c = 2;
                        break;
                    }
                    break;
                case 107332:
                    if (nextName.equals("log")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c = 1;
                        break;
                    }
                    break;
                case 55126294:
                    if (nextName.equals("timestamp")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                a.mo15971a(jsonReader.nextLong());
            } else if (c == 1) {
                a.mo15967a(jsonReader.nextString());
            } else if (c == 2) {
                a.mo15970a(m15916l(jsonReader));
            } else if (c == 3) {
                a.mo15969a(m15914n(jsonReader));
            } else if (c != 4) {
                jsonReader.skipValue();
            } else {
                a.mo15968a(m15910r(jsonReader));
            }
        }
        jsonReader.endObject();
        return a.mo15972a();
    }

    @NonNull
    /* renamed from: l */
    public static CrashlyticsReport.Session.Event.Application m15916l(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Builder a = CrashlyticsReport.Session.Event.Application.m16045a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1332194002:
                    if (nextName.equals("background")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1090974952:
                    if (nextName.equals("execution")) {
                        c = 2;
                        break;
                    }
                    break;
                case 555169704:
                    if (nextName.equals("customAttributes")) {
                        c = 3;
                        break;
                    }
                    break;
                case 928737948:
                    if (nextName.equals("uiOrientation")) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                a.mo16035a(Boolean.valueOf(jsonReader.nextBoolean()));
            } else if (c == 1) {
                a.mo16038a(jsonReader.nextInt());
            } else if (c == 2) {
                a.mo16037a(m15913o(jsonReader));
            } else if (c != 3) {
                jsonReader.skipValue();
            } else {
                a.mo16036a(m15931a(jsonReader, CrashlyticsReportJsonTransform$$Lambda$3.m15899a()));
            }
        }
        jsonReader.endObject();
        return a.mo16039a();
    }

    @NonNull
    /* renamed from: m */
    public static CrashlyticsReport.Session.Event.Application.Execution.BinaryImage m15915m(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder a = CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.m16029a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 3373707:
                    if (nextName.equals(VUserManagerService.TAG_NAME)) {
                        c = 0;
                        break;
                    }
                    break;
                case 3530753:
                    if (nextName.equals("size")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3601339:
                    if (nextName.equals("uuid")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1153765347:
                    if (nextName.equals("baseAddress")) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                a.mo16021a(jsonReader.nextString());
            } else if (c == 1) {
                a.mo16022a(jsonReader.nextLong());
            } else if (c == 2) {
                a.mo16019b(jsonReader.nextLong());
            } else if (c != 3) {
                jsonReader.skipValue();
            } else {
                a.m16020a(Base64.decode(jsonReader.nextString(), 2));
            }
        }
        jsonReader.endObject();
        return a.mo16023a();
    }

    @NonNull
    /* renamed from: n */
    public static CrashlyticsReport.Session.Event.Device m15914n(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Device.Builder a = CrashlyticsReport.Session.Event.Device.m15966a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1708606089:
                    if (nextName.equals("batteryLevel")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1455558134:
                    if (nextName.equals("batteryVelocity")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1439500848:
                    if (nextName.equals("orientation")) {
                        c = 4;
                        break;
                    }
                    break;
                case 279795450:
                    if (nextName.equals("diskUsed")) {
                        c = 2;
                        break;
                    }
                    break;
                case 976541947:
                    if (nextName.equals("ramUsed")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1516795582:
                    if (nextName.equals("proximityOn")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                a.mo15956a(Double.valueOf(jsonReader.nextDouble()));
            } else if (c == 1) {
                a.mo15958a(jsonReader.nextInt());
            } else if (c == 2) {
                a.mo15957a(jsonReader.nextLong());
            } else if (c == 3) {
                a.mo15955a(jsonReader.nextBoolean());
            } else if (c == 4) {
                a.mo15954b(jsonReader.nextInt());
            } else if (c != 5) {
                jsonReader.skipValue();
            } else {
                a.mo15953b(jsonReader.nextLong());
            }
        }
        jsonReader.endObject();
        return a.mo15959a();
    }

    @NonNull
    /* renamed from: o */
    public static CrashlyticsReport.Session.Event.Application.Execution m15913o(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Builder a = CrashlyticsReport.Session.Event.Application.Execution.m16034a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1337936983:
                    if (nextName.equals("threads")) {
                        c = 0;
                        break;
                    }
                    break;
                case -902467928:
                    if (nextName.equals("signal")) {
                        c = 2;
                        break;
                    }
                    break;
                case 937615455:
                    if (nextName.equals("binaries")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1481625679:
                    if (nextName.equals("exception")) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                a.mo16013b(m15931a(jsonReader, CrashlyticsReportJsonTransform$$Lambda$4.m15898a()));
            } else if (c == 1) {
                a.mo16016a(m15912p(jsonReader));
            } else if (c == 2) {
                a.mo16015a(m15909s(jsonReader));
            } else if (c != 3) {
                jsonReader.skipValue();
            } else {
                a.mo16014a(m15931a(jsonReader, CrashlyticsReportJsonTransform$$Lambda$5.m15897a()));
            }
        }
        jsonReader.endObject();
        return a.mo16017a();
    }

    @NonNull
    /* renamed from: p */
    public static CrashlyticsReport.Session.Event.Application.Execution.Exception m15912p(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder a = CrashlyticsReport.Session.Event.Application.Execution.Exception.m16012a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1266514778:
                    if (nextName.equals("frames")) {
                        c = 1;
                        break;
                    }
                    break;
                case -934964668:
                    if (nextName.equals("reason")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c = 3;
                        break;
                    }
                    break;
                case 91997906:
                    if (nextName.equals("causedBy")) {
                        c = 0;
                        break;
                    }
                    break;
                case 581754413:
                    if (nextName.equals("overflowCount")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                a.mo16004a(m15912p(jsonReader));
            } else if (c == 1) {
                a.mo16003a(m15931a(jsonReader, CrashlyticsReportJsonTransform$$Lambda$6.m15896a()));
            } else if (c == 2) {
                a.mo16005a(jsonReader.nextInt());
            } else if (c == 3) {
                a.mo16001b(jsonReader.nextString());
            } else if (c != 4) {
                jsonReader.skipValue();
            } else {
                a.mo16002a(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a.mo16006a();
    }

    @NonNull
    /* renamed from: q */
    public static CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame m15911q(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder a = CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.m15984a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1019779949:
                    if (nextName.equals(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET)) {
                        c = 2;
                        break;
                    }
                    break;
                case -887523944:
                    if (nextName.equals("symbol")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3571:
                    if (nextName.equals("pc")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3143036:
                    if (nextName.equals("file")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                a.mo15977a(jsonReader.nextInt());
            } else if (c == 1) {
                a.mo15975a(jsonReader.nextString());
            } else if (c == 2) {
                a.mo15976a(jsonReader.nextLong());
            } else if (c == 3) {
                a.mo15974b(jsonReader.nextLong());
            } else if (c != 4) {
                jsonReader.skipValue();
            } else {
                a.mo15973b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a.mo15978a();
    }

    @NonNull
    /* renamed from: r */
    public static CrashlyticsReport.Session.Event.Log m15910r(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Log.Builder a = CrashlyticsReport.Session.Event.Log.m15952a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            if (nextName.hashCode() == 951530617 && nextName.equals("content")) {
                c = 0;
            }
            if (c != 0) {
                jsonReader.skipValue();
            } else {
                a.mo15949a(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a.mo15950a();
    }

    @NonNull
    /* renamed from: s */
    public static CrashlyticsReport.Session.Event.Application.Execution.Signal m15909s(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder a = CrashlyticsReport.Session.Event.Application.Execution.Signal.m16000a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != -1147692044) {
                if (hashCode != 3059181) {
                    if (hashCode == 3373707 && nextName.equals(VUserManagerService.TAG_NAME)) {
                        c = 0;
                    }
                } else if (nextName.equals("code")) {
                    c = 1;
                }
            } else if (nextName.equals("address")) {
                c = 2;
            }
            if (c == 0) {
                a.mo15993b(jsonReader.nextString());
            } else if (c == 1) {
                a.mo15994a(jsonReader.nextString());
            } else if (c != 2) {
                jsonReader.skipValue();
            } else {
                a.mo15995a(jsonReader.nextLong());
            }
        }
        jsonReader.endObject();
        return a.mo15996a();
    }

    @NonNull
    /* renamed from: t */
    public static CrashlyticsReport.Session.Event.Application.Execution.Thread m15908t(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder a = CrashlyticsReport.Session.Event.Application.Execution.Thread.m15992a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != -1266514778) {
                if (hashCode != 3373707) {
                    if (hashCode == 2125650548 && nextName.equals("importance")) {
                        c = 0;
                    }
                } else if (nextName.equals(VUserManagerService.TAG_NAME)) {
                    c = 1;
                }
            } else if (nextName.equals("frames")) {
                c = 2;
            }
            if (c == 0) {
                a.mo15987a(jsonReader.nextInt());
            } else if (c == 1) {
                a.mo15985a(jsonReader.nextString());
            } else if (c != 2) {
                jsonReader.skipValue();
            } else {
                a.mo15986a(m15931a(jsonReader, CrashlyticsReportJsonTransform$$Lambda$7.m15895a()));
            }
        }
        jsonReader.endObject();
        return a.mo15988a();
    }

    @NonNull
    /* renamed from: u */
    public static CrashlyticsReport.FilesPayload.File m15907u(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.FilesPayload.File.Builder a = CrashlyticsReport.FilesPayload.File.m16119a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != -734768633) {
                if (hashCode == -567321830 && nextName.equals("contents")) {
                    c = 1;
                }
            } else if (nextName.equals(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME)) {
                c = 0;
            }
            if (c == 0) {
                a.mo16115a(jsonReader.nextString());
            } else if (c != 1) {
                jsonReader.skipValue();
            } else {
                a.mo16114a(Base64.decode(jsonReader.nextString(), 2));
            }
        }
        jsonReader.endObject();
        return a.mo16116a();
    }

    @NonNull
    /* renamed from: v */
    public static CrashlyticsReport.FilesPayload m15906v(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.FilesPayload.Builder a = CrashlyticsReport.FilesPayload.m16125a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 97434231) {
                if (hashCode == 106008351 && nextName.equals("orgId")) {
                    c = 1;
                }
            } else if (nextName.equals("files")) {
                c = 0;
            }
            if (c == 0) {
                a.mo16121a(m15931a(jsonReader, CrashlyticsReportJsonTransform$$Lambda$2.m15900a()));
            } else if (c != 1) {
                jsonReader.skipValue();
            } else {
                a.mo16120a(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a.mo16122a();
    }

    @NonNull
    /* renamed from: w */
    public static CrashlyticsReport.Session.OperatingSystem m15905w(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.OperatingSystem.Builder a = CrashlyticsReport.Session.OperatingSystem.m15948a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c = 2;
                        break;
                    }
                    break;
                case -293026577:
                    if (nextName.equals("jailbroken")) {
                        c = 3;
                        break;
                    }
                    break;
                case 351608024:
                    if (nextName.equals(VUserManagerService.ATTR_USER_VERSION)) {
                        c = 1;
                        break;
                    }
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                a.mo15942a(jsonReader.nextInt());
            } else if (c == 1) {
                a.mo15939b(jsonReader.nextString());
            } else if (c == 2) {
                a.mo15941a(jsonReader.nextString());
            } else if (c != 3) {
                jsonReader.skipValue();
            } else {
                a.mo15940a(jsonReader.nextBoolean());
            }
        }
        jsonReader.endObject();
        return a.mo15943a();
    }

    @NonNull
    /* renamed from: x */
    public static CrashlyticsReport m15904x(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Builder b = CrashlyticsReport.m16151b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -2118372775:
                    if (nextName.equals("ndkPayload")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1962630338:
                    if (nextName.equals("sdkVersion")) {
                        c = 0;
                        break;
                    }
                    break;
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c = 4;
                        break;
                    }
                    break;
                case 344431858:
                    if (nextName.equals("gmpAppId")) {
                        c = 1;
                        break;
                    }
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1984987798:
                    if (nextName.equals("session")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    b.mo16132e(jsonReader.nextString());
                    break;
                case 1:
                    b.mo16134c(jsonReader.nextString());
                    break;
                case 2:
                    b.mo16139a(jsonReader.nextInt());
                    break;
                case 3:
                    b.mo16133d(jsonReader.nextString());
                    break;
                case 4:
                    b.mo16136a(jsonReader.nextString());
                    break;
                case 5:
                    b.mo16135b(jsonReader.nextString());
                    break;
                case 6:
                    b.mo16137a(m15903y(jsonReader));
                    break;
                case 7:
                    b.mo16138a(m15906v(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return b.mo16140a();
    }

    @NonNull
    /* renamed from: y */
    public static CrashlyticsReport.Session m15903y(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.Builder a = CrashlyticsReport.Session.m16113a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -2128794476:
                    if (nextName.equals("startedAt")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1618432855:
                    if (nextName.equals("identifier")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1606742899:
                    if (nextName.equals("endedAt")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1335157162:
                    if (nextName.equals(ServiceManagerNative.DEVICE)) {
                        c = '\b';
                        break;
                    }
                    break;
                case -1291329255:
                    if (nextName.equals("events")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 3556:
                    if (nextName.equals("os")) {
                        c = 7;
                        break;
                    }
                    break;
                case 96801:
                    if (nextName.equals(ServiceManagerNative.APP)) {
                        c = 6;
                        break;
                    }
                    break;
                case 3599307:
                    if (nextName.equals("user")) {
                        c = 5;
                        break;
                    }
                    break;
                case 286956243:
                    if (nextName.equals("generator")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1025385094:
                    if (nextName.equals("crashed")) {
                        c = 4;
                        break;
                    }
                    break;
                case 2047016109:
                    if (nextName.equals("generatorType")) {
                        c = '\n';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    a.mo16076a(jsonReader.nextString());
                    break;
                case 1:
                    a.m16074a(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case 2:
                    a.mo16083a(jsonReader.nextLong());
                    break;
                case 3:
                    a.mo16077a(Long.valueOf(jsonReader.nextLong()));
                    break;
                case 4:
                    a.mo16075a(jsonReader.nextBoolean());
                    break;
                case 5:
                    a.mo16079a(m15902z(jsonReader));
                    break;
                case 6:
                    a.mo16082a(m15920h(jsonReader));
                    break;
                case 7:
                    a.mo16080a(m15905w(jsonReader));
                    break;
                case '\b':
                    a.mo16081a(m15918j(jsonReader));
                    break;
                case '\t':
                    a.mo16078a(m15931a(jsonReader, CrashlyticsReportJsonTransform$$Lambda$1.m15901a()));
                    break;
                case '\n':
                    a.mo16084a(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a.mo16085a();
    }

    @NonNull
    /* renamed from: z */
    public static CrashlyticsReport.Session.User m15902z(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.Session.User.Builder a = CrashlyticsReport.Session.User.m15938a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            if (nextName.hashCode() == -1618432855 && nextName.equals("identifier")) {
                c = 0;
            }
            if (c != 0) {
                jsonReader.skipValue();
            } else {
                a.mo15935a(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a.mo15936a();
    }

    @NonNull
    /* renamed from: a */
    public String m15929a(@NonNull CrashlyticsReport crashlyticsReport) {
        return f27282a.mo15635a(crashlyticsReport);
    }

    @NonNull
    /* renamed from: b */
    public CrashlyticsReport m15926b(@NonNull String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            CrashlyticsReport x = m15904x(jsonReader);
            jsonReader.close();
            return x;
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    @NonNull
    /* renamed from: a */
    public String m15930a(@NonNull CrashlyticsReport.Session.Event event) {
        return f27282a.mo15635a(event);
    }

    @NonNull
    /* renamed from: a */
    public CrashlyticsReport.Session.Event m15928a(@NonNull String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            CrashlyticsReport.Session.Event k = m15917k(jsonReader);
            jsonReader.close();
            return k;
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    @NonNull
    /* renamed from: a */
    public static <T> ImmutableList<T> m15931a(@NonNull JsonReader jsonReader, @NonNull ObjectParser<T> objectParser) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(objectParser.mo15894a(jsonReader));
        }
        jsonReader.endArray();
        return ImmutableList.m15934a(arrayList);
    }
}
