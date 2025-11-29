package com.alipay.sdk.p202c;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p205f.C1909b;
import com.alipay.sdk.p205f.p206a.C1906b;
import com.alipay.sdk.p208h.C1916b;
import com.alipay.sdk.p210j.C1927h;
import com.alipay.sdk.p210j.C1929j;
import com.pili.pldroid.player.AVOptions;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.c.b */
/* loaded from: classes.dex */
public final class RunnableC1894b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f8256a;

    /* renamed from: b */
    final /* synthetic */ C1893a f8257b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1894b(C1893a aVar, Context context) {
        this.f8257b = aVar;
        this.f8256a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C1906b bVar = new C1906b();
            Context context = this.f8256a;
            C1909b a = bVar.m16425a(context, "", C1929j.m16366a(context), true);
            if (a != null) {
                C1893a aVar = this.f8257b;
                String str = a.f8273b;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject optJSONObject = new JSONObject(str).optJSONObject("st_sdk_config");
                        aVar.f8254a = optJSONObject.optInt(AVOptions.KEY_PREPARE_TIMEOUT, 3500);
                        aVar.f8255b = optJSONObject.optString("tbreturl", "http://h5.m.taobao.com/trade/paySuccess.html?bizOrderId=$OrderId$&").trim();
                    } catch (Throwable unused) {
                    }
                }
                C1893a aVar2 = this.f8257b;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(AVOptions.KEY_PREPARE_TIMEOUT, aVar2.m16457a());
                    jSONObject.put("tbreturl", aVar2.f8255b);
                    C1927h.m16370a(C1916b.m16403a().f8293a, "alipay_cashier_dynamic_config", jSONObject.toString());
                } catch (Exception unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
