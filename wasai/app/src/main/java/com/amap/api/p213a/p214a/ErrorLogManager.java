package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Build;
import com.p416ut.device.AidConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.ha */
/* loaded from: classes.dex */
public class ErrorLogManager {

    /* renamed from: a */
    private static WeakReference<LogConfig> f10019a = null;

    /* renamed from: b */
    private static boolean f10020b = true;

    /* renamed from: c */
    private static WeakReference<UpdateStrategy> f10021c;

    /* renamed from: d */
    private static WeakReference<UpdateStrategy> f10022d;

    /* renamed from: e */
    private static String[] f10023e = new String[10];

    /* renamed from: f */
    private static int f10024f = 0;

    /* renamed from: g */
    private static boolean f10025g = false;

    /* renamed from: h */
    private static int f10026h = 0;

    /* renamed from: i */
    private static SDKInfo f10027i;

    /* renamed from: a */
    private static boolean m14780a(SDKInfo glVar) {
        return glVar != null && glVar.m14904f();
    }

    /* renamed from: a */
    private static void m14785a(Context context, SDKInfo glVar, int i, String str, String str2) {
        String str3;
        String a = C2170jn.m14341a();
        String a2 = C2170jn.m14337a(AppInfo.m15061a(context), C2170jn.m14340a(context, glVar), a, i, str, str2);
        if (a2 != null && !"".equals(a2)) {
            String c = MD5.m14929c(str2);
            if (i == 1) {
                str3 = Log.f9990b;
            } else if (i == 2) {
                str3 = Log.f9992d;
            } else if (i == 0) {
                str3 = Log.f9991c;
            } else {
                return;
            }
            m14782a(context, c, str3, a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14786a(Context context) {
        String a;
        SDKInfo glVar;
        List<SDKInfo> c = Log.m14823c(context);
        if (c != null && c.size() != 0 && (a = m14776a(c)) != null && !"".equals(a) && (glVar = f10027i) != null) {
            m14785a(context, glVar, 2, "ANR", a);
        }
    }

    /* renamed from: a */
    public static void m14781a(Context context, Throwable th, int i, String str, String str2) {
        String a = C2109gm.m14881a(th);
        SDKInfo a2 = m14783a(context, a);
        if (m14780a(a2)) {
            String replaceAll = a.replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "<br/>");
            String a3 = m14777a(th);
            if (a3 != null && !"".equals(a3)) {
                StringBuilder sb = new StringBuilder();
                if (str != null) {
                    sb.append("class:");
                    sb.append(str);
                }
                if (str2 != null) {
                    sb.append(" method:");
                    sb.append(str2);
                    sb.append("$");
                    sb.append("<br/>");
                }
                sb.append(replaceAll);
                m14785a(context, a2, i, a3, sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14779a(SDKInfo glVar, Context context, String str, String str2) {
        if (m14780a(glVar) && str != null && !"".equals(str)) {
            m14785a(context, glVar, 0, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m14773b(SDKInfo glVar, Context context, String str, String str2) {
        if (m14780a(glVar) && str != null && !"".equals(str)) {
            m14785a(context, glVar, 1, str, str2);
        }
    }

    /* renamed from: a */
    private static void m14782a(Context context, String str, String str2, String str3) {
        LogConfig a = C2170jn.m14336a(f10019a);
        C2170jn.m14339a(context, a, str2, (int) AidConstants.EVENT_REQUEST_STARTED, 20480, "1");
        if (a.f10324e == null) {
            a.f10324e = new ADDNumEncryptProcessor(new Base64EncryptProcessor(new GZipEncryptProcessor(new RSAAESEncryptProcessor())));
        }
        try {
            LogEngine.m14374a(str, C2109gm.m14882a(str3), a);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m14774b(Context context) {
        SwitchUpdateStrategy jyVar = new SwitchUpdateStrategy(f10020b);
        f10020b = false;
        m14784a(context, jyVar, Log.f9991c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m14772c(Context context) {
        WeakReference<UpdateStrategy> weakReference = f10021c;
        if (weakReference == null || weakReference.get() == null) {
            f10021c = new WeakReference<>(new TimeUpdateStrategy(context, 3600000, "hKey", new WiFiUplateStrategy(context, false)));
        }
        m14784a(context, f10021c.get(), Log.f9992d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m14771d(Context context) {
        WeakReference<UpdateStrategy> weakReference = f10022d;
        if (weakReference == null || weakReference.get() == null) {
            f10022d = new WeakReference<>(new TimeUpdateStrategy(context, 3600000, "gKey", new WiFiUplateStrategy(context, false)));
        }
        m14784a(context, f10022d.get(), Log.f9990b);
    }

    /* renamed from: a */
    private static void m14784a(final Context context, final UpdateStrategy kaVar, final String str) {
        SDKLogHandler.m14806d().submit(new Runnable() { // from class: com.amap.api.a.a.ha.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (ErrorLogManager.class) {
                        LogConfig a = C2170jn.m14336a(ErrorLogManager.f10019a);
                        C2170jn.m14339a(context, a, str, (int) AidConstants.EVENT_REQUEST_STARTED, 20480, "1");
                        a.f10325f = kaVar;
                        if (a.f10326g == null) {
                            a.f10326g = new LogJsonDataStrategy(new HeaderAddStrategy(context, new ZipUpdateDataStrategy(), new Base64EncryptProcessor(new GZipEncryptProcessor(new RSAAESEncryptProcessor())), "EImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMiLA=", AppInfo.m15053f(context), DeviceInfo.m14981v(context), AppInfo.m15056c(context), Build.MODEL, AppInfo.m15058b(context), AppInfo.m15055d(context), Build.VERSION.RELEASE));
                        }
                        a.f10327h = 3600000;
                        LogEngine.m14376a(a);
                    }
                } catch (Throwable th) {
                    SDKLogHandler.m14807c(th, "lg", "pul");
                }
            }
        });
    }

    /* renamed from: a */
    static SDKInfo m14783a(Context context, String str) {
        List<SDKInfo> c = Log.m14823c(context);
        if (c == null) {
            c = new ArrayList();
        }
        if (str == null || "".equals(str)) {
            return null;
        }
        for (SDKInfo glVar : c) {
            if (Log.m14827a(glVar.m14903g(), str)) {
                return glVar;
            }
        }
        if (str.contains("com.amap.api.col")) {
            try {
                return C2109gm.m14891a();
            } catch (AMapCoreException e) {
                e.printStackTrace();
            }
        }
        if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
            try {
                SDKInfo b = C2109gm.m14877b();
                b.m14911a(true);
                return b;
            } catch (AMapCoreException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m14777a(Throwable th) {
        return th.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x009e -> B:82:0x0104). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String m14776a(java.util.List<com.amap.api.p213a.p214a.SDKInfo> r8) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.ErrorLogManager.m14776a(java.util.List):java.lang.String");
    }

    /* renamed from: a */
    private static void m14778a(String str) {
        try {
            if (f10024f > 9) {
                f10024f = 0;
            }
            f10023e[f10024f] = str;
            f10024f++;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "alg", "aDa");
        }
    }

    /* renamed from: b */
    private static String m14775b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i = f10024f; i < 10 && i <= 9; i++) {
                sb.append(f10023e[i]);
            }
            for (int i2 = 0; i2 < f10024f; i2++) {
                sb.append(f10023e[i2]);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "alg", "gLI");
        }
        return sb.toString();
    }
}
