package com.p381uc.crashsdk;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import com.p381uc.crashsdk.export.CustomInfo;
import com.p381uc.crashsdk.export.VersionInfo;
import com.p381uc.crashsdk.p382a.C6393a;
import com.p381uc.crashsdk.p382a.C6396d;
import com.p381uc.crashsdk.p382a.C6399g;
import com.p381uc.crashsdk.p382a.C6400h;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.taobao.sophix.PatchStatus;
import java.io.File;
import java.lang.reflect.Field;
import java.util.zip.ZipFile;

/* renamed from: com.uc.crashsdk.g */
/* loaded from: classes.dex */
public class C6411g {

    /* renamed from: a */
    public static RuntimeException f23832a = null;

    /* renamed from: b */
    public static RuntimeException f23833b = null;

    /* renamed from: c */
    static final /* synthetic */ boolean f23834c = true;

    /* renamed from: d */
    private static CustomInfo f23835d;

    /* renamed from: e */
    private static VersionInfo f23836e;

    /* renamed from: g */
    private static String f23838g;

    /* renamed from: h */
    private static String f23839h;

    /* renamed from: i */
    private static String f23840i;

    /* renamed from: j */
    private static String f23841j;

    /* renamed from: f */
    private static final Object f23837f = new Object();

    /* renamed from: k */
    private static final Object f23842k = new Object();

    /* renamed from: A */
    public static long m27952A() {
        return f23835d.mMaxUploadBytesPerDay;
    }

    /* renamed from: B */
    public static int m27953B() {
        return f23835d.f30278xa1c10095;
    }

    /* renamed from: C */
    public static int m27954C() {
        return f23835d.mMaxUploadCustomLogCountPerDay;
    }

    /* renamed from: D */
    public static int m27955D() {
        return f23835d.f30277xe20cdc83;
    }

    /* renamed from: E */
    public static int m27956E() {
        return f23835d.mInfoUpdateInterval;
    }

    /* renamed from: F */
    public static int m27957F() {
        return f23835d.mInfoSaveFrequency;
    }

    /* renamed from: G */
    public static int m27958G() {
        return f23835d.mReservedJavaFileHandleCount;
    }

    /* renamed from: H */
    public static int m27959H() {
        return f23835d.mFdDumpMinLimit;
    }

    /* renamed from: I */
    public static int m27960I() {
        return f23835d.mThreadsDumpMinLimit;
    }

    /* renamed from: J */
    public static boolean m27961J() {
        return f23835d.mAutoDetectLifeCycle;
    }

    /* renamed from: K */
    public static boolean m27962K() {
        return f23835d.mMonitorBattery;
    }

    /* renamed from: L */
    public static int m27963L() {
        return f23835d.mAnrTraceStrategy;
    }

    /* renamed from: M */
    public static boolean m27964M() {
        CustomInfo customInfo = f23835d;
        return customInfo == null || customInfo.mDebug;
    }

    /* renamed from: N */
    public static boolean m27965N() {
        CustomInfo customInfo = f23835d;
        return customInfo == null || customInfo.mPrintStackInfos;
    }

    /* renamed from: O */
    public static boolean m27966O() {
        return f23835d.mEnableStatReport;
    }

    /* renamed from: P */
    public static boolean m27967P() {
        return f23835d.mIsInternational;
    }

    /* renamed from: Q */
    public static boolean m27968Q() {
        return f23835d.mAddPvForNewDay;
    }

    /* renamed from: R */
    public static String m27969R() {
        return C6399g.m27621a(f23836e.mVersion) ? C6392a.m27530a() : m27980a(f23836e.mVersion);
    }

    /* renamed from: S */
    public static String m27970S() {
        return C6399g.m27621a(f23836e.mSubVersion) ? "release" : f23836e.mSubVersion;
    }

    /* renamed from: T */
    public static String m27971T() {
        return C6399g.m27621a(f23836e.mBuildId) ? m27987ab() : m27980a(f23836e.mBuildId);
    }

