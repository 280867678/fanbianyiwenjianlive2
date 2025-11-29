package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1050l;
import com.slzhibo.library.analytics.AopConstants;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AlipayResultActivity extends Activity {

    /* renamed from: a */
    public static final ConcurrentHashMap<String, AbstractC0979a> f241a = new ConcurrentHashMap<>();

    /* renamed from: com.alipay.sdk.app.AlipayResultActivity$a */
    /* loaded from: classes.dex */
    public interface AbstractC0979a {
        /* renamed from: a */
        void mo2008a(int i, String str, String str2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Throwable th;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("session");
            Bundle bundleExtra = intent.getBundleExtra(C1050l.f661c);
            String stringExtra2 = intent.getStringExtra(AopConstants.SCENE);
            C1031a a = C1031a.C1032a.m2088a(stringExtra);
            if (a == null) {
                finish();
                return;
            }
            C0994a.m2242b(a, C1000c.f373b, "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
            if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                m2311a(stringExtra, bundleExtra);
                return;
            }
            if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                    JSONObject jSONObject2 = jSONObject.getJSONObject(C1050l.f661c);
                    stringExtra = jSONObject.getString("session");
                    C0994a.m2242b(a, C1000c.f373b, "BSPUriSession", stringExtra);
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
                        C0994a.m2246a(a, C1000c.f373b, "BSPResEx", th);
                        C0994a.m2246a(a, C1000c.f373b, C1000c.f366al, th);
                        if (!TextUtils.isEmpty(stringExtra)) {
                        }
                        C0994a.m2243b(this, a, "", a.f579p);
                        finish();
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                C0994a.m2243b(this, a, "", a.f579p);
                finish();
                return;
            }
            C0994a.m2242b(a, C1000c.f373b, C1000c.f342O, "" + SystemClock.elapsedRealtime());
            OpenAuthTask.m2297a(stringExtra, (int) OpenAuthTask.f253OK, "OK", bundleExtra);
            C0994a.m2243b(this, a, "", a.f579p);
            finish();
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private void m2311a(String str, Bundle bundle) {
        AbstractC0979a remove = f241a.remove(str);
        if (remove != null) {
            try {
                remove.mo2008a(bundle.getInt("endCode"), bundle.getString(C1050l.f660b), bundle.getString(C1050l.f661c));
            } finally {
                finish();
            }
        }
    }
}
