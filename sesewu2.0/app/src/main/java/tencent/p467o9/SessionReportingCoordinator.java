package tencent.p467o9;

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import tencent.p214g4.Encoding;
import tencent.p214g4.EnumC2096b;
import tencent.p214g4.Transformer;
import tencent.p214g4.Transport;
import tencent.p245h4.CCTDestination;
import tencent.p307j4.AutoValue_EventInternal;
import tencent.p307j4.AutoValue_TransportContext;
import tencent.p307j4.EncodedPayload;
import tencent.p307j4.EventInternal;
import tencent.p307j4.TransportContext;
import tencent.p307j4.TransportFactoryImpl;
import tencent.p307j4.TransportImpl;
import tencent.p307j4.TransportInternal;
import tencent.p307j4.TransportRuntime;
import tencent.p374l9.Logger;
import tencent.p493p4.Scheduler;
import tencent.p498p9.LogFileManager;
import tencent.p498p9.UserMetadata;
import tencent.p529q9.AutoValue_CrashlyticsReport_ApplicationExitInfo;
import tencent.p529q9.AutoValue_CrashlyticsReport_CustomAttribute;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Log;
import tencent.p529q9.C4532b0;
import tencent.p529q9.CrashlyticsReport;
import tencent.p560r9.CrashlyticsReportJsonTransform;
import tencent.p583s1.outline;
import tencent.p620t7.AbstractC5403a;
import tencent.p620t7.AbstractC5415h;
import tencent.p620t7.C5416i;
import tencent.p622t9.CrashlyticsReportPersistence;
import tencent.p622t9.FileStore;
import tencent.p653u9.C5584a;
import tencent.p653u9.C5585b;
import tencent.p653u9.DataTransportCrashlyticsReportSender;
import tencent.p681v6.C5817h0;
import tencent.p684v9.SettingsDataProvider;
import tencent.p777y9.StackTraceTrimmingStrategy;

/* renamed from: tencent.o9.n0 */
/* loaded from: classes.dex */
public class SessionReportingCoordinator {

    /* renamed from: a */
    public final CrashlyticsReportDataCapture f16300a;

    /* renamed from: b */
    public final CrashlyticsReportPersistence f16301b;

    /* renamed from: c */
    public final DataTransportCrashlyticsReportSender f16302c;

    /* renamed from: d */
    public final LogFileManager f16303d;

    /* renamed from: e */
    public final UserMetadata f16304e;

    public SessionReportingCoordinator(CrashlyticsReportDataCapture d0Var, CrashlyticsReportPersistence eVar, DataTransportCrashlyticsReportSender cVar, LogFileManager cVar2, UserMetadata hVar) {
        this.f16300a = d0Var;
        this.f16301b = eVar;
        this.f16302c = cVar;
        this.f16303d = cVar2;
        this.f16304e = hVar;
    }

    /* renamed from: b */
    public static CrashlyticsReport.AbstractC4502a m5390b(ApplicationExitInfo applicationExitInfo) {
        String str;
        InputStream traceInputStream;
        try {
            traceInputStream = applicationExitInfo.getTraceInputStream();
        } catch (IOException e) {
            Logger fVar = Logger.f13258a;
            StringBuilder T = outline.m3646T("Could not get input trace in application exit info: ");
            T.append(applicationExitInfo.toString());
            T.append(" Error: ");
            T.append(e);
            fVar.m7183f(T.toString());
        }
        if (traceInputStream != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST];
            while (true) {
                int read = traceInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            str = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            AutoValue_CrashlyticsReport_ApplicationExitInfo.C4534b bVar = new AutoValue_CrashlyticsReport_ApplicationExitInfo.C4534b();
            bVar.f17914d = Integer.valueOf(applicationExitInfo.getImportance());
            String processName = applicationExitInfo.getProcessName();
            Objects.requireNonNull(processName, "Null processName");
            bVar.f17912b = processName;
            bVar.f17913c = Integer.valueOf(applicationExitInfo.getReason());
            bVar.f17917g = Long.valueOf(applicationExitInfo.getTimestamp());
            bVar.f17911a = Integer.valueOf(applicationExitInfo.getPid());
            bVar.f17915e = Long.valueOf(applicationExitInfo.getPss());
            bVar.f17916f = Long.valueOf(applicationExitInfo.getRss());
            bVar.f17918h = str;
            return bVar.m4689a();
        }
        str = null;
        AutoValue_CrashlyticsReport_ApplicationExitInfo.C4534b bVar2 = new AutoValue_CrashlyticsReport_ApplicationExitInfo.C4534b();
        bVar2.f17914d = Integer.valueOf(applicationExitInfo.getImportance());
        String processName2 = applicationExitInfo.getProcessName();
        Objects.requireNonNull(processName2, "Null processName");
        bVar2.f17912b = processName2;
        bVar2.f17913c = Integer.valueOf(applicationExitInfo.getReason());
        bVar2.f17917g = Long.valueOf(applicationExitInfo.getTimestamp());
        bVar2.f17911a = Integer.valueOf(applicationExitInfo.getPid());
        bVar2.f17915e = Long.valueOf(applicationExitInfo.getPss());
        bVar2.f17916f = Long.valueOf(applicationExitInfo.getRss());
        bVar2.f17918h = str;
        return bVar2.m4689a();
    }