    /* renamed from: U */
    public static String m27972U() {
        if (f23839h == null) {
            f23839h = C6399g.m27623b() + File.separatorChar + f23835d.mTagFilesFolderName + File.separatorChar;
        }
        return f23839h;
    }

    /* renamed from: V */
    public static String m27973V() {
        if (f23840i == null) {
            f23840i = C6399g.m27623b() + File.separatorChar + f23835d.mCrashLogsFolderName + File.separatorChar;
        }
        return f23840i;
    }

    /* renamed from: W */
    public static String m27974W() {
        String path;
        String str;
        if (f23841j == null) {
            if (!C6399g.m27621a(f23835d.mLogsBackupPathName)) {
                str = f23835d.mLogsBackupPathName.trim();
                String str2 = File.separator;
                if (!str.endsWith(str2)) {
                    str = str + str2;
                }
            } else {
                if (!C6402b.m27703L()) {
                    try {
                        path = Environment.getExternalStorageDirectory().getPath();
                    } catch (Throwable th) {
                        C6399g.m27616a(th);
                    }
                    str = path + File.separatorChar + f23835d.mCrashLogsFolderName + File.separatorChar;
                }
                path = "/sdcard";
                str = path + File.separatorChar + f23835d.mCrashLogsFolderName + File.separatorChar;
            }
            f23841j = str;
        }
        return f23841j;
    }

    /* renamed from: X */
    public static boolean m27975X() {
        return f23835d.mEnableCrpStat;
    }

    /* renamed from: Y */
    public static boolean m27976Y() {
        return f23835d.mEnableStatToWPKDirect;
    }

    /* renamed from: Z */
    public static String m27977Z() {
        return f23835d.mUserId;
    }

