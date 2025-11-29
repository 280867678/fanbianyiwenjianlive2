package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.p416ut.device.AidConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Random;

/* renamed from: com.amap.api.a.a.jm */
/* loaded from: classes.dex */
public class StatisticsManager {

    /* renamed from: a */
    private static WeakReference<LogConfig> f10362a;

    /* renamed from: a */
    public static synchronized void m14343a(final StatisticsEntity jlVar, final Context context) {
        synchronized (StatisticsManager.class) {
            SDKLogHandler.m14806d().submit(new Runnable() { // from class: com.amap.api.a.a.jm.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (StatisticsManager.class) {
                            StatisticsManager.m14342b(context, jlVar.m14350a());
                        }
                    } catch (Throwable th) {
                        SDKLogHandler.m14807c(th, "stm", "as");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m14342b(Context context, byte[] bArr) throws IOException {
        LogConfig a = C2170jn.m14336a(f10362a);
        C2170jn.m14339a(context, a, Log.f9996h, (int) AidConstants.EVENT_REQUEST_STARTED, 307200, "2");
        if (a.f10324e == null) {
            a.f10324e = new NoneEncryptProcessor();
        }
        Random random = new Random();
        try {
            LogEngine.m14374a(Integer.toString(random.nextInt(100)) + Long.toString(System.nanoTime()), bArr, a);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "stm", "wts");
        }
    }

    /* renamed from: a */
    public static void m14345a(final Context context) {
        SDKLogHandler.m14806d().submit(new Runnable() { // from class: com.amap.api.a.a.jm.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    LogConfig a = C2170jn.m14336a(StatisticsManager.f10362a);
                    C2170jn.m14339a(context, a, Log.f9996h, (int) AidConstants.EVENT_REQUEST_STARTED, 307200, "2");
                    if (a.f10326g == null) {
                        a.f10326g = new ByteJoinDataStrategy(new StatisticsHeaderDataStrategy(context, new EncryptRsaDataStrategy(new StatisticsPubDataStrategy(new ZipUpdateDataStrategy()))));
                    }
                    a.f10327h = 3600000;
                    if (TextUtils.isEmpty(a.f10328i)) {
                        a.f10328i = "cKey";
                    }
                    if (a.f10325f == null) {
                        a.f10325f = new TimeUpdateStrategy(context, a.f10327h, a.f10328i, new FileNumUpdateStrategy(30, a.f10320a, new WiFiUplateStrategy(context, false)));
                    }
                    LogEngine.m14376a(a);
                } catch (Throwable th) {
                    SDKLogHandler.m14807c(th, "stm", "usd");
                }
            }
        });
    }
}
