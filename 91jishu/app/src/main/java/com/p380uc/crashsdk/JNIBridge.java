package com.p380uc.crashsdk;

import android.os.Looper;
import android.os.Process;
import com.p380uc.crashsdk.export.LogType;
import com.p380uc.crashsdk.p381a.C6420a;
import com.p380uc.crashsdk.p381a.C6425f;
import com.p380uc.crashsdk.p381a.C6426g;
import com.p380uc.crashsdk.p381a.RunnableC6424e;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.File;
import java.util.Locale;

/* renamed from: com.uc.crashsdk.JNIBridge */
/* loaded from: classes.dex */
public class JNIBridge {
    private static int addCachedInfo(String str, String str2) {
        return C6419a.m4559b(str, str2);
    }

    private static int addDumpFile(String str, String str2, boolean z, boolean z2, int i, boolean z3) {
        return C6419a.m4567a(str, str2, z, z2, i, z3);
    }

    private static void addHeaderInfo(String str, String str2) {
        C6419a.m4568a(str, str2);
    }

    public static long cmd(int i) {
        return nativeCmd(i, 0L, null, null);
    }

    public static long cmd(int i, String str) {
        return nativeCmd(i, 0L, str, null);
    }

    private static int createCachedInfo(String str, int i, int i2) {
        return C6419a.m4570a(str, i, i2);
    }

    private static boolean generateCustomLog(String str, String str2, long j, String str3, String str4, String str5, String str6) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        return C6432e.m4279a(stringBuffer, str2, j, C6419a.m4556c(str3), C6419a.m4556c(str4), C6419a.m4556c(str5), str6);
    }

    protected static String getCallbackInfo(String str, boolean z) {
        return C6419a.m4565a(str, z);
    }

    private static String getDatasForClientJavaLog(int i, String str) {
        boolean equals = "$all$".equals(str);
        if (i == 1) {
            return equals ? C6419a.m4551h() : C6419a.m4571a(str);
        } else if (i == 2) {
            return equals ? C6419a.m4549j() : C6419a.m4565a(str, true);
        } else if (i == 3) {
            return equals ? C6419a.m4547l() : C6419a.m4560b(str);
        } else if (i != 4) {
            return null;
        } else {
            return C6432e.m4243d(str) ? SdkVersion.MINI_VERSION : "0";
        }
    }

    private static String getJavaStackTrace(Thread thread, int i) {
        if (i != 0 && i == Process.myPid()) {
            thread = Looper.getMainLooper().getThread();
        }
        if (thread != null) {
            return C6432e.m4270a(thread.getStackTrace(), "getJavaStackTrace").toString();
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
        boolean equals = C6432e.m4226h().equals(str2);
        boolean equals2 = LogType.NATIVE_TYPE.equals(str3);
        if (!C6432e.m4322F()) {
            if (equals && equals2) {
                try {
                    C6437f.m4159c(true);
                } catch (Throwable th) {
                    C6426g.m4484a(th);
                }
            }
            str = C6432e.m4286a(str);
        }
        C6431d.m4333a(str, str2, str3);
        if (C6432e.m4322F()) {
            return;
        }
        if (z || (!equals && C6438g.m4096s())) {
            C6432e.m4271a(false, false);
        } else if (!equals) {
        } else {
            C6432e.m4254b(equals2);
        }
    }

    private static void onCrashRestarting() {
        C6431d.m4331a(false);
        C6429b.m4399N();
    }

    private static void onKillProcess(String str, int i, int i2) {
        String str2 = "onKillProcess. SIG: " + i2;
        if (C6432e.m4301a()) {
            C6420a.m4538b("crashsdk", str2);
        } else {
            C6420a.m4541a("crashsdk", str2);
        }
        StringBuilder m4233f = C6432e.m4233f("onKillProcess");
        Locale locale = Locale.US;
        m4233f.insert(0, String.format(locale, "State in disk: '%s'\n", C6429b.m4350p()));
        m4233f.insert(0, String.format(locale, "SIG: %d, fg: %s, exiting: %s, main process: %s, time: %s\n", Integer.valueOf(i2), Boolean.valueOf(C6429b.m4411B()), Boolean.valueOf(C6429b.m4345u()), Boolean.valueOf(C6429b.m4407F()), C6432e.m4212n()));
        m4233f.insert(0, String.format(locale, "Kill PID: %d (%s) by pid: %d (%s) tid: %d (%s)\n", Integer.valueOf(i), C6432e.m4300a(i), Integer.valueOf(Process.myPid()), C6432e.m4300a(Process.myPid()), Integer.valueOf(Process.myTid()), Thread.currentThread().getName()));
        String sb = m4233f.toString();
        if (C6432e.m4301a()) {
            C6420a.m4538b("crashsdk", sb);
        } else {
            C6420a.m4541a("crashsdk", sb);
        }
        if (!C6429b.m4401L()) {
            C6426g.m4489a(new File(str), sb.getBytes());
        }
    }

    private static String onNativeEvent(int i, long j, Object[] objArr) {
        switch (i) {
            case 1:
                return String.valueOf(Runtime.getRuntime().maxMemory());
            case 2:
                return C6432e.m4247d();
            case 3:
                if (objArr != null && objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof String)) {
                    return C6432e.m4282a((String) objArr[0], (String) objArr[1]);
                }
                return null;
            case 4:
                return C6432e.m4231g();
            case 5:
                C6419a.m4563a(true);
                break;
            case 6:
                return C6426g.m4474d();
            case 7:
                C6425f.m4504a(2, new RunnableC6424e(102), 8000L);
                C6432e.m4204r();
                break;
        }
        return null;
    }

    private static int onPreClientCustomLog(String str, String str2, boolean z) {
        C6438g.m4126a();
        C6432e.m4272a(false);
        if (C6432e.m4281a(str, str2, z)) {
            return 0;
        }
        C6432e.m4256b(str, str2, z);
        return 1;
    }

    private static int registerCurrentThread(String str, int i) {
        return C6419a.m4576a(i, str);
    }

    private static int registerInfoCallback(String str, int i, long j, int i2) {
        return C6419a.m4569a(str, i, null, j, i2);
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
