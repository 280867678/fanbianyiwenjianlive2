package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.data.a;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.n;
import com.slzhibo.library.utils.LogConstants;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class OpenAuthTask {
    public static final int Duplex = 5000;
    public static final int NOT_INSTALLED = 4001;
    public static final int OK = 9000;
    public static final int SYS_ERR = 4000;
    private static final Map<String, Callback> a = new ConcurrentHashMap();
    private static long b = -1;
    private static final int c = 122;
    private final Activity e;
    private Callback f;
    private volatile boolean d = false;
    private final Handler g = new Handler(Looper.getMainLooper());

    /* loaded from: classes.dex */
    public interface Callback {
        void onResult(int i, String str, Bundle bundle);
    }

    /* loaded from: classes.dex */
    public enum BizType {
        Invoice("20000920"),
        AccountAuth("20000067"),
        Deduct("60000157");
        
        private String appId;

        BizType(String str) {
            this.appId = str;
        }
    }

    public OpenAuthTask(Activity activity) {
        this.e = activity;
        b.a().a(activity);
    }

    public void execute(String str, BizType bizType, Map<String, String> map, Callback callback, boolean z) {
        Activity activity = this.e;
        String valueOf = String.valueOf(map);
        com.alipay.sdk.sys.a aVar = new com.alipay.sdk.sys.a(activity, valueOf, "oa-" + bizType);
        this.f = callback;
        if (a(aVar, str, bizType, map, z)) {
            com.alipay.sdk.app.statistic.a.b(this.e, aVar, "", aVar.p);
        }
    }

    private boolean a(com.alipay.sdk.sys.a aVar, String str, BizType bizType, Map<String, String> map, boolean z) {
        PackageInfo packageInfo;
        if (this.d) {
            this.g.post(new a(this, 4000, "该 OpenAuthTask 已在执行", null, null));
            return true;
        }
        this.d = true;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - b <= 3000) {
            this.g.post(new a(this, 5000, "3s 内重复支付", null, null));
            return true;
        }
        b = elapsedRealtime;
        String a2 = n.a(32);
        HashMap hashMap = new HashMap(map);
        hashMap.put("mqpPkgName", this.e.getPackageName());
        hashMap.put("mqpScene", "sdk");
        List<a.C0012a> i = com.alipay.sdk.data.a.j().i();
        if (!com.alipay.sdk.data.a.j().a || i == null) {
            i = i.a;
        }
        n.a a3 = n.a(aVar, this.e, i);
        if (a3 != null && !a3.a(aVar) && !a3.a() && (packageInfo = a3.a) != null && packageInfo.versionCode >= 122) {
            try {
                HashMap<String, String> a4 = com.alipay.sdk.sys.a.a(aVar);
                a4.put("ts_scheme", String.valueOf(SystemClock.elapsedRealtime()));
                hashMap.put("mqpLoc", new JSONObject(a4).toString());
                String a5 = a(bizType, hashMap);
                a.put(a2, this.f);
                String str2 = null;
                try {
                    str2 = a(elapsedRealtime, a2, bizType, a5);
                } catch (JSONException e) {
                    com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.aj, e);
                }
                if (TextUtils.isEmpty(str2)) {
                    this.g.post(new a(this, 4000, "参数错误", null, null));
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(LogConstants.APP_ID, "20001129").appendQueryParameter("payload", str2).build());
                intent.addFlags(268435456);
                intent.setPackage(a3.a.packageName);
                try {
                    com.alipay.sdk.app.statistic.a.b(aVar, c.b, c.Q, "" + elapsedRealtime);
                    a.C0014a.a(aVar, a2);
                    this.e.startActivity(intent);
                } catch (Throwable th) {
                    com.alipay.sdk.app.statistic.a.a(aVar, c.b, "StartWalletEx", th);
                }
                return false;
            }
        } else if (z) {
            hashMap.put("mqpScheme", String.valueOf(str));
            hashMap.put("mqpNotifyName", a2);
            hashMap.put("mqpScene", "landing");
            String a6 = a(bizType, hashMap);
            Intent intent2 = new Intent(this.e, H5OpenAuthActivity.class);
            intent2.putExtra("url", String.format("https://render.alipay.com/p/s/i?scheme=%s", Uri.encode(a6)));
            a.C0014a.a(aVar, intent2);
            this.e.startActivity(intent2);
            return false;
        } else {
            this.g.post(new a(this, 4001, "支付宝未安装或签名错误", null, null));
            return true;
        }
    }

    private String a(BizType bizType, Map<String, String> map) {
        if (bizType != null) {
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(LogConstants.APP_ID, bizType.appId);
            if (e.a[bizType.ordinal()] == 1) {
                appendQueryParameter.appendQueryParameter("appClearTop", "false").appendQueryParameter("startMultApp", "YES");
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                appendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return appendQueryParameter.build().toString();
        }
        throw new RuntimeException("missing bizType");
    }

    private String a(long j, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("startTime", String.valueOf(j));
        jSONObject.put("session", str);
        jSONObject.put("package", this.e.getPackageName());
        if (bizType != null) {
            jSONObject.put(LogConstants.APP_ID, bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.7.4");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(jSONObject.toString().getBytes(Charset.forName("UTF-8")), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, int i, String str2, Bundle bundle) {
        Callback remove = a.remove(str);
        if (remove != null) {
            try {
                remove.onResult(i, str2, bundle);
            } catch (Throwable th) {
                com.alipay.sdk.util.c.a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class a implements Runnable {
        final int a;
        final String b;
        final Bundle c;

        /* synthetic */ a(OpenAuthTask openAuthTask, int i, String str, Bundle bundle, e eVar) {
            this(i, str, bundle);
        }

        private a(int i, String str, Bundle bundle) {
            this.a = i;
            this.b = str;
            this.c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OpenAuthTask.this.f != null) {
                OpenAuthTask.this.f.onResult(this.a, this.b, this.c);
            }
        }
    }
}
