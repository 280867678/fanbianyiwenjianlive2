package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.sys.C0978a;
import com.bumptech.glide.load.Key;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public class AlipayResultActivity extends Activity {

    /* renamed from: a */
    public static final ConcurrentHashMap<String, AbstractC0931a> f899a = new ConcurrentHashMap<>();

    /* renamed from: com.alipay.sdk.app.AlipayResultActivity$a */
    public interface AbstractC0931a {
        /* renamed from: a */
        void mo12617a(int i, String str, String str2);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c4 A[ADDED_TO_REGION] */
    public void onCreate(Bundle bundle) {
        Throwable th;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            try {
                String stringExtra = intent.getStringExtra("session");
                Bundle bundleExtra = intent.getBundleExtra("result");
                String stringExtra2 = intent.getStringExtra("scene");
                C0978a a = C0978a.C0979a.m1272a(stringExtra);
                if (a == null) {
                    finish();
                    return;
                }
                C0944a.m1112b(a, "biz", "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
                if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                    m1041a(stringExtra, bundleExtra);
                    return;
                }
                if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), Key.STRING_CHARSET_NAME));
                        JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                        stringExtra = jSONObject.getString("session");
                        C0944a.m1112b(a, "biz", "BSPUriSession", stringExtra);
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
                            C0944a.m1108a(a, "biz", "BSPResEx", th);
                            C0944a.m1108a(a, "biz", "ParseSchemeQueryError", th);
                            if (!TextUtils.isEmpty(stringExtra)) {
                            }
                            C0944a.m1111b(this, a, "", a.f1026p);
                            finish();
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        C0944a.m1108a(a, "biz", "BSPResEx", th);
                        C0944a.m1108a(a, "biz", "ParseSchemeQueryError", th);
                        if (!TextUtils.isEmpty(stringExtra)) {
                        }
                        C0944a.m1111b(this, a, "", a.f1026p);
                        finish();
                        return;
                    }
                }
                if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                    C0944a.m1111b(this, a, "", a.f1026p);
                    finish();
                    return;
                }
                try {
                    C0944a.m1112b(a, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
                    OpenAuthTask.m1054a(stringExtra, 9000, "OK", bundleExtra);
                } finally {
                    C0944a.m1111b(this, a, "", a.f1026p);
                    finish();
                }
            } catch (Throwable th4) {
                C0944a.m1108a((C0978a) null, "biz", "BSPSerError", th4);
                C0944a.m1108a((C0978a) null, "biz", "ParseBundleSerializableError", th4);
                finish();
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private void m1041a(String str, Bundle bundle) {
        AbstractC0931a remove = f899a.remove(str);
        if (remove == null) {
            finish();
            return;
        }
        try {
            remove.mo12617a(bundle.getInt("endCode"), bundle.getString("memo"), bundle.getString("result"));
        } finally {
            finish();
        }
    }
}
