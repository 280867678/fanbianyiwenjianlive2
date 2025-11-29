package com.alipay.sdk.p199a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p199a.C1860a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.a.c */
/* loaded from: classes.dex */
public final class C1863c {

    /* renamed from: a */
    AbstractC1862b f8163a;

    /* renamed from: b */
    Context f8164b;

    public C1863c(Context context, AbstractC1862b bVar) {
        this.f8164b = context;
        this.f8163a = bVar;
    }

    /* renamed from: a */
    public final void m16504a(String str, int i) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error", i - 1);
            C1860a aVar = new C1860a("callback");
            aVar.f8155e = jSONObject;
            aVar.f8151a = str;
            this.f8163a.mo16459a(aVar);
        }
    }

    /* renamed from: a */
    public final void m16505a(C1860a aVar) throws JSONException {
        if (TextUtils.isEmpty(aVar.f8153c)) {
            m16504a(aVar.f8151a, C1860a.EnumC1861a.f8159c);
            return;
        }
        RunnableC1864d dVar = new RunnableC1864d(this, aVar);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            dVar.run();
        } else {
            new Handler(Looper.getMainLooper()).post(dVar);
        }
    }
}
