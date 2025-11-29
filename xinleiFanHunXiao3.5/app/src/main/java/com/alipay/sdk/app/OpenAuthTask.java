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
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.data.C1004a;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1052n;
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

    /* renamed from: OK */
    public static final int f253OK = 9000;
    public static final int SYS_ERR = 4000;

    /* renamed from: a */
    private static final Map<String, Callback> f254a = new ConcurrentHashMap();

    /* renamed from: b */
    private static long f255b = -1;

    /* renamed from: c */
    private static final int f256c = 122;

    /* renamed from: e */
    private final Activity f258e;

    /* renamed from: f */
    private Callback f259f;

    /* renamed from: d */
    private volatile boolean f257d = false;

    /* renamed from: g */
    private final Handler f260g = new Handler(Looper.getMainLooper());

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
        this.f258e = activity;
        C1033b.m2087a().m2086a(activity);
    }

    public void execute(String str, BizType bizType, Map<String, String> map, Callback callback, boolean z) {
        Activity activity = this.f258e;
        String valueOf = String.valueOf(map);
        C1031a aVar = new C1031a(activity, valueOf, "oa-" + bizType);
        this.f259f = callback;
        if (m2298a(aVar, str, bizType, map, z)) {
            C0994a.m2243b(this.f258e, aVar, "", aVar.f579p);
        }
    }

    /* renamed from: a */
    private boolean m2298a(C1031a aVar, String str, BizType bizType, Map<String, String> map, boolean z) {
        PackageInfo packageInfo;
        if (this.f257d) {
            this.f260g.post(new RunnableC0980a(this, 4000, "该 OpenAuthTask 已在执行", null, null));
            return true;
        }
        this.f257d = true;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f255b <= 3000) {
            this.f260g.post(new RunnableC0980a(this, 5000, "3s 内重复支付", null, null));
            return true;
        }
        f255b = elapsedRealtime;
        String a = C1052n.m1989a(32);
        HashMap hashMap = new HashMap(map);
        hashMap.put("mqpPkgName", this.f258e.getPackageName());
        hashMap.put("mqpScene", "sdk");
        List<C1004a.C1005a> i = C1004a.m2192j().m2193i();
        if (!C1004a.m2192j().f484a || i == null) {
            i = C0991i.f306a;
        }
        C1052n.C1053a a2 = C1052n.m1981a(aVar, this.f258e, i);
        if (a2 != null && !a2.m1954a(aVar) && !a2.m1955a() && (packageInfo = a2.f669a) != null && packageInfo.versionCode >= 122) {
            try {
                HashMap<String, String> a3 = C1031a.m2103a(aVar);
                a3.put("ts_scheme", String.valueOf(SystemClock.elapsedRealtime()));
                hashMap.put("mqpLoc", new JSONObject(a3).toString());
                String a4 = m2300a(bizType, hashMap);
                f254a.put(a, this.f259f);
                String str2 = null;
                try {
                    str2 = m2301a(elapsedRealtime, a, bizType, a4);
                } catch (JSONException e) {
                    C0994a.m2246a(aVar, C1000c.f373b, C1000c.f364aj, e);
                }
                if (TextUtils.isEmpty(str2)) {
                    this.f260g.post(new RunnableC0980a(this, 4000, "参数错误", null, null));
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(LogConstants.APP_ID, "20001129").appendQueryParameter("payload", str2).build());
                intent.addFlags(268435456);
                intent.setPackage(a2.f669a.packageName);
                try {
                    C0994a.m2242b(aVar, C1000c.f373b, C1000c.f344Q, "" + elapsedRealtime);
                    C1031a.C1032a.m2089a(aVar, a);
                    this.f258e.startActivity(intent);
                } catch (Throwable th) {
                    C0994a.m2246a(aVar, C1000c.f373b, "StartWalletEx", th);
                }
                return false;
            }
        } else if (z) {
            hashMap.put("mqpScheme", String.valueOf(str));
            hashMap.put("mqpNotifyName", a);
            hashMap.put("mqpScene", "landing");
            String a5 = m2300a(bizType, hashMap);
            Intent intent2 = new Intent(this.f258e, H5OpenAuthActivity.class);
            intent2.putExtra("url", String.format("https://render.alipay.com/p/s/i?scheme=%s", Uri.encode(a5)));
            C1031a.C1032a.m2090a(aVar, intent2);
            this.f258e.startActivity(intent2);
            return false;
        } else {
            this.f260g.post(new RunnableC0980a(this, 4001, "支付宝未安装或签名错误", null, null));
            return true;
        }
    }

    /* renamed from: a */
    private String m2300a(BizType bizType, Map<String, String> map) {
        if (bizType != null) {
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(LogConstants.APP_ID, bizType.appId);
            if (C0987e.f299a[bizType.ordinal()] == 1) {
                appendQueryParameter.appendQueryParameter("appClearTop", "false").appendQueryParameter("startMultApp", "YES");
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                appendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return appendQueryParameter.build().toString();
        }
        throw new RuntimeException("missing bizType");
    }

    /* renamed from: a */
    private String m2301a(long j, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("startTime", String.valueOf(j));
        jSONObject.put("session", str);
        jSONObject.put("package", this.f258e.getPackageName());
        if (bizType != null) {
            jSONObject.put(LogConstants.APP_ID, bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.7.4");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(jSONObject.toString().getBytes(Charset.forName("UTF-8")), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2297a(String str, int i, String str2, Bundle bundle) {
        Callback remove = f254a.remove(str);
        if (remove != null) {
            try {
                remove.onResult(i, str2, bundle);
            } catch (Throwable th) {
                C1040c.m2031a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.OpenAuthTask$a */
    /* loaded from: classes.dex */
    public final class RunnableC0980a implements Runnable {

        /* renamed from: a */
        final int f261a;

        /* renamed from: b */
        final String f262b;

        /* renamed from: c */
        final Bundle f263c;

        /* synthetic */ RunnableC0980a(OpenAuthTask openAuthTask, int i, String str, Bundle bundle, C0987e eVar) {
            this(i, str, bundle);
        }

        private RunnableC0980a(int i, String str, Bundle bundle) {
            this.f261a = i;
            this.f262b = str;
            this.f263c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OpenAuthTask.this.f259f != null) {
                OpenAuthTask.this.f259f.onResult(this.f261a, this.f262b, this.f263c);
            }
        }
    }
}
