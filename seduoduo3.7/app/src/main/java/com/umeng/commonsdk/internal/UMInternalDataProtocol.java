package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.c */
/* loaded from: classes2.dex */
public class UMInternalDataProtocol implements UMLogDataProtocol {

    /* renamed from: a */
    public Context f34446a;

    public UMInternalDataProtocol(Context context) {
        if (context != null) {
            this.f34446a = context.getApplicationContext();
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public JSONObject mo7020a(long j) {
        return null;
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo7019a(Object obj) {
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo7018a(Object obj, int i) {
        ULog.m6601b("walle", "[internal] workEvent");
        try {
            switch (i) {
                case 32769:
                    ULog.m6601b("walle", "[internal] workEvent send envelope");
                    Class<?> cls = Class.forName("com.umeng.commonsdk.internal.UMInternalManagerAgent");
                    if (cls != null) {
                        cls.getMethod("sendInternalEnvelopeByStateful2", Context.class).invoke(cls, this.f34446a);
                        break;
                    }
                    break;
                case 32770:
                default:
                    return;
                case 32771:
                    ULog.m6601b("walle", "[internal] workEvent cache battery, event is " + obj.toString());
                    Class<?> cls2 = Class.forName("com.umeng.commonsdk.internal.utils.UMInternalUtilsAgent");
                    if (cls2 != null) {
                        cls2.getMethod("saveBattery", Context.class, String.class).invoke(cls2, this.f34446a, (String) obj);
                        break;
                    }
                    break;
                case 32772:
                    ULog.m6601b("walle", "[internal] workEvent cache station, event is " + obj.toString());
                    Class<?> cls3 = Class.forName("com.umeng.commonsdk.internal.utils.UMInternalUtilsAgent");
                    if (cls3 != null) {
                        cls3.getMethod("saveBaseStationStrength", Context.class, String.class).invoke(cls3, this.f34446a, (String) obj);
                        break;
                    }
                    break;
                case 32773:
                    Class<?> cls4 = Class.forName("com.umeng.commonsdk.internal.utils.InfoPreferenceAgent");
                    if (cls4 != null) {
                        cls4.getMethod("saveBluetoothInfo", Context.class, Object.class).invoke(cls4, this.f34446a, obj);
                        break;
                    }
                    break;
                case 32774:
                    Class<?> cls5 = Class.forName("com.umeng.commonsdk.internal.utils.ApplicationLayerUtilAgent");
                    if (cls5 != null) {
                        cls5.getMethod("wifiChange", Context.class).invoke(cls5, this.f34446a);
                        break;
                    }
                    break;
                case 32775:
                    Class<?> cls6 = Class.forName("com.umeng.commonsdk.internal.utils.InfoPreferenceAgent");
                    if (cls6 != null) {
                        cls6.getMethod("saveUA", Context.class, String.class).invoke(cls6, this.f34446a, (String) obj);
                        return;
                    }
                    return;
                case 32776:
                    SharedPreferences sharedPreferences = this.f34446a.getApplicationContext().getSharedPreferences("info", 0);
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("stat", (String) obj).commit();
                        return;
                    }
                    return;
                case 32777:
                    ULog.m6601b("walle", "[internal] workEvent send envelope");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("i_sdk_v", "1.2.0");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("inner", new JSONObject());
                    JSONObject a = UMEnvelopeBuild.m7099a(this.f34446a, jSONObject, jSONObject2);
                    if (a != null && !a.has("exception")) {
                        ULog.m6601b("walle", "[internal] workEvent send envelope back, result is ok");
                        break;
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
    }
}
