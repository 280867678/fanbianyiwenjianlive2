package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.util.C2613c;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class PayResultActivity extends Activity {

    /* renamed from: a */
    public static final String f8780a = "{\"isLogin\":\"false\"}";

    /* renamed from: b */
    public static final HashMap<String, Object> f8781b = new HashMap<>();

    /* renamed from: c */
    public static final String f8782c = "hk.alipay.wallet";

    /* renamed from: d */
    public static final String f8783d = "phonecashier.pay.hash";

    /* renamed from: e */
    public static final String f8784e = "orderSuffix";

    /* renamed from: f */
    public static final String f8785f = "externalPkgName";

    /* renamed from: g */
    public static final String f8786g = "phonecashier.pay.result";

    /* renamed from: h */
    public static final String f8787h = "phonecashier.pay.resultOrderHash";

    /* renamed from: i */
    public C2605a f8788i = null;

    /* renamed from: com.alipay.sdk.app.PayResultActivity$a */
    /* loaded from: classes.dex */
    public static final class C2561a {

        /* renamed from: a */
        public static volatile String f8790a;

        /* renamed from: b */
        public static volatile String f8791b;
    }

    /* renamed from: a */
    public static void m35707a(Activity activity, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Intent intent = new Intent();
            try {
                intent.setPackage(f8782c);
                intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
            } catch (UnsupportedEncodingException e) {
                C2613c.m35466a(e);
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

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra(f8784e))) {
                C2561a.f8790a = intent.getStringExtra(f8783d);
                String stringExtra = intent.getStringExtra(f8784e);
                String stringExtra2 = intent.getStringExtra(f8785f);
                this.f8788i = C2605a.C2606a.m35507a(intent);
                if (this.f8788i == null) {
                    finish();
                }
                m35707a(this, C2561a.f8790a, stringExtra, stringExtra2);
                m35708a(this, 300);
                return;
            }
            if (this.f8788i == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra(f8786g);
            int intExtra = intent.getIntExtra(f8787h, 0);
            if (intExtra != 0 && TextUtils.equals(C2561a.f8790a, String.valueOf(intExtra))) {
                if (!TextUtils.isEmpty(stringExtra3)) {
                    m35705a(stringExtra3, C2561a.f8790a);
                } else {
                    m35706a(C2561a.f8790a);
                }
                C2561a.f8790a = "";
                m35708a(this, 300);
                return;
            }
            C2605a aVar = this.f8788i;
            C2568a.m35665a(aVar, "biz", "SchemePayWrongHashEx", "Expected " + C2561a.f8790a + ", got " + intExtra);
            m35706a(C2561a.f8790a);
            m35708a(this, 300);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    public static void m35706a(String str) {
        C2561a.f8791b = C2566b.m35673c();
        m35704a(f8781b, str);
    }

    /* renamed from: a */
    public static void m35705a(String str, String str2) {
        C2561a.f8791b = str;
        m35704a(f8781b, str2);
    }

    /* renamed from: a */
    public static void m35708a(final Activity activity, int i) {
        new Handler().postDelayed(new Runnable() { // from class: com.alipay.sdk.app.PayResultActivity.1
            @Override // java.lang.Runnable
            public void run() {
                activity.finish();
            }
        }, i);
    }

    /* renamed from: a */
    public static boolean m35704a(HashMap<String, Object> hashMap, String str) {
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
