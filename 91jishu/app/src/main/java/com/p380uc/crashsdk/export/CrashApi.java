package com.p380uc.crashsdk.export;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.webkit.ValueCallback;
import com.p380uc.crashsdk.C6419a;
import com.p380uc.crashsdk.C6429b;
import com.p380uc.crashsdk.C6431d;
import com.p380uc.crashsdk.C6432e;
import com.p380uc.crashsdk.C6438g;
import com.p380uc.crashsdk.JNIBridge;
import com.p380uc.crashsdk.p381a.C6420a;
import com.p380uc.crashsdk.p381a.C6423d;
import com.p380uc.crashsdk.p381a.C6426g;
import com.p380uc.crashsdk.p381a.C6427h;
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
    private static CrashApi f25980a = null;

    /* renamed from: c */
    private static boolean f25981c = true;

    /* renamed from: d */
    private static boolean f25982d = false;

    /* renamed from: b */
    private boolean f25983b;

    private CrashApi(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        this.f25983b = false;
        Context m4188a = m4188a(context);
        m4183b(m4188a);
        C6429b.f25880g = z2;
        C6429b.f25881h = z3;
        if (C6429b.m4401L()) {
            m4183b(m4188a);
            m4187a(m4188a, customInfo, versionInfo, iCrashClient);
            if (z) {
                m4189a();
            }
            if (!C6429b.f25880g || !C6432e.m4238e("libcrashsdk.so")) {
                return;
            }
            C6429b.f25879f = true;
            m4184b();
        } else if (customInfo == null || versionInfo == null) {
            C6420a.m4536d("crashsdk", "VersionInfo and CustomInfo can not be null!");
            throw null;
        } else {
            C6438g.m4124a(customInfo);
            try {
                m4187a(m4188a, customInfo, versionInfo, iCrashClient);
            } catch (Throwable th) {
                m4185a(th);
            }
            if (z) {
                try {
                    m4189a();
                } catch (Throwable th2) {
                    m4185a(th2);
                }
            }
            try {
                C6429b.m4400M();
                C6427h.m4463a();
                C6423d.m4518a();
                C6426g.m4466j();
            } catch (Throwable th3) {
                C6426g.m4484a(th3);
            }
            try {
                if (!C6429b.m4384a(m4188a)) {
                    C6420a.m4536d("crashsdk", "registerLifecycleCallbacks failed!");
                }
            } catch (Throwable th4) {
                C6426g.m4484a(th4);
            }
            try {
                C6419a.m4545n();
                C6432e.m4327A();
                C6432e.m4326B();
            } catch (Throwable th5) {
                C6426g.m4484a(th5);
            }
            try {
                if (!C6438g.m4097r() || !C6429b.m4407F() || this.f25983b) {
                    return;
                }
                C6432e.m4321G();
                this.f25983b = true;
            } catch (Throwable th6) {
                C6426g.m4478b(th6);
            }
        }
    }

    /* renamed from: a */
    private static Context m4188a(Context context) {
        if (context == null) {
            C6420a.m4536d("crashsdk", "context can not be null!");
            throw null;
        } else if (!f25981c || (context instanceof Application) || ((context = context.getApplicationContext()) != null && (context instanceof Application))) {
            return context;
        } else {
            C6420a.m4536d("crashsdk", "Can not get Application context from given context!");
            throw new IllegalArgumentException("Can not get Application context from given context!");
        }
    }

    /* renamed from: a */
    private static void m4189a() {
        if (C6429b.f25863a) {
            C6420a.m4539b("Has enabled java log!");
            return;
        }
        C6432e.m4202s();
        C6432e.m4210o();
        C6429b.f25863a = true;
    }

    /* renamed from: a */
    private static void m4187a(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient) {
        C6431d.m4336a(iCrashClient);
        C6438g.m4122a(customInfo, versionInfo);
        if (!C6429b.m4401L()) {
            C6432e.m4208p();
            C6432e.m4298a(context);
            C6432e.m4264b(context);
        }
    }

    /* renamed from: a */
    private static void m4185a(Throwable th) {
        new C6432e().m4278a(Thread.currentThread(), th, true);
    }

    /* renamed from: a */
    private static boolean m4186a(String str) {
        if (C6429b.m4401L()) {
            C6420a.m4536d("crashsdk", "Can not call '" + str + "' in isolated process!");
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private static void m4184b() {
        synchronized (C6429b.f25878e) {
            if (C6429b.f25880g && C6429b.f25879f) {
                if (C6429b.f25875b) {
                    C6420a.m4539b("Has enabled native log!");
                    return;
                }
                m4182c();
                C6432e.m4324D();
                C6429b.f25875b = true;
                JNIBridge.cmd(6);
                C6438g.m4111d();
            }
        }
    }

    /* renamed from: b */
    private static void m4183b(Context context) {
        try {
            if (f25982d) {
                return;
            }
            C6426g.m4496a(context);
            C6419a.f25757a = context.getPackageName();
            f25982d = true;
        } catch (Throwable th) {
            m4185a(th);
        }
    }

    /* renamed from: c */
    private static void m4182c() {
        if (C6429b.f25877d) {
            return;
        }
        C6438g.m4115b();
        JNIBridge.cmd(5);
        C6438g.m4113c();
        C6429b.f25877d = true;
    }

    public static synchronized CrashApi createInstance(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        CrashApi crashApi;
        synchronized (CrashApi.class) {
            if (f25980a == null) {
                f25980a = new CrashApi(context, customInfo, versionInfo, iCrashClient, z, z2, z3);
            }
            crashApi = f25980a;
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
        CrashApi crashApi = f25980a;
        if (crashApi != null) {
            return crashApi;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        f25981c = bundle.getBoolean("useApplicationContext", true);
        Context m4188a = m4188a(context);
        m4183b(m4188a);
        CustomInfo customInfo = new CustomInfo(str);
        customInfo.mEnableStatReport = false;
        customInfo.mZipLog = true;
        customInfo.mPrintStackInfos = z;
        bundle.putString("crver", "2.0");
        CustomInfo m4123a = C6438g.m4123a(customInfo, bundle);
        VersionInfo m4125a = C6438g.m4125a(bundle);
        boolean z2 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_JAVA, true);
        boolean z3 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_NATIVE, true);
        boolean z4 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_UNEXP, C6429b.m4407F());
        boolean z5 = bundle.getBoolean(UMCrash.KEY_ENABLE_ANR, true);
        CrashApi createInstance = createInstance(m4188a, m4123a, m4125a, iCrashClient, z2, z3, z4);
        C6429b.m4380a(z5);
        if (z3 || z4) {
            if (C6432e.m4238e("libcrashsdk.so")) {
                createInstance.crashSoLoaded();
            } else {
                C6420a.m4536d("crashsdk", "load libcrashsdk.so failed!");
            }
        }
        int i = bundle.getInt("uploadLogDelaySeconds", 15);
        if (i >= 0 && C6429b.m4407F()) {
            C6432e.m4266b(i);
        }
        createInstance.disableLog(268435456);
        return createInstance;
    }

    public static CrashApi getInstance() {
        return f25980a;
    }

    public int addCachedInfo(String str, String str2) {
        if (str == null || str2 == null) {
            throw null;
        }
        return C6419a.m4559b(str, str2);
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
            return C6419a.m4567a(str2, str, dumpFileInfo.mIsEncrypted, dumpFileInfo.mWriteCategory, i, dumpFileInfo.mDeleteAfterDump);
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
        C6419a.m4568a(str, str2);
    }

    public boolean addStatInfo(String str, String str2) {
        if (m4186a("addStatInfo")) {
            return false;
        }
        if (C6426g.m4488a(str)) {
            throw null;
        }
        if (str.length() > 24) {
            throw new IllegalArgumentException("key is too long!");
        }
        if (str2 != null && str2.length() > 512) {
            str2 = str2.substring(0, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
        }
        return C6427h.m4452a(str, str2);
    }

    public void crashSoLoaded() {
        if (m4186a("crashSoLoaded")) {
            return;
        }
        C6429b.f25879f = true;
        m4184b();
        synchronized (C6429b.f25878e) {
            if (C6429b.f25881h && C6429b.f25879f && !C6429b.f25876c) {
                if (!C6429b.f25877d) {
                    m4182c();
                    C6438g.m4111d();
                }
                C6432e.m4196x();
                C6429b.f25876c = true;
            }
        }
        C6419a.m4545n();
        C6432e.m4214m();
    }

    public int createCachedInfo(String str, int i, int i2) {
        Objects.requireNonNull(str);
        if (i > 0) {
            if ((1048849 & i2) != 0) {
                return C6419a.m4570a(str, i, i2);
            }
            return 0;
        }
        throw new IllegalArgumentException("capacity must > 0!");
    }

    public void disableLog(int i) {
        synchronized (C6429b.f25878e) {
            C6429b.m4372b(i);
            if (LogType.isForJava(i) && C6429b.f25863a) {
                C6432e.m4200t();
                C6429b.f25863a = false;
            }
            if (LogType.isForNative(i)) {
                if (C6429b.f25875b) {
                    JNIBridge.cmd(9);
                    C6429b.f25875b = false;
                } else {
                    C6429b.f25880g = false;
                }
            }
            if (LogType.isForANR(i)) {
                C6429b.m4380a(false);
            }
            if (LogType.isForUnexp(i)) {
                if (!C6429b.f25876c) {
                    C6429b.f25881h = false;
                } else if (C6432e.m4194z()) {
                    C6429b.f25876c = false;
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
        return C6432e.m4279a(stringBuffer, str3, j2, arrayList2, arrayList3, arrayList4, str2);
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
        if (m4186a("generateTraces")) {
            return false;
        }
        if (C6429b.f25877d) {
            return JNIBridge.nativeCmd(12, j, str, null) == 1;
        }
        C6420a.m4536d("crashsdk", "Crash so is not loaded!");
        return false;
    }

    public String getCrashLogUploadUrl() {
        if (m4186a("getCrashLogUploadUrl")) {
            return null;
        }
        return C6432e.m4218k();
    }

    public ParcelFileDescriptor getHostFd() {
        return C6432e.m4323E();
    }

    public ParcelFileDescriptor getIsolatedHostFd() {
        return C6432e.m4323E();
    }

    public int getLastExitType() {
        if (m4186a("getLastExitType")) {
            return 1;
        }
        return C6429b.m4404I();
    }

    public int getLastExitTypeEx() {
        if (m4186a("getLastExitTypeEx")) {
            return 1;
        }
        return C6429b.m4403J();
    }

    public Throwable getUncaughtException() {
        return C6432e.m4198v();
    }

    public int getUnexpReason() {
        if (m4186a("getUnexpReason")) {
            return 100;
        }
        return C6432e.m4197w();
    }

    public void onExit() {
        C6429b.m4343w();
    }

    public boolean registerCallback(int i, ValueCallback<Bundle> valueCallback) {
        Objects.requireNonNull(valueCallback);
        if (i != 1) {
            if (i == 2) {
                return C6431d.m4329c(valueCallback);
            }
            if (i == 3) {
                return C6431d.m4328d(valueCallback);
            }
            if (i == 4) {
                return C6431d.m4330b(valueCallback);
            }
            throw new IllegalArgumentException("Unknown event type: " + i);
        }
        return C6431d.m4337a(valueCallback);
    }

    public int registerInfoCallback(String str, int i) {
        Objects.requireNonNull(str);
        if ((1048849 & i) == 0) {
            return 0;
        }
        return C6419a.m4569a(str, i, null, 0L, 0);
    }

    public int registerInfoCallback(String str, int i, Callable<String> callable) {
        if (str == null || callable == null) {
            throw null;
        }
        if ((1048849 & i) != 0) {
            return C6419a.m4569a(str, i, callable, 0L, 0);
        }
        return 0;
    }

    public int registerThread(int i, String str) {
        return C6419a.m4576a(i, str);
    }

    public int reportCrashStats(boolean z) {
        if (m4186a("reportCrashStats")) {
            return 0;
        }
        if (C6438g.m4140M()) {
            C6420a.m4542a("CrashApi::reportCrashStats. currentProcessOnly: " + z);
        }
        C6432e.m4242d(z);
        return C6432e.m4237e(z);
    }

    public int resetCrashStats(boolean z) {
        if (m4186a("resetCrashStats")) {
            return 0;
        }
        if (C6438g.m4140M()) {
            C6420a.m4542a("CrashApi::resetCrashStats. currentProcessOnly: " + z);
        }
        return C6432e.m4232f(z);
    }

    public void setForeground(boolean z) {
        C6429b.m4369b(z);
    }

    public boolean setHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C6432e.m4297a(parcelFileDescriptor);
    }

    public boolean setIsolatedHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C6432e.m4297a(parcelFileDescriptor);
    }

    public void setNewInstall() {
        if (m4186a("setNewInstall")) {
            return;
        }
        C6429b.m4344v();
    }

    public int updateCustomInfo(Bundle bundle) {
        Objects.requireNonNull(bundle);
        return updateCustomInfo(C6438g.m4123a((CustomInfo) null, bundle));
    }

    public int updateCustomInfo(CustomInfo customInfo) {
        Objects.requireNonNull(customInfo);
        return C6438g.m4114b(customInfo);
    }

    public boolean updateUnexpInfo() {
        if (m4186a("updateUnexpInfo")) {
            return false;
        }
        return C6419a.m4563a(true);
    }

    public void updateVersionInfo(Bundle bundle) {
        Objects.requireNonNull(bundle);
        updateVersionInfo(C6438g.m4125a(bundle));
    }

    public void updateVersionInfo(VersionInfo versionInfo) {
        Objects.requireNonNull(versionInfo);
        C6438g.m4121a(versionInfo);
    }

    public void uploadCrashLogs() {
        if (m4186a("uploadCrashLogs")) {
            return;
        }
        C6432e.m4271a(false, true);
    }
}
