package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import java.lang.ref.WeakReference;

/* renamed from: com.amap.api.a.a.jh */
/* loaded from: classes.dex */
public class MarkInfoManager {

    /* renamed from: a */
    static WeakReference<LogConfig> f10329a;

    /* renamed from: a */
    public static void m14372a(final String str, final Context context) {
        SDKLogHandler.m14806d().submit(new Runnable() { // from class: com.amap.api.a.a.jh.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (MarkInfoManager.class) {
                    String a = MD5.m14933a(C2109gm.m14882a(str));
                    LogConfig a2 = C2170jn.m14336a(MarkInfoManager.f10329a);
                    C2170jn.m14339a(context, a2, Log.f9998j, 50, 102400, Constants.VIA_REPORT_TYPE_SHARE_TO_QQ);
                    if (a2.f10324e == null) {
                        a2.f10324e = new Base64EncryptProcessor(new RSAAESEncryptProcessor(new GZipEncryptProcessor()));
                    }
                    String a3 = C2109gm.m14889a(System.currentTimeMillis(), "yyyyMMdd HH:mm:ss");
                    LogEngine.m14374a(a, C2109gm.m14882a(" \"timestamp\":\"" + a3 + "\",\"details\":" + str), a2);
                }
            }
        });
    }

    /* renamed from: a */
    public static void m14373a(final Context context) {
        SDKLogHandler.m14806d().submit(new Runnable() { // from class: com.amap.api.a.a.jh.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (MarkInfoManager.class) {
                    LogConfig a = C2170jn.m14336a(MarkInfoManager.f10329a);
                    C2170jn.m14339a(context, a, Log.f9998j, 50, 102400, Constants.VIA_REPORT_TYPE_SHARE_TO_QQ);
                    if (a.f10326g == null) {
                        a.f10326g = new LogJsonDataStrategy(new HeaderAddStrategy(context, new ZipUpdateDataStrategy(), new Base64EncryptProcessor(new RSAAESEncryptProcessor(new GZipEncryptProcessor())), "WImFwcG5hbWUiOiIlcyIsInBrZyI6IiVzIiwiZGl1IjoiJXMi", AppInfo.m15058b(context), AppInfo.m15056c(context), MarkInfoManager.m14370c(context)));
                    }
                    a.f10327h = 14400000;
                    if (TextUtils.isEmpty(a.f10328i)) {
                        a.f10328i = "eKey";
                    }
                    if (a.f10325f == null) {
                        a.f10325f = new TimeUpdateStrategy(context, a.f10327h, a.f10328i, new FileNumUpdateStrategy(5, a.f10320a, new WiFiUplateStrategy(context, false)));
                    }
                    LogEngine.m14376a(a);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m14370c(Context context) {
        String v = DeviceInfo.m14981v(context);
        if (!TextUtils.isEmpty(v)) {
            return v;
        }
        String h = DeviceInfo.m14995h(context);
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        String m = DeviceInfo.m14990m(context);
        return !TextUtils.isEmpty(m) ? m : DeviceInfo.m15002b(context);
    }
}
