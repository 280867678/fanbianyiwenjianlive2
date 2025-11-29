package com.tencent.bugly.crashreport;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.alipay.sdk.util.C2794j;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.C12198b;
import com.tencent.bugly.CrashModule;
import com.tencent.bugly.crashreport.biz.C12209b;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.BuglyBroadcastReceiver;
import com.tencent.bugly.crashreport.crash.C12231c;
import com.tencent.bugly.crashreport.crash.C12234d;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.crashreport.crash.p356h5.C12239b;
import com.tencent.bugly.crashreport.crash.p356h5.H5JavaScriptInterface;
import com.tencent.bugly.proguard.C12244a;
import com.tencent.bugly.proguard.C12285q;
import com.tencent.bugly.proguard.C12294w;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import java.net.InetAddress;
import java.net.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public class CrashReport {

    /* renamed from: a */
    private static Context f41326a;

    /* loaded from: classes5.dex */
    public static class CrashHandleCallback extends BuglyStrategy.C12196a {
    }

    /* loaded from: classes5.dex */
    public interface WebViewInterface {
        void addJavascriptInterface(H5JavaScriptInterface h5JavaScriptInterface, String str);

        CharSequence getContentDescription();

        String getUrl();

        void loadUrl(String str);

        void setJavaScriptEnabled(boolean z);
    }

    public static void enableBugly(boolean z) {
        C12198b.f41321a = z;
    }

    public static void initCrashReport(Context context) {
        if (context != null) {
            f41326a = context;
            if (C12213a.m30993a(context) != null && "oversea".equals(C12213a.m30993a(context).f41459z)) {
                StrategyBean.f41466b = "http://astat.bugly.qcloud.com/rqd/async";
                StrategyBean.f41467c = "http://astat.bugly.qcloud.com/rqd/async";
            }
            C12198b.m31068a(CrashModule.getInstance());
            C12198b.m31071a(context);
        }
    }

    public static void initCrashReport(Context context, UserStrategy userStrategy) {
        if (context != null) {
            f41326a = context;
            if (C12213a.m30993a(context) != null && "oversea".equals(C12213a.m30993a(context).f41459z)) {
                StrategyBean.f41466b = "http://astat.bugly.qcloud.com/rqd/async";
                StrategyBean.f41467c = "http://astat.bugly.qcloud.com/rqd/async";
            }
            C12198b.m31068a(CrashModule.getInstance());
            C12198b.m31070a(context, userStrategy);
        }
    }

    public static void initCrashReport(Context context, String str, boolean z) {
        initCrashReport(context, str, z, null);
    }

    public static void initCrashReport(Context context, String str, boolean z, UserStrategy userStrategy) {
        if (context != null) {
            if (C12213a.m30993a(context) != null && "oversea".equals(C12213a.m30993a(context).f41459z)) {
                StrategyBean.f41466b = "http://astat.bugly.qcloud.com/rqd/async";
                StrategyBean.f41467c = "http://astat.bugly.qcloud.com/rqd/async";
            }
            f41326a = context;
            C12198b.m31068a(CrashModule.getInstance());
            C12198b.m31069a(context, str, z, userStrategy);
        }
    }

    public static String getBuglyVersion(Context context) {
        if (context != null) {
            return C12213a.m30993a(context).m30984c();
        }
        C12296x.m30570d("Please call with context.", new Object[0]);
        return "unknown";
    }

    public static void testJavaCrash() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not test Java crash because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            C12213a b = C12213a.m30989b();
            if (b != null) {
                b.m30988b(24096);
            }
            throw new RuntimeException("This Crash create for Test! You can go to Bugly see more detail!");
        }
    }

    public static void testNativeCrash() {
        testNativeCrash(false, false, false);
    }

    public static void testNativeCrash(boolean z, boolean z2, boolean z3) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not test native crash because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            C12296x.m30576a("start to create a native crash for test!", new Object[0]);
            C12231c.m30856a().m30847a(z, z2, z3);
        }
    }

    public static void testANRCrash() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not test ANR crash because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            C12296x.m30576a("start to create a anr crash for test!", new Object[0]);
            C12231c.m30856a().m30837j();
        }
    }

    public static void postException(Thread thread, int i, String str, String str2, String str3, Map<String, String> map) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not post crash caught because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            C12234d.m30823a(thread, i, str, str2, str3, map);
        }
    }

    public static void postException(int i, String str, String str2, String str3, Map<String, String> map) {
        postException(Thread.currentThread(), i, str, str2, str3, map);
    }

    public static void postCatchedException(Throwable th) {
        postCatchedException(th, Thread.currentThread(), false);
    }

    public static void postCatchedException(Throwable th, Thread thread) {
        postCatchedException(th, thread, false);
    }

    public static void postCatchedException(Throwable th, Thread thread, boolean z) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not post crash caught because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else if (th == null) {
            C12296x.m30570d("throwable is null, just return", new Object[0]);
        } else {
            if (thread == null) {
                thread = Thread.currentThread();
            }
            C12231c.m30856a().m30849a(thread, th, false, (String) null, (byte[]) null, z);
        }
    }

    public static void closeNativeReport() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not close native report because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            C12231c.m30856a().m30841f();
        }
    }

    public static void startCrashReport() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not start crash report because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.w(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            C12231c.m30856a().m30844c();
        }
    }

    public static void closeCrashReport() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not close crash report because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.w(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            C12231c.m30856a().m30843d();
        }
    }

    public static void closeBugly() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not close bugly because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.w(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else if (f41326a != null) {
            BuglyBroadcastReceiver buglyBroadcastReceiver = BuglyBroadcastReceiver.getInstance();
            if (buglyBroadcastReceiver != null) {
                buglyBroadcastReceiver.unregister(f41326a);
            }
            closeCrashReport();
            C12209b.m31047a(f41326a);
            C12294w a = C12294w.m30584a();
            if (a != null) {
                a.m30581b();
            }
        }
    }

    public static void setUserSceneTag(Context context, int i) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set tag caught because bugly is disable.");
        } else if (context == null) {
            Log.e(C12296x.f41959a, "setTag args context should not be null");
        } else {
            if (i <= 0) {
                C12296x.m30570d("setTag args tagId should > 0", new Object[0]);
            }
            C12213a.m30993a(context).m30994a(i);
            C12296x.m30573b("[param] set user scene tag: %d", Integer.valueOf(i));
        }
    }

    public static int getUserSceneTagId(Context context) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get user scene tag because bugly is disable.");
            return -1;
        } else if (context != null) {
            return C12213a.m30993a(context).m31008H();
        } else {
            Log.e(C12296x.f41959a, "getUserSceneTagId args context should not be null");
            return -1;
        }
    }

    public static String getUserData(Context context, String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get user data because bugly is disable.");
            return "unknown";
        } else if (context == null) {
            Log.e(C12296x.f41959a, "getUserDataValue args context should not be null");
            return "unknown";
        } else if (C12300z.m30532a(str)) {
            return null;
        } else {
            return C12213a.m30993a(context).m30974g(str);
        }
    }

    public static void putUserData(Context context, String str, String str2) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not put user data because bugly is disable.");
        } else if (context == null) {
            Log.w(C12296x.f41959a, "putUserData args context should not be null");
        } else if (str == null) {
            String str3 = str;
            C12296x.m30570d("putUserData args key should not be null or empty", new Object[0]);
        } else if (str2 == null) {
            String str4 = str2;
            C12296x.m30570d("putUserData args value should not be null", new Object[0]);
        } else if (!str.matches("[a-zA-Z[0-9]]+")) {
            C12296x.m30570d("putUserData args key should match [a-zA-Z[0-9]]+  {" + str + C2794j.f5766d, new Object[0]);
        } else {
            if (str2.length() > 200) {
                C12296x.m30570d("user data value length over limit %d, it will be cutted!", 200);
                str2 = str2.substring(0, 200);
            }
            C12213a a = C12213a.m30993a(context);
            if (a.m31011E().contains(str)) {
                NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
                if (nativeCrashHandler != null) {
                    nativeCrashHandler.putKeyValueToNative(str, str2);
                }
                C12213a.m30993a(context).m30986b(str, str2);
                C12296x.m30571c("replace KV %s %s", str, str2);
            } else if (a.m31012D() >= 10) {
                C12296x.m30570d("user data size is over limit %d, it will be cutted!", 10);
            } else {
                if (str.length() > 50) {
                    C12296x.m30570d("user data key length over limit %d , will drop this new key %s", 50, str);
                    str = str.substring(0, 50);
                }
                NativeCrashHandler nativeCrashHandler2 = NativeCrashHandler.getInstance();
                if (nativeCrashHandler2 != null) {
                    nativeCrashHandler2.putKeyValueToNative(str, str2);
                }
                C12213a.m30993a(context).m30986b(str, str2);
                C12296x.m30573b("[param] set user data: %s - %s", str, str2);
            }
        }
    }

    public static String removeUserData(Context context, String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not remove user data because bugly is disable.");
            return "unknown";
        } else if (context == null) {
            Log.e(C12296x.f41959a, "removeUserData args context should not be null");
            return "unknown";
        } else if (C12300z.m30532a(str)) {
            return null;
        } else {
            C12296x.m30573b("[param] remove user data: %s", str);
            return C12213a.m30993a(context).m30976f(str);
        }
    }

    public static Set<String> getAllUserDataKeys(Context context) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get all keys of user data because bugly is disable.");
            return new HashSet();
        } else if (context != null) {
            return C12213a.m30993a(context).m31011E();
        } else {
            Log.e(C12296x.f41959a, "getAllUserDataKeys args context should not be null");
            return new HashSet();
        }
    }

    public static int getUserDatasSize(Context context) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get size of user data because bugly is disable.");
            return -1;
        } else if (context != null) {
            return C12213a.m30993a(context).m31012D();
        } else {
            Log.e(C12296x.f41959a, "getUserDatasSize args context should not be null");
            return -1;
        }
    }

    public static String getAppID() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get App ID because bugly is disable.");
            return "unknown";
        } else if (CrashModule.getInstance().hasInitialized()) {
            return C12213a.m30993a(f41326a).m30977f();
        } else {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return "unknown";
        }
    }

    public static void setUserId(String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set user ID because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            setUserId(f41326a, str);
        }
    }

    public static void setUserId(Context context, String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set user ID because bugly is disable.");
        } else if (context == null) {
            Log.e(C12296x.f41959a, "Context should not be null when bugly has not been initialed!");
        } else if (TextUtils.isEmpty(str)) {
            C12296x.m30570d("userId should not be null", new Object[0]);
        } else {
            if (str.length() > 100) {
                String substring = str.substring(0, 100);
                C12296x.m30570d("userId %s length is over limit %d substring to %s", str, 100, substring);
                str = substring;
            }
            if (!str.equals(C12213a.m30993a(context).m30975g())) {
                C12213a.m30993a(context).m30987b(str);
                C12296x.m30573b("[user] set userId : %s", str);
                NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
                if (nativeCrashHandler != null) {
                    nativeCrashHandler.setNativeUserId(str);
                }
                if (CrashModule.getInstance().hasInitialized()) {
                    C12209b.m31049a();
                }
            }
        }
    }

    public static String getUserId() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get user ID because bugly is disable.");
            return "unknown";
        } else if (CrashModule.getInstance().hasInitialized()) {
            return C12213a.m30993a(f41326a).m30975g();
        } else {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return "unknown";
        }
    }

    public static String getAppVer() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get app version because bugly is disable.");
            return "unknown";
        } else if (CrashModule.getInstance().hasInitialized()) {
            return C12213a.m30993a(f41326a).f41444k;
        } else {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return "unknown";
        }
    }

    public static String getAppChannel() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get App channel because bugly is disable.");
            return "unknown";
        } else if (CrashModule.getInstance().hasInitialized()) {
            return C12213a.m30993a(f41326a).f41446m;
        } else {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return "unknown";
        }
    }

    public static void setContext(Context context) {
        f41326a = context;
    }

    public static boolean isLastSessionCrash() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "The info 'isLastSessionCrash' is not accurate because bugly is disable.");
            return false;
        } else if (CrashModule.getInstance().hasInitialized()) {
            return C12231c.m30856a().m30846b();
        } else {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return false;
        }
    }

    public static void setSdkExtraData(Context context, String str, String str2) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not put SDK extra data because bugly is disable.");
        } else if (context != null && !C12300z.m30532a(str) && !C12300z.m30532a(str2)) {
            C12213a.m30993a(context).m30991a(str, str2);
        }
    }

    public static Map<String, String> getSdkExtraData() {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get SDK extra data because bugly is disable.");
            return new HashMap();
        } else if (CrashModule.getInstance().hasInitialized()) {
            return C12213a.m30993a(f41326a).f41383C;
        } else {
            Log.e(C12296x.f41959a, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return null;
        }
    }

    public static Map<String, String> getSdkExtraData(Context context) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not get SDK extra data because bugly is disable.");
            return new HashMap();
        } else if (context != null) {
            return C12213a.m30993a(context).f41383C;
        } else {
            C12296x.m30570d("Context should not be null.", new Object[0]);
            return null;
        }
    }

    private static void putSdkData(Context context, String str, String str2) {
        if (context != null && !C12300z.m30532a(str) && !C12300z.m30532a(str2)) {
            String replace = str.replace("[a-zA-Z[0-9]]+", "");
            if (replace.length() > 100) {
                Log.w(C12296x.f41959a, String.format("putSdkData key length over limit %d, will be cutted.", 50));
                replace = replace.substring(0, 50);
            }
            if (str2.length() > 500) {
                Log.w(C12296x.f41959a, String.format("putSdkData value length over limit %d, will be cutted!", 200));
                str2 = str2.substring(0, 200);
            }
            C12213a.m30993a(context).m30982c(replace, str2);
            C12296x.m30573b(String.format("[param] putSdkData data: %s - %s", replace, str2), new Object[0]);
        }
    }

    public static void setIsAppForeground(Context context, boolean z) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set 'isAppForeground' because bugly is disable.");
        } else if (context == null) {
            C12296x.m30570d("Context should not be null.", new Object[0]);
        } else {
            if (z) {
                C12296x.m30571c("App is in foreground.", new Object[0]);
            } else {
                C12296x.m30571c("App is in background.", new Object[0]);
            }
            C12213a.m30993a(context).m30990a(z);
        }
    }

    public static void setIsDevelopmentDevice(Context context, boolean z) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set 'isDevelopmentDevice' because bugly is disable.");
        } else if (context == null) {
            C12296x.m30570d("Context should not be null.", new Object[0]);
        } else {
            if (z) {
                C12296x.m30571c("This is a development device.", new Object[0]);
            } else {
                C12296x.m30571c("This is not a development device.", new Object[0]);
            }
            C12213a.m30993a(context).f41381A = z;
        }
    }

    public static void setSessionIntervalMills(long j) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set 'SessionIntervalMills' because bugly is disable.");
        } else {
            C12209b.m31048a(j);
        }
    }

    public static void setAppVersion(Context context, String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set App version because bugly is disable.");
        } else if (context == null) {
            Log.w(C12296x.f41959a, "setAppVersion args context should not be null");
        } else if (str == null) {
            Log.w(C12296x.f41959a, "App version is null, will not set");
        } else {
            C12213a.m30993a(context).f41444k = str;
            NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
            if (nativeCrashHandler != null) {
                nativeCrashHandler.setNativeAppVersion(str);
            }
        }
    }

    public static void setAppChannel(Context context, String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set App channel because Bugly is disable.");
        } else if (context == null) {
            Log.w(C12296x.f41959a, "setAppChannel args context should not be null");
        } else if (str == null) {
            Log.w(C12296x.f41959a, "App channel is null, will not set");
        } else {
            C12213a.m30993a(context).f41446m = str;
            NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
            if (nativeCrashHandler != null) {
                nativeCrashHandler.setNativeAppChannel(str);
            }
        }
    }

    public static void setAppPackage(Context context, String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set App package because bugly is disable.");
        } else if (context == null) {
            Log.w(C12296x.f41959a, "setAppPackage args context should not be null");
        } else if (str == null) {
            Log.w(C12296x.f41959a, "App package is null, will not set");
        } else {
            C12213a.m30993a(context).f41436c = str;
            NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
            if (nativeCrashHandler != null) {
                nativeCrashHandler.setNativeAppPackage(str);
            }
        }
    }

    public static void setCrashFilter(String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set App package because bugly is disable.");
            return;
        }
        String str2 = C12296x.f41959a;
        Log.i(str2, "Set crash stack filter: " + str);
        C12231c.f41615n = str;
    }

    public static void setCrashRegularFilter(String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set App package because bugly is disable.");
            return;
        }
        String str2 = C12296x.f41959a;
        Log.i(str2, "Set crash stack filter: " + str);
        C12231c.f41616o = str;
    }

    public static void setHandleNativeCrashInJava(boolean z) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set App package because bugly is disable.");
            return;
        }
        String str = C12296x.f41959a;
        Log.i(str, "Should handle native crash in Java profile after handled in native profile: " + z);
        NativeCrashHandler.setShouldHandleInJava(z);
    }

    public static void setBuglyDbName(String str) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set DB name because bugly is disable.");
            return;
        }
        String str2 = C12296x.f41959a;
        Log.i(str2, "Set Bugly DB name: " + str);
        C12285q.f41893a = str;
    }

    public static void enableObtainId(Context context, boolean z) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set DB name because bugly is disable.");
        } else if (context == null) {
            Log.w(C12296x.f41959a, "enableObtainId args context should not be null");
        } else {
            String str = C12296x.f41959a;
            Log.i(str, "Enable identification obtaining? " + z);
            C12213a.m30993a(context).m30985b(z);
        }
    }

    public static void setAuditEnable(Context context, boolean z) {
        if (!C12198b.f41321a) {
            Log.w(C12296x.f41959a, "Can not set App package because bugly is disable.");
        } else if (context == null) {
            Log.w(C12296x.f41959a, "setAppPackage args context should not be null");
        } else {
            String str = C12296x.f41959a;
            Log.i(str, "Set audit enable: " + z);
            C12213a.m30993a(context).f41384D = z;
        }
    }

    public static void setServerUrl(String str) {
        if (C12300z.m30532a(str) || !C12300z.m30506c(str)) {
            Log.i(C12296x.f41959a, "URL is invalid.");
            return;
        }
        C12216a.m30910a(str);
        StrategyBean.f41466b = str;
        StrategyBean.f41467c = str;
    }

    public static boolean setJavascriptMonitor(WebView webView, boolean z) {
        return setJavascriptMonitor(webView, z, false);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static boolean setJavascriptMonitor(final WebView webView, boolean z, boolean z2) {
        if (webView != null) {
            return setJavascriptMonitor(new WebViewInterface() { // from class: com.tencent.bugly.crashreport.CrashReport.1
                @Override // com.tencent.bugly.crashreport.CrashReport.WebViewInterface
                public final String getUrl() {
                    return webView.getUrl();
                }

                @Override // com.tencent.bugly.crashreport.CrashReport.WebViewInterface
                public final void setJavaScriptEnabled(boolean z3) {
                    WebSettings settings = webView.getSettings();
                    if (!settings.getJavaScriptEnabled()) {
                        settings.setJavaScriptEnabled(true);
                    }
                }

                @Override // com.tencent.bugly.crashreport.CrashReport.WebViewInterface
                public final void loadUrl(String str) {
                    webView.loadUrl(str);
                }

                @Override // com.tencent.bugly.crashreport.CrashReport.WebViewInterface
                public final void addJavascriptInterface(H5JavaScriptInterface h5JavaScriptInterface, String str) {
                    webView.addJavascriptInterface(h5JavaScriptInterface, str);
                }

                @Override // com.tencent.bugly.crashreport.CrashReport.WebViewInterface
                public final CharSequence getContentDescription() {
                    return webView.getContentDescription();
                }
            }, z, z2);
        }
        Log.w(C12296x.f41959a, "WebView is null.");
        return false;
    }

    public static boolean setJavascriptMonitor(WebViewInterface webViewInterface, boolean z) {
        return setJavascriptMonitor(webViewInterface, z, false);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static boolean setJavascriptMonitor(WebViewInterface webViewInterface, boolean z, boolean z2) {
        if (webViewInterface == null) {
            Log.w(C12296x.f41959a, "WebViewInterface is null.");
            return false;
        } else if (!CrashModule.getInstance().hasInitialized()) {
            C12296x.m30569e("CrashReport has not been initialed! please to call method 'initCrashReport' first!", new Object[0]);
            return false;
        } else {
            C12296x.m30576a("Set Javascript exception monitor of webview.", new Object[0]);
            if (!C12198b.f41321a) {
                Log.w(C12296x.f41959a, "Can not set JavaScript monitor because bugly is disable.");
                return false;
            }
            C12296x.m30571c("URL of webview is %s", webViewInterface.getUrl());
            if (z2 || Build.VERSION.SDK_INT >= 19) {
                C12296x.m30576a("Enable the javascript needed by webview monitor.", new Object[0]);
                webViewInterface.setJavaScriptEnabled(true);
                H5JavaScriptInterface h5JavaScriptInterface = H5JavaScriptInterface.getInstance(webViewInterface);
                if (h5JavaScriptInterface != null) {
                    C12296x.m30576a("Add a secure javascript interface to the webview.", new Object[0]);
                    webViewInterface.addJavascriptInterface(h5JavaScriptInterface, "exceptionUploader");
                }
                if (z) {
                    C12296x.m30576a("Inject bugly.js(v%s) to the webview.", C12239b.m30811b());
                    String a = C12239b.m30812a();
                    if (a == null) {
                        C12296x.m30569e("Failed to inject Bugly.js.", C12239b.m30811b());
                        return false;
                    }
                    webViewInterface.loadUrl("javascript:" + a);
                }
                return true;
            }
            C12296x.m30569e("This interface is only available for Android 4.4 or later.", new Object[0]);
            return false;
        }
    }

    public static void setHttpProxy(String str, int i) {
        C12244a.m30780a(str, i);
    }

    public static void setHttpProxy(InetAddress inetAddress, int i) {
        C12244a.m30779a(inetAddress, i);
    }

    public static Proxy getHttpProxy() {
        return C12244a.m30773b();
    }

    /* loaded from: classes5.dex */
    public static class UserStrategy extends BuglyStrategy {

        /* renamed from: c */
        private CrashHandleCallback f41328c;

        public UserStrategy(Context context) {
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized void setCallBackType(int i) {
            this.f41298a = i;
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized int getCallBackType() {
            return this.f41298a;
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized void setCloseErrorCallback(boolean z) {
            this.f41299b = z;
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized boolean getCloseErrorCallback() {
            return this.f41299b;
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized CrashHandleCallback getCrashHandleCallback() {
            return this.f41328c;
        }

        public synchronized void setCrashHandleCallback(CrashHandleCallback crashHandleCallback) {
            this.f41328c = crashHandleCallback;
        }
    }
}
