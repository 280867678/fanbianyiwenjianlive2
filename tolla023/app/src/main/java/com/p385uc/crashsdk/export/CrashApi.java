package com.p385uc.crashsdk.export;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.webkit.ValueCallback;
import com.p385uc.crashsdk.C6761a;
import com.p385uc.crashsdk.C6771b;
import com.p385uc.crashsdk.C6773d;
import com.p385uc.crashsdk.C6774e;
import com.p385uc.crashsdk.C6780g;
import com.p385uc.crashsdk.JNIBridge;
import com.p385uc.crashsdk.p386a.C6762a;
import com.p385uc.crashsdk.p386a.C6765d;
import com.p385uc.crashsdk.p386a.C6768g;
import com.p385uc.crashsdk.p386a.C6769h;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.export.CrashApi */
/* loaded from: classes.dex */
public class CrashApi {

    /* renamed from: a */
    private static CrashApi f26738a = null;

    /* renamed from: c */
    private static boolean f26739c = true;

    /* renamed from: d */
    private static boolean f26740d = false;

    /* renamed from: b */
    private boolean f26741b;

    private CrashApi(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        this.f26741b = false;
        Context m4317a = m4317a(context);
        m4312b(m4317a);
        C6771b.f26638g = z2;
        C6771b.f26639h = z3;
        if (C6771b.m4530L()) {
            m4312b(m4317a);
            m4316a(m4317a, customInfo, versionInfo, iCrashClient);
            if (z) {
                m4318a();
            }
            if (!C6771b.f26638g || !C6774e.m4367e("libcrashsdk.so")) {
                return;
            }
            C6771b.f26637f = true;
            m4313b();
        } else if (customInfo == null || versionInfo == null) {
            C6762a.m4665d("crashsdk", "VersionInfo and CustomInfo can not be null!");
            throw null;
        } else {
            C6780g.m4253a(customInfo);
            try {
                m4316a(m4317a, customInfo, versionInfo, iCrashClient);
            } catch (Throwable th) {
                m4314a(th);
            }
            if (z) {
                try {
                    m4318a();
                } catch (Throwable th2) {
                    m4314a(th2);
                }
            }
            try {
                C6771b.m4529M();
                C6769h.m4592a();
                C6765d.m4647a();
                C6768g.m4595j();
            } catch (Throwable th3) {
                C6768g.m4613a(th3);
            }
            try {
                if (!C6771b.m4513a(m4317a)) {
                    C6762a.m4665d("crashsdk", "registerLifecycleCallbacks failed!");
                }
            } catch (Throwable th4) {
                C6768g.m4613a(th4);
            }
            try {
                C6761a.m4674n();
                C6774e.m4456A();
                C6774e.m4455B();
            } catch (Throwable th5) {
                C6768g.m4613a(th5);
            }
            try {
                if (!C6780g.m4226r() || !C6771b.m4536F() || this.f26741b) {
                    return;
                }
                C6774e.m4450G();
                this.f26741b = true;
            } catch (Throwable th6) {
                C6768g.m4607b(th6);
            }
        }
    }

    /* renamed from: a */
    private static Context m4317a(Context context) {
        if (context == null) {
            C6762a.m4665d("crashsdk", "context can not be null!");
            throw null;
        } else if (!f26739c || (context instanceof Application) || ((context = context.getApplicationContext()) != null && (context instanceof Application))) {
            return context;
        } else {
            C6762a.m4665d("crashsdk", "Can not get Application context from given context!");
            throw new IllegalArgumentException("Can not get Application context from given context!");
        }
    }

    /* renamed from: a */
    private static void m4318a() {
        if (C6771b.f26621a) {
            C6762a.m4668b("Has enabled java log!");
            return;
        }
        C6774e.m4331s();
        C6774e.m4339o();
        C6771b.f26621a = true;
    }

    /* renamed from: a */
    private static void m4316a(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient) {
        C6773d.m4465a(iCrashClient);
        C6780g.m4251a(customInfo, versionInfo);
        if (!C6771b.m4530L()) {
            C6774e.m4337p();
            C6774e.m4427a(context);
            C6774e.m4393b(context);
        }
    }

    /* renamed from: a */
    private static void m4314a(Throwable th) {
        new C6774e().m4407a(Thread.currentThread(), th, true);
    }

