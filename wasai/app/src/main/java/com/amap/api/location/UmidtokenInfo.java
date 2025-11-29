package com.amap.api.location;

import android.content.Context;
import android.os.Handler;
import com.p232b.C2607cm;
import com.p232b.C2641dh;
import com.tencent.imsdk.BaseConstants;

/* loaded from: classes.dex */
public class UmidtokenInfo {

    /* renamed from: d */
    private static AMapLocationClient f11891d;

    /* renamed from: a */
    static Handler f11888a = new Handler();

    /* renamed from: b */
    static String f11889b = null;

    /* renamed from: e */
    private static long f11892e = BaseConstants.DEFAULT_MSG_TIMEOUT;

    /* renamed from: c */
    static boolean f11890c = true;

    /* renamed from: com.amap.api.location.UmidtokenInfo$a */
    /* loaded from: classes.dex */
    static class C2462a implements AMapLocationListener {
        C2462a() {
        }

        @Override // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation) {
            try {
                if (UmidtokenInfo.f11891d != null) {
                    UmidtokenInfo.f11888a.removeCallbacksAndMessages(null);
                    UmidtokenInfo.f11891d.onDestroy();
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "UmidListener", "onLocationChanged");
            }
        }
    }

    public static String getUmidtoken() {
        return f11889b;
    }

    public static void setLocAble(boolean z) {
        f11890c = z;
    }

    public static synchronized void setUmidtoken(Context context, String str) {
        synchronized (UmidtokenInfo.class) {
            try {
                f11889b = str;
                C2641dh.m11823a(str);
                if (f11891d == null && f11890c) {
                    C2462a aVar = new C2462a();
                    f11891d = new AMapLocationClient(context);
                    AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
                    aMapLocationClientOption.setOnceLocation(true);
                    aMapLocationClientOption.setNeedAddress(false);
                    f11891d.setLocationOption(aMapLocationClientOption);
                    f11891d.setLocationListener(aVar);
                    f11891d.startLocation();
                    f11888a.postDelayed(new Runnable() { // from class: com.amap.api.location.UmidtokenInfo.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (UmidtokenInfo.f11891d != null) {
                                    UmidtokenInfo.f11891d.onDestroy();
                                }
                            } catch (Throwable th) {
                                C2607cm.m12093a(th, "UmidListener", "postDelayed");
                            }
                        }
                    }, BaseConstants.DEFAULT_MSG_TIMEOUT);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "UmidListener", "setUmidtoken");
            }
        }
    }
}
