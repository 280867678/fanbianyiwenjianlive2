package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.UMInternalManager;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.ApplicationLayerUtil;
import com.umeng.commonsdk.internal.utils.BatteryUtils;
import com.umeng.commonsdk.internal.utils.SystemLayerUtil;
import com.umeng.commonsdk.internal.utils.UMProbe;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import com.umeng.commonsdk.stateless.UMSLEnvelopeBuild;
import com.umeng.commonsdk.stateless.UMSLUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UMConfigureImpl {

    /* renamed from: com.umeng.commonsdk.UMConfigureImpl$1 */
    /* loaded from: classes2.dex */
    public final class RunnableC49891 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f34299a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONArray b = UMSysLocationCache.m6879b(this.f34299a);
                if (b != null && b.length() > 0) {
                    UMSLUtils.m6721a(this.f34299a, this.f34299a.getFilesDir() + "/stateless/" + Base64.encodeToString("umpx_oplus_lbs".getBytes(), 0), 10);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("lbs", b);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("tp", jSONObject);
                    UMSLEnvelopeBuild uMSLEnvelopeBuild = new UMSLEnvelopeBuild();
                    uMSLEnvelopeBuild.m6789a(this.f34299a, uMSLEnvelopeBuild.m6790a(this.f34299a), jSONObject2, "umpx_oplus_lbs");
                }
            } catch (Exception e) {
                UMCrashManager.m7016a(this.f34299a, e);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.UMConfigureImpl$2 */
    /* loaded from: classes2.dex */
    public final class RunnableC49902 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f34300a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                String b = UMFrUtils.m7088b(this.f34300a);
                String packageName = this.f34300a.getPackageName();
                if (!TextUtils.isEmpty(b) && !TextUtils.isEmpty(packageName) && b.equals(packageName)) {
                    if (FieldManager.m7128b("inner_lbs")) {
                        UMSysLocationCache.m6881a(this.f34300a);
                    }
                    if (FieldManager.m7128b("inner_by") && !BatteryUtils.m6993a(this.f34300a).m6994a()) {
                        BatteryUtils.m6993a(this.f34300a).m6992b();
                    }
                    UMProbe.m6968a(this.f34300a);
                    if (FieldManager.m7128b("inner_bt")) {
                        ApplicationLayerUtil.m7002f(this.f34300a);
                    }
                    if (FieldManager.m7128b("inner_winfo")) {
                        ApplicationLayerUtil.m7006b(this.f34300a);
                    }
                    if (FieldManager.m7128b("inner_sr")) {
                        SystemLayerUtil.m6983a(this.f34300a);
                    }
                    UMInternalManager.m7012a(this.f34300a);
                    try {
                        UMInternalManager.m7011b(this.f34300a);
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th) {
                UMCrashManager.m7016a(this.f34300a, th);
            }
        }
    }
}
