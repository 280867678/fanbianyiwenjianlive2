package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.crashreport.biz.C3884b;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.proguard.AbstractC3957o;
import com.tencent.bugly.proguard.C3954n;
import com.tencent.bugly.proguard.C3958p;
import com.tencent.bugly.proguard.C3965u;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3972y;
import com.tencent.bugly.proguard.C3975z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.b */
/* loaded from: classes.dex */
public final class C3874b {

    /* renamed from: a */
    public static boolean f17999a = true;

    /* renamed from: b */
    public static List<AbstractC3873a> f18000b = new ArrayList();

    /* renamed from: c */
    public static boolean f18001c;

    /* renamed from: d */
    private static C3958p f18002d;

    /* renamed from: e */
    private static boolean f18003e;

    /* renamed from: a */
    private static boolean m6317a(C3888a aVar) {
        List<String> list = aVar.f18113o;
        aVar.getClass();
        return list != null && list.contains("bugly");
    }

    /* renamed from: a */
    public static synchronized void m6321a(Context context) {
        synchronized (C3874b.class) {
            m6320a(context, null);
        }
    }

    /* renamed from: a */
    public static synchronized void m6320a(Context context, BuglyStrategy buglyStrategy) {
        synchronized (C3874b.class) {
            if (f18003e) {
                C3971x.m5865d("[init] initial Multi-times, ignore this.", new Object[0]);
            } else if (context == null) {
                Log.w(C3971x.f18608a, "[init] context of init() is null, check it.");
            } else {
                C3888a a = C3888a.m6262a(context);
                if (m6317a(a)) {
                    f17999a = false;
                    return;
                }
                String f = a.m6246f();
                if (f == null) {
                    Log.e(C3971x.f18608a, "[init] meta data of BUGLY_APPID in AndroidManifest.xml should be set.");
                } else {
                    m6319a(context, f, a.f18119u, buglyStrategy);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m6319a(Context context, String str, boolean z, BuglyStrategy buglyStrategy) {
        byte[] bArr;
        synchronized (C3874b.class) {
            if (f18003e) {
                C3971x.m5865d("[init] initial Multi-times, ignore this.", new Object[0]);
            } else if (context == null) {
                Log.w(C3971x.f18608a, "[init] context is null, check it.");
            } else if (str == null) {
                Log.e(C3971x.f18608a, "init arg 'crashReportAppID' should not be null!");
            } else {
                f18003e = true;
                if (z) {
                    f18001c = true;
                    C3971x.f18609b = true;
                    C3971x.m5865d("Bugly debug模式开启，请在发布时把isDebug关闭。 -- Running in debug model for 'isDebug' is enabled. Please disable it when you release.", new Object[0]);
                    C3971x.m5864e("--------------------------------------------------------------------------------------------", new Object[0]);
                    C3971x.m5865d("Bugly debug模式将有以下行为特性 -- The following list shows the behaviour of debug model: ", new Object[0]);
                    C3971x.m5865d("[1] 输出详细的Bugly SDK的Log -- More detailed log of Bugly SDK will be output to logcat;", new Object[0]);
                    C3971x.m5865d("[2] 每一条Crash都会被立即上报 -- Every crash caught by Bugly will be uploaded immediately.", new Object[0]);
                    C3971x.m5865d("[3] 自定义日志将会在Logcat中输出 -- Custom log will be output to logcat.", new Object[0]);
                    C3971x.m5864e("--------------------------------------------------------------------------------------------", new Object[0]);
                    C3971x.m5868b("[init] Open debug mode of Bugly.", new Object[0]);
                }
                C3971x.m5871a(" crash report start initializing...", new Object[0]);
                C3971x.m5868b("[init] Bugly start initializing...", new Object[0]);
                C3971x.m5871a("[init] Bugly complete version: v%s", "3.4.4");
                Context a = C3975z.m5843a(context);
                C3888a a2 = C3888a.m6262a(a);
                a2.m6233p();
                C3972y.m5861a(a);
                f18002d = C3958p.m5930a(a, f18000b);
                C3965u.m5892a(a);
                C3891a a3 = C3891a.m6194a(a, f18000b);
                C3954n a4 = C3954n.m5949a(a);
                if (m6317a(a2)) {
                    f17999a = false;
                    return;
                }
                a2.m6261a(str);
                C3971x.m5871a("[param] Set APP ID:%s", str);
                if (buglyStrategy != null) {
                    String appVersion = buglyStrategy.getAppVersion();
                    if (!TextUtils.isEmpty(appVersion)) {
                        if (appVersion.length() > 100) {
                            String substring = appVersion.substring(0, 100);
                            C3971x.m5865d("appVersion %s length is over limit %d substring to %s", appVersion, 100, substring);
                            appVersion = substring;
                        }
                        a2.f18108j = appVersion;
                        C3971x.m5871a("[param] Set App version: %s", buglyStrategy.getAppVersion());
                    }
                    try {
                        if (buglyStrategy.isReplaceOldChannel()) {
                            String appChannel = buglyStrategy.getAppChannel();
                            if (!TextUtils.isEmpty(appChannel)) {
                                if (appChannel.length() > 100) {
                                    String substring2 = appChannel.substring(0, 100);
                                    C3971x.m5865d("appChannel %s length is over limit %d substring to %s", appChannel, 100, substring2);
                                    appChannel = substring2;
                                }
                                f18002d.m5931a(556, "app_channel", appChannel.getBytes(), (AbstractC3957o) null, false);
                                a2.f18110l = appChannel;
                            }
                        } else {
                            Map<String, byte[]> a5 = f18002d.m5934a(556, (AbstractC3957o) null, true);
                            if (!(a5 == null || (bArr = a5.get("app_channel")) == null)) {
                                a2.f18110l = new String(bArr);
                            }
                        }
                        C3971x.m5871a("[param] Set App channel: %s", a2.f18110l);
                    } catch (Exception e) {
                        if (f18001c) {
                            e.printStackTrace();
                        }
                    }
                    String appPackageName = buglyStrategy.getAppPackageName();
                    if (!TextUtils.isEmpty(appPackageName)) {
                        if (appPackageName.length() > 100) {
                            String substring3 = appPackageName.substring(0, 100);
                            C3971x.m5865d("appPackageName %s length is over limit %d substring to %s", appPackageName, 100, substring3);
                            appPackageName = substring3;
                        }
                        a2.f18101c = appPackageName;
                        C3971x.m5871a("[param] Set App package: %s", buglyStrategy.getAppPackageName());
                    }
                    String deviceID = buglyStrategy.getDeviceID();
                    if (deviceID != null) {
                        if (deviceID.length() > 100) {
                            String substring4 = deviceID.substring(0, 100);
                            C3971x.m5865d("deviceId %s length is over limit %d substring to %s", deviceID, 100, substring4);
                            deviceID = substring4;
                        }
                        a2.m6252c(deviceID);
                        C3971x.m5871a("[param] Set device ID: %s", deviceID);
                    }
                    String deviceModel = buglyStrategy.getDeviceModel();
                    if (deviceModel != null) {
                        a2.m6249d(deviceModel);
                        C3971x.m5871a("[param] Set device model: %s", deviceModel);
                    }
                    a2.f18103e = buglyStrategy.isUploadProcess();
                    C3972y.f18611a = buglyStrategy.isBuglyLogUpload();
                }
                for (int i = 0; i < f18000b.size(); i++) {
                    if (a4.m5952a(f18000b.get(i).f17998id)) {
                        f18000b.get(i).init(a, z, buglyStrategy);
                    }
                }
                C3884b.m6296a(a, buglyStrategy);
                a3.m6195a(buglyStrategy != null ? buglyStrategy.getAppReportDelay() : 0L);
                C3971x.m5868b("[init] Bugly initialization finished.", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m6318a(AbstractC3873a aVar) {
        synchronized (C3874b.class) {
            if (!f18000b.contains(aVar)) {
                f18000b.add(aVar);
            }
        }
    }
}
