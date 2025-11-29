package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.data.C2578a;
import com.alipay.sdk.packet.impl.C2597a;
import com.alipay.sdk.protocol.C2604b;
import com.alipay.sdk.protocol.EnumC2603a;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.sys.C2607b;
import com.alipay.sdk.util.C2613c;
import com.alipay.sdk.util.C2615e;
import com.alipay.sdk.util.C2623i;
import com.alipay.sdk.util.C2625k;
import com.alipay.sdk.widget.C2628a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AuthTask {

    /* renamed from: a */
    public static final Object f8751a = C2615e.class;

    /* renamed from: b */
    public Activity f8752b;

    /* renamed from: c */
    public C2628a f8753c;

    public AuthTask(Activity activity) {
        this.f8752b = activity;
        C2607b.m35503a().m35502a(this.f8752b);
        this.f8753c = new C2628a(activity, "去支付宝授权");
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new C2605a(this.f8752b, str, "auth"), str, z);
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        C2605a aVar;
        aVar = new C2605a(this.f8752b, str, "authV2");
        return C2623i.m35431a(aVar, innerAuth(aVar, str, z));
    }

    /* renamed from: b */
    public final void m35717b() {
        C2628a aVar = this.f8753c;
        if (aVar != null) {
            aVar.m35385a();
        }
    }

    /* renamed from: c */
    public final void m35715c() {
        C2628a aVar = this.f8753c;
        if (aVar != null) {
            aVar.m35382b();
        }
    }

    public synchronized String innerAuth(C2605a aVar, String str, boolean z) {
        String c;
        Activity activity;
        String str2;
        if (z) {
            m35717b();
        }
        C2607b.m35503a().m35502a(this.f8752b);
        c = C2566b.m35673c();
        C2565a.m35680a("");
        try {
            c = m35720a(this.f8752b, str, aVar);
            C2568a.m35660b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            C2568a.m35660b(aVar, "biz", "PgReturnV", C2623i.m35429a(c, "resultStatus") + "|" + C2623i.m35429a(c, "memo"));
            if (!C2578a.m35606p().m35608n()) {
                C2578a.m35606p().m35624a(aVar, this.f8752b);
            }
            m35715c();
            activity = this.f8752b;
            str2 = aVar.f8917d;
        } catch (Exception e) {
            C2613c.m35466a(e);
            C2568a.m35660b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            C2568a.m35660b(aVar, "biz", "PgReturnV", C2623i.m35429a(c, "resultStatus") + "|" + C2623i.m35429a(c, "memo"));
            if (!C2578a.m35606p().m35608n()) {
                C2578a.m35606p().m35624a(aVar, this.f8752b);
            }
            m35715c();
            activity = this.f8752b;
            str2 = aVar.f8917d;
        }
        C2568a.m35661b(activity, aVar, str, str2);
        return c;
    }

    /* renamed from: a */
    public final C2615e.AbstractC2619c m35721a() {
        return new C2615e.AbstractC2619c() { // from class: com.alipay.sdk.app.AuthTask.1
            @Override // com.alipay.sdk.util.C2615e.AbstractC2619c
            /* renamed from: a */
            public void mo35443a() {
            }

            @Override // com.alipay.sdk.util.C2615e.AbstractC2619c
            /* renamed from: b */
            public void mo35442b() {
                AuthTask.this.m35715c();
            }
        };
    }

    /* renamed from: a */
    public final String m35720a(Activity activity, String str, C2605a aVar) {
        String a = aVar.m35520a(str);
        List<C2578a.C2580a> o = C2578a.m35606p().m35607o();
        if (!C2578a.m35606p().f8851h || o == null) {
            o = C2565a.f8815d;
        }
        if (C2625k.m35406b(aVar, this.f8752b, o)) {
            String a2 = new C2615e(activity, aVar, m35721a()).m35452a(a);
            if (!TextUtils.equals(a2, "failed") && !TextUtils.equals(a2, "scheme_failed")) {
                return TextUtils.isEmpty(a2) ? C2566b.m35673c() : a2;
            }
            C2568a.m35666a(aVar, "biz", "LogBindCalledH5");
            return m35716b(activity, a, aVar);
        }
        C2568a.m35666a(aVar, "biz", "LogCalledH5");
        return m35716b(activity, a, aVar);
    }

    /* renamed from: b */
    public final String m35716b(Activity activity, String str, C2605a aVar) {
        EnumC2567c cVar;
        m35717b();
        try {
            try {
                List<C2604b> a = C2604b.m35525a(new C2597a().mo35533a(aVar, activity, str).m35554c().optJSONObject("form").optJSONObject("onload"));
                m35715c();
                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).m35528a() == EnumC2603a.WapPay) {
                        String a2 = m35718a(aVar, a.get(i));
                        m35715c();
                        return a2;
                    }
                }
            } catch (IOException e) {
                cVar = EnumC2567c.m35670a(EnumC2567c.NETWORK_ERROR.m35669c());
                C2568a.m35662a(aVar, "net", e);
                m35715c();
            } catch (Throwable th) {
                C2568a.m35664a(aVar, "biz", "H5AuthDataAnalysisError", th);
            }
            m35715c();
            cVar = null;
            if (cVar == null) {
                cVar = EnumC2567c.m35670a(EnumC2567c.FAILED.m35669c());
            }
            return C2566b.m35677a(cVar.m35669c(), cVar.m35668d(), "");
        } catch (Throwable th2) {
            m35715c();
            throw th2;
        }
    }

    /* renamed from: a */
    public final String m35718a(C2605a aVar, C2604b bVar) {
        String[] b = bVar.m35524b();
        Bundle bundle = new Bundle();
        bundle.putString("url", b[0]);
        Intent intent = new Intent(this.f8752b, H5AuthActivity.class);
        intent.putExtras(bundle);
        C2605a.C2606a.m35506a(aVar, intent);
        this.f8752b.startActivity(intent);
        synchronized (f8751a) {
            try {
                f8751a.wait();
            } catch (InterruptedException unused) {
                return C2566b.m35673c();
            }
        }
        String a = C2566b.m35678a();
        return TextUtils.isEmpty(a) ? C2566b.m35673c() : a;
    }
}
