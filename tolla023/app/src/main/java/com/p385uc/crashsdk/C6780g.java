package com.p385uc.crashsdk;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import com.p385uc.crashsdk.export.CustomInfo;
import com.p385uc.crashsdk.export.VersionInfo;
import com.p385uc.crashsdk.p386a.C6762a;
import com.p385uc.crashsdk.p386a.C6765d;
import com.p385uc.crashsdk.p386a.C6768g;
import com.p385uc.crashsdk.p386a.C6769h;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.taobao.sophix.PatchStatus;
import java.io.File;
import java.lang.reflect.Field;
import java.util.zip.ZipFile;

/* renamed from: com.uc.crashsdk.g */
/* loaded from: classes.dex */
public class C6780g {

    /* renamed from: a */
    public static RuntimeException f26750a = null;

    /* renamed from: b */
    public static RuntimeException f26751b = null;

    /* renamed from: c */
    static final /* synthetic */ boolean f26752c = true;

    /* renamed from: d */
    private static CustomInfo f26753d;

    /* renamed from: e */
    private static VersionInfo f26754e;

    /* renamed from: g */
    private static String f26756g;

    /* renamed from: h */
    private static String f26757h;

    /* renamed from: i */
    private static String f26758i;

    /* renamed from: j */
    private static String f26759j;

    /* renamed from: f */
    private static final Object f26755f = new Object();

    /* renamed from: k */
    private static final Object f26760k = new Object();

    /* renamed from: A */
    public static long m4281A() {
        return f26753d.mMaxUploadBytesPerDay;
    }

    /* renamed from: B */
    public static int m4280B() {
        return f26753d.f26743xa1c10095;
    }

    /* renamed from: C */
    public static int m4279C() {
        return f26753d.mMaxUploadCustomLogCountPerDay;
    }

    /* renamed from: D */
    public static int m4278D() {
        return f26753d.f26742xe20cdc83;
    }

    /* renamed from: E */
    public static int m4277E() {
        return f26753d.mInfoUpdateInterval;
    }

    /* renamed from: F */
    public static int m4276F() {
        return f26753d.mInfoSaveFrequency;
    }

    /* renamed from: G */
    public static int m4275G() {
        return f26753d.mReservedJavaFileHandleCount;
    }

    /* renamed from: H */
    public static int m4274H() {
        return f26753d.mFdDumpMinLimit;
    }

    /* renamed from: I */
    public static int m4273I() {
        return f26753d.mThreadsDumpMinLimit;
    }

    /* renamed from: J */
    public static boolean m4272J() {
        return f26753d.mAutoDetectLifeCycle;
    }

    /* renamed from: K */
    public static boolean m4271K() {
        return f26753d.mMonitorBattery;
    }

    /* renamed from: L */
    public static int m4270L() {
        return f26753d.mAnrTraceStrategy;
    }

    /* renamed from: M */
    public static boolean m4269M() {
        CustomInfo customInfo = f26753d;
        return customInfo == null || customInfo.mDebug;
    }

    /* renamed from: N */
    public static boolean m4268N() {
        CustomInfo customInfo = f26753d;
        return customInfo == null || customInfo.mPrintStackInfos;
    }

    /* renamed from: O */
    public static boolean m4267O() {
        return f26753d.mEnableStatReport;
    }

    /* renamed from: P */
    public static boolean m4266P() {
        return f26753d.mIsInternational;
    }

    /* renamed from: Q */
    public static boolean m4265Q() {
        return f26753d.mAddPvForNewDay;
    }

    /* renamed from: R */
    public static String m4264R() {
        return C6768g.m4617a(f26754e.mVersion) ? C6761a.m4707a() : m4249a(f26754e.mVersion);
    }

    /* renamed from: S */
    public static String m4263S() {
        return C6768g.m4617a(f26754e.mSubVersion) ? "release" : f26754e.mSubVersion;
    }

    /* renamed from: T */
    public static String m4262T() {
        return C6768g.m4617a(f26754e.mBuildId) ? m4246ab() : m4249a(f26754e.mBuildId);
    }

    /* renamed from: U */
    public static String m4261U() {
        if (f26757h == null) {
            f26757h = C6768g.m4610b() + File.separatorChar + f26753d.mTagFilesFolderName + File.separatorChar;
        }
        return f26757h;
    }

    /* renamed from: V */
    public static String m4260V() {
        if (f26758i == null) {
            f26758i = C6768g.m4610b() + File.separatorChar + f26753d.mCrashLogsFolderName + File.separatorChar;
        }
        return f26758i;
    }

