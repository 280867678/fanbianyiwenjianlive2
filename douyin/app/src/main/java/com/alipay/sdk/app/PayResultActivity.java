package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import c.a.b.i.a;
import com.alipay.sdk.util.e;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import tv.danmaku.ijk.media.player.h;

/* loaded from: classes.dex */
public final class PayResultActivity extends Activity {
    public static final String p0 = "{\"isLogin\":\"false\"}";
    public static final HashMap<String, Object> q0 = new HashMap<>();
    public static final String r0 = "hk.alipay.wallet";
    public static final String s0 = "phonecashier.pay.hash";
    public static final String t0 = "orderSuffix";
    public static final String u0 = "externalPkgName";
    public static final String v0 = "phonecashier.pay.result";
    public static final String w0 = "phonecashier.pay.resultOrderHash";
    private c.a.b.i.a o0 = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        final /* synthetic */ Activity o0;

        a(Activity activity) {
            this.o0 = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.finish();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static volatile String f3138a;

        /* renamed from: b  reason: collision with root package name */
        public static volatile String f3139b;
    }

    private static void a(Activity activity, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Intent intent = new Intent();
            try {
                intent.setPackage(r0);
                intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
            } catch (UnsupportedEncodingException e) {
                e.a(e);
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
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra(t0))) {
                b.f3138a = intent.getStringExtra(s0);
                String stringExtra = intent.getStringExtra(t0);
                String stringExtra2 = intent.getStringExtra(u0);
                this.o0 = a.C0092a.a(intent);
                if (this.o0 == null) {
                    finish();
                }
                a(this, b.f3138a, stringExtra, stringExtra2);
                a(this, (int) h.i);
                return;
            }
            if (this.o0 == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra(v0);
            int intExtra = intent.getIntExtra(w0, 0);
            if (intExtra != 0 && TextUtils.equals(b.f3138a, String.valueOf(intExtra))) {
                if (!TextUtils.isEmpty(stringExtra3)) {
                    a(stringExtra3, b.f3138a);
                } else {
                    a(b.f3138a);
                }
                b.f3138a = "";
                a(this, (int) h.i);
                return;
            }
            c.a.b.i.a aVar = this.o0;
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.p0, "Expected " + b.f3138a + ", got " + intExtra);
            a(b.f3138a);
            a(this, (int) h.i);
        } catch (Throwable unused) {
            finish();
        }
    }

    private static void a(String str) {
        b.f3139b = com.alipay.sdk.app.b.c();
        a(q0, str);
    }

    private static void a(String str, String str2) {
        b.f3139b = str;
        a(q0, str2);
    }

    private static void a(Activity activity, int i) {
        new Handler().postDelayed(new a(activity), i);
    }

    private static boolean a(HashMap<String, Object> hashMap, String str) {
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
