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
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p080b.C2746a;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2799o;
import com.tencent.bugly.Bugly;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tomatolive.library.utils.LogConstants;
import com.umeng.socialize.net.dplus.C16398a;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.settings.C17720u;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class OpenAuthTask {

    /* renamed from: a */
    public static final int f5399a = 9000;

    /* renamed from: b */
    public static final int f5400b = 5000;

    /* renamed from: c */
    public static final int f5401c = 4001;

    /* renamed from: d */
    public static final int f5402d = 4000;

    /* renamed from: e */
    private static final Map<String, AbstractC2723a> f5403e = new ConcurrentHashMap();

    /* renamed from: f */
    private static long f5404f = -1;

    /* renamed from: g */
    private static final int f5405g = 122;

    /* renamed from: i */
    private final Activity f5407i;

    /* renamed from: j */
    private AbstractC2723a f5408j;

    /* renamed from: h */
    private volatile boolean f5406h = false;

    /* renamed from: k */
    private final Handler f5409k = new Handler(Looper.getMainLooper());

    /* renamed from: com.alipay.sdk.app.OpenAuthTask$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2723a {
        /* renamed from: a */
        void m66867a(int i, String str, Bundle bundle);
    }

    /* loaded from: classes2.dex */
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
        this.f5407i = activity;
        C2775b.m66662a().m66661a(activity);
    }

    /* renamed from: a */
    public void m66868a(String str, BizType bizType, Map<String, String> map, AbstractC2723a aVar, boolean z) {
        Activity activity = this.f5407i;
        String valueOf = String.valueOf(map);
        C2773a aVar2 = new C2773a(activity, valueOf, "oa-" + bizType);
        this.f5408j = aVar;
        if (m66870a(aVar2, str, bizType, map, z)) {
            C2728a.m66832b(this.f5407i, aVar2, "", aVar2.f5678p);
        }
    }

    /* renamed from: a */
    private boolean m66870a(C2773a aVar, String str, BizType bizType, Map<String, String> map, boolean z) {
        if (this.f5406h) {
            this.f5409k.post(new RunnableC2724b(this, f5402d, "该 OpenAuthTask 已在执行", null, null));
            return true;
        }
        this.f5406h = true;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f5404f <= 3000) {
            this.f5409k.post(new RunnableC2724b(this, 5000, "3s 内重复支付", null, null));
            return true;
        }
        f5404f = elapsedRealtime;
        String a = C2799o.m66538a(32);
        HashMap hashMap = new HashMap(map);
        hashMap.put("mqpPkgName", this.f5407i.getPackageName());
        hashMap.put("mqpScene", CommonUtils.f55853d);
        List<C2746a.C2747a> i = C2746a.m66762j().m66763i();
        if (!C2746a.m66762j().f5594a || i == null) {
            i = C2742i.f5542a;
        }
        C2799o.C2800a a2 = C2799o.m66530a(aVar, this.f5407i, i);
        if (a2 != null && !a2.m66503a(aVar) && !a2.m66504a() && a2.f5784a != null && a2.f5784a.versionCode >= 122) {
            try {
                HashMap<String, String> a3 = C2773a.m66678a(aVar);
                a3.put("ts_scheme", String.valueOf(SystemClock.elapsedRealtime()));
                hashMap.put("mqpLoc", new JSONObject(a3).toString());
                String a4 = m66872a(bizType, hashMap);
                f5403e.put(a, this.f5408j);
                String str2 = null;
                try {
                    str2 = m66873a(elapsedRealtime, a, bizType, a4);
                } catch (JSONException e) {
                    C2728a.m66835a(aVar, C2734c.f5493b, C2734c.f5484aj, e);
                }
                String str3 = str2;
                if (TextUtils.isEmpty(str3)) {
                    this.f5409k.post(new RunnableC2724b(this, f5402d, "参数错误", null, null));
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(LogConstants.APP_ID, "20001129").appendQueryParameter("payload", str3).build());
                intent.addFlags(C16398a.f51297ad);
                intent.setPackage(a2.f5784a.packageName);
                try {
                    C2728a.m66831b(aVar, C2734c.f5493b, C2734c.f5464Q, "" + elapsedRealtime);
                    C2773a.C2774a.m66664a(aVar, a);
                    this.f5407i.startActivity(intent);
                } catch (Throwable th) {
                    C2728a.m66835a(aVar, C2734c.f5493b, "StartWalletEx", th);
                }
                return false;
            }
        } else if (z) {
            hashMap.put("mqpScheme", String.valueOf(str));
            hashMap.put("mqpNotifyName", a);
            hashMap.put("mqpScene", "landing");
            String a5 = m66872a(bizType, hashMap);
            Intent intent2 = new Intent(this.f5407i, H5OpenAuthActivity.class);
            intent2.putExtra("url", String.format("https://render.alipay.com/p/s/i?scheme=%s", Uri.encode(a5)));
            C2773a.C2774a.m66665a(aVar, intent2);
            this.f5407i.startActivity(intent2);
            return false;
        } else {
            this.f5409k.post(new RunnableC2724b(this, f5401c, "支付宝未安装或签名错误", null, null));
            return true;
        }
    }

    /* renamed from: a */
    private String m66872a(BizType bizType, Map<String, String> map) {
        if (bizType != null) {
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(LogConstants.APP_ID, bizType.appId);
            if (C2738e.f5535a[bizType.ordinal()] == 1) {
                appendQueryParameter.appendQueryParameter("appClearTop", Bugly.SDK_IS_DEV).appendQueryParameter("startMultApp", "YES");
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                appendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return appendQueryParameter.build().toString();
        }
        throw new RuntimeException("missing bizType");
    }

    /* renamed from: a */
    private String m66873a(long j, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("startTime", String.valueOf(j));
        jSONObject.put(C17720u.f56332e, str);
        jSONObject.put(EnvConsts.PACKAGE_MANAGER_SRVNAME, this.f5407i.getPackageName());
        if (bizType != null) {
            jSONObject.put(LogConstants.APP_ID, bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.7.4");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(jSONObject.toString().getBytes(Charset.forName("UTF-8")), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m66869a(String str, int i, String str2, Bundle bundle) {
        AbstractC2723a remove = f5403e.remove(str);
        if (remove != null) {
            try {
                remove.m66867a(i, str2, bundle);
            } catch (Throwable th) {
                C2788e.m66577a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.OpenAuthTask$b */
    /* loaded from: classes2.dex */
    public final class RunnableC2724b implements Runnable {

        /* renamed from: a */
        final int f5411a;

        /* renamed from: b */
        final String f5412b;

        /* renamed from: c */
        final Bundle f5413c;

        /* synthetic */ RunnableC2724b(OpenAuthTask openAuthTask, int i, String str, Bundle bundle, C2738e eVar) {
            this(i, str, bundle);
        }

        private RunnableC2724b(int i, String str, Bundle bundle) {
            this.f5411a = i;
            this.f5412b = str;
            this.f5413c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OpenAuthTask.this.f5408j != null) {
                OpenAuthTask.this.f5408j.m66867a(this.f5411a, this.f5412b, this.f5413c);
            }
        }
    }
}
