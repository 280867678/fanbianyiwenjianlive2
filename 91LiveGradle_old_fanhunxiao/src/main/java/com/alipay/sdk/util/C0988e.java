package com.alipay.sdk.util;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.app.C0941i;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.data.C0952a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0998n;
import com.bumptech.glide.load.Key;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.util.e */
public class C0988e {

    /* renamed from: c */
    private Activity f1067c;

    /* renamed from: d */
    private volatile IAlixPay f1068d;

    /* renamed from: e */
    private final Object f1069e = IAlixPay.class;

    /* renamed from: f */
    private boolean f1070f;

    /* renamed from: g */
    private AbstractC0989a f1071g;

    /* renamed from: h */
    private final C0978a f1072h;

    /* renamed from: i */
    private ServiceConnection f1073i = new ServiceConnectionC0990f(this);

    /* renamed from: j */
    private String f1074j = null;

    /* renamed from: k */
    private IRemoteServiceCallback f1075k = new BinderC0992h(this);

    /* renamed from: com.alipay.sdk.util.e$a */
    public interface AbstractC0989a {
        /* renamed from: a */
        void mo12649a();

        /* renamed from: b */
        void mo12650b();
    }

    public C0988e(Activity activity, C0978a aVar, AbstractC0989a aVar2) {
        this.f1067c = activity;
        this.f1072h = aVar;
        this.f1071g = aVar2;
    }

    /* renamed from: a */
    public String mo12737a(String str) {
        String str2 = "";
        PackageInfo packageInfo = null;
        try {
            List<C0952a.C0953a> i = C0952a.m1149j().mo12683i();
            if (!C0952a.m1149j().f981a || i == null) {
                i = C0941i.f943a;
            }
            C0998n.C0999a a = C0998n.m1357a(this.f1072h, this.f1067c, i);
            if (a == null || a.mo12742a(this.f1072h) || a.mo12741a() || C0998n.m1369a(a.f1082a)) {
                return "failed";
            }
            if (a.f1082a == null || "com.eg.android.AlipayGphone".equals(a.f1082a.packageName)) {
                str2 = C0998n.m1358a();
            } else {
                str2 = a.f1082a.packageName;
            }
            if (a.f1082a != null) {
                packageInfo = a.f1082a;
            }
            m1331a(a);
            return m1329a(str, str2, packageInfo);
        } catch (Throwable th) {
            C0944a.m1108a(this.f1072h, "biz", "CheckClientSignEx", th);
        }
    }