    /* renamed from: W */
    public static String m4259W() {
        String path;
        String str;
        if (f26759j == null) {
            if (!C6768g.m4617a(f26753d.mLogsBackupPathName)) {
                str = f26753d.mLogsBackupPathName.trim();
                String str2 = File.separator;
                if (!str.endsWith(str2)) {
                    str = str + str2;
                }
            } else {
                if (!C6771b.m4530L()) {
                    try {
                        path = Environment.getExternalStorageDirectory().getPath();
                    } catch (Throwable th) {
                        C6768g.m4613a(th);
                    }
                    str = path + File.separatorChar + f26753d.mCrashLogsFolderName + File.separatorChar;
                }
                path = "/sdcard";
                str = path + File.separatorChar + f26753d.mCrashLogsFolderName + File.separatorChar;
            }
            f26759j = str;
        }
        return f26759j;
    }

    /* renamed from: X */
    public static boolean m4258X() {
        return f26753d.mEnableCrpStat;
    }

    /* renamed from: Y */
    public static boolean m4257Y() {
        return f26753d.mEnableStatToWPKDirect;
    }

    /* renamed from: Z */
    public static String m4256Z() {
        return f26753d.mUserId;
    }

    /* renamed from: a */
    public static CustomInfo m4252a(CustomInfo customInfo, Bundle bundle) {
        if (customInfo == null) {
            CustomInfo customInfo2 = f26753d;
            customInfo = customInfo2 == null ? new CustomInfo() : new CustomInfo(customInfo2);
        }
        Field[] fields = customInfo.getClass().getFields();
        for (String str : bundle.keySet()) {
            for (Field field : fields) {
                if (field.getName().equals(str)) {
                    Object obj = bundle.get(str);
                    try {
                        field.set(customInfo, obj);
                    } catch (Exception e) {
                        C6768g.m4613a(e);
                        StringBuilder sb = new StringBuilder("Field ");
                        sb.append(str);
                        sb.append(" must be a ");
                        sb.append(field.getType().getName());
                        sb.append(", but give a ");
                        sb.append(obj != null ? obj.getClass().getName() : "(null)");
                        throw new IllegalArgumentException(sb.toString());
                    }
                }
            }
        }
        return customInfo;
    }

    /* renamed from: a */
    public static VersionInfo m4254a(Bundle bundle) {
        VersionInfo versionInfo = f26754e;
        VersionInfo versionInfo2 = versionInfo == null ? new VersionInfo() : new VersionInfo(versionInfo);
        String string = bundle.getString("mVersion");
        if (!C6768g.m4617a(string)) {
            versionInfo2.mVersion = string;
        }
        String string2 = bundle.getString("mSubVersion");
        if (!C6768g.m4617a(string2)) {
            versionInfo2.mSubVersion = string2;
        }
        String string3 = bundle.getString("mBuildId");
        if (!C6768g.m4617a(string3)) {
            versionInfo2.mBuildId = string3;
        }
        String string4 = bundle.getString("crver");
        if (!C6768g.m4617a(string4)) {
            C6761a.f26516b = string4;
            m4245ac();
        }
        return versionInfo2;
    }

    /* renamed from: a */
    private static String m4249a(String str) {
        return (str == null || !str.contains("_")) ? str : str.replaceAll("_", "-");
    }

    /* renamed from: a */
    public static void m4255a() {
        C6771b.m4470y();
        C6771b.m4471x();
        if (f26753d.mBackupLogs) {
            File file = new File(m4259W());
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        }
    }

