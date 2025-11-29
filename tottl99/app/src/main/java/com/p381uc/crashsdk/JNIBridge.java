package com.p381uc.crashsdk;

import android.os.Looper;
import android.os.Process;
import com.p381uc.crashsdk.export.LogType;
import com.p381uc.crashsdk.p382a.C6393a;
import com.p381uc.crashsdk.p382a.C6398f;
import com.p381uc.crashsdk.p382a.C6399g;
import com.p381uc.crashsdk.p382a.RunnableC6397e;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.File;
import java.util.Locale;

/* renamed from: com.uc.crashsdk.JNIBridge */
/* loaded from: classes.dex */
public class JNIBridge {
    private static int addCachedInfo(String str, String str2) {
        return C6392a.m27542b(str, str2);
    }

    private static int addDumpFile(String str, String str2, boolean z, boolean z2, int i, boolean z3) {
        return C6392a.m27529a(str, str2, z, z2, i, z3);
    }

    private static void addHeaderInfo(String str, String str2) {
        C6392a.m27538a(str, str2);
    }

    public static long cmd(int i) {
        return nativeCmd(i, 0L, null, null);
    }

    public static long cmd(int i, String str) {
        return nativeCmd(i, 0L, str, null);
    }

    private static int createCachedInfo(String str, int i, int i2) {
        return C6392a.m27527a(str, i, i2);
    }

