package com.p381uc.crashsdk.export;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.webkit.ValueCallback;
import com.p381uc.crashsdk.C6392a;
import com.p381uc.crashsdk.C6402b;
import com.p381uc.crashsdk.C6404d;
import com.p381uc.crashsdk.C6405e;
import com.p381uc.crashsdk.C6411g;
import com.p381uc.crashsdk.JNIBridge;
import com.p381uc.crashsdk.p382a.C6393a;
import com.p381uc.crashsdk.p382a.C6396d;
import com.p381uc.crashsdk.p382a.C6399g;
import com.p381uc.crashsdk.p382a.C6400h;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.export.CrashApi */
/* loaded from: classes.dex */
public class CrashApi {

    /* renamed from: a */
    private static CrashApi f23823a = null;

    /* renamed from: c */
    private static boolean f23824c = true;

    /* renamed from: d */
    private static boolean f23825d = false;

    /* renamed from: b */
    private boolean f23826b;

    private CrashApi(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        this.f23826b = false;
        Context m27915a = m27915a(context);
        m27921b(m27915a);
        C6402b.f23723g = z2;
        C6402b.f23724h = z3;
        if (C6402b.m27703L()) {
            m27921b(m27915a);
            m27917a(m27915a, customInfo, versionInfo, iCrashClient);
            if (z) {
                m27916a();
            }
            if (!C6402b.f23723g || !C6405e.m27866e("libcrashsdk.so")) {
                return;
            }
            C6402b.f23722f = true;
            m27920b();
        } else if (customInfo == null || versionInfo == null) {
            C6393a.m27568d("crashsdk", "VersionInfo and CustomInfo can not be null!");
            throw null;
        } else {
            C6411g.m27982a(customInfo);
            try {
                m27917a(m27915a, customInfo, versionInfo, iCrashClient);
            } catch (Throwable th) {
                m27918a(th);
            }
            if (z) {
                try {
                    m27916a();
                } catch (Throwable th2) {
                    m27918a(th2);
                }
            }
            try {
                C6402b.m27704M();
                C6400h.m27644a();
                C6396d.m27587a();
                C6399g.m27638j();
            } catch (Throwable th3) {
                C6399g.m27616a(th3);
            }
            try {
                if (!C6402b.m27724a(m27915a)) {
                    C6393a.m27568d("crashsdk", "registerLifecycleCallbacks failed!");
                }
            } catch (Throwable th4) {
                C6399g.m27616a(th4);
            }
            try {
                C6392a.m27559n();
                C6405e.m27777A();
                C6405e.m27778B();
            } catch (Throwable th5) {
                C6399g.m27616a(th5);
            }
            try {
                if (!C6411g.m28007r() || !C6402b.m27697F() || this.f23826b) {
                    return;
                }
                C6405e.m27783G();
                this.f23826b = true;
            } catch (Throwable th6) {
                C6399g.m27625b(th6);
            }
        }
    }

    /* renamed from: a */
    private static Context m27915a(Context context) {
        if (context == null) {
            C6393a.m27568d("crashsdk", "context can not be null!");
            throw null;
        } else if (!f23824c || (context instanceof Application) || ((context = context.getApplicationContext()) != null && (context instanceof Application))) {
            return context;
        } else {
            C6393a.m27568d("crashsdk", "Can not get Application context from given context!");
            throw new IllegalArgumentException("Can not get Application context from given context!");
        }
    }

    /* renamed from: a */
    private static void m27916a() {
        if (C6402b.f23706a) {
            C6393a.m27565b("Has enabled java log!");
            return;
        }
        C6405e.m27902s();
        C6405e.m27893o();
        C6402b.f23706a = true;
    }

    /* renamed from: a */
    private static void m27917a(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient) {
        C6404d.m27769a(iCrashClient);
        C6411g.m27983a(customInfo, versionInfo);
        if (!C6402b.m27703L()) {
            C6405e.m27895p();
            C6405e.m27814a(context);
            C6405e.m27840b(context);
        }
    }

    /* renamed from: a */
    private static void m27918a(Throwable th) {
        new C6405e().mo23379a(Thread.currentThread(), th, true);
    }

