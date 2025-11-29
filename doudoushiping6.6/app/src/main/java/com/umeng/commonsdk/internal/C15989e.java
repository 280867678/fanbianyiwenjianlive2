package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.e */
/* loaded from: classes3.dex */
public class C15989e implements UMLogDataProtocol {

    /* renamed from: b */
    private static final String f49636b = "info";

    /* renamed from: c */
    private static final String f49637c = "stat";

    /* renamed from: a */
    private Context f49638a;

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public JSONObject mo22954a(long j) {
        return null;
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo22952a(Object obj) {
    }

    public C15989e(Context context) {
        if (context != null) {
            this.f49638a = context.getApplicationContext();
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo22951a(Object obj, int i) {
        C16138j.m23900a("walle", "[internal] workEvent");
        try {
            switch (i) {
                case C15987c.f49621e /* 32769 */:
                    C16138j.m23900a("walle", "[internal] workEvent send envelope");
                    Class<?> cls = Class.forName("com.umeng.commonsdk.internal.a");
                    if (cls != null) {
                        cls.getMethod("sendInternalEnvelopeByStateful2", Context.class).invoke(cls, this.f49638a);
                        break;
                    }
                    break;
                case C15987c.f49622f /* 32770 */:
                default:
                    return;
                case C15987c.f49623g /* 32771 */:
                    C16138j.m23900a("walle", "[internal] workEvent cache battery, event is " + obj.toString());
                    Class<?> cls2 = Class.forName("com.umeng.commonsdk.internal.utils.d");
                    if (cls2 != null) {
                        cls2.getMethod("saveBattery", Context.class, String.class).invoke(cls2, this.f49638a, (String) obj);
                        break;
                    }
                    break;
                case C15987c.f49624h /* 32772 */:
                    C16138j.m23900a("walle", "[internal] workEvent cache station, event is " + obj.toString());
                    Class<?> cls3 = Class.forName("com.umeng.commonsdk.internal.utils.d");
                    if (cls3 != null) {
                        cls3.getMethod("saveBaseStationStrength", Context.class, String.class).invoke(cls3, this.f49638a, (String) obj);
                        break;
                    }
                    break;
                case 32773:
                    Class<?> cls4 = Class.forName("com.umeng.commonsdk.internal.utils.b");
                    if (cls4 != null) {
                        cls4.getMethod("saveBluetoothInfo", Context.class, Object.class).invoke(cls4, this.f49638a, obj);
                        return;
                    }
                    return;
                case C15987c.f49626j /* 32774 */:
                    Class<?> cls5 = Class.forName("com.umeng.commonsdk.internal.utils.a");
                    if (cls5 != null) {
                        cls5.getMethod("wifiChange", Context.class).invoke(cls5, this.f49638a);
                        return;
                    }
                    return;
                case C15987c.f49627k /* 32775 */:
                    Class<?> cls6 = Class.forName("com.umeng.commonsdk.internal.utils.b");
                    if (cls6 != null) {
                        cls6.getMethod("saveUA", Context.class, String.class).invoke(cls6, this.f49638a, (String) obj);
                        return;
                    }
                    return;
                case C15987c.f49628l /* 32776 */:
                    SharedPreferences sharedPreferences = this.f49638a.getApplicationContext().getSharedPreferences(f49636b, 0);
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString(f49637c, (String) obj).commit();
                        return;
                    }
                    return;
                case C15987c.f49629m /* 32777 */:
                    C16138j.m23900a("walle", "[internal] workEvent send envelope");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C16041ao.f49868au, C15987c.f49620d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(C16041ao.f49858ak, new JSONObject());
                    JSONObject a = C15970a.m24684a(this.f49638a, jSONObject, jSONObject2);
                    if (a != null && !a.has("exception")) {
                        C16138j.m23900a("walle", "[internal] workEvent send envelope back, result is ok");
                        break;
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
    }
}
