package com.p232b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.model.MyLocationStyle;
import org.json.JSONObject;

/* renamed from: com.b.cz */
/* loaded from: classes.dex */
public final class H5LocationClient {

    /* renamed from: c */
    C2622a f13083c;

    /* renamed from: d */
    private Context f13084d;

    /* renamed from: f */
    private WebView f13086f;

    /* renamed from: a */
    Object f13081a = new Object();

    /* renamed from: e */
    private AMapLocationClient f13085e = null;

    /* renamed from: g */
    private String f13087g = "AMap.Geolocation.cbk";

    /* renamed from: b */
    AMapLocationClientOption f13082b = null;

    /* renamed from: h */
    private volatile boolean f13088h = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: H5LocationClient.java */
    /* renamed from: com.b.cz$a */
    /* loaded from: classes.dex */
    public class C2622a implements AMapLocationListener {
        C2622a() {
        }

        @Override // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation) {
            if (H5LocationClient.this.f13088h) {
                H5LocationClient.m11882a(H5LocationClient.this, H5LocationClient.m11880b(aMapLocation));
            }
        }
    }

    public H5LocationClient(Context context, WebView webView) {
        this.f13086f = null;
        this.f13083c = null;
        this.f13084d = context.getApplicationContext();
        this.f13086f = webView;
        this.f13083c = new C2622a();
    }

    /* renamed from: a */
    static /* synthetic */ void m11882a(H5LocationClient czVar, final String str) {
        try {
            if (czVar.f13086f == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 19) {
                WebView webView = czVar.f13086f;
                webView.evaluateJavascript("javascript:" + czVar.f13087g + "('" + str + "')", new ValueCallback<String>() { // from class: com.b.cz.1
                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                    }
                });
                return;
            }
            czVar.f13086f.post(new Runnable() { // from class: com.b.cz.2
                @Override // java.lang.Runnable
                public final void run() {
                    WebView webView2 = H5LocationClient.this.f13086f;
                    webView2.loadUrl("javascript:" + H5LocationClient.this.f13087g + "('" + str + "')");
                }
            });
        } catch (Throwable th) {
            C2607cm.m12093a(th, "H5LocationClient", "callbackJs()");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m11880b(AMapLocation aMapLocation) {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        if (aMapLocation == null) {
            jSONObject.put(MyLocationStyle.ERROR_CODE, -1);
            str = MyLocationStyle.ERROR_INFO;
            str2 = "unknownError";
        } else if (aMapLocation.getErrorCode() == 0) {
            jSONObject.put(MyLocationStyle.ERROR_CODE, 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("x", aMapLocation.getLongitude());
            jSONObject2.put("y", aMapLocation.getLatitude());
            jSONObject2.put("precision", aMapLocation.getAccuracy());
            jSONObject2.put("type", aMapLocation.getLocationType());
            jSONObject2.put("country", aMapLocation.getCountry());
            jSONObject2.put("province", aMapLocation.getProvince());
            jSONObject2.put("city", aMapLocation.getCity());
            jSONObject2.put("cityCode", aMapLocation.getCityCode());
            jSONObject2.put("district", aMapLocation.getDistrict());
            jSONObject2.put("adCode", aMapLocation.getAdCode());
            jSONObject2.put("street", aMapLocation.getStreet());
            jSONObject2.put("streetNum", aMapLocation.getStreetNum());
            jSONObject2.put("floor", aMapLocation.getFloor());
            jSONObject2.put("address", aMapLocation.getAddress());
            str = "result";
            str2 = jSONObject2;
        } else {
            jSONObject.put(MyLocationStyle.ERROR_CODE, aMapLocation.getErrorCode());
            jSONObject.put(MyLocationStyle.ERROR_INFO, aMapLocation.getErrorInfo());
            jSONObject.put("locationDetail", aMapLocation.getLocationDetail());
            return jSONObject.toString();
        }
        jSONObject.put(str, str2);
        return jSONObject.toString();
    }

    /* renamed from: a */
    public final void m11885a() {
        if (this.f13086f != null && this.f13084d != null && Build.VERSION.SDK_INT >= 17 && !this.f13088h) {
            try {
                this.f13086f.getSettings().setJavaScriptEnabled(true);
                this.f13086f.addJavascriptInterface(this, "AMapAndroidLoc");
                if (!TextUtils.isEmpty(this.f13086f.getUrl())) {
                    this.f13086f.reload();
                }
                if (this.f13085e == null) {
                    this.f13085e = new AMapLocationClient(this.f13084d);
                    this.f13085e.setLocationListener(this.f13083c);
                }
                this.f13088h = true;
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public final void m11881b() {
        synchronized (this.f13081a) {
            this.f13088h = false;
            if (this.f13085e != null) {
                this.f13085e.unRegisterLocationListener(this.f13083c);
                this.f13085e.stopLocation();
                this.f13085e.onDestroy();
                this.f13085e = null;
            }
            this.f13082b = null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:8|(1:10)|11|(3:51|12|(1:14)(1:15))|(7:55|16|(1:18)(1:19)|53|20|(1:23)|22)|48|26|(1:28)(1:30)|29|31|(1:33)(1:34)|35|(1:37)|38|(1:40)|41|42) */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c A[Catch: Throwable -> 0x007c, TryCatch #0 {Throwable -> 0x007c, blocks: (B:26:0x0055, B:28:0x005c, B:29:0x0060, B:30:0x0064, B:31:0x0069, B:35:0x006f, B:37:0x0074), top: B:48:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064 A[Catch: Throwable -> 0x007c, TryCatch #0 {Throwable -> 0x007c, blocks: (B:26:0x0055, B:28:0x005c, B:29:0x0060, B:30:0x0064, B:31:0x0069, B:35:0x006f, B:37:0x0074), top: B:48:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074 A[Catch: Throwable -> 0x007c, TRY_LEAVE, TryCatch #0 {Throwable -> 0x007c, blocks: (B:26:0x0055, B:28:0x005c, B:29:0x0060, B:30:0x0064, B:31:0x0069, B:35:0x006f, B:37:0x0074), top: B:48:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080 A[Catch: all -> 0x0093, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0009, B:10:0x000d, B:38:0x007c, B:40:0x0080, B:41:0x0091), top: B:50:0x0003 }] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void getLocation(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f13081a
            monitor-enter(r0)
            boolean r1 = r10.f13088h     // Catch: all -> 0x0093
            if (r1 != 0) goto L_0x0009
            monitor-exit(r0)     // Catch: all -> 0x0093
            return
        L_0x0009:
            com.amap.api.location.AMapLocationClientOption r1 = r10.f13082b     // Catch: all -> 0x0093
            if (r1 != 0) goto L_0x0014
            com.amap.api.location.AMapLocationClientOption r1 = new com.amap.api.location.AMapLocationClientOption     // Catch: all -> 0x0093
            r1.<init>()     // Catch: all -> 0x0093
            r10.f13082b = r1     // Catch: all -> 0x0093
        L_0x0014:
            r1 = 5
            r2 = 30000(0x7530, double:1.4822E-319)
            r4 = 1
            r5 = 0
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: Throwable -> 0x0053
            r6.<init>(r11)     // Catch: Throwable -> 0x0053
            java.lang.String r11 = "to"
            long r2 = r6.optLong(r11, r2)     // Catch: Throwable -> 0x0053
            java.lang.String r11 = "useGPS"
            int r11 = r6.optInt(r11, r4)     // Catch: Throwable -> 0x0053
            if (r11 != r4) goto L_0x002e
            r11 = 1
            goto L_0x002f
        L_0x002e:
            r11 = 0
        L_0x002f:
            java.lang.String r7 = "watch"
            int r7 = r6.optInt(r7, r5)     // Catch: Throwable -> 0x0054
            if (r7 != r4) goto L_0x0039
            r7 = 1
            goto L_0x003a
        L_0x0039:
            r7 = 0
        L_0x003a:
            java.lang.String r8 = "interval"
            int r1 = r6.optInt(r8, r1)     // Catch: Throwable -> 0x0055
            java.lang.String r8 = "callback"
            r9 = 0
            java.lang.String r6 = r6.optString(r8, r9)     // Catch: Throwable -> 0x0055
            boolean r8 = android.text.TextUtils.isEmpty(r6)     // Catch: Throwable -> 0x0055
            if (r8 != 0) goto L_0x0050
        L_0x004d:
            r10.f13087g = r6     // Catch: Throwable -> 0x0055
            goto L_0x0055
        L_0x0050:
            java.lang.String r6 = "AMap.Geolocation.cbk"
            goto L_0x004d
        L_0x0053:
            r11 = 0
        L_0x0054:
            r7 = 0
        L_0x0055:
            com.amap.api.location.AMapLocationClientOption r6 = r10.f13082b     // Catch: Throwable -> 0x007c
            r6.setHttpTimeOut(r2)     // Catch: Throwable -> 0x007c
            if (r11 == 0) goto L_0x0064
            com.amap.api.location.AMapLocationClientOption r11 = r10.f13082b     // Catch: Throwable -> 0x007c
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r2 = com.amap.api.location.AMapLocationClientOption.AMapLocationMode.Hight_Accuracy     // Catch: Throwable -> 0x007c
        L_0x0060:
            r11.setLocationMode(r2)     // Catch: Throwable -> 0x007c
            goto L_0x0069
        L_0x0064:
            com.amap.api.location.AMapLocationClientOption r11 = r10.f13082b     // Catch: Throwable -> 0x007c
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r2 = com.amap.api.location.AMapLocationClientOption.AMapLocationMode.Battery_Saving     // Catch: Throwable -> 0x007c
            goto L_0x0060
        L_0x0069:
            com.amap.api.location.AMapLocationClientOption r11 = r10.f13082b     // Catch: Throwable -> 0x007c
            if (r7 != 0) goto L_0x006e
            goto L_0x006f
        L_0x006e:
            r4 = 0
        L_0x006f:
            r11.setOnceLocation(r4)     // Catch: Throwable -> 0x007c
            if (r7 == 0) goto L_0x007c
            com.amap.api.location.AMapLocationClientOption r11 = r10.f13082b     // Catch: Throwable -> 0x007c
            int r1 = r1 * 1000
            long r1 = (long) r1     // Catch: Throwable -> 0x007c
            r11.setInterval(r1)     // Catch: Throwable -> 0x007c
        L_0x007c:
            com.amap.api.location.AMapLocationClient r11 = r10.f13085e     // Catch: all -> 0x0093
            if (r11 == 0) goto L_0x0091
            com.amap.api.location.AMapLocationClient r11 = r10.f13085e     // Catch: all -> 0x0093
            com.amap.api.location.AMapLocationClientOption r1 = r10.f13082b     // Catch: all -> 0x0093
            r11.setLocationOption(r1)     // Catch: all -> 0x0093
            com.amap.api.location.AMapLocationClient r11 = r10.f13085e     // Catch: all -> 0x0093
            r11.stopLocation()     // Catch: all -> 0x0093
            com.amap.api.location.AMapLocationClient r11 = r10.f13085e     // Catch: all -> 0x0093
            r11.startLocation()     // Catch: all -> 0x0093
        L_0x0091:
            monitor-exit(r0)     // Catch: all -> 0x0093
            return
        L_0x0093:
            r11 = move-exception
            monitor-exit(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.H5LocationClient.getLocation(java.lang.String):void");
    }

    @JavascriptInterface
    public final void stopLocation() {
        AMapLocationClient aMapLocationClient;
        if (this.f13088h && (aMapLocationClient = this.f13085e) != null) {
            aMapLocationClient.stopLocation();
        }
    }
}
