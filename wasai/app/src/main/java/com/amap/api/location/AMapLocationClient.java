package com.amap.api.location;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebView;
import com.p232b.AmapLocationManager;
import com.p232b.C2607cm;
import com.p232b.C2651dn;
import com.p232b.C2653do;
import com.p232b.C2684x;
import com.p232b.RollBackDynamic;

/* loaded from: classes.dex */
public class AMapLocationClient {

    /* renamed from: a */
    Context f11838a;

    /* renamed from: b */
    LocationManagerBase f11839b;

    public AMapLocationClient(Context context) {
        try {
            if (context != null) {
                this.f11838a = context.getApplicationContext();
                this.f11839b = m12773a(this.f11838a, null);
                return;
            }
            throw new IllegalArgumentException("Context参数不能为null");
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "AMapLocationClient 1");
        }
    }

    public AMapLocationClient(Context context, Intent intent) {
        try {
            if (context != null) {
                this.f11838a = context.getApplicationContext();
                this.f11839b = m12773a(this.f11838a, intent);
                return;
            }
            throw new IllegalArgumentException("Context参数不能为null");
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "AMapLocationClient 2");
        }
    }

    /* renamed from: a */
    private static LocationManagerBase m12773a(Context context, Intent intent) {
        LocationManagerBase locationManagerBase;
        try {
            C2651dn b = C2607cm.m12092b();
            RollBackDynamic.m12028a(context, b);
            boolean c = RollBackDynamic.m12025c(context);
            RollBackDynamic.m12030a(context);
            locationManagerBase = c ? (LocationManagerBase) C2684x.m11592a(context, b, C2653do.m11714c("IY29tLmFtYXAuYXBpLmxvY2F0aW9uLkxvY2F0aW9uTWFuYWdlcldyYXBwZXI="), AmapLocationManager.class, new Class[]{Context.class, Intent.class}, new Object[]{context, intent}) : new AmapLocationManager(context, intent);
        } catch (Throwable unused) {
            locationManagerBase = new AmapLocationManager(context, intent);
        }
        return locationManagerBase == null ? new AmapLocationManager(context, intent) : locationManagerBase;
    }

    public static void setApiKey(String str) {
        try {
            AMapLocationClientOption.f11840a = str;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "setApiKey");
        }
    }

    public void disableBackgroundLocation(boolean z) {
        try {
            if (this.f11839b != null) {
                this.f11839b.disableBackgroundLocation(z);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "disableBackgroundLocation");
        }
    }

    public void enableBackgroundLocation(int i, Notification notification) {
        try {
            if (this.f11839b != null) {
                this.f11839b.enableBackgroundLocation(i, notification);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "enableBackgroundLocation");
        }
    }

    public AMapLocation getLastKnownLocation() {
        try {
            if (this.f11839b != null) {
                return this.f11839b.getLastKnownLocation();
            }
            return null;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "getLastKnownLocation");
            return null;
        }
    }

    public String getVersion() {
        return "4.3.0";
    }

    public boolean isStarted() {
        try {
            if (this.f11839b != null) {
                return this.f11839b.isStarted();
            }
            return false;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "isStarted");
            return false;
        }
    }

    public void onDestroy() {
        try {
            if (this.f11839b != null) {
                this.f11839b.onDestroy();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "onDestroy");
        }
    }

    public void setLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            if (aMapLocationListener == null) {
                throw new IllegalArgumentException("listener参数不能为null");
            } else if (this.f11839b != null) {
                this.f11839b.setLocationListener(aMapLocationListener);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "setLocationListener");
        }
    }

    public void setLocationOption(AMapLocationClientOption aMapLocationClientOption) {
        try {
            if (aMapLocationClientOption == null) {
                throw new IllegalArgumentException("LocationManagerOption参数不能为null");
            } else if (this.f11839b != null) {
                this.f11839b.setLocationOption(aMapLocationClientOption);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "setLocationOption");
        }
    }

    public void startAssistantLocation() {
        try {
            if (this.f11839b != null) {
                this.f11839b.startAssistantLocation();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "startAssistantLocation");
        }
    }

    public void startAssistantLocation(WebView webView) {
        try {
            if (this.f11839b != null) {
                this.f11839b.startAssistantLocation(webView);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "startAssistantLocation1");
        }
    }

    public void startLocation() {
        try {
            if (this.f11839b != null) {
                this.f11839b.startLocation();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "startLocation");
        }
    }

    public void stopAssistantLocation() {
        try {
            if (this.f11839b != null) {
                this.f11839b.stopAssistantLocation();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "stopAssistantLocation");
        }
    }

    public void stopLocation() {
        try {
            if (this.f11839b != null) {
                this.f11839b.stopLocation();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "stopLocation");
        }
    }

    public void unRegisterLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            if (this.f11839b != null) {
                this.f11839b.unRegisterLocationListener(aMapLocationListener);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocationClient", "unRegisterLocationListener");
        }
    }
}
