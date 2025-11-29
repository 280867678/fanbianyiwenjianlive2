package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1699e;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public final class PayResultActivity extends Activity {

    /* renamed from: a */
    public static final String f11175a = "{\"isLogin\":\"false\"}";

    /* renamed from: b */
    public static final HashMap<String, Object> f11176b = new HashMap<>();

    /* renamed from: c */
    public static final String f11177c = "hk.alipay.wallet";

    /* renamed from: d */
    public static final String f11178d = "phonecashier.pay.hash";

    /* renamed from: e */
    public static final String f11179e = "orderSuffix";

    /* renamed from: f */
    public static final String f11180f = "externalPkgName";

    /* renamed from: g */
    public static final String f11181g = "phonecashier.pay.result";

    /* renamed from: h */
    public static final String f11182h = "phonecashier.pay.resultOrderHash";

    /* renamed from: i */
    private C1685a f11183i = null;

    /* renamed from: com.alipay.sdk.app.PayResultActivity$a */
    /* loaded from: classes.dex */
    public static final class C1643a {

        /* renamed from: a */
        public static volatile String f11185a;

        /* renamed from: b */
        public static volatile String f11186b;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra(f11179e))) {
                C1643a.f11185a = intent.getStringExtra(f11178d);
                String stringExtra = intent.getStringExtra(f11179e);
                String stringExtra2 = intent.getStringExtra(f11180f);
                this.f11183i = C1685a.C1686a.m32616a(intent);
                if (this.f11183i == null) {
                    finish();
                }
                m32818a(this, C1643a.f11185a, stringExtra, stringExtra2);
                m32819a(this, (int) IjkMediaCodecInfo.f37905e);
                return;
            }
            if (this.f11183i == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra(f11181g);
            int intExtra = intent.getIntExtra(f11182h, 0);
            if (intExtra != 0 && TextUtils.equals(C1643a.f11185a, String.valueOf(intExtra))) {
                if (!TextUtils.isEmpty(stringExtra3)) {
                    m32816a(stringExtra3, C1643a.f11185a);
                } else {
                    m32817a(C1643a.f11185a);
                }
                C1643a.f11185a = "";
                m32819a(this, (int) IjkMediaCodecInfo.f37905e);
                return;
            }
            C1685a aVar = this.f11183i;
            C1648a.m32786a(aVar, C1654b.f11265b, C1654b.f11250af, "Expected " + C1643a.f11185a + ", got " + intExtra);
            m32817a(C1643a.f11185a);
            m32819a(this, (int) IjkMediaCodecInfo.f37905e);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* renamed from: a */
    private static void m32818a(Activity activity, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Intent intent = new Intent();
            try {
                intent.setPackage(f11177c);
                intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
            } catch (UnsupportedEncodingException e) {
                C1699e.m32533a(e);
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
    private static void m32817a(String str) {
        C1643a.f11186b = C1655b.m32742c();
        m32815a(f11176b, str);
    }

    /* renamed from: a */
    private static void m32816a(String str, String str2) {
        C1643a.f11186b = str;
        m32815a(f11176b, str2);
    }

    /* renamed from: a */
    private static void m32819a(final Activity activity, int i) {
        new Handler().postDelayed(new Runnable() { // from class: com.alipay.sdk.app.PayResultActivity.1
            @Override // java.lang.Runnable
            public void run() {
                activity.finish();
            }
        }, i);
    }

    /* renamed from: a */
    private static boolean m32815a(HashMap<String, Object> hashMap, String str) {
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
