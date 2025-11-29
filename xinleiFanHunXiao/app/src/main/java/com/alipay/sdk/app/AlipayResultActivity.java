package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.l;
import com.slzhibo.library.analytics.AopConstants;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AlipayResultActivity extends Activity {
    public static final ConcurrentHashMap<String, a> a = new ConcurrentHashMap<>();

    /* loaded from: classes.dex */
    public interface a {
        void a(int i, String str, String str2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Throwable th;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("session");
            Bundle bundleExtra = intent.getBundleExtra(l.c);
            String stringExtra2 = intent.getStringExtra(AopConstants.SCENE);
            com.alipay.sdk.sys.a a2 = a.C0014a.a(stringExtra);
            if (a2 == null) {
                finish();
                return;
            }
            com.alipay.sdk.app.statistic.a.b(a2, c.b, "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
            if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                a(stringExtra, bundleExtra);
                return;
            }
            if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                    JSONObject jSONObject2 = jSONObject.getJSONObject(l.c);
                    stringExtra = jSONObject.getString("session");
                    com.alipay.sdk.app.statistic.a.b(a2, c.b, "BSPUriSession", stringExtra);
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
                        com.alipay.sdk.app.statistic.a.a(a2, c.b, "BSPResEx", th);
                        com.alipay.sdk.app.statistic.a.a(a2, c.b, c.al, th);
                        if (!TextUtils.isEmpty(stringExtra)) {
                        }
                        com.alipay.sdk.app.statistic.a.b(this, a2, "", a2.p);
                        finish();
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                com.alipay.sdk.app.statistic.a.b(this, a2, "", a2.p);
                finish();
                return;
            }
            com.alipay.sdk.app.statistic.a.b(a2, c.b, c.O, "" + SystemClock.elapsedRealtime());
            OpenAuthTask.a(stringExtra, (int) OpenAuthTask.OK, "OK", bundleExtra);
            com.alipay.sdk.app.statistic.a.b(this, a2, "", a2.p);
            finish();
        } catch (Throwable unused) {
            finish();
        }
    }

    private void a(String str, Bundle bundle) {
        a remove = a.remove(str);
        if (remove != null) {
            try {
                remove.a(bundle.getInt("endCode"), bundle.getString(l.b), bundle.getString(l.c));
            } finally {
                finish();
            }
        }
    }
}