    /* renamed from: a */
    public static void m4253a(CustomInfo customInfo) {
        boolean z = f26752c;
        if (z || customInfo.mTagFilesFolderName != null) {
            if (!z && customInfo.mCrashLogsFolderName == null) {
                throw new AssertionError();
            }
            if (customInfo.mTagFilesFolderName.equals(customInfo.mCrashLogsFolderName)) {
                throw new IllegalArgumentException("mTagFilesFolderName and mCrashLogsFolderName can not be set to the same!");
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static void m4251a(CustomInfo customInfo, VersionInfo versionInfo) {
        CustomInfo customInfo2 = new CustomInfo(customInfo);
        f26753d = customInfo2;
        m4241c(customInfo2);
        if (!f26753d.mZipLog) {
            f26750a = new RuntimeException("initialize set mZipLog to false, info.mZipLog: " + customInfo.mZipLog);
        }
        if (f26753d.mEncryptLog) {
            f26751b = new RuntimeException("initialize set mEncryptLog to true, info.mEncryptLog: " + customInfo.mEncryptLog);
        }
        f26754e = new VersionInfo(versionInfo);
        if (!C6771b.m4530L()) {
            try {
                m4255a();
            } catch (Throwable th) {
                C6768g.m4613a(th);
            }
        }
    }

    /* renamed from: a */
    public static void m4250a(VersionInfo versionInfo) {
        synchronized (f26755f) {
            f26754e = new VersionInfo(versionInfo);
            C6774e.m4382c();
            if (C6771b.f26635d) {
                JNIBridge.set(109, m4264R());
                JNIBridge.set(110, m4263S());
                JNIBridge.set(111, m4262T());
                JNIBridge.set(112, "210916105822");
                JNIBridge.cmd(2);
            }
        }
    }

    /* renamed from: a */
    private static boolean m4248a(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str != null && str2 != null) {
            return str.equals(str2);
        }
        return false;
    }

    /* renamed from: aa */
    public static String m4247aa() {
        return f26753d.mChannel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        if (r1 == null) goto L14;
     */
    /* renamed from: ab */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m4246ab() {
        ZipFile zipFile;
        Throwable th;
        String str = f26756g;
        if (str != null) {
            return str;
        }
        try {
            zipFile = new ZipFile(C6768g.m4606c());
            try {
                f26756g = Long.toHexString(zipFile.getEntry("classes.dex").getCrc());
                C6762a.m4670a("crashsdk", "version unique build id: " + f26756g);
            } catch (Throwable th2) {
                th = th2;
                try {
                    f26756g = "";
                    C6768g.m4613a(th);
                } catch (Throwable th3) {
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            zipFile = null;
            th = th4;
        }
        try {
            zipFile.close();
        } catch (Throwable unused2) {
            return f26756g;
        }
    }

    /* renamed from: ac */
    private static void m4245ac() {
        if (C6771b.f26635d) {
            JNIBridge.nativeSet(24, 1L, C6761a.f26516b, null);
        }
    }

    /* renamed from: b */
    public static int m4243b(CustomInfo customInfo) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        synchronized (f26760k) {
            i = 0;
            if (customInfo != null) {
                m4241c(customInfo);
                if (f26753d == null) {
                    f26753d = new CustomInfo();
                }
                CustomInfo customInfo2 = f26753d;
                boolean z3 = true;
                if (!m4248a(customInfo.mAppId, customInfo2.mAppId)) {
                    String str = customInfo.mAppId;
                    customInfo2.mAppId = str;
                    if (C6771b.f26635d) {
                        JNIBridge.set(102, str);
                    }
                    i2 = 1;
                    z = true;
                } else {
                    i2 = 0;
                    z = false;
                }
                if (!m4248a(customInfo.mJavaCrashLogFileName, customInfo2.mJavaCrashLogFileName)) {
                    customInfo2.mJavaCrashLogFileName = customInfo.mJavaCrashLogFileName;
                    i2++;
                }
                if (!m4248a(customInfo.mNativeCrashLogFileName, customInfo2.mNativeCrashLogFileName)) {
                    String str2 = customInfo.mNativeCrashLogFileName;
                    customInfo2.mNativeCrashLogFileName = str2;
                    if (C6771b.f26635d) {
                        JNIBridge.set(100, str2);
                    }
                    i2++;
                    z = true;
                }
                if (!m4248a(customInfo.mUnexpCrashLogFileName, customInfo2.mUnexpCrashLogFileName)) {
                    String str3 = customInfo.mUnexpCrashLogFileName;
                    customInfo2.mUnexpCrashLogFileName = str3;
                    if (C6771b.f26635d) {
                        JNIBridge.set(101, str3);
                    }
                    i2++;
                    z = true;
                }
                if (z) {
                    C6774e.m4382c();
                    if (C6771b.f26635d) {
                        JNIBridge.cmd(2);
                    }
                }
                boolean z4 = customInfo2.mPrintStackInfos;
                boolean z5 = customInfo.mPrintStackInfos;
                if (z4 != z5) {
                    customInfo2.mPrintStackInfos = z5;
                    if (C6771b.f26635d) {
                        JNIBridge.set(11, z5);
                    }
                    i2++;
                }
                boolean z6 = customInfo2.mDebug;
                boolean z7 = customInfo.mDebug;
                if (z6 != z7) {
                    customInfo2.mDebug = z7;
                    if (C6771b.f26635d) {
                        JNIBridge.set(18, z7);
                    }
                    i2++;
                }
                boolean z8 = customInfo2.mBackupLogs;
                boolean z9 = customInfo.mBackupLogs;
                if (z8 != z9) {
                    customInfo2.mBackupLogs = z9;
                    if (C6771b.f26635d) {
                        JNIBridge.set(12, z9);
                    }
                    i2++;
                }
                boolean z10 = customInfo2.mOmitNativeCrash;
                boolean z11 = customInfo.mOmitNativeCrash;
                if (z10 != z11) {
                    customInfo2.mOmitNativeCrash = z11;
                    if (C6771b.f26635d) {
                        JNIBridge.set(21, z11);
                    }
                    i2++;
                }
                int i3 = customInfo2.mCrashRestartInterval;
                int i4 = customInfo.mCrashRestartInterval;
                if (i3 != i4) {
                    customInfo2.mCrashRestartInterval = i4;
                    if (C6771b.f26635d) {
                        JNIBridge.set(13, i4);
                    }
                    if (customInfo2.mCrashRestartInterval >= 0) {
                        C6771b.m4529M();
                    }
                    i2++;
                }
                int i5 = customInfo2.mMaxBuiltinLogFilesCount;
                int i6 = customInfo.mMaxBuiltinLogFilesCount;
                if (i5 != i6) {
                    customInfo2.mMaxBuiltinLogFilesCount = i6;
                    if (C6771b.f26635d) {
                        JNIBridge.set(14, i6);
                    }
                    i2++;
                }
                int i7 = customInfo2.mMaxNativeLogcatLineCount;
                int i8 = customInfo.mMaxNativeLogcatLineCount;
                if (i7 != i8) {
                    customInfo2.mMaxNativeLogcatLineCount = i8;
                    if (C6771b.f26635d) {
                        JNIBridge.set(15, i8);
                    }
                    i2++;
                }
                int i9 = customInfo2.mMaxJavaLogcatLineCount;
                int i10 = customInfo.mMaxJavaLogcatLineCount;
                if (i9 != i10) {
                    customInfo2.mMaxJavaLogcatLineCount = i10;
                    i2++;
                }
                int i11 = customInfo2.mMaxUnexpLogcatLineCount;
                int i12 = customInfo.mMaxUnexpLogcatLineCount;
                if (i11 != i12) {
                    customInfo2.mMaxUnexpLogcatLineCount = i12;
                    if (C6771b.f26635d) {
                        JNIBridge.set(16, i12);
                    }
                    i2++;
                }
                int i13 = customInfo2.mMaxAnrLogcatLineCount;
                int i14 = customInfo.mMaxAnrLogcatLineCount;
                if (i13 != i14) {
                    customInfo2.mMaxAnrLogcatLineCount = i14;
                    if (C6771b.f26635d) {
                        JNIBridge.set(31, i14);
                    }
                    i2++;
                }
                boolean z12 = customInfo2.mZipLog;
                boolean z13 = customInfo.mZipLog;
                if (z12 != z13) {
                    customInfo2.mZipLog = z13;
                    if (!z13) {
                        C6762a.m4665d("DEBUG", "updateCustomInfoImpl set mZipLog to false");
                        f26750a = new RuntimeException("updateCustomInfoImpl set mZipLog to false");
                    }
                    i2++;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!m4248a(customInfo.mZippedLogExtension, customInfo2.mZippedLogExtension)) {
                    customInfo2.mZippedLogExtension = customInfo.mZippedLogExtension;
                    i2++;
                } else {
                    z3 = z2;
                }
                if (z3 && C6771b.f26635d) {
                    JNIBridge.nativeSet(3, customInfo2.mZipLog ? 1L : 0L, customInfo2.mZippedLogExtension, null);
                }
                int i15 = customInfo2.mLogMaxBytesLimit;
                int i16 = customInfo.mLogMaxBytesLimit;
                if (i15 != i16) {
                    customInfo2.mLogMaxBytesLimit = i16;
                    if (C6771b.f26635d) {
                        JNIBridge.set(4, i16);
                    }
                    i2++;
                }
                boolean z14 = customInfo2.mEncryptLog;
                boolean z15 = customInfo.mEncryptLog;
                if (z14 != z15) {
                    customInfo2.mEncryptLog = z15;
                    if (z15) {
                        C6762a.m4665d("DEBUG", "updateCustomInfoImpl set mEncryptLog to true");
                        f26751b = new RuntimeException("updateCustomInfoImpl set mEncryptLog to true");
                    }
                    i2++;
                }
                boolean z16 = customInfo2.mSyncUploadSetupCrashLogs;
                boolean z17 = customInfo.mSyncUploadSetupCrashLogs;
                if (z16 != z17) {
                    customInfo2.mSyncUploadSetupCrashLogs = z17;
                    i2++;
                }
                boolean z18 = customInfo2.mSyncUploadLogs;
                boolean z19 = customInfo.mSyncUploadLogs;
                if (z18 != z19) {
                    customInfo2.mSyncUploadLogs = z19;
                    i2++;
                }
                int i17 = customInfo2.mMaxCustomLogFilesCount;
                int i18 = customInfo.mMaxCustomLogFilesCount;
                if (i17 != i18) {
                    customInfo2.mMaxCustomLogFilesCount = i18;
                    i2++;
                }
                boolean z20 = customInfo2.mOmitJavaCrash;
                boolean z21 = customInfo.mOmitJavaCrash;
                if (z20 != z21) {
                    customInfo2.mOmitJavaCrash = z21;
                    i2++;
                }
                int i19 = customInfo2.mLogMaxUploadBytesLimit;
                int i20 = customInfo.mLogMaxUploadBytesLimit;
                if (i19 != i20) {
                    customInfo2.mLogMaxUploadBytesLimit = i20;
                    i2++;
                }
                long j = customInfo2.mMaxUploadBytesPerDay;
                long j2 = customInfo.mMaxUploadBytesPerDay;
                if (j != j2) {
                    customInfo2.mMaxUploadBytesPerDay = j2;
                    i2++;
                }
                int i21 = customInfo2.f26743xa1c10095;
                int i22 = customInfo.f26743xa1c10095;
                if (i21 != i22) {
                    customInfo2.f26743xa1c10095 = i22;
                    i2++;
                }
                int i23 = customInfo2.mMaxUploadCustomLogCountPerDay;
                int i24 = customInfo.mMaxUploadCustomLogCountPerDay;
                if (i23 != i24) {
                    customInfo2.mMaxUploadCustomLogCountPerDay = i24;
                    i2++;
                }
                int i25 = customInfo2.f26742xe20cdc83;
                int i26 = customInfo.f26742xe20cdc83;
                if (i25 != i26) {
                    customInfo2.f26742xe20cdc83 = i26;
                    i2++;
                }
                int i27 = customInfo2.mMaxAnrLogCountPerProcess;
                int i28 = customInfo.mMaxAnrLogCountPerProcess;
                if (i27 != i28) {
                    customInfo2.mMaxAnrLogCountPerProcess = i28;
                    if (C6771b.f26635d) {
                        JNIBridge.set(32, f26753d.mMaxAnrLogCountPerProcess);
                    }
                    i2++;
                }
                boolean z22 = customInfo2.mCallJavaDefaultHandler;
                boolean z23 = customInfo.mCallJavaDefaultHandler;
                if (z22 != z23) {
                    customInfo2.mCallJavaDefaultHandler = z23;
                    i2++;
                }
                boolean z24 = customInfo2.mCallNativeDefaultHandler;
                boolean z25 = customInfo.mCallNativeDefaultHandler;
                if (z24 != z25) {
                    customInfo2.mCallNativeDefaultHandler = z25;
                    i2++;
                    if (C6771b.f26635d) {
                        JNIBridge.set(5, f26753d.mCallNativeDefaultHandler);
                    }
                }
                boolean z26 = customInfo2.mDumpUserSolibBuildId;
                boolean z27 = customInfo.mDumpUserSolibBuildId;
                if (z26 != z27) {
                    customInfo2.mDumpUserSolibBuildId = z27;
                    i2++;
                    if (C6771b.f26635d) {
                        JNIBridge.set(6, f26753d.mDumpUserSolibBuildId);
                    }
                }
                boolean z28 = customInfo2.mDumpHprofDataForJavaOOM;
                boolean z29 = customInfo.mDumpHprofDataForJavaOOM;
                if (z28 != z29) {
                    customInfo2.mDumpHprofDataForJavaOOM = z29;
                    i2++;
                }
                boolean z30 = customInfo2.mRenameFileToDefaultName;
                boolean z31 = customInfo.mRenameFileToDefaultName;
                if (z30 != z31) {
                    customInfo2.mRenameFileToDefaultName = z31;
                    i2++;
                }
                boolean z32 = customInfo2.mAutoDeleteOldVersionStats;
                boolean z33 = customInfo.mAutoDeleteOldVersionStats;
                if (z32 != z33) {
                    customInfo2.mAutoDeleteOldVersionStats = z33;
                    i2++;
                }
                int i29 = customInfo2.mFdDumpMinLimit;
                int i30 = customInfo.mFdDumpMinLimit;
                if (i29 != i30) {
                    customInfo2.mFdDumpMinLimit = i30;
                    if (C6771b.f26635d) {
                        JNIBridge.set(10, i30);
                    }
                    i2++;
                }
                int i31 = customInfo2.mThreadsDumpMinLimit;
                int i32 = customInfo.mThreadsDumpMinLimit;
                if (i31 != i32) {
                    customInfo2.mThreadsDumpMinLimit = i32;
                    if (C6771b.f26635d) {
                        JNIBridge.set(22, i32);
                    }
                    i2++;
                }
                int i33 = customInfo2.mInfoUpdateInterval;
                int i34 = customInfo.mInfoUpdateInterval;
                if (i33 != i34) {
                    if (i33 <= 0 && i34 > 0) {
                        C6761a.m4692a(false);
                    }
                    customInfo2.mInfoUpdateInterval = customInfo.mInfoUpdateInterval;
                    i2++;
                }
                int i35 = customInfo2.mInfoSaveFrequency;
                int i36 = customInfo.mInfoSaveFrequency;
                if (i35 != i36) {
                    customInfo2.mInfoSaveFrequency = i36;
                    i2++;
                }
                long j3 = customInfo2.mDisableBackgroundSignals;
                long j4 = customInfo.mDisableBackgroundSignals;
                if (j3 != j4) {
                    customInfo2.mDisableBackgroundSignals = j4;
                    if (C6771b.f26635d) {
                        JNIBridge.set(9, j4);
                    }
                    i2++;
                }
                boolean z34 = customInfo2.mEnableStatReport;
                boolean z35 = customInfo.mEnableStatReport;
                if (z34 != z35) {
                    customInfo2.mEnableStatReport = z35;
                    if (z35) {
                        C6774e.m4455B();
                    }
                    i2++;
                }
                boolean z36 = customInfo2.mEnableCrpStat;
                boolean z37 = customInfo.mEnableCrpStat;
                if (z36 != z37) {
                    customInfo2.mEnableCrpStat = z37;
                    i2++;
                }
                boolean z38 = customInfo2.mEnableStatToWPKDirect;
                boolean z39 = customInfo.mEnableStatToWPKDirect;
                if (z38 != z39) {
                    customInfo2.mEnableStatToWPKDirect = z39;
                    i2++;
                }
                boolean z40 = customInfo2.mIsInternational;
                boolean z41 = customInfo.mIsInternational;
                if (z40 != z41) {
                    customInfo2.mIsInternational = z41;
                    if (C6771b.f26635d) {
                        JNIBridge.set(23, z41);
                    }
                    C6774e.m4345l();
                    C6765d.m4642c();
                    C6769h.m4555k();
                    i2++;
                }
                boolean z42 = customInfo2.mAutoDetectLifeCycle;
                boolean z43 = customInfo.mAutoDetectLifeCycle;
                if (z42 != z43) {
                    customInfo2.mAutoDetectLifeCycle = z43;
                    if (z43) {
                        C6771b.m4539C();
                    }
                    i2++;
                }
                boolean z44 = customInfo2.mMonitorBattery;
                boolean z45 = customInfo.mMonitorBattery;
                if (z44 != z45) {
                    customInfo2.mMonitorBattery = z45;
                    C6774e.m4377c(C6771b.m4540B());
                    i2++;
                }
                int i37 = customInfo2.mUnexpSubTypes;
                int i38 = customInfo.mUnexpSubTypes;
                if (i37 != i38) {
                    customInfo2.mUnexpSubTypes = i38;
                    i2++;
                }
                boolean z46 = customInfo2.mEnableMemoryGroup;
                boolean z47 = customInfo.mEnableMemoryGroup;
                if (z46 != z47) {
                    customInfo2.mEnableMemoryGroup = z47;
                    if (C6771b.f26635d) {
                        JNIBridge.set(35, z47);
                    }
                    i2++;
                }
                boolean z48 = customInfo2.mEnableLibcMallocDetail;
                boolean z49 = customInfo.mEnableLibcMallocDetail;
                if (z48 != z49) {
                    customInfo2.mEnableLibcMallocDetail = z49;
                    if (C6771b.f26635d) {
                        JNIBridge.set(36, z49);
                    }
                    i2++;
                }
                String str4 = customInfo2.mLibcMallocDetailConfig;
                String str5 = customInfo.mLibcMallocDetailConfig;
                if (str4 != str5) {
                    customInfo2.mLibcMallocDetailConfig = str5;
                    if (C6771b.f26635d) {
                        JNIBridge.set((int) PatchStatus.CODE_LOAD_LIB_UNDEFINED, str5);
                    }
                    i2++;
                }
                if (!m4248a(customInfo.mUserId, customInfo2.mUserId)) {
                    customInfo2.mUserId = customInfo.mUserId;
                    i2++;
                }
                if (!m4248a(customInfo.mChannel, customInfo2.mChannel)) {
                    customInfo2.mChannel = customInfo.mChannel;
                    i2++;
                }
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static void m4244b() {
        JNIBridge.set(103, C6768g.m4610b());
        JNIBridge.set(104, f26753d.mTagFilesFolderName);
        JNIBridge.set(105, f26753d.mCrashLogsFolderName);
        JNIBridge.set(106, m4259W());
        JNIBridge.set(107, C6774e.m4355h());
        JNIBridge.set(108, C6771b.m4515a());
        JNIBridge.set(109, m4264R());
        JNIBridge.set(110, m4263S());
        JNIBridge.set(111, m4262T());
        JNIBridge.set(112, "210916105822");
        JNIBridge.set(116, Build.MODEL);
        JNIBridge.set(117, Build.VERSION.RELEASE);
        JNIBridge.set(118, C6774e.m4335q());
        JNIBridge.set(5, f26753d.mCallNativeDefaultHandler);
        JNIBridge.set(6, f26753d.mDumpUserSolibBuildId);
        JNIBridge.set(7, f26753d.mReservedNativeMemoryBytes);
        JNIBridge.set(100, f26753d.mNativeCrashLogFileName);
        JNIBridge.set(101, f26753d.mUnexpCrashLogFileName);
        JNIBridge.set(35, f26753d.mEnableMemoryGroup);
        JNIBridge.set(36, f26753d.mEnableLibcMallocDetail);
        JNIBridge.set((int) PatchStatus.CODE_LOAD_LIB_UNDEFINED, f26753d.mLibcMallocDetailConfig);
        JNIBridge.set(102, f26753d.mAppId);
    }

    /* renamed from: c */
    public static void m4242c() {
        JNIBridge.set(11, m4268N());
        JNIBridge.set(12, f26753d.mBackupLogs);
        JNIBridge.set(13, f26753d.mCrashRestartInterval);
        JNIBridge.set(14, f26753d.mMaxBuiltinLogFilesCount);
        JNIBridge.set(15, f26753d.mMaxNativeLogcatLineCount);
        JNIBridge.set(16, f26753d.mMaxUnexpLogcatLineCount);
        JNIBridge.set(31, f26753d.mMaxAnrLogcatLineCount);
        JNIBridge.set(18, m4269M());
        JNIBridge.set(20, Build.VERSION.SDK_INT);
        JNIBridge.set(21, f26753d.mOmitNativeCrash);
        JNIBridge.set(32, f26753d.mMaxAnrLogCountPerProcess);
        JNIBridge.set(8, f26753d.mDisableSignals);
        JNIBridge.set(9, f26753d.mDisableBackgroundSignals);
        CustomInfo customInfo = f26753d;
        JNIBridge.nativeSet(3, customInfo.mZipLog ? 1L : 0L, customInfo.mZippedLogExtension, null);
        JNIBridge.set(4, f26753d.mLogMaxBytesLimit);
        JNIBridge.set(119, Build.FINGERPRINT);
    }

    /* renamed from: c */
    private static void m4241c(CustomInfo customInfo) {
        if (customInfo.mZippedLogExtension == null) {
            customInfo.mZippedLogExtension = "";
        }
        if (!customInfo.mZippedLogExtension.equals(".tmp")) {
            if (customInfo.mOmitJavaCrash) {
                customInfo.mCallJavaDefaultHandler = false;
            }
            if (customInfo.mOmitNativeCrash) {
                customInfo.mCallNativeDefaultHandler = false;
            }
            long m4396b = C6774e.m4396b();
            if (m4396b < 1) {
                return;
            }
            customInfo.mMaxBuiltinLogFilesCount = 200;
            customInfo.mMaxCustomLogFilesCount = 100;
            customInfo.mMaxUploadBytesPerDay = 268435456L;
            customInfo.f26743xa1c10095 = GSYVideoView.CHANGE_DELAY_TIME;
            customInfo.mMaxUploadCustomLogCountPerDay = GSYVideoView.CHANGE_DELAY_TIME;
            customInfo.f26742xe20cdc83 = 100;
            customInfo.mMaxAnrLogCountPerProcess = 100;
            customInfo.mAnrTraceStrategy = 2;
            if (m4396b < 2) {
                return;
            }
            customInfo.mSyncUploadSetupCrashLogs = true;
            customInfo.mSyncUploadLogs = true;
            if (m4396b < 3) {
                return;
            }
            customInfo.mBackupLogs = true;
            customInfo.mPrintStackInfos = true;
            customInfo.mDebug = true;
            return;
        }
        throw new IllegalArgumentException("mZippedLogExtension can not be '.tmp'!");
    }

    /* renamed from: d */
    public static void m4240d() {
        JNIBridge.set(23, f26753d.mIsInternational);
        if (C6771b.m4534H()) {
            JNIBridge.set(34, true);
        }
        if (C6774e.m4352i()) {
            JNIBridge.set(1, true);
        }
        JNIBridge.set(10, f26753d.mFdDumpMinLimit);
        JNIBridge.nativeCmd(3, f26753d.mReservedNativeFileHandleCount, null, null);
        JNIBridge.nativeSetForeground(C6771b.m4540B());
        JNIBridge.set(2, C6771b.m4536F());
        C6761a.m4683e();
        C6761a.m4681g();
        C6761a.m4679i();
        C6761a.m4677k();
        JNIBridge.set(113, C6761a.f26515a);
        JNIBridge.cmd(1);
        JNIBridge.set(22, f26753d.mThreadsDumpMinLimit);
        JNIBridge.set(122, C6761a.m4707a());
        JNIBridge.set(33, C6761a.m4686c());
        m4245ac();
        C6771b.m4531K();
        C6771b.m4538D();
        C6768g.m4594k();
    }

    /* renamed from: e */
    public static String m4239e() {
        return f26753d.mAppId;
    }

    /* renamed from: f */
    public static boolean m4238f() {
        if (!C6768g.m4608b(f26753d.mJavaCrashLogFileName) && !C6768g.m4608b(f26753d.mNativeCrashLogFileName)) {
            return C6768g.m4608b(f26753d.mUnexpCrashLogFileName);
        }
        return true;
    }

    /* renamed from: g */
    public static String m4237g() {
        return f26753d.mJavaCrashLogFileName;
    }

    /* renamed from: h */
    public static int m4236h() {
        return f26753d.mCrashRestartInterval;
    }

    /* renamed from: i */
    public static boolean m4235i() {
        return f26753d.mCallJavaDefaultHandler;
    }

    /* renamed from: j */
    public static boolean m4234j() {
        return f26753d.mDumpHprofDataForJavaOOM;
    }

    /* renamed from: k */
    public static boolean m4233k() {
        return f26753d.mRenameFileToDefaultName;
    }

    /* renamed from: l */
    public static int m4232l() {
        return f26753d.mMaxBuiltinLogFilesCount;
    }

    /* renamed from: m */
    public static int m4231m() {
        return f26753d.mMaxCustomLogFilesCount;
    }

    /* renamed from: n */
    public static int m4230n() {
        return f26753d.mMaxJavaLogcatLineCount;
    }

    /* renamed from: o */
    public static int m4229o() {
        return f26753d.mUnexpDelayMillSeconds;
    }

    /* renamed from: p */
    public static int m4228p() {
        return f26753d.mUnexpSubTypes;
    }

    /* renamed from: q */
    public static boolean m4227q() {
        return f26753d.mBackupLogs;
    }

    /* renamed from: r */
    public static boolean m4226r() {
        return f26753d.mSyncUploadSetupCrashLogs;
    }

    /* renamed from: s */
    public static boolean m4225s() {
        return f26753d.mSyncUploadLogs;
    }

    /* renamed from: t */
    public static boolean m4224t() {
        return f26753d.mOmitJavaCrash;
    }

    /* renamed from: u */
    public static boolean m4223u() {
        return f26753d.mAutoDeleteOldVersionStats;
    }

    /* renamed from: v */
    public static boolean m4222v() {
        return f26753d.mZipLog;
    }

    /* renamed from: w */
    public static String m4221w() {
        return f26753d.mZippedLogExtension;
    }

    /* renamed from: x */
    public static boolean m4220x() {
        return f26753d.mEncryptLog;
    }

    /* renamed from: y */
    public static int m4219y() {
        return f26753d.mLogMaxBytesLimit;
    }

    /* renamed from: z */
    public static int m4218z() {
        return f26753d.mLogMaxUploadBytesLimit;
    }
}