    /* renamed from: c */
    public static SessionReportingCoordinator m5389c(Context context, IdManager k0Var, FileStore fVar, AppData hVar, LogFileManager cVar, UserMetadata hVar2, StackTraceTrimmingStrategy dVar, SettingsDataProvider fVar2) {
        CrashlyticsReportDataCapture d0Var = new CrashlyticsReportDataCapture(context, k0Var, hVar, dVar);
        CrashlyticsReportPersistence eVar = new CrashlyticsReportPersistence(fVar, fVar2);
        CrashlyticsReportJsonTransform gVar = DataTransportCrashlyticsReportSender.f21269b;
        TransportRuntime.m7832b(context);
        TransportRuntime a = TransportRuntime.m7833a();
        CCTDestination cVar2 = new CCTDestination(DataTransportCrashlyticsReportSender.f21270c, DataTransportCrashlyticsReportSender.f21271d);
        Objects.requireNonNull(a);
        Set unmodifiableSet = Collections.unmodifiableSet(CCTDestination.f10082f);
        TransportContext.AbstractC2588a a2 = TransportContext.m7840a();
        a2.mo7835b("cct");
        AutoValue_TransportContext.C2583b bVar = (AutoValue_TransportContext.C2583b) a2;
        bVar.f11458b = cVar2.m8348b();
        TransportFactoryImpl qVar = new TransportFactoryImpl(unmodifiableSet, bVar.mo7836a(), a);
        Encoding aVar = new Encoding("json");
        Transformer<CrashlyticsReport, byte[]> cVar3 = DataTransportCrashlyticsReportSender.f21272e;
        if (qVar.f11479a.contains(aVar)) {
            return new SessionReportingCoordinator(d0Var, eVar, new DataTransportCrashlyticsReportSender(new TransportImpl(qVar.f11480b, "FIREBASE_CRASHLYTICS_REPORT", aVar, cVar3, qVar.f11481c), cVar3), cVar, hVar2);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", aVar, qVar.f11479a));
    }

    /* renamed from: e */
    public static List<CrashlyticsReport.AbstractC4505c> m5387e(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            Objects.requireNonNull(key, "Null key");
            String value = entry.getValue();
            Objects.requireNonNull(value, "Null value");
            arrayList.add(new AutoValue_CrashlyticsReport_CustomAttribute(key, value, null));
        }
        Collections.sort(arrayList, C4062d.f16225a);
        return arrayList;
    }

    /* renamed from: a */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d m5391a(CrashlyticsReport.AbstractC4508e.AbstractC4514d dVar, LogFileManager cVar, UserMetadata hVar) {
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4524b f = dVar.mo4645f();
        String b = cVar.f17156b.mo4915b();
        if (b != null) {
            ((AutoValue_CrashlyticsReport_Session_Event.C4547b) f).f17981e = new AutoValue_CrashlyticsReport_Session_Event_Log(b, null);
        } else {
            Logger.f13258a.m7184e("No log data to include with this event.");
        }
        List<CrashlyticsReport.AbstractC4505c> e = m5387e(hVar.f17180a.m4911a());
        List<CrashlyticsReport.AbstractC4505c> e2 = m5387e(hVar.f17181b.m4911a());
        if (!((ArrayList) e).isEmpty() || !((ArrayList) e2).isEmpty()) {
            AutoValue_CrashlyticsReport_Session_Event_Application.C4549b bVar = (AutoValue_CrashlyticsReport_Session_Event_Application.C4549b) dVar.mo4650a().mo4634f();
            bVar.f17988b = new C4532b0<>(e);
            bVar.f17989c = new C4532b0<>(e2);
            f.mo4643b(bVar.m4633a());
        }
        return f.mo4644a();
    }

