package tencent.p467o9;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import tencent.p374l9.CrashlyticsNativeComponent;
import tencent.p374l9.DevelopmentPlatformProvider;
import tencent.p374l9.Logger;
import tencent.p405m9.AnalyticsEventLogger;
import tencent.p467o9.C4069l;
import tencent.p498p9.LogFileManager;
import tencent.p498p9.MetaDataStore;
import tencent.p498p9.UserMetadata;
import tencent.p529q9.AutoValue_CrashlyticsReport;
import tencent.p529q9.AutoValue_CrashlyticsReport_ApplicationExitInfo;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Application;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Device;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_OperatingSystem;
import tencent.p529q9.AutoValue_StaticSessionData;
import tencent.p529q9.AutoValue_StaticSessionData_AppData;
import tencent.p529q9.AutoValue_StaticSessionData_DeviceData;
import tencent.p529q9.AutoValue_StaticSessionData_OsData;
import tencent.p529q9.C4532b0;
import tencent.p529q9.CrashlyticsReport;
import tencent.p560r9.CrashlyticsReportJsonTransform;
import tencent.p583s1.outline;
import tencent.p620t7.AbstractC5403a;
import tencent.p620t7.AbstractC5414g;
import tencent.p620t7.AbstractC5415h;
import tencent.p620t7.C5410d0;
import tencent.p620t7.C5416i;
import tencent.p620t7.C5417j;
import tencent.p620t7.C5432y;
import tencent.p622t9.CrashlyticsReportPersistence;
import tencent.p622t9.FileStore;
import tencent.p681v6.C5817h0;
import tencent.p684v9.C5853e;
import tencent.p684v9.SettingsDataProvider;
import tencent.p715w9.AppSettingsData;

/* compiled from: CrashlyticsController.java */
/* renamed from: tencent.o9.v */
/* loaded from: classes.dex */
public class C4082v {

    /* renamed from: p */
    public static final /* synthetic */ int f16315p = 0;

    /* renamed from: a */
    public final Context f16316a;

    /* renamed from: b */
    public final DataCollectionArbiter f16317b;

    /* renamed from: c */
    public final CrashlyticsFileMarker f16318c;

    /* renamed from: d */
    public final CrashlyticsBackgroundWorker f16319d;

    /* renamed from: e */
    public final IdManager f16320e;

    /* renamed from: f */
    public final FileStore f16321f;

    /* renamed from: g */
    public final AppData f16322g;

    /* renamed from: h */
    public final LogFileManager f16323h;

    /* renamed from: i */
    public final CrashlyticsNativeComponent f16324i;

    /* renamed from: j */
    public final AnalyticsEventLogger f16325j;

    /* renamed from: k */
    public final SessionReportingCoordinator f16326k;

    /* renamed from: l */
    public CrashlyticsUncaughtExceptionHandler f16327l;

    /* renamed from: m */
    public final C5416i<Boolean> f16328m = new C5416i<>();

    /* renamed from: n */
    public final C5416i<Boolean> f16329n = new C5416i<>();

    /* renamed from: o */
    public final C5416i<Void> f16330o = new C5416i<>();

    /* compiled from: CrashlyticsController.java */
    /* renamed from: tencent.o9.v$a */
    /* loaded from: classes.dex */
    public class C4083a implements AbstractC5414g<Boolean, Void> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC5415h f16331a;

        public C4083a(AbstractC5415h hVar) {
            this.f16331a = hVar;
        }

