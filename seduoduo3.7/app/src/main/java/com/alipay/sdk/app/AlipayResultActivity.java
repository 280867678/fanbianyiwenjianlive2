package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.sys.C2605a;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AlipayResultActivity extends Activity {

    /* renamed from: a */
    public static final ConcurrentHashMap<String, AbstractC2556a> f8750a = new ConcurrentHashMap<>();

    /* renamed from: com.alipay.sdk.app.AlipayResultActivity$a */
    /* loaded from: classes.dex */
    public interface AbstractC2556a {
        /* renamed from: a */
        void mo35444a(int i, String str, String str2);
    }

    /* renamed from: a */
    public final void m35722a(String str, Bundle bundle) {
        AbstractC2556a remove = f8750a.remove(str);
        if (remove != null) {
            try {
                remove.mo35444a(bundle.getInt("endCode"), bundle.getString("memo"), bundle.getString("result"));
            } finally {
                finish();
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        Throwable th;
        JSONObject jSONObject;
        Bundle bundle2;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("session");
            Bundle bundleExtra = intent.getBundleExtra("result");
            String stringExtra2 = intent.getStringExtra("scene");
            C2605a a = C2605a.C2606a.m35504a(stringExtra);
            if (a == null) {
                finish();
                return;
            }
            C2568a.m35660b(a, "biz", "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
            if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                m35722a(stringExtra, bundleExtra);
                return;
            }
            if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                    jSONObject = jSONObject2.getJSONObject("result");
                    stringExtra = jSONObject2.getString("session");
                    C2568a.m35660b(a, "biz", "BSPUriSession", stringExtra);
                    bundle2 = new Bundle();
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        bundle2.putString(next, jSONObject.getString(next));
                    }
                    bundleExtra = bundle2;
                } catch (Throwable th3) {
                    th = th3;
                    bundleExtra = bundle2;
                    C2568a.m35664a(a, "biz", "BSPResEx", th);
                    C2568a.m35664a(a, "biz", "ParseSchemeQueryError", th);
                    if (!TextUtils.isEmpty(stringExtra)) {
                    }
                    C2568a.m35661b(this, a, "", a.f8917d);
                    finish();
                    return;
                }
            }
            if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                C2568a.m35661b(this, a, "", a.f8917d);
                finish();
                return;
            }
            C2568a.m35660b(a, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            C2568a.m35660b(a, "biz", "PgReturnV", bundleExtra.getInt("endCode", -1) + "|" + bundleExtra.getString("memo", "-"));
            OpenAuthTask.m35710a(stringExtra, 9000, "OK", bundleExtra);
            C2568a.m35661b(this, a, "", a.f8917d);
            finish();
        } catch (Throwable unused) {
            finish();
        }
    }
}
