package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsUncaughtExceptionHandler;
import com.google.firebase.crashlytics.internal.log.LogFileManager;
import com.google.firebase.crashlytics.internal.ndk.NativeFileUtils;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.proto.ClsFileOutputStream;
import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
import com.google.firebase.crashlytics.internal.proto.SessionProtobufHelper;
import com.google.firebase.crashlytics.internal.report.ReportManager;
import com.google.firebase.crashlytics.internal.report.ReportUploader;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.google.firebase.crashlytics.internal.report.model.SessionReport;
import com.google.firebase.crashlytics.internal.report.network.CompositeCreateReportSpiCall;
import com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall;
import com.google.firebase.crashlytics.internal.report.network.DefaultCreateReportSpiCall;
import com.google.firebase.crashlytics.internal.report.network.NativeCreateReportSpiCall;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import com.google.firebase.crashlytics.internal.stacktrace.MiddleOutFallbackStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.RemoveRepeatsStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import com.google.firebase.crashlytics.internal.unity.UnityVersionProvider;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes2.dex */
public class CrashlyticsController {

    /* renamed from: a */
    public static final FilenameFilter f26893a = new FileNameContainsFilter("BeginSession") { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.1
        @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.FileNameContainsFilter, java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return super.accept(file, str) && str.endsWith(".cls");
        }
    };

    /* renamed from: b */
    public static final FilenameFilter f26894b = CrashlyticsController$$Lambda$1.m16350a();

    /* renamed from: c */
    public static final FilenameFilter f26895c = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.2
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.length() == 39 && str.endsWith(".cls");
        }
    };

    /* renamed from: d */
    public static final Comparator<File> f26896d = new Comparator<File>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.3
        /* renamed from: a */
        public int compare(File file, File file2) {
            return file2.getName().compareTo(file.getName());
        }
    };

    /* renamed from: e */
    public static final Comparator<File> f26897e = new Comparator<File>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.4
        /* renamed from: a */
        public int compare(File file, File file2) {
            return file.getName().compareTo(file2.getName());
        }
    };

    /* renamed from: f */
    public static final Pattern f26898f = Pattern.compile("([\\d|A-Z|a-z]{12}\\-[\\d|A-Z|a-z]{4}\\-[\\d|A-Z|a-z]{4}\\-[\\d|A-Z|a-z]{12}).+");

    /* renamed from: g */
    public static final Map<String, String> f26899g = Collections.singletonMap("X-CRASHLYTICS-SEND-FLAGS", "1");

    /* renamed from: h */
    public static final String[] f26900h = {"SessionUser", "SessionApp", "SessionOS", "SessionDevice"};

    /* renamed from: A */
    public final AnalyticsEventLogger f26901A;

    /* renamed from: B */
    public final SessionReportingCoordinator f26902B;

    /* renamed from: C */
    public CrashlyticsUncaughtExceptionHandler f26903C;

    /* renamed from: j */
    public final Context f26909j;

    /* renamed from: k */
    public final DataCollectionArbiter f26910k;

    /* renamed from: l */
    public final CrashlyticsFileMarker f26911l;

    /* renamed from: m */
    public final UserMetadata f26912m;

    /* renamed from: n */
    public final CrashlyticsBackgroundWorker f26913n;

    /* renamed from: o */
    public final HttpRequestFactory f26914o;

    /* renamed from: p */
    public final IdManager f26915p;

    /* renamed from: q */
    public final FileStore f26916q;

    /* renamed from: r */
    public final AppData f26917r;

    /* renamed from: s */
    public final ReportUploader.Provider f26918s;

    /* renamed from: t */
    public final LogFileDirectoryProvider f26919t;

    /* renamed from: u */
    public final LogFileManager f26920u;

    /* renamed from: v */
    public final ReportManager f26921v;

    /* renamed from: w */
    public final ReportUploader.HandlingExceptionCheck f26922w;

    /* renamed from: x */
    public final CrashlyticsNativeComponent f26923x;

    /* renamed from: y */
    public final StackTraceTrimmingStrategy f26924y;

    /* renamed from: z */
    public final String f26925z;

    /* renamed from: i */
    public final AtomicInteger f26908i = new AtomicInteger(0);

    /* renamed from: D */
    public TaskCompletionSource<Boolean> f26904D = new TaskCompletionSource<>();

    /* renamed from: E */
    public TaskCompletionSource<Boolean> f26905E = new TaskCompletionSource<>();

    /* renamed from: F */
    public TaskCompletionSource<Void> f26906F = new TaskCompletionSource<>();

    /* renamed from: G */
    public AtomicBoolean f26907G = new AtomicBoolean(false);

    /* renamed from: com.google.firebase.crashlytics.internal.common.CrashlyticsController$11 */
    /* loaded from: classes2.dex */
    public class RunnableC398411 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Date f26928a;

        /* renamed from: b */
        public final /* synthetic */ Throwable f26929b;

        /* renamed from: c */
        public final /* synthetic */ Thread f26930c;
        public final /* synthetic */ CrashlyticsController this$0;

        @Override // java.lang.Runnable
        public void run() {
            if (!this.this$0.m16360n()) {
                long b = CrashlyticsController.m16394b(this.f26928a);
                this.this$0.f26902B.m16240b(this.f26929b, this.f26930c, b);
                this.this$0.m16407a(this.f26930c, this.f26929b, b);
            }
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.common.CrashlyticsController$12 */
    /* loaded from: classes2.dex */
    public class CallableC398512 implements Callable<Void> {

        /* renamed from: a */
        public final /* synthetic */ UserMetadata f26931a;
        public final /* synthetic */ CrashlyticsController this$0;

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            this.this$0.f26902B.m16241b();
            new MetaDataStore(this.this$0.m16366k()).m16266a(this.this$0.m16373h(), this.f26931a);
            return null;
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.common.CrashlyticsController$13 */
    /* loaded from: classes2.dex */
    public class CallableC398613 implements Callable<Void> {

        /* renamed from: a */
        public final /* synthetic */ Map f26932a;
        public final /* synthetic */ CrashlyticsController this$0;

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            new MetaDataStore(this.this$0.m16366k()).m16265a(this.this$0.m16373h(), this.f26932a);
            return null;
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.common.CrashlyticsController$8 */
    /* loaded from: classes2.dex */
    public class C40048 implements SuccessContinuation<Boolean, Void> {

        /* renamed from: a */
        public final /* synthetic */ Task f26962a;

        /* renamed from: b */
        public final /* synthetic */ float f26963b;

        public C40048(Task task, float f) {
            this.f26962a = task;
            this.f26963b = f;
        }

        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Task<Void> mo15680a(@Nullable final Boolean bool) throws Exception {
            return CrashlyticsController.this.f26913n.m16444c(new Callable<Task<Void>>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.8.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Task<Void> call() throws Exception {
                    final List<Report> b = CrashlyticsController.this.f26921v.m15733b();
                    if (!bool.booleanValue()) {
                        Logger.m16548a().m16546a("Reports are being deleted.");
                        CrashlyticsController.m16393b(CrashlyticsController.this.m16358o());
                        CrashlyticsController.this.f26921v.m15734a(b);
                        CrashlyticsController.this.f26902B.m16239c();
                        CrashlyticsController.this.f26906F.m21884b((TaskCompletionSource<Void>) null);
                        return Tasks.m21879a((Object) null);
                    }
                    Logger.m16548a().m16546a("Reports are being sent.");
                    final boolean booleanValue = bool.booleanValue();
                    CrashlyticsController.this.f26910k.m16294a(booleanValue);
                    final Executor b2 = CrashlyticsController.this.f26913n.m16447b();
                    return C40048.this.f26962a.mo21844a(b2, new SuccessContinuation<AppSettingsData, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.8.1.1
                        @NonNull
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public Task<Void> mo15680a(@Nullable AppSettingsData appSettingsData) throws Exception {
                            if (appSettingsData == null) {
                                Logger.m16548a().m16540d("Received null app settings, cannot send reports during app startup.");
                                return Tasks.m21879a((Object) null);
                            }
                            for (Report report : b) {
                                if (report.getType() == Report.Type.JAVA) {
                                    CrashlyticsController.m16396b(appSettingsData.f27445f, report.mo15719c());
                                }
                            }
                            CrashlyticsController.this.m16353t();
                            CrashlyticsController.this.f26918s.mo15726a(appSettingsData).m15728a(b, booleanValue, C40048.this.f26963b);
                            CrashlyticsController.this.f26902B.m16242a(b2, DataTransportState.m16288a(appSettingsData));
                            CrashlyticsController.this.f26906F.m21884b((TaskCompletionSource<Void>) null);
                            return Tasks.m21879a((Object) null);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class AnySessionPartFileFilter implements FilenameFilter {
        public AnySessionPartFileFilter() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return !CrashlyticsController.f26895c.accept(file, str) && CrashlyticsController.f26898f.matcher(str).matches();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public interface CodedOutputStreamWriteAction {
        /* renamed from: a */
        void mo16343a(CodedOutputStream codedOutputStream) throws Exception;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class FileNameContainsFilter implements FilenameFilter {

        /* renamed from: a */
        public final String f26968a;

        public FileNameContainsFilter(String str) {
            this.f26968a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.contains(this.f26968a) && !str.endsWith(".cls_temp");
        }
    }

    /* loaded from: classes2.dex */
    static class InvalidPartFileFilter implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return ClsFileOutputStream.f27332a.accept(file, str) || str.contains("SessionMissingBinaryImages");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class LogFileDirectoryProvider implements LogFileManager.DirectoryProvider {

        /* renamed from: a */
        public final FileStore f26969a;

        public LogFileDirectoryProvider(FileStore fileStore) {
            this.f26969a = fileStore;
        }

        @Override // com.google.firebase.crashlytics.internal.log.LogFileManager.DirectoryProvider
        /* renamed from: a */
        public File mo16211a() {
            File file = new File(this.f26969a.mo15824a(), "log-files");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
    }

    /* loaded from: classes2.dex */
    private final class ReportUploaderFilesProvider implements ReportUploader.ReportFilesProvider {
        public ReportUploaderFilesProvider() {
        }

        @Override // com.google.firebase.crashlytics.internal.report.ReportUploader.ReportFilesProvider
        /* renamed from: a */
        public File[] mo15725a() {
            return CrashlyticsController.this.m16356q();
        }

        @Override // com.google.firebase.crashlytics.internal.report.ReportUploader.ReportFilesProvider
        /* renamed from: b */
        public File[] mo15724b() {
            return CrashlyticsController.this.m16357p();
        }
    }

    /* loaded from: classes2.dex */
    private final class ReportUploaderHandlingExceptionCheck implements ReportUploader.HandlingExceptionCheck {
        public ReportUploaderHandlingExceptionCheck() {
        }

        @Override // com.google.firebase.crashlytics.internal.report.ReportUploader.HandlingExceptionCheck
        /* renamed from: a */
        public boolean mo15727a() {
            return CrashlyticsController.this.m16360n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class SendReportRunnable implements Runnable {

        /* renamed from: a */
        public final Context f26970a;

        /* renamed from: b */
        public final Report f26971b;

        /* renamed from: c */
        public final ReportUploader f26972c;

        /* renamed from: d */
        public final boolean f26973d;

        public SendReportRunnable(Context context, Report report, ReportUploader reportUploader, boolean z) {
            this.f26970a = context;
            this.f26971b = report;
            this.f26972c = reportUploader;
            this.f26973d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CommonUtils.m16469b(this.f26970a)) {
                Logger.m16548a().m16546a("Attempting to send crash report at time of crash...");
                this.f26972c.m15729a(this.f26971b, this.f26973d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class SessionPartFileFilter implements FilenameFilter {

        /* renamed from: a */
        public final String f26974a;

        public SessionPartFileFilter(String str) {
            this.f26974a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f26974a);
            sb.append(".cls");
            return !str.equals(sb.toString()) && str.contains(this.f26974a) && !str.endsWith(".cls_temp");
        }
    }

    public CrashlyticsController(Context context, CrashlyticsBackgroundWorker crashlyticsBackgroundWorker, HttpRequestFactory httpRequestFactory, IdManager idManager, DataCollectionArbiter dataCollectionArbiter, FileStore fileStore, CrashlyticsFileMarker crashlyticsFileMarker, AppData appData, ReportManager reportManager, ReportUploader.Provider provider, CrashlyticsNativeComponent crashlyticsNativeComponent, UnityVersionProvider unityVersionProvider, AnalyticsEventLogger analyticsEventLogger, SettingsDataProvider settingsDataProvider) {
        this.f26909j = context;
        this.f26913n = crashlyticsBackgroundWorker;
        this.f26914o = httpRequestFactory;
        this.f26915p = idManager;
        this.f26910k = dataCollectionArbiter;
        this.f26916q = fileStore;
        this.f26911l = crashlyticsFileMarker;
        this.f26917r = appData;
        if (provider != null) {
            this.f26918s = provider;
        } else {
            this.f26918s = m16392c();
        }
        this.f26923x = crashlyticsNativeComponent;
        this.f26925z = unityVersionProvider.mo15652a();
        this.f26901A = analyticsEventLogger;
        this.f26912m = new UserMetadata();
        this.f26919t = new LogFileDirectoryProvider(fileStore);
        this.f26920u = new LogFileManager(context, this.f26919t);
        this.f26921v = reportManager == null ? new ReportManager(new ReportUploaderFilesProvider()) : reportManager;
        this.f26922w = new ReportUploaderHandlingExceptionCheck();
        this.f26924y = new MiddleOutFallbackStrategy(1024, new RemoveRepeatsStrategy(10));
        this.f26902B = SessionReportingCoordinator.m16251a(context, idManager, fileStore, appData, this.f26920u, this.f26912m, this.f26924y, settingsDataProvider);
    }

    /* renamed from: o */
    public File[] m16358o() {
        return m16417a(f26894b);
    }

    /* renamed from: p */
    public File[] m16357p() {
        LinkedList linkedList = new LinkedList();
        Collections.addAll(linkedList, m16421a(m16368j(), f26895c));
        Collections.addAll(linkedList, m16421a(m16362m(), f26895c));
        Collections.addAll(linkedList, m16421a(m16366k(), f26895c));
        return (File[]) linkedList.toArray(new File[linkedList.size()]);
    }

    /* renamed from: q */
    public File[] m16356q() {
        return m16383d(m16364l().listFiles());
    }

    /* renamed from: r */
    public File[] m16355r() {
        return m16417a(f26893a);
    }

    /* renamed from: s */
    public final File[] m16354s() {
        File[] r = m16355r();
        Arrays.sort(r, f26896d);
        return r;
    }

    /* renamed from: t */
    public final Task<Void> m16353t() {
        File[] o;
        ArrayList arrayList = new ArrayList();
        for (File file : m16358o()) {
            try {
                arrayList.add(m16439a(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                Logger.m16548a().m16546a("Could not parse timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Tasks.m21878a((Collection<? extends Task<?>>) arrayList);
    }

    /* renamed from: u */
    public void m16352u() {
        this.f26913n.m16446b(new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.14
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                CrashlyticsController.this.m16382e();
                return null;
            }
        });
    }

    /* renamed from: v */
    public final Task<Boolean> m16351v() {
        if (this.f26910k.m16293b()) {
            Logger.m16548a().m16546a("Automatic data collection is enabled. Allowing upload.");
            this.f26904D.m21884b((TaskCompletionSource<Boolean>) false);
            return Tasks.m21879a(true);
        }
        Logger.m16548a().m16546a("Automatic data collection is disabled.");
        Logger.m16548a().m16546a("Notifying that unsent reports are available.");
        this.f26904D.m21884b((TaskCompletionSource<Boolean>) true);
        Task<TContinuationResult> a = this.f26910k.m16290c().mo21851a(new SuccessContinuation<Void, Boolean>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.7
            @NonNull
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Task<Boolean> mo15680a(@Nullable Void r1) throws Exception {
                return Tasks.m21879a(true);
            }
        });
        Logger.m16548a().m16546a("Waiting for send/deleteUnsentReports to be called.");
        return Utils.m16230a(a, this.f26905E.m21889a());
    }

    /* renamed from: i */
    public static long m16370i() {
        return m16394b(new Date());
    }

    /* renamed from: c */
    public final ReportUploader.Provider m16392c() {
        return new ReportUploader.Provider() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.9
            @Override // com.google.firebase.crashlytics.internal.report.ReportUploader.Provider
            /* renamed from: a */
            public ReportUploader mo15726a(@NonNull AppSettingsData appSettingsData) {
                String str = appSettingsData.f27442c;
                String str2 = appSettingsData.f27443d;
                return new ReportUploader(appSettingsData.f27445f, CrashlyticsController.this.f26917r.f26857a, DataTransportState.m16288a(appSettingsData), CrashlyticsController.this.f26921v, CrashlyticsController.this.m16411a(str, str2), CrashlyticsController.this.f26922w);
            }
        };
    }

    /* renamed from: d */
    public boolean m16387d() {
        if (!this.f26911l.m16324c()) {
            String h = m16373h();
            return h != null && this.f26923x.mo16531d(h);
        }
        Logger.m16548a().m16546a("Found previous crash marker.");
        this.f26911l.m16323d();
        return Boolean.TRUE.booleanValue();
    }

    /* renamed from: e */
    public final void m16382e() throws Exception {
        long i = m16370i();
        String clsuuid = new CLSUUID(this.f26915p).toString();
        Logger a = Logger.m16548a();
        a.m16546a("Opening a new session with ID " + clsuuid);
        this.f26923x.mo16532c(clsuuid);
        m16413a(clsuuid, i);
        m16380e(clsuuid);
        m16374g(clsuuid);
        m16377f(clsuuid);
        this.f26920u.m16213b(clsuuid);
        this.f26902B.m16247a(m16384d(clsuuid), i);
    }

    /* renamed from: f */
    public final void m16377f(String str) throws Exception {
        Context g = m16376g();
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        final int a = CommonUtils.m16489a();
        final String str2 = Build.MODEL;
        final int availableProcessors = Runtime.getRuntime().availableProcessors();
        final long b = CommonUtils.m16470b();
        final long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        final boolean i = CommonUtils.m16457i(g);
        final int c = CommonUtils.m16464c(g);
        final String str3 = Build.MANUFACTURER;
        final String str4 = Build.PRODUCT;
        m16410a(str, "SessionDevice", new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.20
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            /* renamed from: a */
            public void mo16343a(CodedOutputStream codedOutputStream) throws Exception {
                SessionProtobufHelper.m15759a(codedOutputStream, a, str2, availableProcessors, b, blockCount, i, c, str3, str4);
            }
        });
        this.f26923x.mo16537a(str, a, str2, availableProcessors, b, blockCount, i, c, str3, str4);
    }

    /* renamed from: g */
    public final Context m16376g() {
        return this.f26909j;
    }

    /* renamed from: h */
    public final String m16373h() {
        File[] s = m16354s();
        if (s.length > 0) {
            return m16423a(s[0]);
        }
        return null;
    }

    /* renamed from: j */
    public File m16368j() {
        return new File(m16366k(), "fatal-sessions");
    }

    /* renamed from: k */
    public File m16366k() {
        return this.f26916q.mo15824a();
    }

    /* renamed from: l */
    public File m16364l() {
        return new File(m16366k(), "native-sessions");
    }

    /* renamed from: m */
    public File m16362m() {
        return new File(m16366k(), "nonfatal-sessions");
    }

    /* renamed from: n */
    public boolean m16360n() {
        CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = this.f26903C;
        return crashlyticsUncaughtExceptionHandler != null && crashlyticsUncaughtExceptionHandler.m16298a();
    }

    /* renamed from: b */
    public boolean m16401b(int i) {
        this.f26913n.m16452a();
        if (m16360n()) {
            Logger.m16548a().m16546a("Skipping session finalization because a crash has already occurred.");
            return Boolean.FALSE.booleanValue();
        }
        Logger.m16548a().m16546a("Finalizing previously open sessions.");
        try {
            m16440a(i, false);
            Logger.m16548a().m16546a("Closed all previously open sessions");
            return true;
        } catch (Exception e) {
            Logger.m16548a().m16543b("Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    /* renamed from: c */
    public final File[] m16389c(String str) {
        return m16417a(new SessionPartFileFilter(str));
    }

    /* renamed from: g */
    public final void m16374g(String str) throws Exception {
        final String str2 = Build.VERSION.RELEASE;
        final String str3 = Build.VERSION.CODENAME;
        final boolean j = CommonUtils.m16456j(m16376g());
        m16410a(str, "SessionOS", new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.19
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            /* renamed from: a */
            public void mo16343a(CodedOutputStream codedOutputStream) throws Exception {
                SessionProtobufHelper.m15748a(codedOutputStream, str2, str3, j);
            }
        });
        this.f26923x.mo16534a(str, str2, str3, j);
    }

    /* renamed from: c */
    public final void m16391c(int i) {
        HashSet hashSet = new HashSet();
        File[] s = m16354s();
        int min = Math.min(i, s.length);
        for (int i2 = 0; i2 < min; i2++) {
            hashSet.add(m16423a(s[i2]));
        }
        this.f26920u.m16215a(hashSet);
        m16403a(m16417a(new AnySessionPartFileFilter()), hashSet);
    }

    /* renamed from: h */
    public final void m16371h(String str) throws Exception {
        final UserMetadata b = m16397b(str);
        m16410a(str, "SessionUser", new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.21
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            /* renamed from: a */
            public void mo16343a(CodedOutputStream codedOutputStream) throws Exception {
                SessionProtobufHelper.m15750a(codedOutputStream, b.m16233b(), (String) null, (String) null);
            }
        });
    }

    /* renamed from: d */
    public final File[] m16383d(File[] fileArr) {
        return fileArr == null ? new File[0] : fileArr;
    }

    /* renamed from: d */
    public void m16386d(int i) {
        int a = i - Utils.m16227a(m16364l(), m16368j(), i, f26897e);
        Utils.m16226a(m16366k(), f26895c, a - Utils.m16228a(m16362m(), a, f26897e), f26897e);
    }

    /* renamed from: b */
    public void m16402b() {
        this.f26913n.m16449a(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.15
            @Override // java.lang.Runnable
            public void run() {
                CrashlyticsController crashlyticsController = CrashlyticsController.this;
                crashlyticsController.m16388c(crashlyticsController.m16417a(new InvalidPartFileFilter()));
            }
        });
    }

    /* renamed from: c */
    public void m16388c(File[] fileArr) {
        File[] a;
        final HashSet hashSet = new HashSet();
        for (File file : fileArr) {
            Logger.m16548a().m16546a("Found invalid session part file: " + file);
            hashSet.add(m16423a(file));
        }
        if (!hashSet.isEmpty()) {
            for (File file2 : m16417a(new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.16
                @Override // java.io.FilenameFilter
                public boolean accept(File file3, String str) {
                    if (str.length() < 35) {
                        return false;
                    }
                    return hashSet.contains(str.substring(0, 35));
                }
            })) {
                Logger.m16548a().m16546a("Deleting invalid session file: " + file2);
                file2.delete();
            }
        }
    }

    /* renamed from: b */
    public static long m16394b(Date date) {
        return date.getTime() / 1000;
    }

    /* renamed from: a */
    public void m16408a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, SettingsDataProvider settingsDataProvider) {
        m16352u();
        this.f26903C = new CrashlyticsUncaughtExceptionHandler(new CrashlyticsUncaughtExceptionHandler.CrashListener() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.5
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsUncaughtExceptionHandler.CrashListener
            /* renamed from: a */
            public void mo16297a(@NonNull SettingsDataProvider settingsDataProvider2, @NonNull Thread thread, @NonNull Throwable th) {
                CrashlyticsController.this.m16425a(settingsDataProvider2, thread, th);
            }
        }, settingsDataProvider, uncaughtExceptionHandler);
        Thread.setDefaultUncaughtExceptionHandler(this.f26903C);
    }

    /* renamed from: b */
    public final void m16395b(Thread thread, Throwable th, long j) {
        ClsFileOutputStream clsFileOutputStream;
        Throwable th2;
        Exception e;
        String h;
        CodedOutputStream codedOutputStream = null;
        try {
            h = m16373h();
        } catch (Exception e2) {
            e = e2;
            clsFileOutputStream = null;
        } catch (Throwable th3) {
            th2 = th3;
            clsFileOutputStream = null;
            CommonUtils.m16480a(codedOutputStream, "Failed to flush to session begin file.");
            CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close fatal exception file output stream.");
            throw th2;
        }
        if (h == null) {
            Logger.m16548a().m16544b("Tried to write a fatal exception while no session was open.");
            CommonUtils.m16480a((Flushable) null, "Failed to flush to session begin file.");
            CommonUtils.m16482a((Closeable) null, "Failed to close fatal exception file output stream.");
            return;
        }
        clsFileOutputStream = new ClsFileOutputStream(m16366k(), h + "SessionCrash");
        try {
            try {
                codedOutputStream = CodedOutputStream.m15802a(clsFileOutputStream);
                m16427a(codedOutputStream, thread, th, j, "crash", true);
            } catch (Exception e3) {
                e = e3;
                Logger.m16548a().m16543b("An error occurred in the fatal exception logger", e);
                CommonUtils.m16480a(codedOutputStream, "Failed to flush to session begin file.");
                CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close fatal exception file output stream.");
            }
            CommonUtils.m16480a(codedOutputStream, "Failed to flush to session begin file.");
            CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close fatal exception file output stream.");
        } catch (Throwable th4) {
            th2 = th4;
            CommonUtils.m16480a(codedOutputStream, "Failed to flush to session begin file.");
            CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close fatal exception file output stream.");
            throw th2;
        }
    }

    @NonNull
    /* renamed from: d */
    public static String m16384d(@NonNull String str) {
        return str.replaceAll("-", "");
    }

    /* renamed from: e */
    public final void m16380e(String str) throws Exception {
        final String b = this.f26915p.m16277b();
        AppData appData = this.f26917r;
        final String str2 = appData.f26861e;
        final String str3 = appData.f26862f;
        final String a = this.f26915p.mo16271a();
        final int id = DeliveryMechanism.m16286a(this.f26917r.f26859c).getId();
        m16410a(str, "SessionApp", new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.18
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            /* renamed from: a */
            public void mo16343a(CodedOutputStream codedOutputStream) throws Exception {
                SessionProtobufHelper.m15749a(codedOutputStream, b, str2, str3, a, id, CrashlyticsController.this.f26925z);
            }
        });
        this.f26923x.mo16535a(str, b, str2, str3, a, id, this.f26925z);
    }

    /* renamed from: f */
    public static boolean m16379f() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public synchronized void m16425a(@NonNull final SettingsDataProvider settingsDataProvider, @NonNull final Thread thread, @NonNull final Throwable th) {
        Logger a = Logger.m16548a();
        a.m16546a("Crashlytics is handling uncaught exception \"" + th + "\" from thread " + thread.getName());
        final Date date = new Date();
        try {
            Utils.m16231a(this.f26913n.m16444c(new Callable<Task<Void>>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.6
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Task<Void> call() throws Exception {
                    CrashlyticsController.this.f26911l.m16326a();
                    long b = CrashlyticsController.m16394b(date);
                    CrashlyticsController.this.f26902B.m16245a(th, thread, b);
                    CrashlyticsController.this.m16395b(thread, th, b);
                    CrashlyticsController.this.m16400b(date.getTime());
                    Settings settings = settingsDataProvider.getSettings();
                    int i = settings.mo15668b().f27450a;
                    int i2 = settings.mo15668b().f27451b;
                    CrashlyticsController.this.m16441a(i);
                    CrashlyticsController.this.m16382e();
                    CrashlyticsController.this.m16386d(i2);
                    if (!CrashlyticsController.this.f26910k.m16293b()) {
                        return Tasks.m21879a((Object) null);
                    }
                    final Executor b2 = CrashlyticsController.this.f26913n.m16447b();
                    return settingsDataProvider.mo15678a().mo21844a(b2, new SuccessContinuation<AppSettingsData, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.6.1
                        @NonNull
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public Task<Void> mo15680a(@Nullable AppSettingsData appSettingsData) throws Exception {
                            if (appSettingsData == null) {
                                Logger.m16548a().m16540d("Received null app settings, cannot send reports at crash time.");
                                return Tasks.m21879a((Object) null);
                            }
                            CrashlyticsController.this.m16424a(appSettingsData, true);
                            return Tasks.m21876a((Task<?>[]) new Task[]{CrashlyticsController.this.m16353t(), CrashlyticsController.this.f26902B.m16242a(b2, DataTransportState.m16288a(appSettingsData))});
                        }
                    });
                }
            }));
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public Task<Void> m16442a(float f, Task<AppSettingsData> task) {
        if (!this.f26921v.m15736a()) {
            Logger.m16548a().m16546a("No reports are available.");
            this.f26904D.m21884b((TaskCompletionSource<Boolean>) false);
            return Tasks.m21879a((Object) null);
        }
        Logger.m16548a().m16546a("Unsent reports are available.");
        return m16351v().mo21851a(new C40048(task, f));
    }

    /* renamed from: b */
    public final void m16400b(long j) {
        try {
            File k = m16366k();
            new File(k, ".ae" + j).createNewFile();
        } catch (IOException unused) {
            Logger.m16548a().m16546a("Could not write app exception marker.");
        }
    }

    /* renamed from: b */
    public static void m16396b(@Nullable final String str, @NonNull File file) throws Exception {
        if (str != null) {
            m16422a(file, new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.22
                @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
                /* renamed from: a */
                public void mo16343a(CodedOutputStream codedOutputStream) throws Exception {
                    SessionProtobufHelper.m15752a(codedOutputStream, str);
                }
            });
        }
    }

    /* renamed from: b */
    public final UserMetadata m16397b(String str) {
        if (m16360n()) {
            return this.f26912m;
        }
        return new MetaDataStore(m16366k()).m16260d(str);
    }

    /* renamed from: a */
    public void m16438a(final long j, final String str) {
        this.f26913n.m16446b(new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.10
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                if (CrashlyticsController.this.m16360n()) {
                    return null;
                }
                CrashlyticsController.this.f26920u.m16219a(j, str);
                return null;
            }
        });
    }

    /* renamed from: a */
    public static String m16423a(File file) {
        return file.getName().substring(0, 35);
    }

    /* renamed from: b */
    public static void m16393b(File[] fileArr) {
        if (fileArr != null) {
            for (File file : fileArr) {
                file.delete();
            }
        }
    }

    /* renamed from: a */
    public void m16441a(int i) throws Exception {
        m16440a(i, true);
    }

    /* renamed from: a */
    public final void m16440a(int i, boolean z) throws Exception {
        int i2 = !z ? 1 : 0;
        m16391c(i2 + 8);
        File[] s = m16354s();
        if (s.length <= i2) {
            Logger.m16548a().m16546a("No open sessions to be closed.");
            return;
        }
        String a = m16423a(s[i2]);
        m16371h(a);
        if (z) {
            this.f26902B.m16253a();
        } else if (this.f26923x.mo16531d(a)) {
            m16415a(a);
            if (!this.f26923x.mo16538a(a)) {
                Logger a2 = Logger.m16548a();
                a2.m16546a("Could not finalize native session: " + a);
            }
        }
        m16404a(s, i2, i);
        this.f26902B.m16252a(m16370i());
    }

    /* renamed from: a */
    public final void m16404a(File[] fileArr, int i, int i2) {
        Logger.m16548a().m16546a("Closing open sessions.");
        while (i < fileArr.length) {
            File file = fileArr[i];
            String a = m16423a(file);
            Logger a2 = Logger.m16548a();
            a2.m16546a("Closing session: " + a);
            m16419a(file, a, i2);
            i++;
        }
    }

    /* renamed from: a */
    public final void m16430a(ClsFileOutputStream clsFileOutputStream) {
        if (clsFileOutputStream != null) {
            try {
                clsFileOutputStream.m15815a();
            } catch (IOException e) {
                Logger.m16548a().m16543b("Error closing session file stream in the presence of an exception", e);
            }
        }
    }

    /* renamed from: a */
    public final File[] m16417a(FilenameFilter filenameFilter) {
        return m16421a(m16366k(), filenameFilter);
    }

    /* renamed from: a */
    public final File[] m16421a(File file, FilenameFilter filenameFilter) {
        return m16383d(file.listFiles(filenameFilter));
    }

    /* renamed from: a */
    public final void m16414a(String str, int i) {
        File k = m16366k();
        Utils.m16226a(k, new FileNameContainsFilter(str + "SessionEvent"), i, f26897e);
    }

    /* renamed from: a */
    public final void m16403a(File[] fileArr, Set<String> set) {
        for (File file : fileArr) {
            String name = file.getName();
            Matcher matcher = f26898f.matcher(name);
            if (!matcher.matches()) {
                Logger.m16548a().m16546a("Deleting unknown file: " + name);
                file.delete();
            } else if (!set.contains(matcher.group(1))) {
                Logger.m16548a().m16546a("Trimming session file: " + name);
                file.delete();
            }
        }
    }

    /* renamed from: a */
    public final File[] m16409a(String str, File[] fileArr, int i) {
        if (fileArr.length <= i) {
            return fileArr;
        }
        Logger.m16548a().m16546a(String.format(Locale.US, "Trimming down to %d logged exceptions.", Integer.valueOf(i)));
        m16414a(str, i);
        return m16417a(new FileNameContainsFilter(str + "SessionEvent"));
    }

    /* renamed from: a */
    public final void m16415a(String str) {
        Logger a = Logger.m16548a();
        a.m16546a("Finalizing native report for session " + str);
        NativeSessionFileProvider b = this.f26923x.mo16533b(str);
        File c = b.mo16528c();
        if (c == null || !c.exists()) {
            Logger a2 = Logger.m16548a();
            a2.m16540d("No minidump data found for session " + str);
            return;
        }
        long lastModified = c.lastModified();
        LogFileManager logFileManager = new LogFileManager(this.f26909j, this.f26919t, str);
        File file = new File(m16364l(), str);
        if (!file.mkdirs()) {
            Logger.m16548a().m16546a("Couldn't create native sessions directory");
            return;
        }
        m16400b(lastModified);
        List<NativeSessionFile> a3 = m16437a(b, str, m16376g(), m16366k(), logFileManager.m16214b());
        NativeSessionFileGzipper.m16256a(file, a3);
        this.f26902B.m16246a(m16384d(str), a3);
        logFileManager.m16220a();
    }

    /* renamed from: a */
    public final void m16407a(@NonNull Thread thread, @NonNull Throwable th, long j) {
        ClsFileOutputStream clsFileOutputStream;
        Throwable th2;
        Exception e;
        CodedOutputStream a;
        String h = m16373h();
        if (h == null) {
            Logger.m16548a().m16546a("Tried to write a non-fatal exception while no session was open.");
            return;
        }
        CodedOutputStream codedOutputStream = null;
        try {
            Logger.m16548a().m16546a("Crashlytics is logging non-fatal exception \"" + th + "\" from thread " + thread.getName());
            clsFileOutputStream = new ClsFileOutputStream(m16366k(), h + "SessionEvent" + CommonUtils.m16488a(this.f26908i.getAndIncrement()));
            try {
                try {
                    a = CodedOutputStream.m15802a(clsFileOutputStream);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Exception e3) {
            e = e3;
            clsFileOutputStream = null;
        } catch (Throwable th4) {
            th2 = th4;
            clsFileOutputStream = null;
        }
        try {
            try {
                m16427a(a, thread, th, j, IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, false);
                CommonUtils.m16480a(a, "Failed to flush to non-fatal file.");
            } catch (Exception e4) {
                e = e4;
                codedOutputStream = a;
                Logger.m16548a().m16543b("An error occurred in the non-fatal exception logger", e);
                CommonUtils.m16480a(codedOutputStream, "Failed to flush to non-fatal file.");
                CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close non-fatal file output stream.");
                m16414a(h, 64);
                return;
            } catch (Throwable th5) {
                th2 = th5;
                codedOutputStream = a;
                CommonUtils.m16480a(codedOutputStream, "Failed to flush to non-fatal file.");
                CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close non-fatal file output stream.");
                throw th2;
            }
            m16414a(h, 64);
            return;
        } catch (Exception e5) {
            Logger.m16548a().m16543b("An error occurred when trimming non-fatal files.", e5);
            return;
        }
        CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close non-fatal file output stream.");
    }

    /* renamed from: a */
    public final void m16410a(String str, String str2, CodedOutputStreamWriteAction codedOutputStreamWriteAction) throws Exception {
        Throwable th;
        ClsFileOutputStream clsFileOutputStream;
        CodedOutputStream codedOutputStream = null;
        try {
            clsFileOutputStream = new ClsFileOutputStream(m16366k(), str + str2);
            try {
                codedOutputStream = CodedOutputStream.m15802a(clsFileOutputStream);
                codedOutputStreamWriteAction.mo16343a(codedOutputStream);
                CommonUtils.m16480a(codedOutputStream, "Failed to flush to session " + str2 + " file.");
                CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close session " + str2 + " file.");
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m16480a(codedOutputStream, "Failed to flush to session " + str2 + " file.");
                CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close session " + str2 + " file.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            clsFileOutputStream = null;
        }
    }

    /* renamed from: a */
    public static void m16422a(@NonNull File file, @NonNull CodedOutputStreamWriteAction codedOutputStreamWriteAction) throws Exception {
        Throwable th;
        FileOutputStream fileOutputStream;
        CodedOutputStream codedOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file, true);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            codedOutputStream = CodedOutputStream.m15802a(fileOutputStream);
            codedOutputStreamWriteAction.mo16343a(codedOutputStream);
            CommonUtils.m16480a(codedOutputStream, "Failed to flush to append to " + file.getPath());
            CommonUtils.m16482a((Closeable) fileOutputStream, "Failed to close " + file.getPath());
        } catch (Throwable th3) {
            th = th3;
            CommonUtils.m16480a(codedOutputStream, "Failed to flush to append to " + file.getPath());
            CommonUtils.m16482a((Closeable) fileOutputStream, "Failed to close " + file.getPath());
            throw th;
        }
    }

    /* renamed from: a */
    public final void m16413a(final String str, final long j) throws Exception {
        final String format = String.format(Locale.US, "Crashlytics Android SDK/%s", CrashlyticsCore.m16333c());
        m16410a(str, "BeginSession", new CodedOutputStreamWriteAction() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.17
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsController.CodedOutputStreamWriteAction
            /* renamed from: a */
            public void mo16343a(CodedOutputStream codedOutputStream) throws Exception {
                SessionProtobufHelper.m15751a(codedOutputStream, str, format, j);
            }
        });
        this.f26923x.mo16536a(str, format, j);
    }

    /* renamed from: a */
    public final void m16427a(CodedOutputStream codedOutputStream, Thread thread, Throwable th, long j, String str, boolean z) throws Exception {
        Thread[] threadArr;
        TreeMap treeMap;
        Map<String, String> map;
        TrimmedThrowableData trimmedThrowableData = new TrimmedThrowableData(th, this.f26924y);
        Context g = m16376g();
        BatteryState a = BatteryState.m16500a(g);
        Float a2 = a.m16501a();
        int b = a.m16498b();
        boolean f = CommonUtils.m16460f(g);
        int i = g.getResources().getConfiguration().orientation;
        long b2 = CommonUtils.m16470b() - CommonUtils.m16487a(g);
        long a3 = CommonUtils.m16477a(Environment.getDataDirectory().getPath());
        ActivityManager.RunningAppProcessInfo a4 = CommonUtils.m16476a(g.getPackageName(), g);
        LinkedList linkedList = new LinkedList();
        StackTraceElement[] stackTraceElementArr = trimmedThrowableData.f27476c;
        String str2 = this.f26917r.f26858b;
        String b3 = this.f26915p.m16277b();
        int i2 = 0;
        if (z) {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            Thread[] threadArr2 = new Thread[allStackTraces.size()];
            for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                threadArr2[i2] = entry.getKey();
                linkedList.add(this.f26924y.mo15653a(entry.getValue()));
                i2++;
            }
            threadArr = threadArr2;
        } else {
            threadArr = new Thread[0];
        }
        if (!CommonUtils.m16484a(g, "com.crashlytics.CollectCustomKeys", true)) {
            map = new TreeMap<>();
        } else {
            map = this.f26912m.m16235a();
            if (map != null && map.size() > 1) {
                treeMap = new TreeMap(map);
                SessionProtobufHelper.m15758a(codedOutputStream, j, str, trimmedThrowableData, thread, stackTraceElementArr, threadArr, linkedList, 8, treeMap, this.f26920u.m16214b(), a4, i, b3, str2, a2, b, f, b2, a3);
                this.f26920u.m16220a();
            }
        }
        treeMap = map;
        SessionProtobufHelper.m15758a(codedOutputStream, j, str, trimmedThrowableData, thread, stackTraceElementArr, threadArr, linkedList, 8, treeMap, this.f26920u.m16214b(), a4, i, b3, str2, a2, b, f, b2, a3);
        this.f26920u.m16220a();
    }

    /* renamed from: a */
    public final void m16419a(File file, String str, int i) {
        Logger a = Logger.m16548a();
        a.m16546a("Collecting session parts for ID " + str);
        File[] a2 = m16417a(new FileNameContainsFilter(str + "SessionCrash"));
        boolean z = a2 != null && a2.length > 0;
        Logger.m16548a().m16546a(String.format(Locale.US, "Session %s has fatal exception: %s", str, Boolean.valueOf(z)));
        File[] a3 = m16417a(new FileNameContainsFilter(str + "SessionEvent"));
        boolean z2 = a3 != null && a3.length > 0;
        Logger.m16548a().m16546a(String.format(Locale.US, "Session %s has non-fatal exceptions: %s", str, Boolean.valueOf(z2)));
        if (z || z2) {
            m16418a(file, str, m16409a(str, a3, i), z ? a2[0] : null);
        } else {
            Logger a4 = Logger.m16548a();
            a4.m16546a("No events present for session ID " + str);
        }
        Logger a5 = Logger.m16548a();
        a5.m16546a("Removing session part files for ID " + str);
        m16393b(m16389c(str));
    }

    /* renamed from: a */
    public final void m16418a(File file, String str, File[] fileArr, File file2) {
        Throwable th;
        Exception e;
        ClsFileOutputStream clsFileOutputStream;
        boolean z = file2 != null;
        File j = z ? m16368j() : m16362m();
        if (!j.exists()) {
            j.mkdirs();
        }
        CodedOutputStream codedOutputStream = null;
        try {
            try {
                clsFileOutputStream = new ClsFileOutputStream(j, str);
                try {
                    codedOutputStream = CodedOutputStream.m15802a(clsFileOutputStream);
                    Logger.m16548a().m16546a("Collecting SessionStart data for session ID " + str);
                    m16429a(codedOutputStream, file);
                    codedOutputStream.m15794b(4, m16370i());
                    codedOutputStream.m15792b(5, z);
                    codedOutputStream.m15776g(11, 1);
                    codedOutputStream.m15783d(12, 3);
                    m16428a(codedOutputStream, str);
                    m16426a(codedOutputStream, fileArr, str);
                    if (z) {
                        m16429a(codedOutputStream, file2);
                    }
                    CommonUtils.m16480a(codedOutputStream, "Error flushing session file stream");
                    CommonUtils.m16482a((Closeable) clsFileOutputStream, "Failed to close CLS file");
                } catch (Exception e2) {
                    e = e2;
                    Logger.m16548a().m16543b("Failed to write session file for session ID: " + str, e);
                    CommonUtils.m16480a(codedOutputStream, "Error flushing session file stream");
                    m16430a(clsFileOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m16480a((Flushable) null, "Error flushing session file stream");
                CommonUtils.m16482a((Closeable) null, "Failed to close CLS file");
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            clsFileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            CommonUtils.m16480a((Flushable) null, "Error flushing session file stream");
            CommonUtils.m16482a((Closeable) null, "Failed to close CLS file");
            throw th;
        }
    }

    /* renamed from: a */
    public static void m16426a(CodedOutputStream codedOutputStream, File[] fileArr, String str) {
        Arrays.sort(fileArr, CommonUtils.f26874c);
        for (File file : fileArr) {
            try {
                Logger.m16548a().m16546a(String.format(Locale.US, "Found Non Fatal for session ID %s in %s ", str, file.getName()));
                m16429a(codedOutputStream, file);
            } catch (Exception e) {
                Logger.m16548a().m16543b("Error writting non-fatal to session.", e);
            }
        }
    }

    /* renamed from: a */
    public final void m16428a(CodedOutputStream codedOutputStream, String str) throws IOException {
        String[] strArr;
        for (String str2 : f26900h) {
            File[] a = m16417a(new FileNameContainsFilter(str + str2 + ".cls"));
            if (a.length == 0) {
                Logger.m16548a().m16546a("Can't find " + str2 + " data for session ID " + str);
            } else {
                Logger.m16548a().m16546a("Collecting " + str2 + " data for session ID " + str);
                m16429a(codedOutputStream, a[0]);
            }
        }
    }

    /* renamed from: a */
    public static void m16429a(CodedOutputStream codedOutputStream, File file) throws IOException {
        Throwable th;
        if (!file.exists()) {
            Logger a = Logger.m16548a();
            a.m16544b("Tried to include a file that doesn't exist: " + file.getName());
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                m16416a(fileInputStream2, codedOutputStream, (int) file.length());
                CommonUtils.m16482a((Closeable) fileInputStream2, "Failed to close file input stream.");
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                CommonUtils.m16482a((Closeable) fileInputStream, "Failed to close file input stream.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static void m16416a(InputStream inputStream, CodedOutputStream codedOutputStream, int i) throws IOException {
        int read;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < bArr.length && (read = inputStream.read(bArr, i2, bArr.length - i2)) >= 0) {
            i2 += read;
        }
        codedOutputStream.m15799a(bArr);
    }

    /* renamed from: a */
    public final CreateReportSpiCall m16411a(String str, String str2) {
        String b = CommonUtils.m16468b(m16376g(), "com.crashlytics.ApiEndpoint");
        return new CompositeCreateReportSpiCall(new DefaultCreateReportSpiCall(b, str, this.f26914o, CrashlyticsCore.m16333c()), new NativeCreateReportSpiCall(b, str2, this.f26914o, CrashlyticsCore.m16333c()));
    }

    /* renamed from: a */
    public final void m16424a(@NonNull AppSettingsData appSettingsData, boolean z) throws Exception {
        File[] p;
        Context g = m16376g();
        ReportUploader a = this.f26918s.mo15726a(appSettingsData);
        for (File file : m16357p()) {
            m16396b(appSettingsData.f27445f, file);
            this.f26913n.m16449a(new SendReportRunnable(g, new SessionReport(file, f26899g), a, z));
        }
    }

    /* renamed from: a */
    public final Task<Void> m16439a(final long j) {
        if (!m16379f()) {
            return Tasks.m21877a(new ScheduledThreadPoolExecutor(1), new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.23
                @Override // java.util.concurrent.Callable
                public Void call() throws Exception {
                    Bundle bundle = new Bundle();
                    bundle.putInt("fatal", 1);
                    bundle.putLong("timestamp", j);
                    CrashlyticsController.this.f26901A.mo16508a("_ae", bundle);
                    return null;
                }
            });
        }
        Logger.m16548a().m16546a("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
        return Tasks.m21879a((Object) null);
    }

    @NonNull
    /* renamed from: a */
    public static List<NativeSessionFile> m16437a(NativeSessionFileProvider nativeSessionFileProvider, String str, Context context, File file, byte[] bArr) {
        byte[] bArr2;
        MetaDataStore metaDataStore = new MetaDataStore(file);
        File b = metaDataStore.m16262b(str);
        File a = metaDataStore.m16267a(str);
        try {
            bArr2 = NativeFileUtils.m15885a(nativeSessionFileProvider.mo16529b(), context);
        } catch (Exception unused) {
            bArr2 = null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BytesBackedNativeSessionFile("logs_file", "logs", bArr));
        arrayList.add(new BytesBackedNativeSessionFile("binary_images_file", "binaryImages", bArr2));
        arrayList.add(new FileBackedNativeSessionFile("crash_meta_file", "metadata", nativeSessionFileProvider.mo16527d()));
        arrayList.add(new FileBackedNativeSessionFile("session_meta_file", "session", nativeSessionFileProvider.mo16524g()));
        arrayList.add(new FileBackedNativeSessionFile("app_meta_file", ServiceManagerNative.APP, nativeSessionFileProvider.mo16526e()));
        arrayList.add(new FileBackedNativeSessionFile("device_meta_file", ServiceManagerNative.DEVICE, nativeSessionFileProvider.mo16530a()));
        arrayList.add(new FileBackedNativeSessionFile("os_meta_file", "os", nativeSessionFileProvider.mo16525f()));
        arrayList.add(new FileBackedNativeSessionFile("minidump_file", "minidump", nativeSessionFileProvider.mo16528c()));
        arrayList.add(new FileBackedNativeSessionFile("user_meta_file", "user", b));
        arrayList.add(new FileBackedNativeSessionFile("keys_file", "keys", a));
        return arrayList;
    }
}