    private static boolean generateCustomLog(String str, String str2, long j, String str3, String str4, String str5, String str6) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        return C6405e.m27832a(stringBuffer, str2, j, C6392a.m27548c(str3), C6392a.m27548c(str4), C6392a.m27548c(str5), str6);
    }

    protected static String getCallbackInfo(String str, boolean z) {
        return C6392a.m27532a(str, z);
    }

    private static String getDatasForClientJavaLog(int i, String str) {
        boolean equals = "$all$".equals(str);
        if (i == 1) {
            return equals ? C6392a.m27553h() : C6392a.m27531a(str);
        } else if (i == 2) {
            return equals ? C6392a.m27555j() : C6392a.m27532a(str, true);
        } else if (i == 3) {
            return equals ? C6392a.m27557l() : C6392a.m27544b(str);
        } else if (i != 4) {
            return null;
        } else {
            return C6405e.m27861d(str) ? SdkVersion.MINI_VERSION : "0";
        }
    }

    private static String getJavaStackTrace(Thread thread, int i) {
        if (i != 0 && i == Process.myPid()) {
            thread = Looper.getMainLooper().getThread();
        }
        if (thread != null) {
            return C6405e.m27812a(thread.getStackTrace(), "getJavaStackTrace").toString();
        }
        return null;
    }

    public static native boolean nativeAddCachedInfo(String str, String str2);

    public static native int nativeAddCallbackInfo(String str, int i, long j, int i2);

    public static native int nativeAddDumpFile(String str, String str2, boolean z, boolean z2, int i, boolean z3);

    public static native void nativeAddHeaderInfo(String str, String str2);

    public static native boolean nativeChangeState(String str, String str2, boolean z);

    public static native void nativeClientCloseConnection(long j);

    public static native long nativeClientCreateConnection(String str, String str2, String str3, int i);

    public static native int nativeClientWriteData(long j, String str);

    public static native void nativeCloseFile(int i);

    public static native long nativeCmd(int i, long j, String str, Object[] objArr);

    public static native void nativeCrash(int i, int i2);

    public static native int nativeCreateCachedInfo(String str, int i, int i2);

    public static native String nativeDumpThreads(String str, long j);

    public static native int nativeGenerateUnexpLog(long j, int i);

    public static native String nativeGet(int i, long j, String str);

    public static native String nativeGetCallbackInfo(String str, long j, int i, boolean z);

    public static native boolean nativeIsCrashing();

    public static native boolean nativeLockFile(int i, boolean z);

    public static native int nativeLog(int i, String str, String str2);

    public static native int nativeOpenFile(String str);

    public static native long nativeSet(int i, long j, String str, Object[] objArr);

    public static native void nativeSetForeground(boolean z);

    private static void onCrashLogGenerated(String str, String str2, String str3, boolean z) {
        boolean equals = C6405e.m27879h().equals(str2);
        boolean equals2 = LogType.NATIVE_TYPE.equals(str3);
        if (!C6405e.m27782F()) {
            if (equals && equals2) {
                try {
                    C6410f.m27944c(true);
                } catch (Throwable th) {
                    C6399g.m27616a(th);
                }
            }
            str = C6405e.m27808a(str);
        }
        C6404d.m27771a(str, str2, str3);
        if (C6405e.m27782F()) {
            return;
        }
        if (z || (!equals && C6411g.m28008s())) {
            C6405e.m27833a(false, false);
        } else if (!equals) {
        } else {
            C6405e.m27847b(equals2);
        }
    }

    private static void onCrashRestarting() {
        C6404d.m27772a(false);
        C6402b.m27705N();
    }

    private static void onKillProcess(String str, int i, int i2) {
        String str2 = "onKillProcess. SIG: " + i2;
        if (C6405e.m27826a()) {
            C6393a.m27566b("crashsdk", str2);
        } else {
            C6393a.m27563a("crashsdk", str2);
        }
        StringBuilder m27870f = C6405e.m27870f("onKillProcess");
        Locale locale = Locale.US;
        m27870f.insert(0, String.format(locale, "State in disk: '%s'\n", C6402b.m27754p()));
        m27870f.insert(0, String.format(locale, "SIG: %d, fg: %s, exiting: %s, main process: %s, time: %s\n", Integer.valueOf(i2), Boolean.valueOf(C6402b.m27693B()), Boolean.valueOf(C6402b.m27759u()), Boolean.valueOf(C6402b.m27697F()), C6405e.m27891n()));
        m27870f.insert(0, String.format(locale, "Kill PID: %d (%s) by pid: %d (%s) tid: %d (%s)\n", Integer.valueOf(i), C6405e.m27806a(i), Integer.valueOf(Process.myPid()), C6405e.m27806a(Process.myPid()), Integer.valueOf(Process.myTid()), Thread.currentThread().getName()));
        String sb = m27870f.toString();
        if (C6405e.m27826a()) {
            C6393a.m27566b("crashsdk", sb);
        } else {
            C6393a.m27563a("crashsdk", sb);
        }
        if (!C6402b.m27703L()) {
            C6399g.m27620a(new File(str), sb.getBytes());
        }
    }

    private static String onNativeEvent(int i, long j, Object[] objArr) {
        switch (i) {
            case 1:
                return String.valueOf(Runtime.getRuntime().maxMemory());
            case 2:
                return C6405e.m27857d();
            case 3:
                if (objArr != null && objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof String)) {
                    return C6405e.m27809a((String) objArr[0], (String) objArr[1]);
                }
                return null;
            case 4:
                return C6405e.m27873g();
            case 5:
                C6392a.m27541a(true);
                break;
            case 6:
                return C6399g.m27630d();
            case 7:
                C6398f.m27602a(2, new RunnableC6397e(102), 8000L);
                C6405e.m27899r();
                break;
        }
        return null;
    }

    private static int onPreClientCustomLog(String str, String str2, boolean z) {
        C6411g.m27981a();
        C6405e.m27825a(false);
        if (C6405e.m27831a(str, str2, z)) {
            return 0;
        }
        C6405e.m27846b(str, str2, z);
        return 1;
    }

    private static int registerCurrentThread(String str, int i) {
        return C6392a.m27526a(i, str);
    }

    private static int registerInfoCallback(String str, int i, long j, int i2) {
        return C6392a.m27528a(str, i, null, j, i2);
    }

    public static long set(int i, long j) {
        return nativeSet(i, j, null, null);
    }

    public static long set(int i, String str) {
        return nativeSet(i, 0L, str, null);
    }

    public static long set(int i, boolean z) {
        return nativeSet(i, z ? 1L : 0L, null, null);
    }
}
