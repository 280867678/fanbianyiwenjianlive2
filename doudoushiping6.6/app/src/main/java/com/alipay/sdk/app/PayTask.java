package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p078a.C2721c;
import com.alipay.sdk.p080b.C2746a;
import com.alipay.sdk.p084f.p085a.C2768f;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.p087h.C2779d;
import com.alipay.sdk.protocol.C2782b;
import com.alipay.sdk.protocol.EnumC2781a;
import com.alipay.sdk.util.C2783a;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2789f;
import com.alipay.sdk.util.C2794j;
import com.alipay.sdk.util.C2797m;
import com.alipay.sdk.util.C2799o;
import com.alipay.sdk.widget.C2802a;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import p477jc.chatinput.menu.Menu;

/* loaded from: classes2.dex */
public class PayTask {

    /* renamed from: a */
    static final Object f5426a = C2789f.class;

    /* renamed from: h */
    private static long f5427h = 0;

    /* renamed from: i */
    private static final long f5428i = 3000;

    /* renamed from: j */
    private static long f5429j = -1;

    /* renamed from: b */
    private Activity f5430b;

    /* renamed from: c */
    private C2802a f5431c;

    /* renamed from: d */
    private String f5432d = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: e */
    private String f5433e = "mclient.alipay.com/service/rest.htm";

    /* renamed from: f */
    private String f5434f = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* renamed from: g */
    private Map<String, C2726a> f5435g = new HashMap();

    public String getVersion() {
        return "15.7.4";
    }

    public PayTask(Activity activity) {
        this.f5430b = activity;
        C2775b.m66662a().m66661a(this.f5430b);
        this.f5431c = new C2802a(activity, C2802a.f5789b);
    }

    public synchronized String pay(String str, boolean z) {
        return m66855a(new C2773a(this.f5430b, str, Menu.TAG_PAY), str, z);
    }

