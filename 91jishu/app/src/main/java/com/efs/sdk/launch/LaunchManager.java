package com.efs.sdk.launch;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;

/* loaded from: classes.dex */
public class LaunchManager {
    public static final String APP_ATTACH_BASE_CONTEXT = "app_attachBaseContext";
    public static final String APP_CONSTRUCT = "app_<init>";
    public static final String APP_ON_CREATE = "app_onCreate";
    public static final String PAGE_ON_CREATE = "page_onCreate";
    public static final String PAGE_ON_RESUME = "page_onResume";
    public static final String PAGE_ON_RE_START = "page_onReStart";
    public static final String PAGE_ON_START = "page_onStart";
    public static final String PAGE_ON_STOP = "page_onStop";
    public static final String PAGE_ON_WINDOW = "page_on_window";

    /* renamed from: a */
    private static LaunchConfigManager f15327a = null;

    /* renamed from: b */
    private static Context f15328b = null;

    /* renamed from: c */
    private static EfsReporter f15329c = null;

    /* renamed from: d */
    private static boolean f15330d = false;
    public static boolean isDebug = true;

    public static LaunchConfigManager getLaunchConfigManager() {
        return f15327a;
    }

    public static EfsReporter getReporter() {
        return f15329c;
    }

    public static void init(Context context, EfsReporter efsReporter) {
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    Log.e("LaunchManager", "init launch manager error! parameter is null!");
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        final Context applicationContext = context.getApplicationContext();
        if (!C4148c.m12491e(applicationContext)) {
            if (!isDebug) {
                return;
            }
            Log.e("LaunchManager", "Non main process !");
        } else if (isInit()) {
            if (!isDebug) {
                return;
            }
            Log.e("LaunchManager", "invalid init ！");
        } else {
            f15328b = context.getApplicationContext();
            f15329c = efsReporter;
            f15327a = new LaunchConfigManager(context, efsReporter);
            f15330d = true;
            C4145a.m12504a(new Runnable() { // from class: com.efs.sdk.launch.LaunchManager.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C4147b.m12501a(applicationContext, (String) null);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            });
        }
    }

    public static boolean isInit() {
        return f15330d;
    }

    public static void onTraceApp(Application application, String str, boolean z) {
        if (application != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (str.equals(APP_ATTACH_BASE_CONTEXT) || Looper.getMainLooper() == Looper.myLooper()) {
                        C4147b.m12499a(str, z);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        Log.e("LaunchManager", "Non main thread ！");
                        return;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (isDebug) {
            Log.e("LaunchManager", "--->>> onTrace parameter is Illegal !");
        }
    }

    public static void onTraceBegin(Context context, String str, long j) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    context.getApplicationContext();
                    if (Looper.getMainLooper() != Looper.myLooper()) {
                        if (!isDebug) {
                            return;
                        }
                        Log.e("LaunchManager", "Non main thread ！");
                        return;
                    } else if (str.length() <= 10) {
                        C4147b.m12500a(str, j);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        Log.e("LaunchManager", "--->>> method name over length !");
                        return;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (isDebug) {
            Log.e("LaunchManager", "--->>> onTraceBegin parameter is Illegal !");
        }
    }

    public static void onTraceEnd(Context context, String str, long j) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    context.getApplicationContext();
                    if (Looper.getMainLooper() != Looper.myLooper()) {
                        if (!isDebug) {
                            return;
                        }
                        Log.e("LaunchManager", "Non main thread ！");
                        return;
                    } else if (str.length() <= 10) {
                        C4147b.m12497b(str, j);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        Log.e("LaunchManager", "--->>> method name over length !");
                        return;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (isDebug) {
            Log.e("LaunchManager", "--->>> onTraceBegin parameter is Illegal !");
        }
    }

    public static void onTracePage(Activity activity, String str, boolean z) {
        if (activity != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    activity.getApplicationContext();
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        C4147b.m12503a(activity, str, z);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        Log.e("LaunchManager", "Non main thread ！");
                        return;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (isDebug) {
            Log.e("LaunchManager", "--->>> onTrace parameter is Illegal !");
        }
    }

    public static void sendLaunchCache(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C4147b.m12501a(context, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
