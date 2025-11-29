package com.p385uc.crashsdk;

import android.os.Looper;
import android.os.Process;
import com.p385uc.crashsdk.export.LogType;
import com.p385uc.crashsdk.p386a.C6762a;
import com.p385uc.crashsdk.p386a.C6767f;
import com.p385uc.crashsdk.p386a.C6768g;
import com.p385uc.crashsdk.p386a.RunnableC6766e;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.File;
import java.util.Locale;

/* renamed from: com.uc.crashsdk.JNIBridge */
/* loaded from: classes.dex */
public class JNIBridge {
    private static int addCachedInfo(String str, String str2) {
        return C6761a.m4688b(str, str2);
    }

    private static int addDumpFile(String str, String str2, boolean z, boolean z2, int i, boolean z3) {
        return C6761a.m4696a(str, str2, z, z2, i, z3);
    }

    private static void addHeaderInfo(String str, String str2) {
        C6761a.m4697a(str, str2);
    }

    public static long cmd(int i) {
        return nativeCmd(i, 0L, null, null);
    }

    public static long cmd(int i, String str) {
        return nativeCmd(i, 0L, str, null);
    }

    private static int createCachedInfo(String str, int i, int i2) {
        return C6761a.m4699a(str, i, i2);
    }

    private static boolean generateCustomLog(String str, String str2, long j, String str3, String str4, String str5, String str6) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        return C6774e.m4408a(stringBuffer, str2, j, C6761a.m4685c(str3), C6761a.m4685c(str4), C6761a.m4685c(str5), str6);
    }

    protected static String getCallbackInfo(String str, boolean z) {
        return C6761a.m4694a(str, z);
    }

    private static String getDatasForClientJavaLog(int i, String str) {
        boolean equals = "$all$".equals(str);
        if (i == 1) {
            return equals ? C6761a.m4680h() : C6761a.m4700a(str);
        } else if (i == 2) {
            return equals ? C6761a.m4678j() : C6761a.m4694a(str, true);
        } else if (i == 3) {
            return equals ? C6761a.m4676l() : C6761a.m4689b(str);
        } else if (i != 4) {
            return null;
        } else {
            return C6774e.m4372d(str) ? SdkVersion.MINI_VERSION : "0";
        }
    }

    private static String getJavaStackTrace(Thread thread, int i) {
        if (i != 0 && i == Process.myPid()) {
            thread = Looper.getMainLooper().getThread();
        }
        if (thread != null) {
            return C6774e.m4399a(thread.getStackTrace(), "getJavaStackTrace").toString();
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
        boolean equals = C6774e.m4355h().equals(str2);
        boolean equals2 = LogType.NATIVE_TYPE.equals(str3);
        if (!C6774e.m4451F()) {
            if (equals && equals2) {
                try {
                    C6779f.m4288c(true);
                } catch (Throwable th) {
                    C6768g.m4613a(th);
                }
            }
            str = C6774e.m4415a(str);
        }
        C6773d.m4462a(str, str2, str3);
        if (C6774e.m4451F()) {
            return;
        }
        if (z || (!equals && C6780g.m4225s())) {
            C6774e.m4400a(false, false);
        } else if (!equals) {
        } else {
            C6774e.m4383b(equals2);
        }
    }

    private static void onCrashRestarting() {
        C6773d.m4460a(false);
        C6771b.m4528N();
    }

    private static void onKillProcess(String str, int i, int i2) {
        String str2 = "onKillProcess. SIG: " + i2;
        if (C6774e.m4430a()) {
            C6762a.m4667b("crashsdk", str2);
        } else {
            C6762a.m4670a("crashsdk", str2);
        }
        StringBuilder m4362f = C6774e.m4362f("onKillProcess");
        Locale locale = Locale.US;
        m4362f.insert(0, String.format(locale, "State in disk: '%s'\n", C6771b.m4479p()));
        m4362f.insert(0, String.format(locale, "SIG: %d, fg: %s, exiting: %s, main process: %s, time: %s\n", Integer.valueOf(i2), Boolean.valueOf(C6771b.m4540B()), Boolean.valueOf(C6771b.m4474u()), Boolean.valueOf(C6771b.m4536F()), C6774e.m4341n()));
        m4362f.insert(0, String.format(locale, "Kill PID: %d (%s) by pid: %d (%s) tid: %d (%s)\n", Integer.valueOf(i), C6774e.m4429a(i), Integer.valueOf(Process.myPid()), C6774e.m4429a(Process.myPid()), Integer.valueOf(Process.myTid()), Thread.currentThread().getName()));
        String sb = m4362f.toString();
        if (C6774e.m4430a()) {
            C6762a.m4667b("crashsdk", sb);
        } else {
            C6762a.m4670a("crashsdk", sb);
        }
        if (!C6771b.m4530L()) {
            C6768g.m4618a(new File(str), sb.getBytes());
        }
    }

    private static String onNativeEvent(int i, long j, Object[] objArr) {
        switch (i) {
            case 1:
                return String.valueOf(Runtime.getRuntime().maxMemory());
            case 2:
                return C6774e.m4376d();
            case 3:
                if (objArr != null && objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof String)) {
                    return C6774e.m4411a((String) objArr[0], (String) objArr[1]);
                }
                return null;
            case 4:
                return C6774e.m4360g();
            case 5:
                C6761a.m4692a(true);
                break;
            case 6:
                return C6768g.m4603d();
            case 7:
                C6767f.m4633a(2, new RunnableC6766e(102), 8000L);
                C6774e.m4333r();
                break;
        }
        return null;
    }

    private static int onPreClientCustomLog(String str, String str2, boolean z) {
        C6780g.m4255a();
        C6774e.m4401a(false);
        if (C6774e.m4410a(str, str2, z)) {
            return 0;
        }
        C6774e.m4385b(str, str2, z);
        return 1;
    }

    private static int registerCurrentThread(String str, int i) {
        return C6761a.m4705a(i, str);
    }

    private static int registerInfoCallback(String str, int i, long j, int i2) {
        return C6761a.m4698a(str, i, null, j, i2);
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