        @Override // tencent.p620t7.AbstractC5414g
        /* renamed from: a */
        public AbstractC5415h<Void> mo2287a(Boolean bool) {
            return C4082v.this.f16319d.m5392c(new CallableC4081u(this, bool));
        }
    }

    public C4082v(Context context, CrashlyticsBackgroundWorker mVar, IdManager k0Var, DataCollectionArbiter g0Var, FileStore fVar, CrashlyticsFileMarker c0Var, AppData hVar, UserMetadata hVar2, LogFileManager cVar, SessionReportingCoordinator n0Var, CrashlyticsNativeComponent cVar2, AnalyticsEventLogger aVar) {
        new AtomicBoolean(false);
        this.f16316a = context;
        this.f16319d = mVar;
        this.f16320e = k0Var;
        this.f16317b = g0Var;
        this.f16321f = fVar;
        this.f16318c = c0Var;
        this.f16322g = hVar;
        this.f16323h = cVar;
        this.f16324i = cVar2;
        this.f16325j = aVar;
        this.f16326k = n0Var;
    }

    /* renamed from: a */
    public static void m5383a(C4082v vVar, String str) {
        Integer num;
        Objects.requireNonNull(vVar);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        Logger fVar = Logger.f13258a;
        fVar.m7187b("Opening a new session with ID " + str);
        Locale locale = Locale.US;
        String format = String.format(locale, "Crashlytics Android SDK/%s", "18.2.9");
        IdManager k0Var = vVar.f16320e;
        AppData hVar = vVar.f16322g;
        AutoValue_StaticSessionData_AppData xVar = new AutoValue_StaticSessionData_AppData(k0Var.f16276c, hVar.f16251e, hVar.f16252f, k0Var.m5410c(), (hVar.f16249c != null ? DeliveryMechanism.APP_STORE : DeliveryMechanism.DEVELOPER).m5418a(), hVar.f16253g);
        Context context = vVar.f16316a;
        String str2 = Build.VERSION.RELEASE;
        String str3 = Build.VERSION.CODENAME;
        AutoValue_StaticSessionData_OsData zVar = new AutoValue_StaticSessionData_OsData(str2, str3, C4069l.m5397k(context));
        Context context2 = vVar.f16316a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        C4069l.EnumC4070a aVar = C4069l.EnumC4070a.UNKNOWN;
        String str4 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str4)) {
            fVar.m7184e("Architecture#getValue()::Build.CPU_ABI returned null or empty");
        } else {
            C4069l.EnumC4070a aVar2 = C4069l.EnumC4070a.f16292k.get(str4.toLowerCase(locale));
            if (aVar2 != null) {
                aVar = aVar2;
            }
        }
        int ordinal = aVar.ordinal();
        String str5 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long h = C4069l.m5400h();
        boolean j = C4069l.m5398j(context2);
        int d = C4069l.m5404d(context2);
        String str6 = Build.MANUFACTURER;
        String str7 = Build.PRODUCT;
        vVar.f16324i.mo7190c(str, format, currentTimeMillis, new AutoValue_StaticSessionData(xVar, zVar, new AutoValue_StaticSessionData_DeviceData(ordinal, str5, availableProcessors, h, blockCount, j, d, str6, str7)));
        vVar.f16323h.m4936a(str);
        SessionReportingCoordinator n0Var = vVar.f16326k;
        CrashlyticsReportDataCapture d0Var = n0Var.f16300a;
        Objects.requireNonNull(d0Var);
        Charset charset = CrashlyticsReport.f17885a;
        AutoValue_CrashlyticsReport.C4531b bVar = new AutoValue_CrashlyticsReport.C4531b();
        bVar.f17894a = "18.2.9";
        String str8 = d0Var.f16230c.f16247a;
        Objects.requireNonNull(str8, "Null gmpAppId");
        bVar.f17895b = str8;
        String c = d0Var.f16229b.m5410c();
        Objects.requireNonNull(c, "Null installationUuid");
        bVar.f17897d = c;
        String str9 = d0Var.f16230c.f16251e;
        Objects.requireNonNull(str9, "Null buildVersion");
        bVar.f17898e = str9;
        String str10 = d0Var.f16230c.f16252f;
        Objects.requireNonNull(str10, "Null displayVersion");
        bVar.f17899f = str10;
        bVar.f17896c = 4;
        AutoValue_CrashlyticsReport_Session.C4542b bVar2 = new AutoValue_CrashlyticsReport_Session.C4542b();
        bVar2.m4669b(false);
        bVar2.f17938c = Long.valueOf(currentTimeMillis);
        Objects.requireNonNull(str, "Null identifier");
        bVar2.f17937b = str;
        String str11 = CrashlyticsReportDataCapture.f16227f;
        Objects.requireNonNull(str11, "Null generator");
        bVar2.f17936a = str11;
        String str12 = d0Var.f16229b.f16276c;
        Objects.requireNonNull(str12, "Null identifier");
        String str13 = d0Var.f16230c.f16251e;
        Objects.requireNonNull(str13, "Null version");
        String str14 = d0Var.f16230c.f16252f;
        String c2 = d0Var.f16229b.m5410c();
        DevelopmentPlatformProvider eVar = d0Var.f16230c.f16253g;
        if (eVar.f13255b == null) {
            eVar.f13255b = new DevelopmentPlatformProvider.C3070b(eVar, null);
        }
        String str15 = eVar.f13255b.f13256a;
        DevelopmentPlatformProvider eVar2 = d0Var.f16230c.f16253g;
        if (eVar2.f13255b == null) {
            eVar2.f13255b = new DevelopmentPlatformProvider.C3070b(eVar2, null);
        }
        bVar2.f17941f = new AutoValue_CrashlyticsReport_Session_Application(str12, str13, str14, null, c2, str15, eVar2.f13255b.f13257b, null);
        Integer num2 = 3;
        Boolean valueOf = Boolean.valueOf(C4069l.m5397k(d0Var.f16228a));
        String str16 = num2 == null ? " platform" : "";
        if (valueOf == null) {
            str16 = outline.m3662D(str16, " jailbroken");
        }
        if (str16.isEmpty()) {
            bVar2.f17943h = new AutoValue_CrashlyticsReport_Session_OperatingSystem(num2.intValue(), str2, str3, valueOf.booleanValue(), null);
            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
            int i = 7;
            if (!TextUtils.isEmpty(str4) && (num = CrashlyticsReportDataCapture.f16226e.get(str4.toLowerCase(locale))) != null) {
                i = num.intValue();
            }
            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
            long h2 = C4069l.m5400h();
            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
            boolean j2 = C4069l.m5398j(d0Var.f16228a);
            int d2 = C4069l.m5404d(d0Var.f16228a);
            AutoValue_CrashlyticsReport_Session_Device.C4545b bVar3 = new AutoValue_CrashlyticsReport_Session_Device.C4545b();
            bVar3.f17963a = Integer.valueOf(i);
            bVar3.f17964b = str5;
            bVar3.f17965c = Integer.valueOf(availableProcessors2);
            bVar3.f17966d = Long.valueOf(h2);
            bVar3.f17967e = Long.valueOf(blockCount2);
            bVar3.f17968f = Boolean.valueOf(j2);
            bVar3.f17969g = Integer.valueOf(d2);
            bVar3.f17970h = str6;
            bVar3.f17971i = str7;
            bVar2.f17944i = bVar3.m4651a();
            bVar2.f17946k = 3;
            bVar.f17900g = bVar2.mo4670a();
            CrashlyticsReport a = bVar.mo4698a();
            CrashlyticsReportPersistence eVar3 = n0Var.f16301b;
            Objects.requireNonNull(eVar3);
            CrashlyticsReport.AbstractC4508e h3 = a.mo4700h();
            if (h3 == null) {
                fVar.m7187b("Could not get session for report");
                return;
            }
            String g = h3.mo4676g();
            try {
                CrashlyticsReportPersistence.m3355f(eVar3.f20587b.m3349f(g, "report"), CrashlyticsReportPersistence.f20583f.m3820f(a));
                File f = eVar3.f20587b.m3349f(g, "start-time");
                long i2 = h3.mo4674i();
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(f), CrashlyticsReportPersistence.f20581d);
                outputStreamWriter.write("");
                f.setLastModified(i2 * 1000);
                outputStreamWriter.close();
            } catch (IOException e) {
                Logger fVar2 = Logger.f13258a;
                String D = outline.m3662D("Could not persist report for session ", g);
                if (fVar2.m7188a(3)) {
                    Log.d("FirebaseCrashlytics", D, e);
                }
            }
        } else {
            throw new IllegalStateException(outline.m3662D("Missing required properties:", str16));
        }
    }

    /* renamed from: b */
    public static AbstractC5415h m5382b(C4082v vVar) {
        boolean z;
        AbstractC5415h hVar;
        Objects.requireNonNull(vVar);
        ArrayList arrayList = new ArrayList();
        for (File file : FileStore.m3346i(vVar.f16321f.f20589a.listFiles(C4056a.f16206a))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    z = true;
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    Logger.f13258a.m7183f("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
                    hVar = C5817h0.m2513H(null);
                } else {
                    Logger.f13258a.m7187b("Logging app exception event to Firebase Analytics");
                    hVar = C5817h0.m2463e(new ScheduledThreadPoolExecutor(1), new CallableC4086y(vVar, parseLong));
                }
                arrayList.add(hVar);
            } catch (NumberFormatException unused2) {
                Logger fVar = Logger.f13258a;
                StringBuilder T = outline.m3646T("Could not parse app exception timestamp from file ");
                T.append(file.getName());
                fVar.m7183f(T.toString());
            }
            file.delete();
        }
        return C5817h0.m2444k0(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final void m5381c(boolean z, SettingsDataProvider fVar) {
        File file;
        ArrayList arrayList = new ArrayList(this.f16326k.f16301b.m3358c());
        if (arrayList.size() <= z) {
            Logger.f13258a.m7184e("No open sessions to be closed.");
            return;
        }
        String str = (String) arrayList.get(z ? 1 : 0);
        if (((C5853e) fVar).m2285b().mo1799b().f23664b) {
            m5376h(str);
        } else {
            Logger.f13258a.m7184e("ANR feature disabled.");
        }
        if (this.f16324i.mo7189d(str)) {
            Logger fVar2 = Logger.f13258a;
            fVar2.m7184e("Finalizing native report for session " + str);
            Objects.requireNonNull(this.f16324i.mo7192a(str));
            fVar2.m7183f("No minidump data found for session " + str);
        }
        String str2 = null;
        if (z != 0) {
            str2 = (String) arrayList.get(0);
        }
        SessionReportingCoordinator n0Var = this.f16326k;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        CrashlyticsReportPersistence eVar = n0Var.f16301b;
        FileStore fVar3 = eVar.f20587b;
        Objects.requireNonNull(fVar3);
        File[] fileArr = {new File(fVar3.f20589a.getParent(), ".com.google.firebase.crashlytics"), new File(fVar3.f20589a.getParent(), ".com.google.firebase.crashlytics-ndk")};
        for (int i = 0; i < 2; i++) {
            File file2 = fileArr[i];
            if (file2.exists() && FileStore.m3347h(file2)) {
                Logger fVar4 = Logger.f13258a;
                StringBuilder T = outline.m3646T("Deleted legacy Crashlytics files from ");
                T.append(file2.getPath());
                fVar4.m7187b(T.toString());
            }
        }
        SortedSet<String> c = eVar.m3358c();
        if (str2 != null) {
            c.remove(str2);
        }
        if (c.size() > 8) {
            while (c.size() > 8) {
                String last = c.last();
                Logger.f13258a.m7187b("Removing session over cap: " + last);
                FileStore fVar5 = eVar.f20587b;
                Objects.requireNonNull(fVar5);
                FileStore.m3347h(new File(fVar5.f20590b, last));
                c.remove(last);
            }
        }
        loop2: for (String str3 : c) {
            Logger fVar6 = Logger.f13258a;
            fVar6.m7184e("Finalizing report for session " + str3);
            List<File> i2 = FileStore.m3346i(eVar.f20587b.m3350e(str3).listFiles(CrashlyticsReportPersistence.f20585h));
            if (i2.isEmpty()) {
                fVar6.m7184e("Session " + str3 + " has no events.");
            } else {
                Collections.sort(i2);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    boolean z2 = false;
                    for (File file3 : i2) {
                        try {
                            CrashlyticsReportJsonTransform gVar = CrashlyticsReportPersistence.f20583f;
                            String e = CrashlyticsReportPersistence.m3356e(file3);
                            Objects.requireNonNull(gVar);
                            try {
                                JsonReader jsonReader = new JsonReader(new StringReader(e));
                                try {
                                    CrashlyticsReport.AbstractC4508e.AbstractC4514d b = CrashlyticsReportJsonTransform.m3824b(jsonReader);
                                    jsonReader.close();
                                    arrayList2.add(b);
                                    if (!z2) {
                                        String name = file3.getName();
                                        if (((!name.startsWith("event") || !name.endsWith("_")) ? null : 1) == null) {
                                            break;
                                        }
                                    }
                                    z2 = true;
                                } catch (Throwable th) {
                                    try {
                                        jsonReader.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                    break loop2;
                                }
                            } catch (IllegalStateException e2) {
                                throw new IOException(e2);
                                break loop2;
                            }
                        } catch (IOException e3) {
                            Logger.f13258a.m7182g("Could not add event to report for " + file3, e3);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        Logger.f13258a.m7183f("Could not parse event files for session " + str3);
                    } else {
                        String c2 = new MetaDataStore(eVar.f20587b).m4933c(str3);
                        File f = eVar.f20587b.m3349f(str3, "report");
                        try {
                            CrashlyticsReportJsonTransform gVar2 = CrashlyticsReportPersistence.f20583f;
                            CrashlyticsReport j = gVar2.m3821e(CrashlyticsReportPersistence.m3356e(f)).m4708j(currentTimeMillis, z2, c2);
                            C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d> b0Var = new C4532b0<>(arrayList2);
                            if (((AutoValue_CrashlyticsReport) j).f17892h == null) {
                                throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                                break;
                            }
                            CrashlyticsReport.AbstractC4504b i3 = j.mo4699i();
                            AutoValue_CrashlyticsReport_Session.C4542b bVar = (AutoValue_CrashlyticsReport_Session.C4542b) ((AutoValue_CrashlyticsReport) j).f17892h.mo4671l();
                            bVar.f17945j = b0Var;
                            AutoValue_CrashlyticsReport.C4531b bVar2 = (AutoValue_CrashlyticsReport.C4531b) i3;
                            bVar2.f17900g = bVar.mo4670a();
                            CrashlyticsReport a = bVar2.mo4698a();
                            CrashlyticsReport.AbstractC4508e eVar2 = ((AutoValue_CrashlyticsReport) a).f17892h;
                            if (eVar2 != null) {
                                if (z2) {
                                    FileStore fVar7 = eVar.f20587b;
                                    String g = eVar2.mo4676g();
                                    Objects.requireNonNull(fVar7);
                                    file = new File(fVar7.f20592d, g);
                                } else {
                                    FileStore fVar8 = eVar.f20587b;
                                    String g2 = eVar2.mo4676g();
                                    Objects.requireNonNull(fVar8);
                                    file = new File(fVar8.f20591c, g2);
                                }
                                CrashlyticsReportPersistence.m3355f(file, gVar2.m3820f(a));
                            }
                        } catch (IOException e4) {
                            Logger.f13258a.m7182g("Could not synthesize final report file for " + f, e4);
                        }
                    }
                }
            }
            FileStore fVar9 = eVar.f20587b;
            Objects.requireNonNull(fVar9);
            FileStore.m3347h(new File(fVar9.f20590b, str3));
        }
        Objects.requireNonNull(((C5853e) eVar.f20588c).m2285b().mo1800a());
        ArrayList arrayList3 = (ArrayList) eVar.m3359b();
        int size = arrayList3.size();
        if (size > 4) {
            for (File file4 : arrayList3.subList(4, size)) {
                file4.delete();
            }
        }
    }

    /* renamed from: d */
    public final void m5380d(long j) {
        try {
            FileStore fVar = this.f16321f;
            if (!fVar.m3354a(".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e) {
            if (Logger.f13258a.m7188a(5)) {
                Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e);
            }
        }
    }

    /* renamed from: e */
    public boolean m5379e(SettingsDataProvider fVar) {
        this.f16319d.m5394a();
        CrashlyticsUncaughtExceptionHandler f0Var = this.f16327l;
        if (f0Var != null && f0Var.f16238e.get()) {
            Logger.f13258a.m7183f("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        Logger fVar2 = Logger.f13258a;
        fVar2.m7184e("Finalizing previously open sessions.");
        try {
            m5381c(true, fVar);
            fVar2.m7184e("Closed all previously open sessions.");
            return true;
        } catch (Exception e) {
            if (Logger.f13258a.m7188a(6)) {
                Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e);
            }
            return false;
        }
    }

    /* renamed from: f */
    public final String m5378f() {
        SortedSet<String> c = this.f16326k.f16301b.m3358c();
        if (!c.isEmpty()) {
            return c.first();
        }
        return null;
    }

    /* renamed from: g */
    public AbstractC5415h<Void> m5377g(AbstractC5415h<AppSettingsData> hVar) {
        Object obj;
        C5410d0<Void> d0Var;
        CrashlyticsReportPersistence eVar = this.f16326k.f16301b;
        if (!(!eVar.f20587b.m3351d().isEmpty() || !eVar.f20587b.m3352c().isEmpty() || !eVar.f20587b.m3353b().isEmpty())) {
            Logger.f13258a.m7184e("No crash reports are available to be sent.");
            this.f16328m.m3367b(Boolean.FALSE);
            return C5817h0.m2513H(null);
        }
        Logger fVar = Logger.f13258a;
        fVar.m7184e("Crash reports are available to be sent.");
        if (this.f16317b.m5419a()) {
            fVar.m7187b("Automatic data collection is enabled. Allowing upload.");
            this.f16328m.m3367b(Boolean.FALSE);
            obj = C5817h0.m2513H(Boolean.TRUE);
        } else {
            fVar.m7187b("Automatic data collection is disabled.");
            fVar.m7184e("Notifying that unsent reports are available.");
            this.f16328m.m3367b(Boolean.TRUE);
            DataCollectionArbiter g0Var = this.f16317b;
            synchronized (g0Var.f16242c) {
                d0Var = g0Var.f16243d.f20533a;
            }
            C4079s sVar = new C4079s(this);
            Objects.requireNonNull(d0Var);
            Executor executor = C5417j.f20534a;
            C5410d0 d0Var2 = new C5410d0();
            d0Var.f20526b.m3387a(new C5432y(executor, sVar, d0Var2));
            d0Var.m3381q();
            fVar.m7187b("Waiting for send/deleteUnsentReports to be called.");
            C5410d0<Boolean> d0Var3 = this.f16329n.f20533a;
            ExecutorService executorService = C4077q0.f16308a;
            final C5416i iVar = new C5416i();
            AbstractC5403a<Boolean, TContinuationResult> fVar2 = new AbstractC5403a() { // from class: tencent.o9.f
                @Override // tencent.p620t7.AbstractC5403a
                /* renamed from: a */
                public final Object mo3388a(AbstractC5415h hVar2) {
                    C5416i iVar2 = C5416i.this;
                    if (hVar2.mo3370k()) {
                        iVar2.m3367b(hVar2.mo3373h());
                        return null;
                    }
                    Exception g = hVar2.mo3374g();
                    Objects.requireNonNull(g);
                    iVar2.m3368a(g);
                    return null;
                }
            };
            d0Var2.mo3377d(fVar2);
            d0Var3.mo3377d(fVar2);
            obj = iVar.f20533a;
        }
        C4083a aVar = new C4083a(hVar);
        C5410d0 d0Var4 = (C5410d0) obj;
        Objects.requireNonNull(d0Var4);
        Executor executor2 = C5417j.f20534a;
        C5410d0 d0Var5 = new C5410d0();
        d0Var4.f20526b.m3387a(new C5432y(executor2, aVar, d0Var5));
        d0Var4.m3381q();
        return d0Var5;
    }

    /* renamed from: h */
    public final void m5376h(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            boolean z = false;
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f16316a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons.size() != 0) {
                LogFileManager cVar = new LogFileManager(this.f16321f, str);
                FileStore fVar = this.f16321f;
                CrashlyticsBackgroundWorker mVar = this.f16319d;
                MetaDataStore dVar = new MetaDataStore(fVar);
                UserMetadata hVar = new UserMetadata(str, fVar, mVar);
                hVar.f17180a.f17183a.getReference().m4937a(dVar.m4934b(str, false));
                hVar.f17181b.f17183a.getReference().m4937a(dVar.m4934b(str, true));
                hVar.f17182c.set(dVar.m4933c(str), false);
                SessionReportingCoordinator n0Var = this.f16326k;
                ApplicationExitInfo d = n0Var.m5388d(str, historicalProcessExitReasons);
                if (d == null) {
                    Logger.f13258a.m7184e("No relevant ApplicationExitInfo occurred during session: " + str);
                    return;
                }
                CrashlyticsReportDataCapture d0Var = n0Var.f16300a;
                CrashlyticsReport.AbstractC4502a b = SessionReportingCoordinator.m5390b(d);
                int i2 = d0Var.f16228a.getResources().getConfiguration().orientation;
                AutoValue_CrashlyticsReport_Session_Event.C4547b bVar = new AutoValue_CrashlyticsReport_Session_Event.C4547b();
                bVar.m4640e("anr");
                AutoValue_CrashlyticsReport_ApplicationExitInfo cVar2 = (AutoValue_CrashlyticsReport_ApplicationExitInfo) b;
                bVar.m4641d(cVar2.f17909g);
                if (cVar2.f17906d != 100) {
                    z = true;
                }
                Boolean valueOf = Boolean.valueOf(z);
                Integer valueOf2 = Integer.valueOf(i2);
                AutoValue_CrashlyticsReport_Session_Event_Application_Execution mVar2 = new AutoValue_CrashlyticsReport_Session_Event_Application_Execution(null, null, b, d0Var.m5422e(), d0Var.m5426a(), null);
                String str2 = valueOf2 == null ? " uiOrientation" : "";
                if (str2.isEmpty()) {
                    bVar.mo4643b(new AutoValue_CrashlyticsReport_Session_Event_Application(mVar2, null, null, valueOf, valueOf2.intValue(), null));
                    bVar.m4642c(d0Var.m5425b(i2));
                    CrashlyticsReport.AbstractC4508e.AbstractC4514d a = bVar.mo4644a();
                    Logger.f13258a.m7187b("Persisting anr for session " + str);
                    n0Var.f16301b.m3357d(n0Var.m5391a(a, cVar, hVar), str, true);
                    return;
                }
                throw new IllegalStateException(outline.m3662D("Missing required properties:", str2));
            }
            Logger.f13258a.m7184e("No ApplicationExitInfo available. Session: " + str);
            return;
        }
        Logger.f13258a.m7184e("ANR feature enabled, but device is API " + i);
    }
}
