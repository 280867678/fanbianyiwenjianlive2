package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.p213a.p214a.AuthConfigManager;
import com.amap.api.p213a.p214a.AuthTaskDownload;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.autonavi.amap.mapcore.AeUtil;
import com.p416ut.device.AidConstants;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.ij */
/* loaded from: classes.dex */
public class AuthTask extends Thread {

    /* renamed from: a */
    WeakReference<IAMapDelegate> f10181a;

    /* renamed from: b */
    private Context f10182b;

    public AuthTask(Context context, IAMapDelegate lmVar) {
        this.f10181a = null;
        this.f10182b = context;
        this.f10181a = new WeakReference<>(lmVar);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        AuthConfigManager.C2089a.C2094e eVar;
        JSONObject optJSONObject3;
        JSONObject optJSONObject4;
        SDKInfo e;
        JSONObject optJSONObject5;
        try {
            if (MapsInitializer.getNetWorkEnable()) {
                HttpsDecisionUtil.m14963a().m14962a(this.f10182b);
                AuthConfigManager.C2089a a = AuthConfigManager.m15045a(this.f10182b, C2044en.m15376e(), "14S;11K;001;14M;14L;151;14Z;154;156;15C", null);
                boolean z = true;
                if (!(AuthConfigManager.f9813a == 1 || a == null || this.f10181a == null || this.f10181a.get() == null)) {
                    Message obtainMessage = this.f10181a.get().getMainHandler().obtainMessage();
                    obtainMessage.what = 2;
                    if (a.f9822a != null) {
                        obtainMessage.obj = a.f9822a;
                    }
                    this.f10181a.get().getMainHandler().sendMessage(obtainMessage);
                }
                if (!(a == null || a.f9844w == null || (optJSONObject5 = a.f9844w.optJSONObject("154")) == null || !AuthConfigManager.m15040a(optJSONObject5.getString("able"), true))) {
                    String optString = optJSONObject5.optString("mc");
                    String optString2 = optJSONObject5.optString("si");
                    if (!TextUtils.isEmpty(optString)) {
                        PreferenceTools.m15483a(this.f10182b, "approval_number", "mc", (Object) optString);
                    }
                    if (!TextUtils.isEmpty(optString2)) {
                        PreferenceTools.m15483a(this.f10182b, "approval_number", "si", (Object) optString2);
                    }
                }
                if (!(a == null || a.f9845x == null || (e = C2044en.m15376e()) == null)) {
                    e.m14911a(a.f9845x.f9848a);
                }
                if (!(!MapsInitializer.isDownloadCoordinateConvertLibrary() || a == null || a.f9816B == null)) {
                    new CoordinatorSoDownloader(this.f10182b, "3dmap", a.f9816B.f9856a, a.f9816B.f9857b).mo14917a();
                }
                if (a != null) {
                    m14555a(a);
                }
                if (!(a == null || a.f9844w == null || (optJSONObject4 = a.f9844w.optJSONObject("14M")) == null || !optJSONObject4.has("able") || !AuthConfigManager.m15040a(optJSONObject4.getString("able"), true))) {
                    int i = 2592000;
                    if (optJSONObject4.has("time")) {
                        i = Math.max(60, optJSONObject4.getInt("time"));
                    }
                    if (!(System.currentTimeMillis() - PreferenceTools.m15484a(this.f10182b, "Map3DCache", "time", (Long) 0L).longValue() <= i * AidConstants.EVENT_REQUEST_STARTED || this.f10181a == null || this.f10181a.get() == null)) {
                        this.f10181a.get().mo13927b();
                    }
                }
                if (!(a == null || a.f9844w == null || (optJSONObject3 = a.f9844w.optJSONObject("14L")) == null || !optJSONObject3.has("able"))) {
                    boolean a2 = AuthConfigManager.m15040a(optJSONObject3.getString("able"), false);
                    if (!(this.f10181a == null || this.f10181a.get() == null)) {
                        IAMapDelegate lmVar = this.f10181a.get();
                        if (a2) {
                            z = false;
                        }
                        lmVar.mo13898i(z);
                    }
                }
                if (!(a == null || a.f9846y == null)) {
                    AuthConfigManager.C2089a.C2093d dVar = a.f9846y;
                    if (dVar != null) {
                        String str = dVar.f9859b;
                        String str2 = dVar.f9858a;
                        String str3 = dVar.f9860c;
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                            new DexDownLoad(this.f10182b, new DexDownloadItem(str2, str, str3), C2044en.m15376e()).m14719a();
                        }
                        new DexDownLoad(this.f10182b, null, C2044en.m15376e()).m14719a();
                    } else {
                        new DexDownLoad(this.f10182b, null, C2044en.m15376e()).m14719a();
                    }
                }
                if (!(a == null || a.f9821G == null)) {
                    SoLoader.m14614a().m14611a(this.f10182b, DynamicSoUtil.m15564a(), a.f9821G);
                }
                if (!(a == null || a.f9847z == null || (eVar = a.f9847z) == null || !eVar.f9861a)) {
                    SoLoader.m14614a().m14610a(this.f10182b, DynamicSoUtil.m15564a(), AeUtil.SO_FILENAME);
                    SoLoader.m14612a(this.f10182b, C2044en.m15376e(), DynamicSoUtil.m15564a().m14606c(), Arrays.asList("libAMapSDK_MAP_v6_5_0", "libAMapSDK_NAVI_v6_3_0", "librtbt800.so", "libwtbt800.so", "libztcodec2.so"));
                }
                if (!(a == null || a.f9844w == null || (optJSONObject2 = a.f9844w.optJSONObject("156")) == null)) {
                    InfoCollectUtils.m15534a(AuthConfigManager.m15040a(optJSONObject2.optString("able"), false));
                }
                if (!(a == null || a.f9844w == null || (optJSONObject = a.f9844w.optJSONObject("15C")) == null)) {
                    final boolean a3 = AuthConfigManager.m15040a(optJSONObject.optString("able"), false);
                    final String optString3 = optJSONObject.optString("logo_day_url");
                    final String optString4 = optJSONObject.optString("logo_day_md5");
                    final String optString5 = optJSONObject.optString("logo_night_url");
                    final String optString6 = optJSONObject.optString("logo_night_md5");
                    ThreadUtil.m15451a().m15450a(new Runnable() { // from class: com.amap.api.a.a.ij.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!TextUtils.isEmpty(optString4) && !TextUtils.isEmpty(optString3)) {
                                boolean z2 = a3;
                                String str4 = AMapEngineUtils.LOGO_CUSTOM_ICON_DAY_NAME;
                                String str5 = optString3;
                                String str6 = optString4;
                                if (z2) {
                                    AuthTaskDownload.C2167d dVar2 = new AuthTaskDownload.C2167d(str5, str6, str4);
                                    dVar2.m14351a("amap_web_logo", "md5_day");
                                    new AuthTaskDownload(AuthTask.this.f10182b, dVar2, C2044en.m15376e()).m14362a();
                                }
                                if (!(AuthTask.this.f10181a == null || AuthTask.this.f10181a.get() == null)) {
                                    AuthTask.this.f10181a.get().mo13931a(str4, z2, 0);
                                }
                            }
                            if (!TextUtils.isEmpty(optString6) && !TextUtils.isEmpty(optString5)) {
                                boolean z3 = a3;
                                String str7 = AMapEngineUtils.LOGO_CUSTOM_ICON_NIGHT_NAME;
                                String str8 = optString5;
                                String str9 = optString6;
                                if (z3) {
                                    AuthTaskDownload.C2167d dVar3 = new AuthTaskDownload.C2167d(str8, str9, str7);
                                    dVar3.m14351a("amap_web_logo", "md5_night");
                                    new AuthTaskDownload(AuthTask.this.f10182b, dVar3, C2044en.m15376e()).m14362a();
                                }
                                if (AuthTask.this.f10181a != null && AuthTask.this.f10181a.get() != null) {
                                    AuthTask.this.f10181a.get().mo13931a(str7, z3, 1);
                                }
                            }
                        }
                    });
                }
                SDKLogHandler.m14818a(this.f10182b, C2044en.m15376e());
                interrupt();
                if (this.f10181a != null && this.f10181a.get() != null) {
                    this.f10181a.get().setRunLowFrame(false);
                }
            }
        } catch (Throwable th) {
            interrupt();
            SDKLogHandler.m14807c(th, "AMapDelegateImpGLSurfaceView", "mVerfy");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m14555a(AuthConfigManager.C2089a aVar) {
        try {
            AuthConfigManager.C2089a.C2090a aVar2 = aVar.f9845x;
            if (aVar2 != null) {
                SpUtil.m15454a(this.f10182b, "maploc", "ue", Boolean.valueOf(aVar2.f9848a));
                JSONObject jSONObject = aVar2.f9850c;
                int optInt = jSONObject.optInt("fn", AidConstants.EVENT_REQUEST_STARTED);
                int optInt2 = jSONObject.optInt("mpn", 0);
                if (optInt2 > 500) {
                    optInt2 = 500;
                }
                if (optInt2 < 30) {
                    optInt2 = 30;
                }
                OfflineLocManager.m14366a(optInt, AuthConfigManager.m15040a(jSONObject.optString("igu"), false));
                SpUtil.m15454a(this.f10182b, "maploc", "opn", Integer.valueOf(optInt2));
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AuthUtil", "loadConfigDataUploadException");
        }
    }
}
