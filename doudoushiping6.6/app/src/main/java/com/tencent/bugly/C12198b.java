package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.crashreport.biz.C12209b;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.proguard.AbstractC12282o;
import com.tencent.bugly.proguard.C12279n;
import com.tencent.bugly.proguard.C12283p;
import com.tencent.bugly.proguard.C12289u;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12297y;
import com.tencent.bugly.proguard.C12300z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.bugly.b */
/* loaded from: classes5.dex */
public final class C12198b {

    /* renamed from: a */
    public static boolean f41321a = true;

    /* renamed from: b */
    public static List<AbstractC12197a> f41322b = new ArrayList();

    /* renamed from: c */
    public static boolean f41323c;

    /* renamed from: d */
    private static C12283p f41324d;

    /* renamed from: e */
    private static boolean f41325e;

    /* renamed from: a */
    private static boolean m31067a(C12213a aVar) {
        List<String> list = aVar.f41449p;
        aVar.getClass();
        return list != null && list.contains("bugly");
    }

    /* renamed from: a */
    public static synchronized void m31071a(Context context) {
        synchronized (C12198b.class) {
            m31070a(context, null);
        }
    }

    /* renamed from: a */
    public static synchronized void m31070a(Context context, BuglyStrategy buglyStrategy) {
        synchronized (C12198b.class) {
            if (f41325e) {
                C12296x.m30570d("[init] initial Multi-times, ignore this.", new Object[0]);
            } else if (context == null) {
                Log.w(C12296x.f41959a, "[init] context of init() is null, check it.");
            } else {
                C12213a a = C12213a.m30993a(context);
                if (m31067a(a)) {
                    f41321a = false;
                    return;
                }
                String f = a.m30977f();
                if (f == null) {
                    Log.e(C12296x.f41959a, "[init] meta data of BUGLY_APPID in AndroidManifest.xml should be set.");
                } else {
                    m31069a(context, f, a.f41455v, buglyStrategy);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m31069a(Context context, String str, boolean z, BuglyStrategy buglyStrategy) {
        byte[] bArr;
        synchronized (C12198b.class) {
            if (f41325e) {
                C12296x.m30570d("[init] initial Multi-times, ignore this.", new Object[0]);
            } else if (context == null) {
                Log.w(C12296x.f41959a, "[init] context is null, check it.");
            } else if (str == null) {
                Log.e(C12296x.f41959a, "init arg 'crashReportAppID' should not be null!");
            } else {
                f41325e = true;
                if (z) {
                    f41323c = true;
                    C12296x.f41960b = true;
                    C12296x.m30570d("Bugly debug模式开启，请在发布时把isDebug关闭。 -- Running in debug model for 'isDebug' is enabled. Please disable it when you release.", new Object[0]);
                    C12296x.m30569e("--------------------------------------------------------------------------------------------", new Object[0]);
                    C12296x.m30570d("Bugly debug模式将有以下行为特性 -- The following list shows the behaviour of debug model: ", new Object[0]);
                    C12296x.m30570d("[1] 输出详细的Bugly SDK的Log -- More detailed log of Bugly SDK will be output to logcat;", new Object[0]);
                    C12296x.m30570d("[2] 每一条Crash都会被立即上报 -- Every crash caught by Bugly will be uploaded immediately.", new Object[0]);
                    C12296x.m30570d("[3] 自定义日志将会在Logcat中输出 -- Custom log will be output to logcat.", new Object[0]);
                    C12296x.m30569e("--------------------------------------------------------------------------------------------", new Object[0]);
                    C12296x.m30573b("[init] Open debug mode of Bugly.", new Object[0]);
                }
                C12296x.m30576a(" crash report start initializing...", new Object[0]);
                C12296x.m30573b("[init] Bugly start initializing...", new Object[0]);
                C12296x.m30576a("[init] Bugly complete version: v%s", "3.2.1");
                Context a = C12300z.m30546a(context);
                C12213a a2 = C12213a.m30993a(a);
                a2.m30961t();
                C12297y.m30566a(a);
                f41324d = C12283p.m30653a(a, f41322b);
                C12289u.m30613a(a);
                C12216a a3 = C12216a.m30915a(a, f41322b);
                C12279n a4 = C12279n.m30673a(a);
                if (m31067a(a2)) {
                    f41321a = false;
                    return;
                }
                a2.m30992a(str);
                C12296x.m30576a("[param] Set APP ID:%s", str);
                if (buglyStrategy != null) {
                    String appVersion = buglyStrategy.getAppVersion();
                    if (!TextUtils.isEmpty(appVersion)) {
                        if (appVersion.length() > 100) {
                            String substring = appVersion.substring(0, 100);
                            C12296x.m30570d("appVersion %s length is over limit %d substring to %s", appVersion, 100, substring);
                            appVersion = substring;
                        }
                        a2.f41444k = appVersion;
                        C12296x.m30576a("[param] Set App version: %s", buglyStrategy.getAppVersion());
                    }
                    try {
                        if (buglyStrategy.isReplaceOldChannel()) {
                            String appChannel = buglyStrategy.getAppChannel();
                            if (!TextUtils.isEmpty(appChannel)) {
                                if (appChannel.length() > 100) {
                                    String substring2 = appChannel.substring(0, 100);
                                    C12296x.m30570d("appChannel %s length is over limit %d substring to %s", appChannel, 100, substring2);
                                    appChannel = substring2;
                                }
                                f41324d.m30654a(556, "app_channel", appChannel.getBytes(), (AbstractC12282o) null, false);
                                a2.f41446m = appChannel;
                            }
                        } else {
                            Map<String, byte[]> a5 = f41324d.m30658a(556, (AbstractC12282o) null, true);
                            if (!(a5 == null || (bArr = a5.get("app_channel")) == null)) {
                                a2.f41446m = new String(bArr);
                            }
                        }
                        C12296x.m30576a("[param] Set App channel: %s", a2.f41446m);
                    } catch (Exception e) {
                        if (f41323c) {
                            e.printStackTrace();
                        }
                    }
                    String appPackageName = buglyStrategy.getAppPackageName();
                    if (!TextUtils.isEmpty(appPackageName)) {
                        if (appPackageName.length() > 100) {
                            String substring3 = appPackageName.substring(0, 100);
                            C12296x.m30570d("appPackageName %s length is over limit %d substring to %s", appPackageName, 100, substring3);
                            appPackageName = substring3;
                        }
                        a2.f41436c = appPackageName;
                        C12296x.m30576a("[param] Set App package: %s", buglyStrategy.getAppPackageName());
                    }
                    String deviceID = buglyStrategy.getDeviceID();
                    if (deviceID != null) {
                        if (deviceID.length() > 100) {
                            String substring4 = deviceID.substring(0, 100);
                            C12296x.m30570d("deviceId %s length is over limit %d substring to %s", deviceID, 100, substring4);
                            deviceID = substring4;
                        }
                        a2.m30983c(deviceID);
                        C12296x.m30576a("[param] Set device ID: %s", deviceID);
                    }
                    a2.f41438e = buglyStrategy.isUploadProcess();
                    C12297y.f41962a = buglyStrategy.isBuglyLogUpload();
                }
                for (int i = 0; i < f41322b.size(); i++) {
                    if (a4.m30676a(f41322b.get(i).f41320id)) {
                        f41322b.get(i).init(a, z, buglyStrategy);
                    }
                }
                C12209b.m31046a(a, buglyStrategy);
                a3.m30916a(buglyStrategy != null ? buglyStrategy.getAppReportDelay() : 0L);
                C12296x.m30573b("[init] Bugly initialization finished.", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m31068a(AbstractC12197a aVar) {
        synchronized (C12198b.class) {
            if (!f41322b.contains(aVar)) {
                f41322b.add(aVar);
            }
        }
    }
}
