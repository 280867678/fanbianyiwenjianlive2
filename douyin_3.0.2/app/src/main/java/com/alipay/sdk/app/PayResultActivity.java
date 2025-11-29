package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.util.C1487e;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public final class PayResultActivity extends Activity {

    /* renamed from: a */
    public static final String f9645a = "{\"isLogin\":\"false\"}";

    /* renamed from: b */
    public static final HashMap<String, Object> f9646b = new HashMap<>();

    /* renamed from: c */
    public static final String f9647c = "hk.alipay.wallet";

    /* renamed from: d */
    public static final String f9648d = "phonecashier.pay.hash";

    /* renamed from: e */
    public static final String f9649e = "orderSuffix";

    /* renamed from: f */
    public static final String f9650f = "externalPkgName";

    /* renamed from: g */
    public static final String f9651g = "phonecashier.pay.result";

    /* renamed from: h */
    public static final String f9652h = "phonecashier.pay.resultOrderHash";

    /* renamed from: i */
    private C1473a f9653i = null;

    /* renamed from: com.alipay.sdk.app.PayResultActivity$a */
    /* loaded from: classes.dex */
    public static final class C1431a {

        /* renamed from: a */
        public static volatile String f9655a;

        /* renamed from: b */
        public static volatile String f9656b;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra(f9649e))) {
                C1431a.f9655a = intent.getStringExtra(f9648d);
                String stringExtra = intent.getStringExtra(f9649e);
                String stringExtra2 = intent.getStringExtra(f9650f);
                this.f9653i = C1473a.C1474a.m28772a(intent);
                if (this.f9653i == null) {
                    finish();
                }
                m28974a(this, C1431a.f9655a, stringExtra, stringExtra2);
                m28975a(this, (int) IjkMediaCodecInfo.f34387e);
                return;
            }
            if (this.f9653i == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra(f9651g);
            int intExtra = intent.getIntExtra(f9652h, 0);
            if (intExtra != 0 && TextUtils.equals(C1431a.f9655a, String.valueOf(intExtra))) {
                if (!TextUtils.isEmpty(stringExtra3)) {
                    m28972a(stringExtra3, C1431a.f9655a);
                } else {
                    m28973a(C1431a.f9655a);
                }
                C1431a.f9655a = "";
                m28975a(this, (int) IjkMediaCodecInfo.f34387e);
                return;
            }
            C1473a aVar = this.f9653i;
            C1436a.m28942a(aVar, C1442b.f9735b, C1442b.f9720af, "Expected " + C1431a.f9655a + ", got " + intExtra);
            m28973a(C1431a.f9655a);
            m28975a(this, (int) IjkMediaCodecInfo.f34387e);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private static void m28974a(Activity activity, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Intent intent = new Intent();
            try {
                intent.setPackage(f9647c);
                intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
            } catch (UnsupportedEncodingException e) {
                C1487e.m28689a(e);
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
    private static void m28973a(String str) {
        C1431a.f9656b = C1443b.m28898c();
        m28971a(f9646b, str);
    }

    /* renamed from: a */
    private static void m28972a(String str, String str2) {
        C1431a.f9656b = str;
        m28971a(f9646b, str2);
    }

    /* renamed from: a */
    private static void m28975a(final Activity activity, int i) {
        new Handler().postDelayed(new Runnable() { // from class: com.alipay.sdk.app.PayResultActivity.1
            @Override // java.lang.Runnable
            public void run() {
                activity.finish();
            }
        }, i);
    }

    /* renamed from: a */
    private static boolean m28971a(HashMap<String, Object> hashMap, String str) {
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
