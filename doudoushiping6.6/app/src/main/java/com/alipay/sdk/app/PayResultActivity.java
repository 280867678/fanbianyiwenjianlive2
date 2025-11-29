package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2788e;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class PayResultActivity extends Activity {

    /* renamed from: a */
    public static final String f5415a = "{\"isLogin\":\"false\"}";

    /* renamed from: b */
    public static final HashMap<String, Object> f5416b = new HashMap<>();

    /* renamed from: c */
    public static final String f5417c = "hk.alipay.wallet";

    /* renamed from: d */
    public static final String f5418d = "phonecashier.pay.hash";

    /* renamed from: e */
    public static final String f5419e = "orderSuffix";

    /* renamed from: f */
    public static final String f5420f = "externalPkgName";

    /* renamed from: g */
    public static final String f5421g = "phonecashier.pay.result";

    /* renamed from: h */
    public static final String f5422h = "phonecashier.pay.resultOrderHash";

    /* renamed from: i */
    private C2773a f5423i = null;

    /* renamed from: com.alipay.sdk.app.PayResultActivity$a */
    /* loaded from: classes2.dex */
    public static final class C2725a {

        /* renamed from: a */
        public static volatile String f5424a;

        /* renamed from: b */
        public static volatile String f5425b;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra(f5419e))) {
                C2725a.f5424a = intent.getStringExtra(f5418d);
                String stringExtra = intent.getStringExtra(f5419e);
                String stringExtra2 = intent.getStringExtra(f5420f);
                this.f5423i = C2773a.C2774a.m66666a(intent);
                if (this.f5423i == null) {
                    finish();
                }
                m66865a(this, C2725a.f5424a, stringExtra, stringExtra2);
                m66866a(this, 300);
                return;
            }
            if (this.f5423i == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra(f5421g);
            int intExtra = intent.getIntExtra(f5422h, 0);
            if (intExtra != 0 && TextUtils.equals(C2725a.f5424a, String.valueOf(intExtra))) {
                if (!TextUtils.isEmpty(stringExtra3)) {
                    m66863a(stringExtra3, C2725a.f5424a);
                } else {
                    m66864a(C2725a.f5424a);
                }
                C2725a.f5424a = "";
                m66866a(this, 300);
                return;
            }
            C2773a aVar = this.f5423i;
            C2728a.m66836a(aVar, C2734c.f5493b, C2734c.f5478ad, "Expected " + C2725a.f5424a + ", got " + intExtra);
            m66864a(C2725a.f5424a);
            m66866a(this, 300);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private static void m66865a(Activity activity, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Intent intent = new Intent();
            try {
                intent.setPackage(f5417c);
                intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
            } catch (UnsupportedEncodingException e) {
                C2788e.m66577a(e);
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
    private static void m66864a(String str) {
        C2725a.f5425b = C2743j.m66787c();
        m66862a(f5416b, str);
    }

    /* renamed from: a */
    private static void m66863a(String str, String str2) {
        C2725a.f5425b = str;
        m66862a(f5416b, str2);
    }

    /* renamed from: a */
    private static void m66866a(Activity activity, int i) {
        new Handler().postDelayed(new RunnableC2739f(activity), i);
    }

    /* renamed from: a */
    private static boolean m66862a(HashMap<String, Object> hashMap, String str) {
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
