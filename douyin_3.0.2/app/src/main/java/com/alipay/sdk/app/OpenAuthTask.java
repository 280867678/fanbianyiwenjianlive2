package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p108b.C1446a;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1498l;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class OpenAuthTask {

    /* renamed from: a */
    public static final int f9628a = 9000;

    /* renamed from: b */
    public static final int f9629b = 5000;

    /* renamed from: c */
    public static final int f9630c = 4001;

    /* renamed from: d */
    public static final int f9631d = 4000;

    /* renamed from: e */
    private static final Map<String, AbstractC1428a> f9632e = new ConcurrentHashMap();

    /* renamed from: f */
    private static long f9633f = -1;

    /* renamed from: g */
    private static final int f9634g = 122;

    /* renamed from: i */
    private final Activity f9636i;

    /* renamed from: j */
    private AbstractC1428a f9637j;

    /* renamed from: h */
    private volatile boolean f9635h = false;

    /* renamed from: k */
    private final Handler f9638k = new Handler(Looper.getMainLooper());

    /* renamed from: com.alipay.sdk.app.OpenAuthTask$a */
    /* loaded from: classes.dex */
    public interface AbstractC1428a {
        /* renamed from: a */
        void m28976a(int i, String str, Bundle bundle);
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
        this.f9636i = activity;
        C1475b.m28768a().m28767a(activity);
    }

    /* renamed from: a */
    public void m28978a(String str, BizType bizType, Map<String, String> map, AbstractC1428a aVar, boolean z) {
        Activity activity = this.f9636i;
        String valueOf = String.valueOf(map);
        C1473a aVar2 = new C1473a(activity, valueOf, "oa-" + bizType);
        this.f9637j = aVar;
        if (m28980a(aVar2, str, bizType, map, z)) {
            C1436a.m28938b(this.f9636i, aVar2, "", aVar2.f9923q);
        }
    }

    /* renamed from: a */
    private boolean m28980a(C1473a aVar, String str, BizType bizType, Map<String, String> map, boolean z) {
        if (this.f9635h) {
            this.f9638k.post(new RunnableC1429b(this, f9631d, "该 OpenAuthTask 已在执行", null, null));
            return true;
        }
        this.f9635h = true;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f9633f <= 3000) {
            this.f9638k.post(new RunnableC1429b(this, 5000, "3s 内重复支付", null, null));
            return true;
        }
        f9633f = elapsedRealtime;
        C1435a.m28947a("");
        String a = C1498l.m28648a(32);
        HashMap hashMap = new HashMap(map);
        hashMap.put("mqpPkgName", this.f9636i.getPackageName());
        hashMap.put("mqpScene", "sdk");
        List<C1446a.C1448a> o = C1446a.m28867p().m28868o();
        if (!C1446a.m28867p().f9840a || o == null) {
            o = C1435a.f9678a;
        }
        C1498l.C1500a a2 = C1498l.m28639a(aVar, this.f9636i, o);
        if (a2 != null && !a2.m28607a(aVar) && !a2.m28608a() && a2.f10027a != null && a2.f10027a.versionCode >= 122) {
            try {
                HashMap<String, String> a3 = C1473a.m28786a(aVar);
                a3.put("ts_scheme", String.valueOf(SystemClock.elapsedRealtime()));
                hashMap.put("mqpLoc", new JSONObject(a3).toString());
                String a4 = m28982a(bizType, hashMap);
                f9632e.put(a, this.f9637j);
                String str2 = null;
                try {
                    str2 = m28983a(elapsedRealtime, a, bizType, a4);
                } catch (JSONException e) {
                    C1436a.m28941a(aVar, C1442b.f9735b, C1442b.f9726al, e);
                }
                if (TextUtils.isEmpty(str2)) {
                    this.f9638k.post(new RunnableC1429b(this, f9631d, "参数错误", null, null));
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", "20001129").appendQueryParameter("payload", str2).build());
                intent.addFlags(268435456);
                intent.setPackage(a2.f10027a.packageName);
                try {
                    C1436a.m28937b(aVar, C1442b.f9735b, C1442b.f9706S, "" + elapsedRealtime);
                    C1473a.C1474a.m28770a(aVar, a);
                    this.f9636i.startActivity(intent);
                } catch (Throwable th) {
                    C1436a.m28941a(aVar, C1442b.f9735b, "StartWalletEx", th);
                }
                return false;
            }
        } else if (z) {
            hashMap.put("mqpScheme", String.valueOf(str));
            hashMap.put("mqpNotifyName", a);
            hashMap.put("mqpScene", "landing");
            String a5 = m28982a(bizType, hashMap);
            Intent intent2 = new Intent(this.f9636i, H5OpenAuthActivity.class);
            intent2.putExtra("url", String.format("https://render.alipay.com/p/s/i?scheme=%s", Uri.encode(a5)));
            C1473a.C1474a.m28771a(aVar, intent2);
            this.f9636i.startActivity(intent2);
            return false;
        } else {
            this.f9638k.post(new RunnableC1429b(this, f9630c, "支付宝未安装或签名错误", null, null));
            return true;
        }
    }

    /* renamed from: a */
    private String m28982a(BizType bizType, Map<String, String> map) {
        if (bizType != null) {
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", bizType.appId);
            if (C14271.f9639a[bizType.ordinal()] == 1) {
                appendQueryParameter.appendQueryParameter("appClearTop", "false").appendQueryParameter("startMultApp", "YES");
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                appendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return appendQueryParameter.build().toString();
        }
        throw new RuntimeException("missing bizType");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alipay.sdk.app.OpenAuthTask$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C14271 {

        /* renamed from: a */
        static final /* synthetic */ int[] f9639a = new int[BizType.values().length];

        static {
            try {
                f9639a[BizType.Deduct.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9639a[BizType.AccountAuth.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9639a[BizType.Invoice.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private String m28983a(long j, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("startTime", String.valueOf(j));
        jSONObject.put("session", str);
        jSONObject.put("package", this.f9636i.getPackageName());
        if (bizType != null) {
            jSONObject.put("appId", bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.7.7");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(jSONObject.toString().getBytes(Charset.forName("UTF-8")), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m28979a(String str, int i, String str2, Bundle bundle) {
        AbstractC1428a remove = f9632e.remove(str);
        if (remove != null) {
            try {
                remove.m28976a(i, str2, bundle);
            } catch (Throwable th) {
                C1487e.m28689a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.OpenAuthTask$b */
    /* loaded from: classes.dex */
    public final class RunnableC1429b implements Runnable {

        /* renamed from: a */
        final int f9641a;

        /* renamed from: b */
        final String f9642b;

        /* renamed from: c */
        final Bundle f9643c;

        /* synthetic */ RunnableC1429b(OpenAuthTask openAuthTask, int i, String str, Bundle bundle, C14271 r5) {
            this(i, str, bundle);
        }

        private RunnableC1429b(int i, String str, Bundle bundle) {
            this.f9641a = i;
            this.f9642b = str;
            this.f9643c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OpenAuthTask.this.f9637j != null) {
                OpenAuthTask.this.f9637j.m28976a(this.f9641a, this.f9642b, this.f9643c);
            }
        }
    }
}
