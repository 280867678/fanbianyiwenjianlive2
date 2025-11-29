package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import c.a.b.i.a;
import com.alipay.sdk.app.c.b;
import com.alipay.sdk.util.j;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AlipayResultActivity extends Activity {
    public static final ConcurrentHashMap<String, a> o0 = new ConcurrentHashMap<>();

    /* loaded from: classes.dex */
    public interface a {
        void a(int i, String str, String str2);
    }

    private void a(String str, Bundle bundle) {
        a remove = o0.remove(str);
        if (remove != null) {
            try {
                remove.a(bundle.getInt("endCode"), bundle.getString(j.f3201b), bundle.getString(j.f3202c));
            } finally {
                finish();
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Throwable th;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("session");
            Bundle bundleExtra = intent.getBundleExtra(j.f3202c);
            String stringExtra2 = intent.getStringExtra("scene");
            c.a.b.i.a a2 = a.C0092a.a(stringExtra);
            if (a2 == null) {
                finish();
                return;
            }
            com.alipay.sdk.app.c.a.b(a2, b.l, "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
            if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                a(stringExtra, bundleExtra);
                return;
            }
            if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                    JSONObject jSONObject2 = jSONObject.getJSONObject(j.f3202c);
                    stringExtra = jSONObject.getString("session");
                    com.alipay.sdk.app.c.a.b(a2, b.l, "BSPUriSession", stringExtra);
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
                        com.alipay.sdk.app.c.a.a(a2, b.l, "BSPResEx", th);
                        com.alipay.sdk.app.c.a.a(a2, b.l, b.x0, th);
                        if (!TextUtils.isEmpty(stringExtra)) {
                        }
                        com.alipay.sdk.app.c.a.b(this, a2, "", a2.f2635d);
                        finish();
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                com.alipay.sdk.app.c.a.b(this, a2, "", a2.f2635d);
                finish();
                return;
            }
            com.alipay.sdk.app.c.a.b(a2, b.l, b.Z, "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.app.c.a.b(a2, b.l, b.a0, bundleExtra.getInt("endCode", -1) + "|" + bundleExtra.getString(j.f3201b, "-"));
            OpenAuthTask.a(stringExtra, (int) OpenAuthTask.g, "OK", bundleExtra);
            com.alipay.sdk.app.c.a.b(this, a2, "", a2.f2635d);
            finish();
        } catch (Throwable unused) {
            finish();
        }
    }
}