    /* renamed from: a */
    private void m1331a(C0998n.C0999a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar != null && (packageInfo = aVar.f1082a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.f1067c.startActivity(intent);
            } catch (Throwable th) {
                C0944a.m1108a(this.f1072h, "biz", "StartLaunchAppTransEx", th);
            }
            Thread.sleep(200);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01a2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x02e3, code lost:
        com.alipay.sdk.app.statistic.C0944a.m1108a(r19.f1072h, "biz", "BSPEx", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x02ec, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x02ed, code lost:
        com.alipay.sdk.app.statistic.C0944a.m1108a(r19.f1072h, "biz", "BSPWaiting", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:?, code lost:
        return com.alipay.sdk.app.C0942j.m1093a(com.alipay.sdk.app.EnumC0943k.PAY_WAITTING.mo12662a(), com.alipay.sdk.app.EnumC0943k.PAY_WAITTING.mo12665b(), "");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
        return "scheme_failed";
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x01a2 A[ExcHandler: all (r0v30 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:26:0x00ed] */
    /* renamed from: a */
    private String m1329a(String str, String str2, PackageInfo packageInfo) {
        String str3;
        String str4;
        JSONObject jSONObject;
        String str5;
        String str6;
        String str7;
        String str8 = str;
        int i = packageInfo != null ? packageInfo.versionCode : 0;
        if (packageInfo != null) {
            str3 = packageInfo.versionName;
        } else {
            str3 = "";
        }
        C0986c.m1319b("mspl", "pay bind or scheme");
        C0944a.m1112b(this.f1072h, "biz", "PgWltVer", str2 + "|" + str3);
        String a = m1330a(str8, str2, this.f1072h);
        C0986c.m1319b("mspl", "pay bind result: " + a);
        Activity activity = this.f1067c;
        C0978a aVar = this.f1072h;
        C0944a.m1105a(activity, aVar, str8, aVar.f1026p);
        boolean c = C0952a.m1149j().mo12677c();
        if ("failed".equals(a) && "com.eg.android.AlipayGphone".equals(str2) && i > 125 && !c) {
            C0944a.m1106a(this.f1072h, "biz", "BSPNotStartByConfig");
        }
        if (!"failed".equals(a) || !"com.eg.android.AlipayGphone".equals(str2) || i <= 125 || !c) {
            return a;
        }
        Activity activity2 = this.f1067c;
        if (activity2 == null || !m1332a(str2, activity2, this.f1072h)) {
            return "scheme_failed";
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String a2 = C0998n.m1359a(32);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C0944a.m1112b(this.f1072h, "biz", "BSPStart", a2 + "|" + elapsedRealtime);
        C0978a.C0979a.m1274a(this.f1072h, a2);
        AlipayResultActivity.f899a.put(a2, new C0991g(this, countDownLatch));
        try {
            String[] split = str8.split("&", -1);
            int length = split.length;
            int i2 = 0;
            while (true) {
                jSONObject = null;
                if (i2 >= length) {
                    str5 = "";
                    str6 = str5;
                    str7 = null;
                    break;
                }
                String str9 = split[i2];
                if (str9.startsWith("bizcontext=")) {
                    String substring = str9.substring(str9.indexOf("{"), str9.lastIndexOf("}") + 1);
                    int indexOf = str9.indexOf(substring);
                    str6 = str9.substring(0, indexOf);
                    String substring2 = str9.substring(indexOf + substring.length());
                    JSONObject jSONObject2 = new JSONObject(substring);
                    if (jSONObject2.optString("sc").equals("h5tonative")) {
                        jSONObject2.put("sc", "h5tonative_scheme");
                    } else {
                        jSONObject2.put("sc", "h5tonative_sdkscheme");
                    }
                    str5 = substring2;
                    jSONObject = jSONObject2;
                    str7 = str9;
                } else {
                    i2++;
                    split = split;
                }
            }
            if (TextUtils.isEmpty(str7)) {
                throw new RuntimeException("empty ctx_args");
            } else if (str8.indexOf(str7) == str8.lastIndexOf(str7)) {
                str8 = str8.replace(str7, str6 + jSONObject.toString() + str5);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("sourcePid", Binder.getCallingPid());
                jSONObject3.put("external_info", str8);
                jSONObject3.put("pkgName", this.f1067c.getPackageName());
                jSONObject3.put("session", a2);
                String encodeToString = Base64.encodeToString(jSONObject3.toString().getBytes(Key.STRING_CHARSET_NAME), 2);
                Uri.Builder appendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", "20000125");
                appendQueryParameter.appendQueryParameter("mqpSchemePay", encodeToString);
                try {
                    HashMap<String, String> a3 = C0978a.m1261a(this.f1072h);
                    a3.put("ts_scheme", String.valueOf(elapsedRealtime));
                    appendQueryParameter.appendQueryParameter("mqpLoc", new JSONObject(a3).toString());
                } catch (Throwable th) {
                    C0944a.m1108a(this.f1072h, "biz", "BSPLocEx", th);
                }
                String uri = appendQueryParameter.build().toString();
                Intent intent = new Intent();
                intent.setPackage(str2);
                intent.addFlags(268435456);
                intent.setData(Uri.parse(uri));
                C0944a.m1105a(this.f1067c, this.f1072h, str8, this.f1072h.f1026p);
                this.f1067c.startActivity(intent);
                C0952a.m1149j().mo12675a(this.f1072h, this.f1067c.getApplicationContext());
                C0986c.m1319b("mspl", "pay scheme waiting " + uri);
                countDownLatch.await();
                String str10 = this.f1074j;
                try {
                    str4 = C0996l.m1352a(this.f1072h, str10).get("resultStatus");
                    if (str4 == null) {
                        str4 = "null";
                    }
                } catch (Throwable th2) {
                    str4 = "unknown";
                    C0944a.m1108a(this.f1072h, "biz", "BSPStatEx", th2);
                }
                C0944a.m1106a(this.f1072h, "biz", "BSPDone-" + str4);
                if (!TextUtils.isEmpty(str10)) {
                    return str10;
                }
                C0944a.m1106a(this.f1072h, "biz", "BSPEmpty");
                return "scheme_failed";
            } else {
                throw new RuntimeException("multi ctx_args");
            }
        } catch (Exception e) {
            C0944a.m1109a(this.f1072h, "biz", "BSPSCReplaceEx", e, Base64.encodeToString(str.getBytes(), 2));
        } catch (Throwable th3) {
        }
    }

    /* renamed from: a */
    private static boolean m1332a(String str, Context context, C0978a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C0944a.m1106a(aVar, "biz", "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            C0944a.m1108a(aVar, "biz", "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:74:0x022b, code lost:
        if (r13 != null) goto L_0x022d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x022d, code lost:
        r13.setRequestedOrientation(0);
        r12.f1070f = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0291, code lost:
        if (r13 != null) goto L_0x022d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x028f  */
    /* renamed from: a */
    private String m1330a(String str, String str2, C0978a aVar) {
        String str3;
        Activity activity;
        Activity activity2;
        int i;
        Activity activity3;
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.setAction(C0998n.m1364a(str2));
        String a = C0998n.m1360a(this.f1067c, str2);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(elapsedRealtime);
        sb.append("|");
        sb.append(str != null ? str.length() : 0);
        C0944a.m1112b(aVar, "biz", "PgBindStarting", sb.toString());
        C0944a.m1105a(this.f1067c, aVar, str, aVar.f1026p);
        try {
            if (!C0952a.m1149j().mo12682h()) {
                ComponentName startService = this.f1067c.getApplication().startService(intent);
                C0944a.m1112b(aVar, "biz", "stSrv", startService != null ? startService.getPackageName() : "null");
            } else {
                C0944a.m1112b(aVar, "biz", "stSrv", "skipped");
            }
        } catch (Throwable th) {
            C0944a.m1108a(aVar, "biz", "ClientBindServiceFailed", th);
            return "failed";
        }
        if (this.f1067c.getApplicationContext().bindService(intent, this.f1073i, 1)) {
            synchronized (this.f1069e) {
                if (this.f1068d == null) {
                    try {
                        this.f1069e.wait((long) C0952a.m1149j().mo12674a());
                    } catch (InterruptedException e) {
                        C0944a.m1108a(aVar, "biz", "BindWaitTimeoutEx", e);
                    }
                }
            }
            try {
                if (this.f1068d == null) {
                    String a2 = C0998n.m1360a(this.f1067c, str2);
                    C0944a.m1107a(aVar, "biz", "ClientBindFailed", a + "|" + a2);
                    try {
                        this.f1068d.unregisterCallback(this.f1075k);
                    } catch (Throwable th2) {
                        C0986c.m1317a(th2);
                    }
                    try {
                        this.f1067c.getApplicationContext().unbindService(this.f1073i);
                    } catch (Throwable th3) {
                        C0986c.m1317a(th3);
                    }
                    C0944a.m1112b(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
                    C0944a.m1105a(this.f1067c, aVar, str, aVar.f1026p);
                    this.f1071g = null;
                    this.f1075k = null;
                    this.f1073i = null;
                    this.f1068d = null;
                    if (this.f1070f && (activity3 = this.f1067c) != null) {
                        activity3.setRequestedOrientation(0);
                        this.f1070f = false;
                    }
                    return "failed";
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                C0944a.m1112b(aVar, "biz", "PgBinded", "" + elapsedRealtime2);
                if (this.f1071g != null) {
                    this.f1071g.mo12649a();
                }
                if (this.f1067c.getRequestedOrientation() == 0) {
                    this.f1067c.setRequestedOrientation(1);
                    this.f1070f = true;
                }
                try {
                    i = this.f1068d.getVersion();
                } catch (Throwable th4) {
                    C0986c.m1317a(th4);
                    i = 0;
                }
                this.f1068d.registerCallback(this.f1075k);
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                C0944a.m1112b(aVar, "biz", "PgBindPay", "" + elapsedRealtime3);
                if (i >= 2) {
                    HashMap<String, String> a3 = C0978a.m1261a(aVar);
                    a3.put("ts_bind", String.valueOf(elapsedRealtime));
                    a3.put("ts_bend", String.valueOf(elapsedRealtime2));
                    a3.put("ts_pay", String.valueOf(elapsedRealtime3));
                    str3 = this.f1068d.pay02(str, a3);
                } else {
                    str3 = this.f1068d.Pay(str);
                }
                try {
                    this.f1068d.unregisterCallback(this.f1075k);
                } catch (Throwable th5) {
                    C0986c.m1317a(th5);
                }
                try {
                    this.f1067c.getApplicationContext().unbindService(this.f1073i);
                } catch (Throwable th6) {
                    C0986c.m1317a(th6);
                }
                C0944a.m1112b(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
                C0944a.m1105a(this.f1067c, aVar, str, aVar.f1026p);
                this.f1071g = null;
                this.f1075k = null;
                this.f1073i = null;
                this.f1068d = null;
                if (this.f1070f) {
                    activity2 = this.f1067c;
                }
                return str3;
            } catch (Throwable th7) {
                C0986c.m1317a(th7);
            }
        } else {
            throw new Throwable("bindService fail");
        }
        this.f1067c.getApplicationContext().unbindService(this.f1073i);
        C0944a.m1112b(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
        C0944a.m1105a(this.f1067c, aVar, str, aVar.f1026p);
        this.f1071g = null;
        this.f1075k = null;
        this.f1073i = null;
        this.f1068d = null;
        if (this.f1070f) {
            activity2 = this.f1067c;
        }
        return str3;
        C0944a.m1112b(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
        C0944a.m1105a(this.f1067c, aVar, str, aVar.f1026p);
        this.f1071g = null;
        this.f1075k = null;
        this.f1073i = null;
        this.f1068d = null;
        if (this.f1070f) {
        }
        return str3;
    }

    /* renamed from: a */
    public void mo12738a() {
        this.f1067c = null;
    }
}