    /* renamed from: a */
    private static boolean m4315a(String str) {
        if (C6771b.m4530L()) {
            C6762a.m4665d("crashsdk", "Can not call '" + str + "' in isolated process!");
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private static void m4313b() {
        synchronized (C6771b.f26636e) {
            if (C6771b.f26638g && C6771b.f26637f) {
                if (C6771b.f26633b) {
                    C6762a.m4668b("Has enabled native log!");
                    return;
                }
                m4311c();
                C6774e.m4453D();
                C6771b.f26633b = true;
                JNIBridge.cmd(6);
                C6780g.m4240d();
            }
        }
    }

    /* renamed from: b */
    private static void m4312b(Context context) {
        try {
            if (f26740d) {
                return;
            }
            C6768g.m4625a(context);
            C6761a.f26515a = context.getPackageName();
            f26740d = true;
        } catch (Throwable th) {
            m4314a(th);
        }
    }

    /* renamed from: c */
    private static void m4311c() {
        if (C6771b.f26635d) {
            return;
        }
        C6780g.m4244b();
        JNIBridge.cmd(5);
        C6780g.m4242c();
        C6771b.f26635d = true;
    }

    public static synchronized CrashApi createInstance(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        CrashApi crashApi;
        synchronized (CrashApi.class) {
            if (f26738a == null) {
                f26738a = new CrashApi(context, customInfo, versionInfo, iCrashClient, z, z2, z3);
            }
            crashApi = f26738a;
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
        CrashApi crashApi = f26738a;
        if (crashApi != null) {
            return crashApi;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        f26739c = bundle.getBoolean("useApplicationContext", true);
        Context m4317a = m4317a(context);
        m4312b(m4317a);
        CustomInfo customInfo = new CustomInfo(str);
        customInfo.mEnableStatReport = false;
        customInfo.mZipLog = true;
        customInfo.mPrintStackInfos = z;
        bundle.putString("crver", "2.0");
        CustomInfo m4252a = C6780g.m4252a(customInfo, bundle);
        VersionInfo m4254a = C6780g.m4254a(bundle);
        boolean z2 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_JAVA, true);
        boolean z3 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_NATIVE, true);
        boolean z4 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_UNEXP, C6771b.m4536F());
        boolean z5 = bundle.getBoolean(UMCrash.KEY_ENABLE_ANR, true);
        CrashApi createInstance = createInstance(m4317a, m4252a, m4254a, iCrashClient, z2, z3, z4);
        C6771b.m4509a(z5);
        if (z3 || z4) {
            if (C6774e.m4367e("libcrashsdk.so")) {
                createInstance.crashSoLoaded();
            } else {
                C6762a.m4665d("crashsdk", "load libcrashsdk.so failed!");
            }
        }
        int i = bundle.getInt("uploadLogDelaySeconds", 15);
        if (i >= 0 && C6771b.m4536F()) {
            C6774e.m4395b(i);
        }
        createInstance.disableLog(268435456);
        return createInstance;
    }

    public static CrashApi getInstance() {
        return f26738a;
    }

    public int addCachedInfo(String str, String str2) {
        if (str == null || str2 == null) {
            throw null;
        }
        return C6761a.m4688b(str, str2);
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
            return C6761a.m4696a(str2, str, dumpFileInfo.mIsEncrypted, dumpFileInfo.mWriteCategory, i, dumpFileInfo.mDeleteAfterDump);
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
        C6761a.m4697a(str, str2);
    }

    public boolean addStatInfo(String str, String str2) {
        if (m4315a("addStatInfo")) {
            return false;
        }
        if (C6768g.m4617a(str)) {
            throw null;
        }
        if (str.length() > 24) {
            throw new IllegalArgumentException("key is too long!");
        }
        if (str2 != null && str2.length() > 512) {
            str2 = str2.substring(0, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        }
        return C6769h.m4581a(str, str2);
    }

    public void crashSoLoaded() {
        if (m4315a("crashSoLoaded")) {
            return;
        }
        C6771b.f26637f = true;
        m4313b();
        synchronized (C6771b.f26636e) {
            if (C6771b.f26639h && C6771b.f26637f && !C6771b.f26634c) {
                if (!C6771b.f26635d) {
                    m4311c();
                    C6780g.m4240d();
                }
                C6774e.m4325x();
                C6771b.f26634c = true;
            }
        }
        C6761a.m4674n();
        C6774e.m4343m();
    }

    public int createCachedInfo(String str, int i, int i2) {
        Objects.requireNonNull(str);
        if (i > 0) {
            if ((1048849 & i2) != 0) {
                return C6761a.m4699a(str, i, i2);
            }
            return 0;
        }
        throw new IllegalArgumentException("capacity must > 0!");
    }

    public void disableLog(int i) {
        synchronized (C6771b.f26636e) {
            C6771b.m4501b(i);
            if (LogType.isForJava(i) && C6771b.f26621a) {
                C6774e.m4329t();
                C6771b.f26621a = false;
            }
            if (LogType.isForNative(i)) {
                if (C6771b.f26633b) {
                    JNIBridge.cmd(9);
                    C6771b.f26633b = false;
                } else {
                    C6771b.f26638g = false;
                }
            }
            if (LogType.isForANR(i)) {
                C6771b.m4509a(false);
            }
            if (LogType.isForUnexp(i)) {
                if (!C6771b.f26634c) {
                    C6771b.f26639h = false;
                } else if (C6774e.m4323z()) {
                    C6771b.f26634c = false;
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
        return C6774e.m4408a(stringBuffer, str3, j2, arrayList2, arrayList3, arrayList4, str2);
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
        if (m4315a("generateTraces")) {
            return false;
        }
        if (C6771b.f26635d) {
            return JNIBridge.nativeCmd(12, j, str, null) == 1;
        }
        C6762a.m4665d("crashsdk", "Crash so is not loaded!");
        return false;
    }

    public String getCrashLogUploadUrl() {
        if (m4315a("getCrashLogUploadUrl")) {
            return null;
        }
        return C6774e.m4347k();
    }

    public ParcelFileDescriptor getHostFd() {
        return C6774e.m4452E();
    }

    public ParcelFileDescriptor getIsolatedHostFd() {
        return C6774e.m4452E();
    }

    public int getLastExitType() {
        if (m4315a("getLastExitType")) {
            return 1;
        }
        return C6771b.m4533I();
    }

    public int getLastExitTypeEx() {
        if (m4315a("getLastExitTypeEx")) {
            return 1;
        }
        return C6771b.m4532J();
    }

    public Throwable getUncaughtException() {
        return C6774e.m4327v();
    }

    public int getUnexpReason() {
        if (m4315a("getUnexpReason")) {
            return 100;
        }
        return C6774e.m4326w();
    }

    public void onExit() {
        C6771b.m4472w();
    }

    public boolean registerCallback(int i, ValueCallback<Bundle> valueCallback) {
        Objects.requireNonNull(valueCallback);
        if (i != 1) {
            if (i == 2) {
                return C6773d.m4458c(valueCallback);
            }
            if (i == 3) {
                return C6773d.m4457d(valueCallback);
            }
            if (i == 4) {
                return C6773d.m4459b(valueCallback);
            }
            throw new IllegalArgumentException("Unknown event type: " + i);
        }
        return C6773d.m4466a(valueCallback);
    }

    public int registerInfoCallback(String str, int i) {
        Objects.requireNonNull(str);
        if ((1048849 & i) == 0) {
            return 0;
        }
        return C6761a.m4698a(str, i, null, 0L, 0);
    }

    public int registerInfoCallback(String str, int i, Callable<String> callable) {
        if (str == null || callable == null) {
            throw null;
        }
        if ((1048849 & i) != 0) {
            return C6761a.m4698a(str, i, callable, 0L, 0);
        }
        return 0;
    }

    public int registerThread(int i, String str) {
        return C6761a.m4705a(i, str);
    }

    public int reportCrashStats(boolean z) {
        if (m4315a("reportCrashStats")) {
            return 0;
        }
        if (C6780g.m4269M()) {
            C6762a.m4671a("CrashApi::reportCrashStats. currentProcessOnly: " + z);
        }
        C6774e.m4371d(z);
        return C6774e.m4366e(z);
    }

    public int resetCrashStats(boolean z) {
        if (m4315a("resetCrashStats")) {
            return 0;
        }
        if (C6780g.m4269M()) {
            C6762a.m4671a("CrashApi::resetCrashStats. currentProcessOnly: " + z);
        }
        return C6774e.m4361f(z);
    }

    public void setForeground(boolean z) {
        C6771b.m4498b(z);
    }

    public boolean setHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C6774e.m4426a(parcelFileDescriptor);
    }

    public boolean setIsolatedHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C6774e.m4426a(parcelFileDescriptor);
    }

    public void setNewInstall() {
        if (m4315a("setNewInstall")) {
            return;
        }
        C6771b.m4473v();
    }

    public int updateCustomInfo(Bundle bundle) {
        Objects.requireNonNull(bundle);
        return updateCustomInfo(C6780g.m4252a((CustomInfo) null, bundle));
    }

    public int updateCustomInfo(CustomInfo customInfo) {
        Objects.requireNonNull(customInfo);
        return C6780g.m4243b(customInfo);
    }

    public boolean updateUnexpInfo() {
        if (m4315a("updateUnexpInfo")) {
            return false;
        }
        return C6761a.m4692a(true);
    }

    public void updateVersionInfo(Bundle bundle) {
        Objects.requireNonNull(bundle);
        updateVersionInfo(C6780g.m4254a(bundle));
    }

    public void updateVersionInfo(VersionInfo versionInfo) {
        Objects.requireNonNull(versionInfo);
        C6780g.m4250a(versionInfo);
    }

    public void uploadCrashLogs() {
        if (m4315a("uploadCrashLogs")) {
            return;
        }
        C6774e.m4400a(false, true);
    }
}
