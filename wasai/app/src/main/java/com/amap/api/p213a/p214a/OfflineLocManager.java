package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import java.lang.ref.WeakReference;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.amap.api.a.a.jj */
/* loaded from: classes.dex */
public class OfflineLocManager {

    /* renamed from: a */
    static int f10336a = 1000;

    /* renamed from: b */
    static boolean f10337b = false;

    /* renamed from: c */
    static int f10338c = 20;

    /* renamed from: d */
    private static WeakReference<LogConfig> f10339d = null;

    /* renamed from: e */
    private static int f10340e = 10;

    @Deprecated
    /* renamed from: a */
    public static synchronized void m14366a(int i, boolean z) {
        synchronized (OfflineLocManager.class) {
            f10336a = i;
            f10337b = z;
        }
    }

    /* renamed from: a */
    public static synchronized void m14364a(final OfflineLocEntity jiVar, final Context context) {
        synchronized (OfflineLocManager.class) {
            SDKLogHandler.m14806d().submit(new Runnable() { // from class: com.amap.api.a.a.jj.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (OfflineLocManager.class) {
                            String l = Long.toString(System.currentTimeMillis());
                            LogConfig a = C2170jn.m14336a(OfflineLocManager.f10339d);
                            C2170jn.m14339a(context, a, Log.f9997i, OfflineLocManager.f10336a, (int) NTLMConstants.FLAG_UNIDENTIFIED_5, Constants.VIA_SHARE_TYPE_INFO);
                            if (a.f10324e == null) {
                                a.f10324e = new Base64EncryptProcessor(new GZipEncryptProcessor(new RSAAESEncryptProcessor(new GZipEncryptProcessor())));
                            }
                            LogEngine.m14374a(l, jiVar.m14369a(), a);
                        }
                    } catch (Throwable th) {
                        SDKLogHandler.m14807c(th, "ofm", "aple");
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public static void m14365a(final Context context) {
        SDKLogHandler.m14806d().submit(new Runnable() { // from class: com.amap.api.a.a.jj.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    LogConfig a = C2170jn.m14336a(OfflineLocManager.f10339d);
                    C2170jn.m14339a(context, a, Log.f9997i, OfflineLocManager.f10336a, (int) NTLMConstants.FLAG_UNIDENTIFIED_5, Constants.VIA_SHARE_TYPE_INFO);
                    a.f10327h = 14400000;
                    if (a.f10326g == null) {
                        a.f10326g = new LogJsonDataStrategy(new HeaderAddStrategy(context, new ZipUpdateDataStrategy(), new Base64EncryptProcessor(new GZipEncryptProcessor(new RSAAESEncryptProcessor())), new String(ConstConfig.m14851a(10)), AppInfo.m15053f(context), DeviceInfo.m14981v(context), DeviceInfo.m14990m(context), DeviceInfo.m14995h(context), DeviceInfo.m15007a(), Build.MANUFACTURER, Build.DEVICE, DeviceInfo.m14980w(context), AppInfo.m15056c(context), Build.MODEL, AppInfo.m15055d(context), AppInfo.m15058b(context)));
                    }
                    if (TextUtils.isEmpty(a.f10328i)) {
                        a.f10328i = "fKey";
                    }
                    a.f10325f = new TimeUpdateStrategy(context, a.f10327h, a.f10328i, new MobileUpdateStrategy(context, OfflineLocManager.f10337b, OfflineLocManager.f10340e * 1024, OfflineLocManager.f10338c * 1024));
                    LogEngine.m14376a(a);
                } catch (Throwable th) {
                    SDKLogHandler.m14807c(th, "ofm", "uold");
                }
            }
        });
    }
}
