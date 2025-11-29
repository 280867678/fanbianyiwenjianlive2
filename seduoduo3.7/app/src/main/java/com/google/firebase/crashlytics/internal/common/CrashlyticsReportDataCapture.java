package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.ImmutableList;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes2.dex */
public class CrashlyticsReportDataCapture {

    /* renamed from: a */
    public static final String f26995a = String.format(Locale.US, "Crashlytics Android SDK/%s", "17.2.1");

    /* renamed from: b */
    public static final Map<String, Integer> f26996b = new HashMap();

    /* renamed from: c */
    public final Context f26997c;

    /* renamed from: d */
    public final IdManager f26998d;

    /* renamed from: e */
    public final AppData f26999e;

    /* renamed from: f */
    public final StackTraceTrimmingStrategy f27000f;

    static {
        f26996b.put("armeabi", 5);
        f26996b.put("armeabi-v7a", 6);
        f26996b.put("arm64-v8a", 9);
        f26996b.put("x86", 0);
        f26996b.put("x86_64", 1);
    }

    public CrashlyticsReportDataCapture(Context context, IdManager idManager, AppData appData, StackTraceTrimmingStrategy stackTraceTrimmingStrategy) {
        this.f26997c = context;
        this.f26998d = idManager;
        this.f26999e = appData;
        this.f27000f = stackTraceTrimmingStrategy;
    }

    /* renamed from: a */
    public CrashlyticsReport m16314a(String str, long j) {
        return m16322a().mo16137a(m16308b(str, j)).mo16140a();
    }

    /* renamed from: b */
    public final CrashlyticsReport.Session m16308b(String str, long j) {
        return CrashlyticsReport.Session.m16113a().mo16083a(j).mo16073b(str).mo16076a(f26995a).mo16082a(m16305e()).mo16080a(m16303g()).mo16081a(m16304f()).mo16084a(3).mo16085a();
    }

    /* renamed from: c */
    public final CrashlyticsReport.Session.Event.Application.Execution.BinaryImage m16307c() {
        return CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.m16029a().mo16022a(0L).mo16019b(0L).mo16021a(this.f26999e.f26860d).mo16018b(this.f26999e.f26858b).mo16023a();
    }

    /* renamed from: d */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> m16306d() {
        return ImmutableList.m15933a(m16307c());
    }

    /* renamed from: e */
    public final CrashlyticsReport.Session.Application m16305e() {
        return CrashlyticsReport.Session.Application.m16097a().mo16089b(this.f26998d.m16277b()).mo16087d(this.f26999e.f26861e).mo16090a(this.f26999e.f26862f).mo16088c(this.f26998d.mo16271a()).mo16091a();
    }

