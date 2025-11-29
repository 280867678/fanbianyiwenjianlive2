package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2797m;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import io.fabric.sdk.android.services.settings.C17720u;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class AlipayResultActivity extends Activity {

    /* renamed from: a */
    public static final ConcurrentHashMap<String, AbstractC2722a> f5385a = new ConcurrentHashMap<>();

    /* renamed from: com.alipay.sdk.app.AlipayResultActivity$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2722a {
        /* renamed from: a */
        void mo66557a(int i, String str, String str2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Throwable th;
        JSONObject jSONObject;
        Bundle bundle2;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra(C17720u.f56332e);
            Bundle bundleExtra = intent.getBundleExtra("result");
            String stringExtra2 = intent.getStringExtra(AopConstants.SCENE);
            C2773a a = C2773a.C2774a.m66663a(stringExtra);
            if (a == null) {
                finish();
                return;
            }
            C2728a.m66831b(a, C2734c.f5493b, "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
            if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                m66886a(stringExtra, bundleExtra);
                return;
            }
            if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                    jSONObject = jSONObject2.getJSONObject("result");
                    stringExtra = jSONObject2.getString(C17720u.f56332e);
                    C2728a.m66831b(a, C2734c.f5493b, "BSPUriSession", stringExtra);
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
                    C2728a.m66835a(a, C2734c.f5493b, "BSPResEx", th);
                    C2728a.m66835a(a, C2734c.f5493b, C2734c.f5486al, th);
                    if (!TextUtils.isEmpty(stringExtra)) {
                    }
                    C2728a.m66832b(this, a, "", a.f5678p);
                    finish();
                    return;
                }
            }
            if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                C2728a.m66832b(this, a, "", a.f5678p);
                finish();
                return;
            }
            C2728a.m66831b(a, C2734c.f5493b, C2734c.f5462O, "" + SystemClock.elapsedRealtime());
            OpenAuthTask.m66869a(stringExtra, (int) OpenAuthTask.f5399a, "OK", bundleExtra);
            C2728a.m66832b(this, a, "", a.f5678p);
            finish();
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private void m66886a(String str, Bundle bundle) {
        AbstractC2722a remove = f5385a.remove(str);
        if (remove != null) {
            try {
                remove.mo66557a(bundle.getInt("endCode"), bundle.getString(C2797m.f5775b), bundle.getString("result"));
            } finally {
                finish();
            }
        }
    }
}
