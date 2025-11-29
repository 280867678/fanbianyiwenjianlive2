package com.alipay.sdk.p202c;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p208h.C1916b;
import com.alipay.sdk.p210j.C1927h;
import com.pili.pldroid.player.AVOptions;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.c.a */
/* loaded from: classes.dex */
public final class C1893a {

    /* renamed from: c */
    private static C1893a f8253c;

    /* renamed from: a */
    int f8254a = 3500;

    /* renamed from: b */
    public String f8255b = "http://h5.m.taobao.com/trade/paySuccess.html?bizOrderId=$OrderId$&";

    /* renamed from: a */
    public final int m16457a() {
        int i = this.f8254a;
        if (i < 1000 || i > 20000) {
            return 3500;
        }
        new StringBuilder("DynamicConfig::getJumpTimeout >").append(this.f8254a);
        return this.f8254a;
    }

    /* renamed from: b */
    public static C1893a m16455b() {
        if (f8253c == null) {
            C1893a aVar = new C1893a();
            f8253c = aVar;
            String b = C1927h.m16369b(C1916b.m16403a().f8293a, "alipay_cashier_dynamic_config", null);
            if (!TextUtils.isEmpty(b)) {
                try {
                    JSONObject jSONObject = new JSONObject(b);
                    aVar.f8254a = jSONObject.optInt(AVOptions.KEY_PREPARE_TIMEOUT, 3500);
                    aVar.f8255b = jSONObject.optString("tbreturl", "http://h5.m.taobao.com/trade/paySuccess.html?bizOrderId=$OrderId$&").trim();
                } catch (Throwable unused) {
                }
            }
        }
        return f8253c;
    }

    /* renamed from: a */
    public final void m16456a(Context context) {
        new Thread(new RunnableC1894b(this, context)).start();
    }
}
