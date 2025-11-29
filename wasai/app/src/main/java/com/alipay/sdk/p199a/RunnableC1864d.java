package com.alipay.sdk.p199a;

import android.widget.Toast;
import com.alipay.sdk.p199a.C1860a;
import java.util.Timer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.a.d */
/* loaded from: classes.dex */
public final class RunnableC1864d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C1860a f8165a;

    /* renamed from: b */
    final /* synthetic */ C1863c f8166b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1864d(C1863c cVar, C1860a aVar) {
        this.f8166b = cVar;
        this.f8165a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1863c cVar = this.f8166b;
        C1860a aVar = this.f8165a;
        if (aVar != null && "toast".equals(aVar.f8153c)) {
            JSONObject jSONObject = aVar.f8155e;
            String optString = jSONObject.optString("content");
            int i = 1;
            if (jSONObject.optInt("duration") < 2500) {
                i = 0;
            }
            Toast.makeText(cVar.f8164b, optString, i).show();
            new Timer().schedule(new C1865e(cVar, aVar), i);
        }
        int i2 = C1860a.EnumC1861a.f8157a;
        if (i2 != C1860a.EnumC1861a.f8157a) {
            try {
                this.f8166b.m16504a(this.f8165a.f8151a, i2);
            } catch (JSONException unused) {
            }
        }
    }
}
