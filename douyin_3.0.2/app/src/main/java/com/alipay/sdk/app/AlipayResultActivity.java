package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.util.C1496j;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AlipayResultActivity extends Activity {

    /* renamed from: a */
    public static final ConcurrentHashMap<String, AbstractC1425a> f9613a = new ConcurrentHashMap<>();

    /* renamed from: com.alipay.sdk.app.AlipayResultActivity$a */
    /* loaded from: classes.dex */
    public interface AbstractC1425a {
        /* renamed from: a */
        void mo28670a(int i, String str, String str2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Throwable th;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("session");
            Bundle bundleExtra = intent.getBundleExtra(C1496j.f10018c);
            String stringExtra2 = intent.getStringExtra("scene");
            C1473a a = C1473a.C1474a.m28769a(stringExtra);
            if (a == null) {
                finish();
                return;
            }
            C1436a.m28937b(a, C1442b.f9735b, "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
            if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                m28996a(stringExtra, bundleExtra);
                return;
            }
            if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                    JSONObject jSONObject2 = jSONObject.getJSONObject(C1496j.f10018c);
                    stringExtra = jSONObject.getString("session");
                    C1436a.m28937b(a, C1442b.f9735b, "BSPUriSession", stringExtra);
                    Bundle bundle2 = new Bundle();
                    try {
                        Iterator<String> keys = jSONObject2.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            bundle2.putString(next, jSONObject2.getString(next));
                        }
                        bundleExtra = bundle2;
                    } catch (Throwable th2) {
                        th = th2;
                        bundleExtra = bundle2;
                        C1436a.m28941a(a, C1442b.f9735b, "BSPResEx", th);
                        C1436a.m28941a(a, C1442b.f9735b, C1442b.f9728an, th);
                        if (!TextUtils.isEmpty(stringExtra)) {
                        }
                        C1436a.m28938b(this, a, "", a.f9923q);
                        finish();
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                C1436a.m28938b(this, a, "", a.f9923q);
                finish();
                return;
            }
            C1436a.m28937b(a, C1442b.f9735b, C1442b.f9703P, "" + SystemClock.elapsedRealtime());
            C1436a.m28937b(a, C1442b.f9735b, C1442b.f9704Q, bundleExtra.getInt("endCode", -1) + "|" + bundleExtra.getString(C1496j.f10017b, "-"));
            OpenAuthTask.m28979a(stringExtra, (int) OpenAuthTask.f9628a, "OK", bundleExtra);
            C1436a.m28938b(this, a, "", a.f9923q);
            finish();
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private void m28996a(String str, Bundle bundle) {
        AbstractC1425a remove = f9613a.remove(str);
        if (remove != null) {
            try {
                remove.mo28670a(bundle.getInt("endCode"), bundle.getString(C1496j.f10017b), bundle.getString(C1496j.f10018c));
            } finally {
                finish();
            }
        }
    }
}
