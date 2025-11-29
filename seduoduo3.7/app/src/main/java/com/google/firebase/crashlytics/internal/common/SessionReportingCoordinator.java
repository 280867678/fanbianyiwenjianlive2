package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.log.LogFileManager;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.ImmutableList;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes2.dex */
public class SessionReportingCoordinator implements CrashlyticsLifecycleEvents {

    /* renamed from: a */
    public final CrashlyticsReportDataCapture f27044a;

    /* renamed from: b */
    public final CrashlyticsReportPersistence f27045b;

    /* renamed from: c */
    public final DataTransportCrashlyticsReportSender f27046c;

    /* renamed from: d */
    public final LogFileManager f27047d;

    /* renamed from: e */
    public final UserMetadata f27048e;
    @Nullable

    /* renamed from: f */
    public String f27049f;

    public SessionReportingCoordinator(CrashlyticsReportDataCapture crashlyticsReportDataCapture, CrashlyticsReportPersistence crashlyticsReportPersistence, DataTransportCrashlyticsReportSender dataTransportCrashlyticsReportSender, LogFileManager logFileManager, UserMetadata userMetadata) {
        this.f27044a = crashlyticsReportDataCapture;
        this.f27045b = crashlyticsReportPersistence;
        this.f27046c = dataTransportCrashlyticsReportSender;
        this.f27047d = logFileManager;
        this.f27048e = userMetadata;
    }

    /* renamed from: a */
    public static SessionReportingCoordinator m16251a(Context context, IdManager idManager, FileStore fileStore, AppData appData, LogFileManager logFileManager, UserMetadata userMetadata, StackTraceTrimmingStrategy stackTraceTrimmingStrategy, SettingsDataProvider settingsDataProvider) {
        return new SessionReportingCoordinator(new CrashlyticsReportDataCapture(context, idManager, appData, stackTraceTrimmingStrategy), new CrashlyticsReportPersistence(new File(fileStore.mo15822b()), settingsDataProvider), DataTransportCrashlyticsReportSender.m15712a(context), logFileManager, userMetadata);
    }

    /* renamed from: b */
    public void m16240b(@NonNull Throwable th, @NonNull Thread thread, long j) {
        m16244a(th, thread, IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, j, false);
    }

    /* renamed from: c */
    public void m16239c() {
        this.f27045b.m15847b();
    }

    /* renamed from: b */
    public void m16241b() {
        String str = this.f27049f;
        if (str == null) {
            Logger.m16548a().m16546a("Could not persist user ID; no current session");
            return;
        }
        String b = this.f27048e.m16233b();
        if (b == null) {
            Logger.m16548a().m16546a("Could not persist user ID; no user ID available");
        } else {
            this.f27045b.m15850a(b, str);
        }
    }

    /* renamed from: a */
    public void m16247a(@NonNull String str, long j) {
        this.f27049f = str;
        this.f27045b.m15865a(this.f27044a.m16314a(str, j));
    }

    /* renamed from: a */
    public void m16253a() {
        this.f27049f = null;
    }

    /* renamed from: a */
    public void m16245a(@NonNull Throwable th, @NonNull Thread thread, long j) {
        m16244a(th, thread, "crash", j, true);
    }

    /* renamed from: a */
    public void m16246a(@NonNull String str, @NonNull List<NativeSessionFile> list) {
        ArrayList arrayList = new ArrayList();
        for (NativeSessionFile nativeSessionFile : list) {
            CrashlyticsReport.FilesPayload.File a = nativeSessionFile.mo16259a();
            if (a != null) {
                arrayList.add(a);
            }
        }
        this.f27045b.m15853a(str, CrashlyticsReport.FilesPayload.m16125a().mo16121a(ImmutableList.m15934a(arrayList)).mo16122a());
    }

    /* renamed from: a */
    public void m16252a(long j) {
        this.f27045b.m15854a(this.f27049f, j);
    }

    /* renamed from: a */
    public Task<Void> m16242a(@NonNull Executor executor, @NonNull DataTransportState dataTransportState) {
        if (dataTransportState == DataTransportState.NONE) {
            Logger.m16548a().m16546a("Send via DataTransport disabled. Removing DataTransport reports.");
            this.f27045b.m15847b();
            return Tasks.m21879a((Object) null);
        }
        List<CrashlyticsReportWithSessionId> d = this.f27045b.m15836d();
        ArrayList arrayList = new ArrayList();
        for (CrashlyticsReportWithSessionId crashlyticsReportWithSessionId : d) {
            if (crashlyticsReportWithSessionId.mo16301a().m16142k() != CrashlyticsReport.Type.NATIVE || dataTransportState == DataTransportState.ALL) {
                arrayList.add(this.f27046c.m15710a(crashlyticsReportWithSessionId).mo21848a(executor, SessionReportingCoordinator$$Lambda$1.m16238a(this)));
            } else {
                Logger.m16548a().m16546a("Send native reports via DataTransport disabled. Removing DataTransport reports.");
                this.f27045b.m15843b(crashlyticsReportWithSessionId.mo16299b());
            }
        }
        return Tasks.m21878a((Collection<? extends Task<?>>) arrayList);
    }

    /* renamed from: a */
    public final void m16244a(@NonNull Throwable th, @NonNull Thread thread, @NonNull String str, long j, boolean z) {
        String str2 = this.f27049f;
        if (str2 == null) {
            Logger.m16548a().m16546a("Cannot persist event, no currently open session");
            return;
        }
        boolean equals = str.equals("crash");
        CrashlyticsReport.Session.Event a = this.f27044a.m16311a(th, thread, str, j, 4, 8, z);
        CrashlyticsReport.Session.Event.Builder g = a.mo16046g();
        String c = this.f27047d.m16212c();
        if (c != null) {
            g.mo15968a(CrashlyticsReport.Session.Event.Log.m15952a().mo15949a(c).mo15950a());
        } else {
            Logger.m16548a().m16546a("No log data to include with this event.");
        }
        List<CrashlyticsReport.CustomAttribute> a2 = m16243a(this.f27048e.m16235a());
        if (!a2.isEmpty()) {
            g.mo15970a(a.mo16051b().mo16040f().mo16036a(ImmutableList.m15934a(a2)).mo16039a());
        }
        this.f27045b.m15866a(g.mo15972a(), str2, equals);
    }

    /* renamed from: a */
    public final boolean m16250a(@NonNull Task<CrashlyticsReportWithSessionId> task) {
        if (task.mo21837e()) {
            CrashlyticsReportWithSessionId b = task.mo21843b();
            Logger a = Logger.m16548a();
            a.m16546a("Crashlytics report successfully enqueued to DataTransport: " + b.mo16299b());
            this.f27045b.m15843b(b.mo16299b());
            return true;
        }
        Logger.m16548a().m16545a("Crashlytics report could not be enqueued to DataTransport", task.mo21853a());
        return false;
    }

    @NonNull
    /* renamed from: a */
    public static List<CrashlyticsReport.CustomAttribute> m16243a(@NonNull Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(CrashlyticsReport.CustomAttribute.m16131a().mo16127a(entry.getKey()).mo16126b(entry.getValue()).mo16128a());
        }
        Collections.sort(arrayList, SessionReportingCoordinator$$Lambda$2.m16237a());
        return arrayList;
    }
}
