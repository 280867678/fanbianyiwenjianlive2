package com.huawei.hms.p329g;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.imsdk.BaseConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.g.r */
/* loaded from: classes.dex */
public class C3398r {

    /* renamed from: a */
    private static C3398r f15970a;

    /* renamed from: c */
    private static Map<String, Long> f15971c = new HashMap();

    /* renamed from: b */
    private Context f15972b;

    /* renamed from: a */
    public static C3398r m8358a() {
        return m8352b();
    }

    /* renamed from: b */
    private static synchronized C3398r m8352b() {
        C3398r rVar;
        synchronized (C3398r.class) {
            if (f15970a == null) {
                f15970a = new C3398r();
            }
            rVar = f15970a;
        }
        return rVar;
    }

    /* renamed from: b */
    private void m8351b(Context context) {
        String str;
        String str2;
        String e = AbstractC3364bf.m8576e(context);
        AbstractC3328ab.m8733b(e);
        if (C3332af.m8706a().m8705b()) {
            String b = C3397q.m8360b(context, "global_v2", "app_ver", "");
            C3397q.m8364a(context, "global_v2", "app_ver", e);
            AbstractC3328ab.m8731c(b);
            if (TextUtils.isEmpty(b)) {
                str = "HiAnalyticsEventServer";
                str2 = "app ver is first save!";
            } else if (!b.equals(e)) {
                C3385g.m8415b("HiAnalyticsEventServer", "the appVers are different!");
                m8358a().m8353a("", "alltype", b);
                return;
            } else {
                return;
            }
        } else {
            str = "HiAnalyticsEventServer";
            str2 = "userManager.isUserUnlocked() == false";
        }
        C3385g.m8415b(str, str2);
    }

    /* renamed from: a */
    public void m8357a(Context context) {
        this.f15972b = context;
        m8351b(context);
        C3368bi.m8567a().m8563c().m8511c(AbstractC3364bf.m8579b());
    }

    /* renamed from: a */
    public void m8356a(String str, int i) {
        if (this.f15972b == null) {
            C3385g.m8413c("HiAnalyticsEventServer", "onReport() null context or SDK was not init.");
            return;
        }
        C3385g.m8415b("hmsSdk", "onReport: Before calling runtaskhandler()");
        m8353a(str, AbstractC3330ad.m8716a(i), AbstractC3328ab.m8728f());
    }

    /* renamed from: a */
    public void m8355a(String str, int i, String str2, JSONObject jSONObject) {
        long currentTimeMillis = System.currentTimeMillis();
        if (2 == i) {
            currentTimeMillis = AbstractC3330ad.m8714a("yyyy-MM-dd", currentTimeMillis);
        }
        C3404x.m8345a().m8344a(new C3400t(str2, jSONObject, str, AbstractC3330ad.m8716a(i), currentTimeMillis));
    }

    /* renamed from: a */
    public void m8354a(String str, String str2) {
        if (AbstractC3353ax.m8617i(str, str2)) {
            long n = AbstractC3353ax.m8612n(str, str2);
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - n > BaseConstants.DEFAULT_MSG_TIMEOUT) {
                C3385g.m8418a("HiAnalyticsEventServer", "begin to call onReport!");
                AbstractC3353ax.m8625a(str, str2, currentTimeMillis);
                m8353a(str, str2, AbstractC3328ab.m8728f());
                return;
            }
            C3385g.m8413c("HiAnalyticsEventServer", "autoReport timeout. interval < 30s ");
            return;
        }
        C3385g.m8415b("HiAnalyticsEventServer", "auto report is closed tag:" + str);
    }

    /* renamed from: a */
    public void m8353a(String str, String str2, String str3) {
        if (AbstractC3353ax.m8616j(str, str2)) {
            String a = C3367bh.m8568a(this.f15972b);
            if (!"WIFI".equals(a)) {
                C3385g.m8415b("HiAnalyticsEventServer", "strNetworkType is :" + a);
                return;
            }
        }
        C3404x.m8345a().m8344a(new C3401u(str, str2, str3));
    }
}
