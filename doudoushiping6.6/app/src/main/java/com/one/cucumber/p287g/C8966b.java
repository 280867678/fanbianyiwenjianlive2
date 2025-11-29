package com.one.cucumber.p287g;

import android.content.Context;
import com.mixpanel.android.mpmetrics.C8369j;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.utils.C10624ag;
import com.success.wtsecret.base.C11999d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.g.b */
/* loaded from: classes3.dex */
public class C8966b implements AbstractC8965a {

    /* renamed from: a */
    private static final String f29601a = "MixpanelHelper";

    /* renamed from: b */
    private static String f29602b = "";

    /* renamed from: c */
    private static volatile C8966b f29603c;

    /* renamed from: d */
    private C8369j f29604d;

    private C8966b() {
    }

    /* renamed from: a */
    public static C8966b m41232a() {
        if (f29603c == null) {
            synchronized (C8966b.class) {
                if (f29603c == null) {
                    f29603c = new C8966b();
                }
            }
        }
        return f29603c;
    }

    @Override // com.one.cucumber.p287g.AbstractC8965a
    /* renamed from: a */
    public void mo41231a(Context context) {
        Exception e;
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("config.json")));
                String str = "";
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        str = str + readLine;
                    } catch (IOException unused) {
                    }
                }
                JSONObject jSONObject = new JSONObject(str).getJSONObject("config");
                if (jSONObject != null) {
                    f29602b = jSONObject.getString("mixpanelToken");
                }
                if (!C11999d.m31839a(f29602b)) {
                    this.f29604d = C8369j.m42715b(context, f29602b);
                }
            } catch (JSONException e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (IOException e3) {
            e = e3;
            e.printStackTrace();
        }
    }

    @Override // com.one.cucumber.p287g.AbstractC8965a
    /* renamed from: a */
    public void mo41229a(String str, JSONObject jSONObject) {
        C8369j jVar = this.f29604d;
        if (jVar != null) {
            jVar.m42722a(str, jSONObject);
            C10624ag.m36657b(f29601a, "trackEvent event: " + str + " customParams: " + jSONObject);
        }
    }

    @Override // com.one.cucumber.p287g.AbstractC8965a
    /* renamed from: a */
    public void mo41230a(String str) {
        if (this.f29604d != null) {
            JSONObject a = C8987b.m41161a();
            this.f29604d.m42722a(str, a);
            C10624ag.m36657b(f29601a, "trackEvent event: " + str + " customParams: " + a);
        }
    }

    @Override // com.one.cucumber.p287g.AbstractC8965a
    /* renamed from: b */
    public void mo41228b(String str) {
        C8369j jVar = this.f29604d;
        if (jVar != null) {
            jVar.m42738a(str);
            this.f29604d.m42687g().mo42618a(str);
            C10624ag.m36657b(f29601a, "identifyUser identify: " + str);
        }
    }

    @Override // com.one.cucumber.p287g.AbstractC8965a
    /* renamed from: b */
    public void mo41227b(String str, JSONObject jSONObject) {
        C8369j jVar = this.f29604d;
        if (jVar != null) {
            jVar.m42687g().mo42641a(str, (Object) jSONObject);
            C10624ag.m36657b(f29601a, "setUserProperties event: " + str + " customParams: " + jSONObject);
        }
    }
}
