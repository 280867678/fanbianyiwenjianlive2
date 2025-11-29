package com.alipay.sdk.p199a;

import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.a.e */
/* loaded from: classes.dex */
final class C1865e extends TimerTask {

    /* renamed from: a */
    final /* synthetic */ C1860a f8167a;

    /* renamed from: b */
    final /* synthetic */ C1863c f8168b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1865e(C1863c cVar, C1860a aVar) {
        this.f8168b = cVar;
        this.f8167a = aVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("toastCallBack", "true");
        } catch (JSONException unused) {
        }
        C1860a aVar = new C1860a("callback");
        aVar.f8151a = this.f8167a.f8151a;
        aVar.f8155e = jSONObject;
        this.f8168b.f8163a.mo16459a(aVar);
    }
}
