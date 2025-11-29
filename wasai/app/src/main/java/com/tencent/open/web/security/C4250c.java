package com.tencent.open.web.security;

import android.webkit.WebView;
import com.tencent.open.C4183a;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p415c.C4223c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.web.security.c */
/* loaded from: classes.dex */
public class C4250c extends C4183a.C4184a {

    /* renamed from: d */
    private String f19032d;

    public C4250c(WebView webView, long j, String str, String str2) {
        super(webView, j, str);
        this.f19032d = str2;
    }

    @Override // com.tencent.open.C4183a.C4184a
    /* renamed from: a */
    public void mo5427a(Object obj) {
        C4195f.m5597a("openSDK_LOG.SecureJsListener", "-->onComplete, result: " + obj);
    }

    @Override // com.tencent.open.C4183a.C4184a
    /* renamed from: a */
    public void mo5428a() {
        C4195f.m5594b("openSDK_LOG.SecureJsListener", "-->onNoMatchMethod...");
    }

    @Override // com.tencent.open.C4183a.C4184a
    /* renamed from: a */
    public void mo5426a(String str) {
        C4195f.m5597a("openSDK_LOG.SecureJsListener", "-->onCustomCallback, js: " + str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", !C4223c.f18969a ? -4 : 0);
            jSONObject.put("sn", this.f18856b);
            jSONObject.put("data", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        m5425b(jSONObject.toString());
    }

    /* renamed from: b */
    private void m5425b(String str) {
        WebView webView = this.f18855a.get();
        if (webView != null) {
            StringBuffer stringBuffer = new StringBuffer("javascript:");
            stringBuffer.append("if(!!");
            stringBuffer.append(this.f19032d);
            stringBuffer.append("){");
            stringBuffer.append(this.f19032d);
            stringBuffer.append("(");
            stringBuffer.append(str);
            stringBuffer.append(")}");
            String stringBuffer2 = stringBuffer.toString();
            C4195f.m5597a("openSDK_LOG.SecureJsListener", "-->callback, callback: " + stringBuffer2);
            webView.loadUrl(stringBuffer2);
        }
    }
}
