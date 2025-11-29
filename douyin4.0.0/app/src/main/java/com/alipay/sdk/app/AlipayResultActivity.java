package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1708j;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AlipayResultActivity extends Activity {

    /* renamed from: a */
    public static final ConcurrentHashMap<String, AbstractC1637a> f11143a = new ConcurrentHashMap<>();

    /* renamed from: com.alipay.sdk.app.AlipayResultActivity$a */
    /* loaded from: classes.dex */
    public interface AbstractC1637a {
        /* renamed from: a */
        void mo32514a(int i, String str, String str2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Throwable th;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("session");
            Bundle bundleExtra = intent.getBundleExtra(C1708j.f11548c);
            String stringExtra2 = intent.getStringExtra("scene");
            C1685a a = C1685a.C1686a.m32613a(stringExtra);
            if (a == null) {
                finish();
                return;
            }
            C1648a.m32781b(a, C1654b.f11265b, "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
            if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                m32840a(stringExtra, bundleExtra);
                return;
            }
            if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                    JSONObject jSONObject2 = jSONObject.getJSONObject(C1708j.f11548c);
                    stringExtra = jSONObject.getString("session");
                    C1648a.m32781b(a, C1654b.f11265b, "BSPUriSession", stringExtra);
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
                        C1648a.m32785a(a, C1654b.f11265b, "BSPResEx", th);
                        C1648a.m32785a(a, C1654b.f11265b, C1654b.f11258an, th);
                        if (!TextUtils.isEmpty(stringExtra)) {
                        }
                        C1648a.m32782b(this, a, "", a.f11453q);
                        finish();
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                C1648a.m32782b(this, a, "", a.f11453q);
                finish();
                return;
            }
            C1648a.m32781b(a, C1654b.f11265b, C1654b.f11233P, "" + SystemClock.elapsedRealtime());
            C1648a.m32781b(a, C1654b.f11265b, C1654b.f11234Q, bundleExtra.getInt("endCode", -1) + "|" + bundleExtra.getString(C1708j.f11547b, "-"));
            OpenAuthTask.m32823a(stringExtra, (int) OpenAuthTask.f11158a, "OK", bundleExtra);
            C1648a.m32782b(this, a, "", a.f11453q);
            finish();
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private void m32840a(String str, Bundle bundle) {
        AbstractC1637a remove = f11143a.remove(str);
        if (remove != null) {
            try {
                remove.mo32514a(bundle.getInt("endCode"), bundle.getString(C1708j.f11547b), bundle.getString(C1708j.f11548c));
            } finally {
                finish();
            }
        }
    }
}
