package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1040c;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class PayResultActivity extends Activity {

    /* renamed from: a */
    public static final String f265a = "{\"isLogin\":\"false\"}";

    /* renamed from: b */
    public static final HashMap<String, Object> f266b = new HashMap<>();

    /* renamed from: c */
    public static final String f267c = "hk.alipay.wallet";

    /* renamed from: d */
    public static final String f268d = "phonecashier.pay.hash";

    /* renamed from: e */
    public static final String f269e = "orderSuffix";

    /* renamed from: f */
    public static final String f270f = "externalPkgName";

    /* renamed from: g */
    public static final String f271g = "phonecashier.pay.result";

    /* renamed from: h */
    public static final String f272h = "phonecashier.pay.resultOrderHash";

    /* renamed from: i */
    private C1031a f273i = null;

    /* renamed from: com.alipay.sdk.app.PayResultActivity$a */
    /* loaded from: classes.dex */
    public static final class C0981a {

        /* renamed from: a */
        public static volatile String f274a;

        /* renamed from: b */
        public static volatile String f275b;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra(f269e))) {
                C0981a.f274a = intent.getStringExtra(f268d);
                String stringExtra = intent.getStringExtra(f269e);
                String stringExtra2 = intent.getStringExtra(f270f);
                this.f273i = C1031a.C1032a.m2091a(intent);
                if (this.f273i == null) {
                    finish();
                }
                m2295a(this, C0981a.f274a, stringExtra, stringExtra2);
                m2296a(this, 300);
                return;
            }
            if (this.f273i == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra(f271g);
            int intExtra = intent.getIntExtra(f272h, 0);
            if (intExtra != 0 && TextUtils.equals(C0981a.f274a, String.valueOf(intExtra))) {
                if (!TextUtils.isEmpty(stringExtra3)) {
                    m2293a(stringExtra3, C0981a.f274a);
                } else {
                    m2294a(C0981a.f274a);
                }
                C0981a.f274a = "";
                m2296a(this, 300);
                return;
            }
            C1031a aVar = this.f273i;
            C0994a.m2247a(aVar, C1000c.f373b, C1000c.f358ad, "Expected " + C0981a.f274a + ", got " + intExtra);
            m2294a(C0981a.f274a);
            m2296a(this, 300);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private static void m2295a(Activity activity, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Intent intent = new Intent();
            try {
                intent.setPackage(f267c);
                intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
            } catch (UnsupportedEncodingException e) {
                C1040c.m2031a(e);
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
    private static void m2294a(String str) {
        C0981a.f275b = C0992j.m2258c();
        m2292a(f266b, str);
    }

    /* renamed from: a */
    private static void m2293a(String str, String str2) {
        C0981a.f275b = str;
        m2292a(f266b, str2);
    }

    /* renamed from: a */
    private static void m2296a(Activity activity, int i) {
        new Handler().postDelayed(new RunnableC0988f(activity), i);
    }

    /* renamed from: a */
    private static boolean m2292a(HashMap<String, Object> hashMap, String str) {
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