    /* renamed from: a */
    private static boolean m27919a(String str) {
        if (C6402b.m27703L()) {
            C6393a.m27568d("crashsdk", "Can not call '" + str + "' in isolated process!");
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private static void m27920b() {
        synchronized (C6402b.f23721e) {
            if (C6402b.f23723g && C6402b.f23722f) {
                if (C6402b.f23718b) {
                    C6393a.m27565b("Has enabled native log!");
                    return;
                }
                m27922c();
                C6405e.m27780D();
                C6402b.f23718b = true;
                JNIBridge.cmd(6);
                C6411g.m27993d();
            }
        }
    }

    /* renamed from: b */
    private static void m27921b(Context context) {
        try {
            if (f23825d) {
                return;
            }
            C6399g.m27613a(context);
            C6392a.f23600a = context.getPackageName();
            f23825d = true;
        } catch (Throwable th) {
            m27918a(th);
        }
    }

    /* renamed from: c */
    private static void m27922c() {
        if (C6402b.f23720d) {
            return;
        }
        C6411g.m27990b();
        JNIBridge.cmd(5);
        C6411g.m27991c();
        C6402b.f23720d = true;
    }

    public static synchronized CrashApi createInstance(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        CrashApi crashApi;
        synchronized (CrashApi.class) {
            if (f23823a == null) {
                f23823a = new CrashApi(context, customInfo, versionInfo, iCrashClient, z, z2, z3);
            }
            crashApi = f23823a;
        }
        return crashApi;
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z) {
        return createInstanceEx(context, str, z, null);
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z, Bundle bundle) {
        return createInstanceEx(context, str, z, bundle, null);
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z, Bundle bundle, ICrashClient iCrashClient) {
        CrashApi crashApi = f23823a;
        if (crashApi != null) {
            return crashApi;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        f23824c = bundle.getBoolean("useApplicationContext", true);
        Context m27915a = m27915a(context);
        m27921b(m27915a);
        CustomInfo customInfo = new CustomInfo(str);
        customInfo.mEnableStatReport = false;
        customInfo.mZipLog = true;
        customInfo.mPrintStackInfos = z;
        bundle.putString("crver", "2.0");
        CustomInfo m27978a = C6411g.m27978a(customInfo, bundle);
        VersionInfo m27979a = C6411g.m27979a(bundle);
        boolean z2 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_JAVA, true);
        boolean z3 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_NATIVE, true);
        boolean z4 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_UNEXP, C6402b.m27697F());
        boolean z5 = bundle.getBoolean(UMCrash.KEY_ENABLE_ANR, true);
        CrashApi createInstance = createInstance(m27915a, m27978a, m27979a, iCrashClient, z2, z3, z4);
        C6402b.m27722a(z5);
        if (z3 || z4) {
            if (C6405e.m27866e("libcrashsdk.so")) {
                createInstance.crashSoLoaded();
            } else {
                C6393a.m27568d("crashsdk", "load libcrashsdk.so failed!");
            }
        }
        int i = bundle.getInt("uploadLogDelaySeconds", 15);
        if (i >= 0 && C6402b.m27697F()) {
            C6405e.m27839b(i);
        }
        createInstance.disableLog(268435456);
        return createInstance;
    }

    public static CrashApi getInstance() {
        return f23823a;
    }

    public int addCachedInfo(String str, String str2) {
        if (str == null || str2 == null) {
            throw null;
        }
        return C6392a.m27542b(str, str2);
    }

    public int addDumpFile(DumpFileInfo dumpFileInfo) {
        String str;
        Objects.requireNonNull(dumpFileInfo);
        String str2 = dumpFileInfo.mCategory;
        if (str2 == null || (str = dumpFileInfo.mFileTobeDump) == null) {
            throw null;
        }
        int i = dumpFileInfo.mLogType;
        if ((1048849 & i) != 0) {
            return C6392a.m27529a(str2, str, dumpFileInfo.mIsEncrypted, dumpFileInfo.mWriteCategory, i, dumpFileInfo.mDeleteAfterDump);
        }
        return 0;
    }

    public int addDumpFile(String str, String str2, int i, Bundle bundle) {
        DumpFileInfo dumpFileInfo = new DumpFileInfo(str, str2, i);
        if (bundle != null) {
            dumpFileInfo.mIsEncrypted = bundle.getBoolean("mIsEncrypted", dumpFileInfo.mIsEncrypted);
            dumpFileInfo.mWriteCategory = bundle.getBoolean("mWriteCategory", dumpFileInfo.mWriteCategory);
            dumpFileInfo.mDeleteAfterDump = bundle.getBoolean("mDeleteAfterDump", dumpFileInfo.mDeleteAfterDump);
        }
        return addDumpFile(dumpFileInfo);
    }

    public void addHeaderInfo(String str, String str2) {
        Objects.requireNonNull(str);
        C6392a.m27538a(str, str2);
    }

