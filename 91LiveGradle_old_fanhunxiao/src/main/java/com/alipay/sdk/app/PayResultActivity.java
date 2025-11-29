package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0986c;
import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

public final class PayResultActivity extends Activity {

    /* renamed from: b */
    public static final HashMap<String, Object> f912b = new HashMap<>();

    /* renamed from: i */
    private C0978a f913i = null;

    /* renamed from: com.alipay.sdk.app.PayResultActivity$a */
    public static final class C0932a {

        /* renamed from: a */
        public static volatile String f914a;

        /* renamed from: b */
        public static volatile String f915b;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra("orderSuffix"))) {
                C0932a.f914a = intent.getStringExtra("phonecashier.pay.hash");
                String stringExtra = intent.getStringExtra("orderSuffix");
                String stringExtra2 = intent.getStringExtra("externalPkgName");
                this.f913i = C0978a.C0979a.m1271a(intent);
                if (this.f913i == null) {
                    finish();
                }
                m1056a(this, C0932a.f914a, stringExtra, stringExtra2);
                m1055a(this, 300);
                return;
            }
            if (this.f913i == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra("phonecashier.pay.result");
            int intExtra = intent.getIntExtra("phonecashier.pay.resultOrderHash", 0);
            if (intExtra != 0) {
                if (TextUtils.equals(C0932a.f914a, String.valueOf(intExtra))) {
                    if (!TextUtils.isEmpty(stringExtra3)) {
                        m1058a(stringExtra3, C0932a.f914a);
                    } else {
                        m1057a(C0932a.f914a);
                    }
                    C0932a.f914a = "";
                    m1055a(this, 300);
                    return;
                }
            }
            C0978a aVar = this.f913i;
            C0944a.m1107a(aVar, "biz", "SchemePayWrongHashEx", "Expected " + C0932a.f914a + ", got " + intExtra);
            m1057a(C0932a.f914a);
            m1055a(this, 300);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private static void m1056a(Activity activity, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Intent intent = new Intent();
            try {
                intent.setPackage("hk.alipay.wallet");
                intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, Key.STRING_CHARSET_NAME) + "&orderSuffix=" + URLEncoder.encode(str2, Key.STRING_CHARSET_NAME) + "&packageName=" + URLEncoder.encode(str3, Key.STRING_CHARSET_NAME) + "&externalPkgName=" + URLEncoder.encode(str3, Key.STRING_CHARSET_NAME)));
            } catch (UnsupportedEncodingException e) {
                C0986c.m1317a(e);
            }
            if (activity != null) {
                try {
                    activity.startActivity(intent);
                } catch (Throwable unused) {
                    activity.finish();
                }
            }
        }
    }

    /* renamed from: a */
    private static void m1057a(String str) {
        C0932a.f915b = C0942j.m1097c();
        m1059a(f912b, str);
    }

    /* renamed from: a */
    private static void m1058a(String str, String str2) {
        C0932a.f915b = str;
        m1059a(f912b, str2);
    }

    /* renamed from: a */
    private static void m1055a(Activity activity, int i) {
        new Handler().postDelayed(new RunnableC0938f(activity), (long) i);
    }

    /* renamed from: a */
    private static boolean m1059a(HashMap<String, Object> hashMap, String str) {
        Object obj;
        if (hashMap == null || str == null || (obj = hashMap.get(str)) == null) {
            return false;
        }
        synchronized (obj) {
            obj.notifyAll();
        }
        return true;
    }
}