    /* renamed from: a */
    public static CustomInfo m27978a(CustomInfo customInfo, Bundle bundle) {
        if (customInfo == null) {
            CustomInfo customInfo2 = f23835d;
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
                        C6399g.m27616a(e);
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
    public static VersionInfo m27979a(Bundle bundle) {
        VersionInfo versionInfo = f23836e;
        VersionInfo versionInfo2 = versionInfo == null ? new VersionInfo() : new VersionInfo(versionInfo);
        String string = bundle.getString("mVersion");
        if (!C6399g.m27621a(string)) {
            versionInfo2.mVersion = string;
        }
        String string2 = bundle.getString("mSubVersion");
        if (!C6399g.m27621a(string2)) {
            versionInfo2.mSubVersion = string2;
        }
        String string3 = bundle.getString("mBuildId");
        if (!C6399g.m27621a(string3)) {
            versionInfo2.mBuildId = string3;
        }
        String string4 = bundle.getString("crver");
        if (!C6399g.m27621a(string4)) {
            C6392a.f23601b = string4;
            m27988ac();
        }
        return versionInfo2;
    }

    /* renamed from: a */
    private static String m27980a(String str) {
        return (str == null || !str.contains("_")) ? str : str.replaceAll("_", "-");
    }

    /* renamed from: a */
    public static void m27981a() {
        C6402b.m27763y();
        C6402b.m27762x();
        if (f23835d.mBackupLogs) {
            File file = new File(m27974W());
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        }
    }

    /* renamed from: a */
    public static void m27982a(CustomInfo customInfo) {
        boolean z = f23834c;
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
    public static void m27983a(CustomInfo customInfo, VersionInfo versionInfo) {
        CustomInfo customInfo2 = new CustomInfo(customInfo);
        f23835d = customInfo2;
        m27992c(customInfo2);
        if (!f23835d.mZipLog) {
            f23832a = new RuntimeException("initialize set mZipLog to false, info.mZipLog: " + customInfo.mZipLog);
        }
        if (f23835d.mEncryptLog) {
            f23833b = new RuntimeException("initialize set mEncryptLog to true, info.mEncryptLog: " + customInfo.mEncryptLog);
        }
        f23836e = new VersionInfo(versionInfo);
        if (!C6402b.m27703L()) {
            try {
                m27981a();
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
        }
    }

    /* renamed from: a */
    public static void m27984a(VersionInfo versionInfo) {
        synchronized (f23837f) {
            f23836e = new VersionInfo(versionInfo);
            C6405e.m27851c();
            if (C6402b.f23720d) {
                JNIBridge.set(109, m27969R());
                JNIBridge.set(110, m27970S());
                JNIBridge.set(111, m27971T());
                JNIBridge.set(112, "210916105822");
                JNIBridge.cmd(2);
            }
        }
    }

    /* renamed from: a */
    private static boolean m27985a(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str != null && str2 != null) {
            return str.equals(str2);
        }
        return false;
    }

    /* renamed from: aa */
    public static String m27986aa() {
        return f23835d.mChannel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        if (r1 == null) goto L14;
     */
    /* renamed from: ab */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m27987ab() {
        ZipFile zipFile;
        Throwable th;
        String str = f23838g;
        if (str != null) {
            return str;
        }
        try {
            zipFile = new ZipFile(C6399g.m27627c());
            try {
                f23838g = Long.toHexString(zipFile.getEntry("classes.dex").getCrc());
                C6393a.m27563a("crashsdk", "version unique build id: " + f23838g);
            } catch (Throwable th2) {
                th = th2;
                try {
                    f23838g = "";
                    C6399g.m27616a(th);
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
            return f23838g;
        }
    }

    /* renamed from: ac */
    private static void m27988ac() {
        if (C6402b.f23720d) {
            JNIBridge.nativeSet(24, 1L, C6392a.f23601b, null);
        }
    }

    /* renamed from: b */
    public static int m27989b(CustomInfo customInfo) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        synchronized (f23842k) {
            i = 0;
            if (customInfo != null) {
                m27992c(customInfo);
                if (f23835d == null) {
                    f23835d = new CustomInfo();
                }
                CustomInfo customInfo2 = f23835d;
                boolean z3 = true;
                if (!m27985a(customInfo.mAppId, customInfo2.mAppId)) {
                    String str = customInfo.mAppId;
                    customInfo2.mAppId = str;
                    if (C6402b.f23720d) {
                        JNIBridge.set(102, str);
                    }
                    i2 = 1;
                    z = true;
                } else {
                    i2 = 0;
                    z = false;
                }
                if (!m27985a(customInfo.mJavaCrashLogFileName, customInfo2.mJavaCrashLogFileName)) {
                    customInfo2.mJavaCrashLogFileName = customInfo.mJavaCrashLogFileName;
                    i2++;
                }
                if (!m27985a(customInfo.mNativeCrashLogFileName, customInfo2.mNativeCrashLogFileName)) {
                    String str2 = customInfo.mNativeCrashLogFileName;
                    customInfo2.mNativeCrashLogFileName = str2;
                    if (C6402b.f23720d) {
                        JNIBridge.set(100, str2);
                    }
                    i2++;
                    z = true;
                }
                if (!m27985a(customInfo.mUnexpCrashLogFileName, customInfo2.mUnexpCrashLogFileName)) {
                    String str3 = customInfo.mUnexpCrashLogFileName;
                    customInfo2.mUnexpCrashLogFileName = str3;
                    if (C6402b.f23720d) {
                        JNIBridge.set(101, str3);
                    }
                    i2++;
                    z = true;
                }
                if (z) {
                    C6405e.m27851c();
                    if (C6402b.f23720d) {
                        JNIBridge.cmd(2);
                    }
                }
                boolean z4 = customInfo2.mPrintStackInfos;
                boolean z5 = customInfo.mPrintStackInfos;
                if (z4 != z5) {
                    customInfo2.mPrintStackInfos = z5;
                    if (C6402b.f23720d) {
                        JNIBridge.set(11, z5);
                    }
                    i2++;
                }
                boolean z6 = customInfo2.mDebug;
                boolean z7 = customInfo.mDebug;
                if (z6 != z7) {
                    customInfo2.mDebug = z7;
                    if (C6402b.f23720d) {
                        JNIBridge.set(18, z7);
                    }
                    i2++;
                }
                boolean z8 = customInfo2.mBackupLogs;
                boolean z9 = customInfo.mBackupLogs;
                if (z8 != z9) {
                    customInfo2.mBackupLogs = z9;
                    if (C6402b.f23720d) {
                        JNIBridge.set(12, z9);
                    }
                    i2++;
                }
                boolean z10 = customInfo2.mOmitNativeCrash;
                boolean z11 = customInfo.mOmitNativeCrash;
                if (z10 != z11) {
                    customInfo2.mOmitNativeCrash = z11;
                    if (C6402b.f23720d) {
                        JNIBridge.set(21, z11);
                    }
                    i2++;
                }
                int i3 = customInfo2.mCrashRestartInterval;
                int i4 = customInfo.mCrashRestartInterval;
                if (i3 != i4) {
                    customInfo2.mCrashRestartInterval = i4;
                    if (C6402b.f23720d) {
                        JNIBridge.set(13, i4);
                    }
                    if (customInfo2.mCrashRestartInterval >= 0) {
                        C6402b.m27704M();
                    }
                    i2++;
                }
                int i5 = customInfo2.mMaxBuiltinLogFilesCount;
                int i6 = customInfo.mMaxBuiltinLogFilesCount;
                if (i5 != i6) {
                    customInfo2.mMaxBuiltinLogFilesCount = i6;
                    if (C6402b.f23720d) {
                        JNIBridge.set(14, i6);
                    }
                    i2++;
                }
                int i7 = customInfo2.mMaxNativeLogcatLineCount;
                int i8 = customInfo.mMaxNativeLogcatLineCount;
                if (i7 != i8) {
                    customInfo2.mMaxNativeLogcatLineCount = i8;
                    if (C6402b.f23720d) {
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
                    if (C6402b.f23720d) {
                        JNIBridge.set(16, i12);
                    }
                    i2++;
                }
                int i13 = customInfo2.mMaxAnrLogcatLineCount;
                int i14 = customInfo.mMaxAnrLogcatLineCount;
                if (i13 != i14) {
                    customInfo2.mMaxAnrLogcatLineCount = i14;
                    if (C6402b.f23720d) {
                        JNIBridge.set(31, i14);
                    }
                    i2++;
                }
                boolean z12 = customInfo2.mZipLog;
                boolean z13 = customInfo.mZipLog;
                if (z12 != z13) {
                    customInfo2.mZipLog = z13;
                    if (!z13) {
                        C6393a.m27568d("DEBUG", "updateCustomInfoImpl set mZipLog to false");
                        f23832a = new RuntimeException("updateCustomInfoImpl set mZipLog to false");
                    }
                    i2++;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!m27985a(customInfo.mZippedLogExtension, customInfo2.mZippedLogExtension)) {
                    customInfo2.mZippedLogExtension = customInfo.mZippedLogExtension;
                    i2++;
                } else {
                    z3 = z2;
                }
                if (z3 && C6402b.f23720d) {
                    JNIBridge.nativeSet(3, customInfo2.mZipLog ? 1L : 0L, customInfo2.mZippedLogExtension, null);
                }
                int i15 = customInfo2.mLogMaxBytesLimit;
                int i16 = customInfo.mLogMaxBytesLimit;
                if (i15 != i16) {
                    customInfo2.mLogMaxBytesLimit = i16;
                    if (C6402b.f23720d) {
                        JNIBridge.set(4, i16);
                    }
                    i2++;
                }
                boolean z14 = customInfo2.mEncryptLog;
                boolean z15 = customInfo.mEncryptLog;
                if (z14 != z15) {
                    customInfo2.mEncryptLog = z15;
                    if (z15) {
                        C6393a.m27568d("DEBUG", "updateCustomInfoImpl set mEncryptLog to true");
                        f23833b = new RuntimeException("updateCustomInfoImpl set mEncryptLog to true");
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
                int i21 = customInfo2.f30278xa1c10095;
                int i22 = customInfo.f30278xa1c10095;
                if (i21 != i22) {
                    customInfo2.f30278xa1c10095 = i22;
                    i2++;
                }
                int i23 = customInfo2.mMaxUploadCustomLogCountPerDay;
                int i24 = customInfo.mMaxUploadCustomLogCountPerDay;
                if (i23 != i24) {
                    customInfo2.mMaxUploadCustomLogCountPerDay = i24;
                    i2++;
                }
                int i25 = customInfo2.f30277xe20cdc83;
                int i26 = customInfo.f30277xe20cdc83;
                if (i25 != i26) {
                    customInfo2.f30277xe20cdc83 = i26;
                    i2++;
                }
                int i27 = customInfo2.mMaxAnrLogCountPerProcess;
                int i28 = customInfo.mMaxAnrLogCountPerProcess;
                if (i27 != i28) {
                    customInfo2.mMaxAnrLogCountPerProcess = i28;
                    if (C6402b.f23720d) {
                        JNIBridge.set(32, f23835d.mMaxAnrLogCountPerProcess);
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
                    if (C6402b.f23720d) {
                        JNIBridge.set(5, f23835d.mCallNativeDefaultHandler);
                    }
                }
                boolean z26 = customInfo2.mDumpUserSolibBuildId;
                boolean z27 = customInfo.mDumpUserSolibBuildId;
                if (z26 != z27) {
                    customInfo2.mDumpUserSolibBuildId = z27;
                    i2++;
                    if (C6402b.f23720d) {
                        JNIBridge.set(6, f23835d.mDumpUserSolibBuildId);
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
                    if (C6402b.f23720d) {
                        JNIBridge.set(10, i30);
                    }
                    i2++;
                }
                int i31 = customInfo2.mThreadsDumpMinLimit;
                int i32 = customInfo.mThreadsDumpMinLimit;
                if (i31 != i32) {
                    customInfo2.mThreadsDumpMinLimit = i32;
                    if (C6402b.f23720d) {
                        JNIBridge.set(22, i32);
                    }
                    i2++;
                }
                int i33 = customInfo2.mInfoUpdateInterval;
                int i34 = customInfo.mInfoUpdateInterval;
                if (i33 != i34) {
                    if (i33 <= 0 && i34 > 0) {
                        C6392a.m27541a(false);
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
                    if (C6402b.f23720d) {
                        JNIBridge.set(9, j4);
                    }
                    i2++;
                }
                boolean z34 = customInfo2.mEnableStatReport;
                boolean z35 = customInfo.mEnableStatReport;
                if (z34 != z35) {
                    customInfo2.mEnableStatReport = z35;
                    if (z35) {
                        C6405e.m27778B();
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
                    if (C6402b.f23720d) {
                        JNIBridge.set(23, z41);
                    }
                    C6405e.m27888l();
                    C6396d.m27591c();
                    C6400h.m27678k();
                    i2++;
                }
                boolean z42 = customInfo2.mAutoDetectLifeCycle;
                boolean z43 = customInfo.mAutoDetectLifeCycle;
                if (z42 != z43) {
                    customInfo2.mAutoDetectLifeCycle = z43;
                    if (z43) {
                        C6402b.m27694C();
                    }
                    i2++;
                }
                boolean z44 = customInfo2.mMonitorBattery;
                boolean z45 = customInfo.mMonitorBattery;
                if (z44 != z45) {
                    customInfo2.mMonitorBattery = z45;
                    C6405e.m27854c(C6402b.m27693B());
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
                    if (C6402b.f23720d) {
                        JNIBridge.set(35, z47);
                    }
                    i2++;
                }
                boolean z48 = customInfo2.mEnableLibcMallocDetail;
                boolean z49 = customInfo.mEnableLibcMallocDetail;
                if (z48 != z49) {
                    customInfo2.mEnableLibcMallocDetail = z49;
                    if (C6402b.f23720d) {
                        JNIBridge.set(36, z49);
                    }
                    i2++;
                }
                String str4 = customInfo2.mLibcMallocDetailConfig;
                String str5 = customInfo.mLibcMallocDetailConfig;
                if (str4 != str5) {
                    customInfo2.mLibcMallocDetailConfig = str5;
                    if (C6402b.f23720d) {
                        JNIBridge.set((int) PatchStatus.CODE_LOAD_LIB_UNDEFINED, str5);
                    }
                    i2++;
                }
                if (!m27985a(customInfo.mUserId, customInfo2.mUserId)) {
                    customInfo2.mUserId = customInfo.mUserId;
                    i2++;
                }
                if (!m27985a(customInfo.mChannel, customInfo2.mChannel)) {
                    customInfo2.mChannel = customInfo.mChannel;
                    i2++;
                }
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static void m27990b() {
        JNIBridge.set(103, C6399g.m27623b());
        JNIBridge.set(104, f23835d.mTagFilesFolderName);
        JNIBridge.set(105, f23835d.mCrashLogsFolderName);
        JNIBridge.set(106, m27974W());
        JNIBridge.set(107, C6405e.m27879h());
        JNIBridge.set(108, C6402b.m27719a());
        JNIBridge.set(109, m27969R());
        JNIBridge.set(110, m27970S());
        JNIBridge.set(111, m27971T());
        JNIBridge.set(112, "210916105822");
        JNIBridge.set(116, Build.MODEL);
        JNIBridge.set(117, Build.VERSION.RELEASE);
        JNIBridge.set(118, C6405e.m27897q());
        JNIBridge.set(5, f23835d.mCallNativeDefaultHandler);
        JNIBridge.set(6, f23835d.mDumpUserSolibBuildId);
        JNIBridge.set(7, f23835d.mReservedNativeMemoryBytes);
        JNIBridge.set(100, f23835d.mNativeCrashLogFileName);
        JNIBridge.set(101, f23835d.mUnexpCrashLogFileName);
        JNIBridge.set(35, f23835d.mEnableMemoryGroup);
        JNIBridge.set(36, f23835d.mEnableLibcMallocDetail);
        JNIBridge.set((int) PatchStatus.CODE_LOAD_LIB_UNDEFINED, f23835d.mLibcMallocDetailConfig);
        JNIBridge.set(102, f23835d.mAppId);
    }

    /* renamed from: c */
    public static void m27991c() {
        JNIBridge.set(11, m27965N());
        JNIBridge.set(12, f23835d.mBackupLogs);
        JNIBridge.set(13, f23835d.mCrashRestartInterval);
        JNIBridge.set(14, f23835d.mMaxBuiltinLogFilesCount);
        JNIBridge.set(15, f23835d.mMaxNativeLogcatLineCount);
        JNIBridge.set(16, f23835d.mMaxUnexpLogcatLineCount);
        JNIBridge.set(31, f23835d.mMaxAnrLogcatLineCount);
        JNIBridge.set(18, m27964M());
        JNIBridge.set(20, Build.VERSION.SDK_INT);
        JNIBridge.set(21, f23835d.mOmitNativeCrash);
        JNIBridge.set(32, f23835d.mMaxAnrLogCountPerProcess);
        JNIBridge.set(8, f23835d.mDisableSignals);
        JNIBridge.set(9, f23835d.mDisableBackgroundSignals);
        CustomInfo customInfo = f23835d;
        JNIBridge.nativeSet(3, customInfo.mZipLog ? 1L : 0L, customInfo.mZippedLogExtension, null);
        JNIBridge.set(4, f23835d.mLogMaxBytesLimit);
        JNIBridge.set(119, Build.FINGERPRINT);
    }

    /* renamed from: c */
    private static void m27992c(CustomInfo customInfo) {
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
            long m27837b = C6405e.m27837b();
            if (m27837b < 1) {
                return;
            }
            customInfo.mMaxBuiltinLogFilesCount = 200;
            customInfo.mMaxCustomLogFilesCount = 100;
            customInfo.mMaxUploadBytesPerDay = 268435456L;
            customInfo.f30278xa1c10095 = GSYVideoView.CHANGE_DELAY_TIME;
            customInfo.mMaxUploadCustomLogCountPerDay = GSYVideoView.CHANGE_DELAY_TIME;
            customInfo.f30277xe20cdc83 = 100;
            customInfo.mMaxAnrLogCountPerProcess = 100;
            customInfo.mAnrTraceStrategy = 2;
            if (m27837b < 2) {
                return;
            }
            customInfo.mSyncUploadSetupCrashLogs = true;
            customInfo.mSyncUploadLogs = true;
            if (m27837b < 3) {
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
    public static void m27993d() {
        JNIBridge.set(23, f23835d.mIsInternational);
        if (C6402b.m27699H()) {
            JNIBridge.set(34, true);
        }
        if (C6405e.m27882i()) {
            JNIBridge.set(1, true);
        }
        JNIBridge.set(10, f23835d.mFdDumpMinLimit);
        JNIBridge.nativeCmd(3, f23835d.mReservedNativeFileHandleCount, null, null);
        JNIBridge.nativeSetForeground(C6402b.m27693B());
        JNIBridge.set(2, C6402b.m27697F());
        C6392a.m27550e();
        C6392a.m27552g();
        C6392a.m27554i();
        C6392a.m27556k();
        JNIBridge.set(113, C6392a.f23600a);
        JNIBridge.cmd(1);
        JNIBridge.set(22, f23835d.mThreadsDumpMinLimit);
        JNIBridge.set(122, C6392a.m27530a());
        JNIBridge.set(33, C6392a.m27547c());
        m27988ac();
        C6402b.m27702K();
        C6402b.m27695D();
        C6399g.m27639k();
    }

    /* renamed from: e */
    public static String m27994e() {
        return f23835d.mAppId;
    }

    /* renamed from: f */
    public static boolean m27995f() {
        if (!C6399g.m27626b(f23835d.mJavaCrashLogFileName) && !C6399g.m27626b(f23835d.mNativeCrashLogFileName)) {
            return C6399g.m27626b(f23835d.mUnexpCrashLogFileName);
        }
        return true;
    }

    /* renamed from: g */
    public static String m27996g() {
        return f23835d.mJavaCrashLogFileName;
    }

    /* renamed from: h */
    public static int m27997h() {
        return f23835d.mCrashRestartInterval;
    }

    /* renamed from: i */
    public static boolean m27998i() {
        return f23835d.mCallJavaDefaultHandler;
    }

    /* renamed from: j */
    public static boolean m27999j() {
        return f23835d.mDumpHprofDataForJavaOOM;
    }

    /* renamed from: k */
    public static boolean m28000k() {
        return f23835d.mRenameFileToDefaultName;
    }

    /* renamed from: l */
    public static int m28001l() {
        return f23835d.mMaxBuiltinLogFilesCount;
    }

    /* renamed from: m */
    public static int m28002m() {
        return f23835d.mMaxCustomLogFilesCount;
    }

    /* renamed from: n */
    public static int m28003n() {
        return f23835d.mMaxJavaLogcatLineCount;
    }

    /* renamed from: o */
    public static int m28004o() {
        return f23835d.mUnexpDelayMillSeconds;
    }

    /* renamed from: p */
    public static int m28005p() {
        return f23835d.mUnexpSubTypes;
    }

    /* renamed from: q */
    public static boolean m28006q() {
        return f23835d.mBackupLogs;
    }

    /* renamed from: r */
    public static boolean m28007r() {
        return f23835d.mSyncUploadSetupCrashLogs;
    }

    /* renamed from: s */
    public static boolean m28008s() {
        return f23835d.mSyncUploadLogs;
    }

    /* renamed from: t */
    public static boolean m28009t() {
        return f23835d.mOmitJavaCrash;
    }

    /* renamed from: u */
    public static boolean m28010u() {
        return f23835d.mAutoDeleteOldVersionStats;
    }

    /* renamed from: v */
    public static boolean m28011v() {
        return f23835d.mZipLog;
    }

    /* renamed from: w */
    public static String m28012w() {
        return f23835d.mZippedLogExtension;
    }

    /* renamed from: x */
    public static boolean m28013x() {
        return f23835d.mEncryptLog;
    }

    /* renamed from: y */
    public static int m28014y() {
        return f23835d.mLogMaxBytesLimit;
    }

    /* renamed from: z */
    public static int m28015z() {
        return f23835d.mLogMaxUploadBytesLimit;
    }
}