    public boolean addStatInfo(String str, String str2) {
        if (m27919a("addStatInfo")) {
            return false;
        }
        if (C6399g.m27621a(str)) {
            throw null;
        }
        if (str.length() > 24) {
            throw new IllegalArgumentException("key is too long!");
        }
        if (str2 != null && str2.length() > 512) {
            str2 = str2.substring(0, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        }
        return C6400h.m27656a(str, str2);
    }

    public void crashSoLoaded() {
        if (m27919a("crashSoLoaded")) {
            return;
        }
        C6402b.f23722f = true;
        m27920b();
        synchronized (C6402b.f23721e) {
            if (C6402b.f23724h && C6402b.f23722f && !C6402b.f23719c) {
                if (!C6402b.f23720d) {
                    m27922c();
                    C6411g.m27993d();
                }
                C6405e.m27907x();
                C6402b.f23719c = true;
            }
        }
        C6392a.m27559n();
        C6405e.m27890m();
    }

    public int createCachedInfo(String str, int i, int i2) {
        Objects.requireNonNull(str);
        if (i > 0) {
            if ((1048849 & i2) != 0) {
                return C6392a.m27527a(str, i, i2);
            }
            return 0;
        }
        throw new IllegalArgumentException("capacity must > 0!");
    }

    public void disableLog(int i) {
        synchronized (C6402b.f23721e) {
            C6402b.m27733b(i);
            if (LogType.isForJava(i) && C6402b.f23706a) {
                C6405e.m27903t();
                C6402b.f23706a = false;
            }
            if (LogType.isForNative(i)) {
                if (C6402b.f23718b) {
                    JNIBridge.cmd(9);
                    C6402b.f23718b = false;
                } else {
                    C6402b.f23723g = false;
                }
            }
            if (LogType.isForANR(i)) {
                C6402b.m27722a(false);
            }
            if (LogType.isForUnexp(i)) {
                if (!C6402b.f23719c) {
                    C6402b.f23724h = false;
                } else if (C6405e.m27909z()) {
                    C6402b.f23719c = false;
                }
            }
        }
    }

    public boolean generateCustomLog(CustomLogInfo customLogInfo) {
        String str;
        StringBuilder sb;
        Objects.requireNonNull(customLogInfo);
        if (customLogInfo.mData == null || (str = customLogInfo.mLogType) == null) {
            throw new NullPointerException("mData or mLogType is null!");
        }
        if (str.contains("_") || customLogInfo.mLogType.contains(" ")) {
            throw new IllegalArgumentException("mLogType can not contain char '_' and ' '");
        }
        ArrayList<Integer> arrayList = customLogInfo.mDumpTids;
        String str2 = null;
        if (arrayList == null || arrayList.size() <= 0) {
            sb = null;
        } else {
            sb = new StringBuilder();
            Iterator<Integer> it = customLogInfo.mDumpTids.iterator();
            while (it.hasNext()) {
                sb.append(it.next().intValue());
                sb.append(" ");
            }
        }
        long j = 0;
        if (customLogInfo.mAddHeader) {
            j = 1;
        }
        if (customLogInfo.mAddFooter) {
            j |= 2;
        }
        if (customLogInfo.mAddLogcat) {
            j |= 4;
        }
        if (customLogInfo.mAddThreadsDump) {
            j |= 8;
        }
        if (customLogInfo.mAddBuildId) {
            j |= 16;
        }
        if (customLogInfo.mUploadNow) {
            j |= 32;
        }
        long j2 = j;
        StringBuffer stringBuffer = customLogInfo.mData;
        String str3 = customLogInfo.mLogType;
        ArrayList<String> arrayList2 = customLogInfo.mDumpFiles;
        ArrayList<String> arrayList3 = customLogInfo.mCallbacks;
        ArrayList<String> arrayList4 = customLogInfo.mCachedInfos;
        if (sb != null) {
            str2 = sb.toString();
        }
        return C6405e.m27832a(stringBuffer, str3, j2, arrayList2, arrayList3, arrayList4, str2);
    }

    public boolean generateCustomLog(StringBuffer stringBuffer, String str, Bundle bundle) {
        CustomLogInfo customLogInfo = new CustomLogInfo(stringBuffer, str);
        if (bundle != null) {
            customLogInfo.mAddHeader = bundle.getBoolean("mAddHeader", customLogInfo.mAddHeader);
            customLogInfo.mAddFooter = bundle.getBoolean("mAddFooter", customLogInfo.mAddFooter);
            customLogInfo.mAddLogcat = bundle.getBoolean("mAddLogcat", customLogInfo.mAddLogcat);
            customLogInfo.mUploadNow = bundle.getBoolean("mUploadNow", customLogInfo.mUploadNow);
            customLogInfo.mAddThreadsDump = bundle.getBoolean("mAddThreadsDump", customLogInfo.mAddThreadsDump);
            customLogInfo.mAddBuildId = bundle.getBoolean("mAddBuildId", customLogInfo.mAddBuildId);
            customLogInfo.mDumpFiles = bundle.getStringArrayList("mDumpFiles");
            customLogInfo.mCallbacks = bundle.getStringArrayList("mCallbacks");
            customLogInfo.mCachedInfos = bundle.getStringArrayList("mCachedInfos");
            customLogInfo.mDumpTids = bundle.getIntegerArrayList("mDumpTids");
        }
        return generateCustomLog(customLogInfo);
    }

    public boolean generateTraces(String str, long j) {
        if (m27919a("generateTraces")) {
            return false;
        }
        if (C6402b.f23720d) {
            return JNIBridge.nativeCmd(12, j, str, null) == 1;
        }
        C6393a.m27568d("crashsdk", "Crash so is not loaded!");
        return false;
    }

    public String getCrashLogUploadUrl() {
        if (m27919a("getCrashLogUploadUrl")) {
            return null;
        }
        return C6405e.m27885k();
    }

    public ParcelFileDescriptor getHostFd() {
        return C6405e.m27781E();
    }

    public ParcelFileDescriptor getIsolatedHostFd() {
        return C6405e.m27781E();
    }

    public int getLastExitType() {
        if (m27919a("getLastExitType")) {
            return 1;
        }
        return C6402b.m27700I();
    }

    public int getLastExitTypeEx() {
        if (m27919a("getLastExitTypeEx")) {
            return 1;
        }
        return C6402b.m27701J();
    }

    public Throwable getUncaughtException() {
        return C6405e.m27905v();
    }

    public int getUnexpReason() {
        if (m27919a("getUnexpReason")) {
            return 100;
        }
        return C6405e.m27906w();
    }

    public void onExit() {
        C6402b.m27761w();
    }

    public boolean registerCallback(int i, ValueCallback<Bundle> valueCallback) {
        Objects.requireNonNull(valueCallback);
        if (i != 1) {
            if (i == 2) {
                return C6404d.m27775c(valueCallback);
            }
            if (i == 3) {
                return C6404d.m27776d(valueCallback);
            }
            if (i == 4) {
                return C6404d.m27774b(valueCallback);
            }
            throw new IllegalArgumentException("Unknown event type: " + i);
        }
        return C6404d.m27773a(valueCallback);
    }

    public int registerInfoCallback(String str, int i) {
        Objects.requireNonNull(str);
        if ((1048849 & i) == 0) {
            return 0;
        }
        return C6392a.m27528a(str, i, null, 0L, 0);
    }

    public int registerInfoCallback(String str, int i, Callable<String> callable) {
        if (str == null || callable == null) {
            throw null;
        }
        if ((1048849 & i) != 0) {
            return C6392a.m27528a(str, i, callable, 0L, 0);
        }
        return 0;
    }

    public int registerThread(int i, String str) {
        return C6392a.m27526a(i, str);
    }

    public int reportCrashStats(boolean z) {
        if (m27919a("reportCrashStats")) {
            return 0;
        }
        if (C6411g.m27964M()) {
            C6393a.m27562a("CrashApi::reportCrashStats. currentProcessOnly: " + z);
        }
        C6405e.m27859d(z);
        return C6405e.m27863e(z);
    }

    public int resetCrashStats(boolean z) {
        if (m27919a("resetCrashStats")) {
            return 0;
        }
        if (C6411g.m27964M()) {
            C6393a.m27562a("CrashApi::resetCrashStats. currentProcessOnly: " + z);
        }
        return C6405e.m27868f(z);
    }

    public void setForeground(boolean z) {
        C6402b.m27735b(z);
    }

    public boolean setHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C6405e.m27827a(parcelFileDescriptor);
    }

    public boolean setIsolatedHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C6405e.m27827a(parcelFileDescriptor);
    }

    public void setNewInstall() {
        if (m27919a("setNewInstall")) {
            return;
        }
        C6402b.m27760v();
    }

    public int updateCustomInfo(Bundle bundle) {
        Objects.requireNonNull(bundle);
        return updateCustomInfo(C6411g.m27978a((CustomInfo) null, bundle));
    }

    public int updateCustomInfo(CustomInfo customInfo) {
        Objects.requireNonNull(customInfo);
        return C6411g.m27989b(customInfo);
    }

    public boolean updateUnexpInfo() {
        if (m27919a("updateUnexpInfo")) {
            return false;
        }
        return C6392a.m27541a(true);
    }

    public void updateVersionInfo(Bundle bundle) {
        Objects.requireNonNull(bundle);
        updateVersionInfo(C6411g.m27979a(bundle));
    }

    public void updateVersionInfo(VersionInfo versionInfo) {
        Objects.requireNonNull(versionInfo);
        C6411g.m27984a(versionInfo);
    }

    public void uploadCrashLogs() {
        if (m27919a("uploadCrashLogs")) {
            return;
        }
        C6405e.m27833a(false, true);
    }
}