    /* renamed from: d */
    public final ApplicationExitInfo m5388d(String str, List<ApplicationExitInfo> list) {
        long lastModified = this.f16301b.f20587b.m3349f(str, "start-time").lastModified();
        for (ApplicationExitInfo applicationExitInfo : list) {
            if (applicationExitInfo.getTimestamp() < lastModified) {
                return null;
            }
            if (applicationExitInfo.getReason() == 6) {
                return applicationExitInfo;
            }
        }
        return null;
    }

    /* renamed from: f */
    public AbstractC5415h<Void> m5386f(Executor executor) {
        List<File> b = this.f16301b.m3359b();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) b).iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            try {
                arrayList.add(new AutoValue_CrashlyticsReportWithSessionId(CrashlyticsReportPersistence.f20583f.m3821e(CrashlyticsReportPersistence.m3356e(file)), file.getName(), file));
            } catch (IOException e) {
                Logger fVar = Logger.f13258a;
                fVar.m7182g("Could not load report file " + file + "; deleting", e);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            CrashlyticsReportWithSessionId e0Var = (CrashlyticsReportWithSessionId) it2.next();
            DataTransportCrashlyticsReportSender cVar = this.f16302c;
            Objects.requireNonNull(cVar);
            CrashlyticsReport a = e0Var.mo5417a();
            C5416i iVar = new C5416i();
            Transport<CrashlyticsReport> dVar = cVar.f21273a;
            EnumC2096b bVar = EnumC2096b.HIGHEST;
            Objects.requireNonNull(a, "Null payload");
            C5585b bVar2 = new C5585b(iVar, e0Var);
            TransportImpl rVar = (TransportImpl) dVar;
            TransportInternal sVar = rVar.f11486e;
            TransportContext pVar = rVar.f11482a;
            Objects.requireNonNull(pVar, "Null transportContext");
            String str = rVar.f11483b;
            Objects.requireNonNull(str, "Null transportName");
            Object obj = rVar.f11485d;
            Objects.requireNonNull(obj, "Null transformer");
            Encoding aVar = rVar.f11484c;
            Objects.requireNonNull(aVar, "Null encoding");
            TransportRuntime tVar = (TransportRuntime) sVar;
            Scheduler eVar = tVar.f11490c;
            TransportContext.AbstractC2588a a2 = TransportContext.m7840a();
            a2.mo7835b(pVar.mo7839b());
            a2.mo7834c(bVar);
            AutoValue_TransportContext.C2583b bVar3 = (AutoValue_TransportContext.C2583b) a2;
            bVar3.f11458b = pVar.mo7838c();
            TransportContext a3 = bVar3.mo7836a();
            EventInternal.AbstractC2585a a4 = EventInternal.m7858a();
            a4.mo7844e(tVar.f11488a.mo3412a());
            a4.mo7842g(tVar.f11489b.mo3412a());
            a4.mo7843f(str);
            C5584a aVar2 = (C5584a) obj;
            a4.mo7845d(new EncodedPayload(aVar, DataTransportCrashlyticsReportSender.f21269b.m3820f(a).getBytes(Charset.forName("UTF-8"))));
            AutoValue_EventInternal.C2581b bVar4 = (AutoValue_EventInternal.C2581b) a4;
            bVar4.f11449b = null;
            eVar.mo5032a(a3, bVar4.mo7847b(), bVar2);
            arrayList2.add(iVar.f20533a.mo3376e(executor, new AbstractC5403a() { // from class: tencent.o9.c
                @Override // tencent.p620t7.AbstractC5403a
                /* renamed from: a */
                public final Object mo3388a(AbstractC5415h hVar) {
                    boolean z;
                    Objects.requireNonNull(SessionReportingCoordinator.this);
                    if (hVar.mo3370k()) {
                        CrashlyticsReportWithSessionId e0Var2 = (CrashlyticsReportWithSessionId) hVar.mo3373h();
                        Logger fVar2 = Logger.f13258a;
                        StringBuilder T = outline.m3646T("Crashlytics report successfully enqueued to DataTransport: ");
                        T.append(e0Var2.mo5415c());
                        fVar2.m7187b(T.toString());
                        File b2 = e0Var2.mo5416b();
                        if (b2.delete()) {
                            StringBuilder T2 = outline.m3646T("Deleted report file: ");
                            T2.append(b2.getPath());
                            fVar2.m7187b(T2.toString());
                        } else {
                            StringBuilder T3 = outline.m3646T("Crashlytics could not delete report file: ");
                            T3.append(b2.getPath());
                            fVar2.m7183f(T3.toString());
                        }
                        z = true;
                    } else {
                        Logger fVar3 = Logger.f13258a;
                        Exception g = hVar.mo3374g();
                        if (fVar3.m7188a(5)) {
                            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", g);
                        }
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }));
        }
        return C5817h0.m2444k0(arrayList2);
    }
}