    /* renamed from: f */
    public final CrashlyticsReport.Session.Device m16304f() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int b = m16309b();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long b2 = CommonUtils.m16470b();
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        boolean i = CommonUtils.m16457i(this.f26997c);
        int c = CommonUtils.m16464c(this.f26997c);
        String str = Build.MANUFACTURER;
        return CrashlyticsReport.Session.Device.m16072a().mo16061a(b).mo16055b(Build.MODEL).mo16057b(availableProcessors).mo16056b(b2).mo16060a(blockCount).mo16058a(i).mo16054c(c).mo16059a(str).mo16053c(Build.PRODUCT).mo16062a();
    }

    /* renamed from: g */
    public final CrashlyticsReport.Session.OperatingSystem m16303g() {
        return CrashlyticsReport.Session.OperatingSystem.m15948a().mo15942a(3).mo15939b(Build.VERSION.RELEASE).mo15941a(Build.VERSION.CODENAME).mo15940a(CommonUtils.m16456j(this.f26997c)).mo15943a();
    }

    /* renamed from: h */
    public final CrashlyticsReport.Session.Event.Application.Execution.Signal m16302h() {
        return CrashlyticsReport.Session.Event.Application.Execution.Signal.m16000a().mo15993b("0").mo15994a("0").mo15995a(0L).mo15996a();
    }

    /* renamed from: a */
    public CrashlyticsReport.Session.Event m16311a(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.f26997c.getResources().getConfiguration().orientation;
        return CrashlyticsReport.Session.Event.m16052a().mo15967a(str).mo15971a(j).mo15970a(m16320a(i3, new TrimmedThrowableData(th, this.f27000f), thread, i, i2, z)).mo15969a(m16321a(i3)).mo15972a();
    }

    /* renamed from: b */
    public static int m16309b() {
        Integer num;
        String str = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str) && (num = f26996b.get(str.toLowerCase(Locale.US))) != null) {
            return num.intValue();
        }
        return 7;
    }

    /* renamed from: a */
    public final CrashlyticsReport.Builder m16322a() {
        return CrashlyticsReport.m16151b().mo16132e("17.2.1").mo16134c(this.f26999e.f26857a).mo16133d(this.f26998d.mo16271a()).mo16136a(this.f26999e.f26861e).mo16135b(this.f26999e.f26862f).mo16139a(4);
    }

    /* renamed from: a */
    public final CrashlyticsReport.Session.Event.Application m16320a(int i, TrimmedThrowableData trimmedThrowableData, Thread thread, int i2, int i3, boolean z) {
        Boolean bool;
        ActivityManager.RunningAppProcessInfo a = CommonUtils.m16476a(this.f26999e.f26860d, this.f26997c);
        if (a != null) {
            bool = Boolean.valueOf(a.importance != 100);
        } else {
            bool = null;
        }
        return CrashlyticsReport.Session.Event.Application.m16045a().mo16035a(bool).mo16038a(i).mo16037a(m16317a(trimmedThrowableData, thread, i2, i3, z)).mo16039a();
    }

    /* renamed from: a */
    public final CrashlyticsReport.Session.Event.Device m16321a(int i) {
        BatteryState a = BatteryState.m16500a(this.f26997c);
        Float a2 = a.m16501a();
        Double valueOf = a2 != null ? Double.valueOf(a2.doubleValue()) : null;
        int b = a.m16498b();
        boolean f = CommonUtils.m16460f(this.f26997c);
        return CrashlyticsReport.Session.Event.Device.m15966a().mo15956a(valueOf).mo15958a(b).mo15955a(f).mo15954b(i).mo15953b(CommonUtils.m16470b() - CommonUtils.m16487a(this.f26997c)).mo15957a(CommonUtils.m16477a(Environment.getDataDirectory().getPath())).mo15959a();
    }

    /* renamed from: a */
    public final CrashlyticsReport.Session.Event.Application.Execution m16317a(TrimmedThrowableData trimmedThrowableData, Thread thread, int i, int i2, boolean z) {
        return CrashlyticsReport.Session.Event.Application.Execution.m16034a().mo16013b(m16316a(trimmedThrowableData, thread, i, z)).mo16016a(m16319a(trimmedThrowableData, i, i2)).mo16015a(m16302h()).mo16014a(m16306d()).mo16017a();
    }

    /* renamed from: a */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> m16316a(TrimmedThrowableData trimmedThrowableData, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m16312a(thread, trimmedThrowableData.f27476c, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(m16313a(key, this.f27000f.mo15653a(entry.getValue())));
                }
            }
        }
        return ImmutableList.m15934a(arrayList);
    }

    /* renamed from: a */
    public final CrashlyticsReport.Session.Event.Application.Execution.Thread m16313a(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return m16312a(thread, stackTraceElementArr, 0);
    }

    /* renamed from: a */
    public final CrashlyticsReport.Session.Event.Application.Execution.Thread m16312a(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        return CrashlyticsReport.Session.Event.Application.Execution.Thread.m15992a().mo15985a(thread.getName()).mo15987a(i).mo15986a(ImmutableList.m15934a(m16310a(stackTraceElementArr, i))).mo15988a();
    }

    /* renamed from: a */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> m16310a(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(m16315a(stackTraceElement, CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.m15984a().mo15977a(i)));
        }
        return ImmutableList.m15934a(arrayList);
    }

    /* renamed from: a */
    public final CrashlyticsReport.Session.Event.Application.Execution.Exception m16319a(TrimmedThrowableData trimmedThrowableData, int i, int i2) {
        return m16318a(trimmedThrowableData, i, i2, 0);
    }

    /* renamed from: a */
    public final CrashlyticsReport.Session.Event.Application.Execution.Exception m16318a(TrimmedThrowableData trimmedThrowableData, int i, int i2, int i3) {
        String str = trimmedThrowableData.f27475b;
        String str2 = trimmedThrowableData.f27474a;
        StackTraceElement[] stackTraceElementArr = trimmedThrowableData.f27476c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        TrimmedThrowableData trimmedThrowableData2 = trimmedThrowableData.f27477d;
        if (i3 >= i2) {
            TrimmedThrowableData trimmedThrowableData3 = trimmedThrowableData2;
            int i5 = 0;
            while (trimmedThrowableData3 != null) {
                trimmedThrowableData3 = trimmedThrowableData3.f27477d;
                i5++;
            }
            i4 = i5;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder a = CrashlyticsReport.Session.Event.Application.Execution.Exception.m16012a().mo16001b(str).mo16002a(str2).mo16003a(ImmutableList.m15934a(m16310a(stackTraceElementArr, i))).mo16005a(i4);
        if (trimmedThrowableData2 != null && i4 == 0) {
            a.mo16004a(m16318a(trimmedThrowableData2, i, i2, i3 + 1));
        }
        return a.mo16006a();
    }

    /* renamed from: a */
    public final CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame m16315a(StackTraceElement stackTraceElement, CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder builder) {
        long j = 0;
        long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            j = stackTraceElement.getLineNumber();
        }
        return builder.mo15974b(max).mo15973b(str).mo15975a(fileName).mo15976a(j).mo15978a();
    }
}