    /* renamed from: a */
    private synchronized String m66855a(C2773a aVar, String str, boolean z) {
        if (m66848b()) {
            C2728a.m66836a(aVar, C2734c.f5493b, "RepPay", "");
            return C2743j.m66786d();
        }
        if (z) {
            showLoading();
        }
        if (str.contains("payment_inst=")) {
            String substring = str.substring(str.indexOf("payment_inst=") + 13);
            int indexOf = substring.indexOf(38);
            if (indexOf > 0) {
                substring = substring.substring(0, indexOf);
            }
            C2742i.m66794a(substring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            C2742i.m66794a("");
        }
        if (str.contains(C2719a.f5355t)) {
            C2719a.f5356u = true;
        }
        if (C2719a.f5356u) {
            if (str.startsWith(C2719a.f5357v)) {
                str = str.substring(str.indexOf(C2719a.f5357v) + 53);
            } else if (str.startsWith(C2719a.f5358w)) {
                str = str.substring(str.indexOf(C2719a.f5358w) + 52);
            }
        }
        C2788e.m66576b(C2719a.f5359x, "pay prepared: " + str);
        String a = m66853a(str, aVar);
        C2788e.m66576b(C2719a.f5359x, "pay raw result: " + a);
        C2794j.m66555a(aVar, this.f5430b.getApplicationContext(), a);
        C2728a.m66831b(aVar, C2734c.f5493b, C2734c.f5462O, "" + SystemClock.elapsedRealtime());
        C2746a.m66762j().m66775a(aVar, this.f5430b.getApplicationContext());
        dismissLoading();
        C2728a.m66832b(this.f5430b.getApplicationContext(), aVar, str, aVar.f5678p);
        C2788e.m66576b(C2719a.f5359x, "pay returning: " + a);
        return a;
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        C2773a aVar;
        aVar = new C2773a(this.f5430b, str, "payV2");
        return C2797m.m66544a(aVar, m66855a(aVar, str, z));
    }

    public synchronized String fetchTradeToken() {
        return C2794j.m66556a(new C2773a(this.f5430b, "", "fetchTradeToken"), this.f5430b.getApplicationContext());
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String fetchOrderInfoFromH5PayUrl;
        fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
            C2788e.m66576b(C2719a.f5359x, "intercepted: " + fetchOrderInfoFromH5PayUrl);
            new Thread(new RunnableC2740g(this, fetchOrderInfoFromH5PayUrl, z, h5PayCallback)).start();
        }
        return !TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00e0, code lost:
        if (r9.startsWith("http://" + r16.f5433e) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0181, code lost:
        if (r9.startsWith("http://" + r16.f5434f) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
        if (r9.startsWith("http://" + r16.f5432d) != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.lang.String fetchOrderInfoFromH5PayUrl(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.fetchOrderInfoFromH5PayUrl(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private static final String m66849a(String... strArr) {
        if (strArr == null) {
            return "";
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        synchronized (PayTask.class) {
            try {
                C2775b.m66662a().m66661a(context);
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - f5427h < C2746a.m66762j().m66766f()) {
                    return false;
                }
                f5427h = elapsedRealtime;
                C2746a.m66762j().m66775a(C2773a.m66679a(), context.getApplicationContext());
                return true;
            } catch (Exception e) {
                C2788e.m66577a(e);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.PayTask$a */
    /* loaded from: classes2.dex */
    public class C2726a {

        /* renamed from: b */
        private String f5437b;

        /* renamed from: c */
        private String f5438c;

        /* renamed from: d */
        private String f5439d;

        /* renamed from: e */
        private String f5440e;

        private C2726a() {
            this.f5437b = "";
            this.f5438c = "";
            this.f5439d = "";
            this.f5440e = "";
        }

        /* synthetic */ C2726a(PayTask payTask, RunnableC2740g gVar) {
            this();
        }

        /* renamed from: a */
        public String m66847a() {
            return this.f5437b;
        }

        /* renamed from: a */
        public void m66846a(String str) {
            this.f5437b = str;
        }

        /* renamed from: b */
        public String m66845b() {
            return this.f5439d;
        }

        /* renamed from: b */
        public void m66844b(String str) {
            this.f5439d = str;
        }

        /* renamed from: c */
        public String m66843c() {
            return this.f5438c;
        }

        /* renamed from: c */
        public void m66842c(String str) {
            this.f5438c = str;
        }

        /* renamed from: d */
        public String m66841d() {
            return this.f5440e;
        }

        /* renamed from: d */
        public void m66840d(String str) {
            this.f5440e = str;
        }
    }

    /* renamed from: a */
    private boolean m66850a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                str2 = "";
                break;
            }
            String str3 = strArr[i];
            if (!TextUtils.isEmpty(map.get(str3))) {
                str2 = map.get(str3);
                break;
            }
            i++;
        }
        if (TextUtils.isEmpty(str2)) {
            return !z2;
        }
        if (z) {
            sb.append(C2773a.f5664b);
            sb.append(str);
            sb.append("=\"");
            sb.append(str2);
            sb.append("\"");
            return true;
        }
        sb.append(str);
        sb.append("=\"");
        sb.append(str2);
        sb.append("\"");
        return true;
    }

    public synchronized C2783a h5Pay(C2773a aVar, String str, boolean z) {
        C2783a aVar2;
        aVar2 = new C2783a();
        String[] split = m66855a(aVar, str, z).split(C2794j.f5764b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            int indexOf = str2.indexOf("={");
            if (indexOf >= 0) {
                String substring = str2.substring(0, indexOf);
                hashMap.put(substring, m66852a(str2, substring));
            }
        }
        if (hashMap.containsKey(C2797m.f5774a)) {
            aVar2.m66594b(hashMap.get(C2797m.f5774a));
        }
        aVar2.m66596a(m66851a(str, hashMap));
        if (TextUtils.isEmpty(aVar2.m66597a())) {
            C2728a.m66836a(aVar, C2734c.f5493b, C2734c.f5480af, "");
        }
        return aVar2;
    }

    /* renamed from: a */
    private String m66851a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean equals = ConstantUtils.DEFAULT_GIFT_INTERVAL_MILLISECOND.equals(map.get(C2797m.f5774a));
        String str2 = map.get("result");
        C2726a remove = this.f5435g.remove(str);
        String[] strArr = new String[2];
        strArr[0] = remove != null ? remove.m66845b() : "";
        strArr[1] = remove != null ? remove.m66841d() : "";
        m66849a(strArr);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String a = m66849a(C2799o.m66524a("&callBackUrl=\"", "\"", str2), C2799o.m66524a("&call_back_url=\"", "\"", str2), C2799o.m66524a(C2719a.f5353r, "\"", str2), URLDecoder.decode(C2799o.m66524a(C2719a.f5354s, C2773a.f5664b, str2), "utf-8"), URLDecoder.decode(C2799o.m66524a("&callBackUrl=", C2773a.f5664b, str2), "utf-8"), C2799o.m66524a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
        }
        if (remove != null) {
            String a2 = equals ? remove.m66847a() : remove.m66843c();
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
        }
        return remove != null ? C2746a.m66762j().m66767e() : "";
    }

    /* renamed from: a */
    private String m66852a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C2794j.f5766d));
    }

    /* renamed from: a */
    private C2789f.AbstractC2790a m66861a() {
        return new C2741h(this);
    }

    public void showLoading() {
        C2802a aVar = this.f5431c;
        if (aVar != null) {
            aVar.m66497b();
        }
    }

    public void dismissLoading() {
        C2802a aVar = this.f5431c;
        if (aVar != null) {
            aVar.m66495c();
            this.f5431c = null;
        }
    }

    /* renamed from: a */
    private String m66853a(String str, C2773a aVar) {
        String a = aVar.m66677a(str);
        if (a.contains("paymethod=\"expressGateway\"")) {
            return m66857a(aVar, a);
        }
        List<C2746a.C2747a> i = C2746a.m66762j().m66763i();
        if (!C2746a.m66762j().f5594a || i == null) {
            i = C2742i.f5542a;
        }
        if (C2799o.m66519b(aVar, this.f5430b, i)) {
            C2789f fVar = new C2789f(this.f5430b, aVar, m66861a());
            C2788e.m66576b(C2719a.f5359x, "pay inner started: " + a);
            String a2 = fVar.m66566a(a);
            C2788e.m66576b(C2719a.f5359x, "pay inner raw result: " + a2);
            fVar.m66571a();
            if (TextUtils.equals(a2, C2789f.f5748a) || TextUtils.equals(a2, C2789f.f5749b)) {
                C2728a.m66837a(aVar, C2734c.f5493b, C2734c.f5475aa);
                return m66857a(aVar, a);
            } else if (TextUtils.isEmpty(a2)) {
                return C2743j.m66787c();
            } else {
                if (!a2.contains(PayResultActivity.f5415a)) {
                    return a2;
                }
                C2728a.m66837a(aVar, C2734c.f5493b, C2734c.f5477ac);
                return m66856a(aVar, a, i, a2, this.f5430b);
            }
        } else {
            C2728a.m66837a(aVar, C2734c.f5493b, C2734c.f5476ab);
            return m66857a(aVar, a);
        }
    }

    /* renamed from: a */
    private static String m66856a(C2773a aVar, String str, List<C2746a.C2747a> list, String str2, Activity activity) {
        C2799o.C2800a a = C2799o.m66530a(aVar, activity, list);
        if (a == null || a.m66503a(aVar) || a.m66504a() || !TextUtils.equals(a.f5784a.packageName, PayResultActivity.f5417c)) {
            return str2;
        }
        C2788e.m66579a(C2719a.f5359x, "PayTask not_login");
        String valueOf = String.valueOf(str.hashCode());
        PayResultActivity.f5416b.put(valueOf, new Object());
        Intent intent = new Intent(activity, PayResultActivity.class);
        intent.putExtra(PayResultActivity.f5419e, str);
        intent.putExtra(PayResultActivity.f5420f, activity.getPackageName());
        intent.putExtra(PayResultActivity.f5418d, valueOf);
        C2773a.C2774a.m66665a(aVar, intent);
        activity.startActivity(intent);
        synchronized (PayResultActivity.f5416b.get(valueOf)) {
            try {
                C2788e.m66579a(C2719a.f5359x, "PayTask wait");
                PayResultActivity.f5416b.get(valueOf).wait();
            } catch (InterruptedException unused) {
                C2788e.m66579a(C2719a.f5359x, "PayTask interrupted");
                return C2743j.m66787c();
            }
        }
        String str3 = PayResultActivity.C2725a.f5425b;
        C2788e.m66579a(C2719a.f5359x, "PayTask ret: " + str3);
        return str3;
    }

    /* renamed from: a */
    private String m66857a(C2773a aVar, String str) {
        String a;
        showLoading();
        EnumC2744k kVar = null;
        try {
            try {
                JSONObject c = new C2768f().mo66689a(aVar, this.f5430b.getApplicationContext(), str).m66704c();
                String optString = c.optString("end_code", null);
                List<C2782b> a2 = C2782b.m66601a(c.optJSONObject(C2721c.f5373c).optJSONObject(C2721c.f5374d));
                for (int i = 0; i < a2.size(); i++) {
                    if (a2.get(i).m66600b() == EnumC2781a.Update) {
                        C2782b.m66603a(a2.get(i));
                    }
                }
                m66854a(aVar, c);
                dismissLoading();
                C2728a.m66838a(this.f5430b, aVar, str, aVar.f5678p);
                for (int i2 = 0; i2 < a2.size(); i2++) {
                    C2782b bVar = a2.get(i2);
                    if (bVar.m66600b() == EnumC2781a.WapPay) {
                        a = m66859a(aVar, bVar);
                    } else if (bVar.m66600b() == EnumC2781a.OpenWeb) {
                        a = m66858a(aVar, bVar, optString);
                    }
                    dismissLoading();
                    C2728a.m66838a(this.f5430b, aVar, str, aVar.f5678p);
                    return a;
                }
            } catch (IOException e) {
                kVar = EnumC2744k.m66780b(EnumC2744k.NETWORK_ERROR.m66784a());
                C2728a.m66833a(aVar, C2734c.f5474a, e);
                dismissLoading();
                C2728a.m66838a(this.f5430b, aVar, str, aVar.f5678p);
            } catch (Throwable th) {
                C2788e.m66577a(th);
                C2728a.m66835a(aVar, C2734c.f5493b, C2734c.f5512u, th);
            }
            dismissLoading();
            C2728a.m66838a(this.f5430b, aVar, str, aVar.f5678p);
            if (kVar == null) {
                kVar = EnumC2744k.m66780b(EnumC2744k.FAILED.m66784a());
            }
            return C2743j.m66791a(kVar.m66784a(), kVar.m66781b(), "");
        } catch (Throwable th2) {
            dismissLoading();
            C2728a.m66838a(this.f5430b, aVar, str, aVar.f5678p);
            throw th2;
        }
    }

    /* renamed from: a */
    private void m66854a(C2773a aVar, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("tid");
            String optString2 = jSONObject.optString(C2779d.f5700e);
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                C2779d.m66634a(C2775b.m66662a().m66660b()).m66633a(optString, optString2);
            }
        } catch (Throwable th) {
            C2728a.m66835a(aVar, C2734c.f5493b, C2734c.f5456I, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0091, code lost:
        r0 = r6.m66598c();
        r11 = com.alipay.sdk.app.C2743j.m66791a(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], com.alipay.sdk.util.C2799o.m66518b(r10, r0[2]));
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m66858a(com.alipay.sdk.p086g.C2773a r10, com.alipay.sdk.protocol.C2782b r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.m66858a(com.alipay.sdk.g.a, com.alipay.sdk.protocol.b, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private String m66859a(C2773a aVar, C2782b bVar) {
        String[] c = bVar.m66598c();
        Intent intent = new Intent(this.f5430b, H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        if (c.length == 2) {
            bundle.putString("cookie", c[1]);
        }
        intent.putExtras(bundle);
        C2773a.C2774a.m66665a(aVar, intent);
        this.f5430b.startActivity(intent);
        synchronized (f5426a) {
            try {
                f5426a.wait();
            } catch (InterruptedException e) {
                C2788e.m66577a(e);
                return C2743j.m66787c();
            }
        }
        String a = C2743j.m66792a();
        return TextUtils.isEmpty(a) ? C2743j.m66787c() : a;
    }

    /* renamed from: b */
    private static boolean m66848b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f5429j < f5428i) {
            return true;
        }
        f5429j = elapsedRealtime;
        return false;
    }
}
