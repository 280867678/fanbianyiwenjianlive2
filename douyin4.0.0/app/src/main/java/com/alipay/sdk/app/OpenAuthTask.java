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
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p115b.C1658a;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1710l;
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
    public static final int f11158a = 9000;

    /* renamed from: b */
    public static final int f11159b = 5000;

    /* renamed from: c */
    public static final int f11160c = 4001;

    /* renamed from: d */
    public static final int f11161d = 4000;

    /* renamed from: e */
    private static final Map<String, AbstractC1640a> f11162e = new ConcurrentHashMap();

    /* renamed from: f */
    private static long f11163f = -1;

    /* renamed from: g */
    private static final int f11164g = 122;

    /* renamed from: i */
    private final Activity f11166i;

    /* renamed from: j */
    private AbstractC1640a f11167j;

    /* renamed from: h */
    private volatile boolean f11165h = false;

    /* renamed from: k */
    private final Handler f11168k = new Handler(Looper.getMainLooper());

    /* renamed from: com.alipay.sdk.app.OpenAuthTask$a */
    /* loaded from: classes.dex */
    public interface AbstractC1640a {
        /* renamed from: a */
        void m32820a(int i, String str, Bundle bundle);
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
        this.f11166i = activity;
        C1687b.m32612a().m32611a(activity);
    }

    /* renamed from: a */
    public void m32822a(String str, BizType bizType, Map<String, String> map, AbstractC1640a aVar, boolean z) {
        Activity activity = this.f11166i;
        String valueOf = String.valueOf(map);
        C1685a aVar2 = new C1685a(activity, valueOf, "oa-" + bizType);
        this.f11167j = aVar;
        if (m32824a(aVar2, str, bizType, map, z)) {
            C1648a.m32782b(this.f11166i, aVar2, "", aVar2.f11453q);
        }
    }

    /* renamed from: a */
    private boolean m32824a(C1685a aVar, String str, BizType bizType, Map<String, String> map, boolean z) {
        if (this.f11165h) {
            this.f11168k.post(new RunnableC1641b(this, f11161d, "该 OpenAuthTask 已在执行", null, null));
            return true;
        }
        this.f11165h = true;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f11163f <= 3000) {
            this.f11168k.post(new RunnableC1641b(this, 5000, "3s 内重复支付", null, null));
            return true;
        }
        f11163f = elapsedRealtime;
        C1647a.m32791a("");
        String a = C1710l.m32492a(32);
        HashMap hashMap = new HashMap(map);
        hashMap.put("mqpPkgName", this.f11166i.getPackageName());
        hashMap.put("mqpScene", "sdk");
        List<C1658a.C1660a> o = C1658a.m32711p().m32712o();
        if (!C1658a.m32711p().f11370a || o == null) {
            o = C1647a.f11208a;
        }
        C1710l.C1712a a2 = C1710l.m32483a(aVar, this.f11166i, o);
        if (a2 != null && !a2.m32451a(aVar) && !a2.m32452a() && a2.f11557a != null && a2.f11557a.versionCode >= 122) {
            try {
                HashMap<String, String> a3 = C1685a.m32630a(aVar);
                a3.put("ts_scheme", String.valueOf(SystemClock.elapsedRealtime()));
                hashMap.put("mqpLoc", new JSONObject(a3).toString());
                String a4 = m32826a(bizType, hashMap);
                f11162e.put(a, this.f11167j);
                String str2 = null;
                try {
                    str2 = m32827a(elapsedRealtime, a, bizType, a4);
                } catch (JSONException e) {
                    C1648a.m32785a(aVar, C1654b.f11265b, C1654b.f11256al, e);
                }
                if (TextUtils.isEmpty(str2)) {
                    this.f11168k.post(new RunnableC1641b(this, f11161d, "参数错误", null, null));
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", "20001129").appendQueryParameter("payload", str2).build());
                intent.addFlags(268435456);
                intent.setPackage(a2.f11557a.packageName);
                try {
                    C1648a.m32781b(aVar, C1654b.f11265b, C1654b.f11236S, "" + elapsedRealtime);
                    C1685a.C1686a.m32614a(aVar, a);
                    this.f11166i.startActivity(intent);
                } catch (Throwable th) {
                    C1648a.m32785a(aVar, C1654b.f11265b, "StartWalletEx", th);
                }
                return false;
            }
        } else if (z) {
            hashMap.put("mqpScheme", String.valueOf(str));
            hashMap.put("mqpNotifyName", a);
            hashMap.put("mqpScene", "landing");
            String a5 = m32826a(bizType, hashMap);
            Intent intent2 = new Intent(this.f11166i, H5OpenAuthActivity.class);
            intent2.putExtra("url", String.format("https://render.alipay.com/p/s/i?scheme=%s", Uri.encode(a5)));
            C1685a.C1686a.m32615a(aVar, intent2);
            this.f11166i.startActivity(intent2);
            return false;
        } else {
            this.f11168k.post(new RunnableC1641b(this, f11160c, "支付宝未安装或签名错误", null, null));
            return true;
        }
    }

    /* renamed from: a */
    private String m32826a(BizType bizType, Map<String, String> map) {
        if (bizType != null) {
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", bizType.appId);
            if (C16391.f11169a[bizType.ordinal()] == 1) {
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
    public static /* synthetic */ class C16391 {

        /* renamed from: a */
        static final /* synthetic */ int[] f11169a = new int[BizType.values().length];

        static {
            try {
                f11169a[BizType.Deduct.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11169a[BizType.AccountAuth.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11169a[BizType.Invoice.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private String m32827a(long j, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("startTime", String.valueOf(j));
        jSONObject.put("session", str);
        jSONObject.put("package", this.f11166i.getPackageName());
        if (bizType != null) {
            jSONObject.put("appId", bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.7.7");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(jSONObject.toString().getBytes(Charset.forName("UTF-8")), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m32823a(String str, int i, String str2, Bundle bundle) {
        AbstractC1640a remove = f11162e.remove(str);
        if (remove != null) {
            try {
                remove.m32820a(i, str2, bundle);
            } catch (Throwable th) {
                C1699e.m32533a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.OpenAuthTask$b */
    /* loaded from: classes.dex */
    public final class RunnableC1641b implements Runnable {

        /* renamed from: a */
        final int f11171a;

        /* renamed from: b */
        final String f11172b;

        /* renamed from: c */
        final Bundle f11173c;

        /* synthetic */ RunnableC1641b(OpenAuthTask openAuthTask, int i, String str, Bundle bundle, C16391 r5) {
            this(i, str, bundle);
        }

        private RunnableC1641b(int i, String str, Bundle bundle) {
            this.f11171a = i;
            this.f11172b = str;
            this.f11173c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OpenAuthTask.this.f11167j != null) {
                OpenAuthTask.this.f11167j.m32820a(this.f11171a, this.f11172b, this.f11173c);
            }
        }
    }
}
